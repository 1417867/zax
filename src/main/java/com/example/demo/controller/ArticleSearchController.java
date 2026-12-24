package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/article")
public class ArticleSearchController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/search")
    public Map<String, Object> search(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String keyword) {

        Map<String, Object> result = new HashMap<>();
        List<Object> params = new ArrayList<>();

        String sql = "SELECT id, title, content, tags, author_id, author_name, create_time " +
                "FROM article " +
                "WHERE is_deleted = 0";

        if (keyword != null && !keyword.trim().isEmpty()) {
            String key = "%" + keyword.trim() + "%";

            if ("author".equals(type)) {
                sql += " AND author_name LIKE ?";
            } else if ("tag".equals(type)) {
                sql += " AND tags LIKE ?";
            } else {
                // 默认按标题搜索
                sql += " AND title LIKE ?";
            }

            params.add(key);
        }

        sql += " ORDER BY create_time DESC LIMIT 50";

        List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, params.toArray());

        result.put("code", 200);
        result.put("msg", "success");
        result.put("data", list);
        return result;
    }
}
