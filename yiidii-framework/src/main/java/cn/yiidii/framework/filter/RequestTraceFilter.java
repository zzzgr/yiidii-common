package cn.yiidii.framework.filter;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import cn.yiidii.framework.constant.Constant;
import cn.yiidii.framework.util.ContextUtil;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * 请求追踪日志
 */
@Slf4j
public class RequestTraceFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
        throws ServletException, IOException {
        long startTime = System.currentTimeMillis();
        String traceId = resolveTraceId(request);

        request.setAttribute(Constant.TRACE_ID, traceId);
        response.setHeader(Constant.TRACE_HEADER, traceId);
        ContextUtil.set(Constant.TRACE_ID, traceId);
        MDC.put(Constant.TRACE_ID, traceId);

        try {
            filterChain.doFilter(request, response);
        } finally {
            log.info(
                "请求追踪 traceId={}, status={}, duration={}ms, uri={}, method={}, ip={}, params={}",
                traceId,
                response.getStatus(),
                System.currentTimeMillis() - startTime,
                request.getRequestURI(),
                request.getMethod(),
                getClientIp(request),
                JSONUtil.toJsonStr(getRequestParams(request))
            );
            ContextUtil.clear();
            MDC.remove(Constant.TRACE_ID);
        }
    }

    private Map<String, String> getRequestParams(HttpServletRequest request) {
        Map<String, String> params = new HashMap<>();
        request.getParameterMap().forEach((key, value) -> {
            if (value != null && value.length > 0) {
                params.put(key, value[0]);
            }
        });
        return params;
    }

    private String resolveTraceId(HttpServletRequest request) {
        String traceId = request.getHeader(Constant.TRACE_HEADER);
        if (StrUtil.isNotBlank(traceId)) {
            return traceId;
        }
        return UUID.randomUUID().toString().replace("-", "");
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (StrUtil.isBlank(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (StrUtil.isBlank(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (StrUtil.isBlank(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (StrUtil.isBlank(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (StrUtil.isBlank(ip) || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        return StrUtil.split(ip, ',').stream().findFirst().map(String::trim).orElse(ip);
    }
}
