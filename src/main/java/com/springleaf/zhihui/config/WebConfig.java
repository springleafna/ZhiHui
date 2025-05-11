package com.springleaf.zhihui.config;

import cn.dev33.satoken.fun.SaParamFunction;
import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.stp.StpUtil;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:5173") // 精确匹配前端地址
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new SaInterceptor(new SaParamFunction<Object>() {
                    @Override
                    public void run(Object o) {
                        // 强制校验Token，失败时自动抛出NotLoginException
                        StpUtil.checkLogin();

                        // 存储用户ID到ThreadLocal
                        Long userId = StpUtil.getLoginIdAsLong();
                        ThreadLocalUtil.set(userId);
                    }
                }))
                // 将所有路径都拦截
                .addPathPatterns("/**")
                // 排除不拦截的路径
                .excludePathPatterns(
                        "/api/user/loginPassword",
                        "/api/user/register",
                        "/api/user/logout"
                );

        registry.addInterceptor(new HandlerInterceptor() {
                    @Override
                    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
                        ThreadLocalUtil.remove();
                    }
                })
                .addPathPatterns("/**");
    }
}
