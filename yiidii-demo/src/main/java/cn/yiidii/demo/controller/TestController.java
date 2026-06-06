package cn.yiidii.demo.controller;

import cn.yiidii.demo.entity.User;
import cn.yiidii.demo.mapper.UserMapper;
import cn.yiidii.framework.annotation.Sensitive;
import cn.yiidii.framework.core.domain.R;
import cn.yiidii.framework.enums.SensitiveStrategy;
import cn.yiidii.framework.exception.BizException;
import cn.yiidii.framework.util.JsonUtils;
import cn.yiidii.framework.util.RedisUtil;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
public class TestController {

    private final UserMapper userMapper;
    private final MessageSource messageSource;

    @PostMapping("/hook")
    public R<Map<String, String>> hook(@RequestBody Map<String, String> map) {
        log.info("参数: {}", JsonUtils.toJsonString(map));
        return R.ok(map);
    }

    @GetMapping("/")
    public R<String> index() {
        return R.ok("yiidii-demo");
    }

    @GetMapping("/redis")
    public R<?> redis() {
        RedisUtil.setCacheObject("test", "ttt");
        Object test = RedisUtil.getCacheObject("test");
        return R.ok(test);
    }

    @GetMapping("/ms")
    public R<String> message() {
        String message = messageSource.getMessage("test.args", new Object[]{"demo"}, LocaleContextHolder.getLocale());
        return R.ok(message);
    }

    @GetMapping("/ex")
    public R<?> ex() {
        throw new BizException("test.args", 666);
    }

    @GetMapping("/user")
    public R<?> user() {
        List<User> users = userMapper.selectList();
        return R.ok(users);
    }

    @GetMapping("/param")
    public R<?> param(@RequestParam @NotBlank(message = "{param.x.not.blank}") String x) {
        return R.ok();
    }

    @GetMapping("/desensitize")
    public R<?> desensitize() {
        return R.ok(new Person("测试一下"));
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    static class Person {
        @Sensitive(strategy = SensitiveStrategy.CHINESE_NAME)
        private String username;
    }

}
