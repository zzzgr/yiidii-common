package cn.yiidii.framework.config;

import cn.yiidii.framework.filter.RequestTraceFilter;
import cn.yiidii.framework.interceptor.CompletionInterceptor;
import cn.yiidii.framework.interceptor.LocaleInterceptor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import static org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type.SERVLET;

@AutoConfiguration
@ConditionalOnWebApplication(type = SERVLET)
public class WebMvcConfiguration implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new CompletionInterceptor());
        registry.addInterceptor(new LocaleInterceptor());
    }

    @Bean
    public FilterRegistrationBean<RequestTraceFilter> requestTraceFilterRegistrationBean() {
        FilterRegistrationBean<RequestTraceFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new RequestTraceFilter());
        registrationBean.addUrlPatterns("/*");
        registrationBean.setOrder(Integer.MIN_VALUE);
        return registrationBean;
    }

}
