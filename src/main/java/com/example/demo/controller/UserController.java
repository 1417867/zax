package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String,Object> login(
            @RequestParam String username,
            @RequestParam String password
    ) {
        Map<String,Object> result = new HashMap<>();
        // 临时写死测试
        if ("admin".equals(username) && "123456".equals(password)) {
            String token = jwtUtil.generateToken(1L, username);
            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("token", token);
            return result;
        }
        result.put("code", 400);
        result.put("msg", "账号或密码错误");
        return result;
    }


    // ====== 这个就是新增的需要token的接口，放在login下面 ======
    @GetMapping("/info")
    public Object getUserInfo(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        String username = (String) request.getAttribute("username");
        Map<String,Object> map = new HashMap<>();
        map.put("userId",userId);
        map.put("username",username);
        map.put("msg","需要token才能访问");
        return map;
    }
}
