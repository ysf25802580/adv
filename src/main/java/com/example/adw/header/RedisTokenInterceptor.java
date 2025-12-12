package com.example.adw.header;

import com.example.adw.dto.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RedisTokenInterceptor implements HandlerInterceptor {

    @Autowired
    private RedisService redisService;

    @Autowired
    RedisTemplate redisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=utf-8");

        // 从Header获取Token (这里假设Header的key就是"token")
        String token = request.getHeader("token");
        if (!StringUtils.hasText(token)) {
            response.getWriter().print("User not logged in, please log in and try again");
            return false;
        }



        // 检查Token在Redis中是否存在
        //String username = redisService.get(token);
        Object tk = redisTemplate.opsForValue().get(token);



        if (tk == null) {
            response.getWriter().print("Token error or has expired, please check");
            return false;
        }

        String username = tk.toString();

        // Token有效，可以将用户信息放入请求属性
        request.setAttribute("username", username);
        return true;
    }

}
