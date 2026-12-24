package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UserMapper extends BaseMapper<User> {
    // 根据用户名查询用户，登录用
    @Select("select * from user where username = #{username} and is_deleted = 0")
    User getByUsername(@Param("username") String username);
}
