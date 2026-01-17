package com.example.demo.mappers;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.example.demo.domains.LoginUser;

@Mapper
public interface UserMapper {
	@Select("SELECT username, password, role FROM users WHERE username = #{username}")
	LoginUser findByUsername(String username);
}