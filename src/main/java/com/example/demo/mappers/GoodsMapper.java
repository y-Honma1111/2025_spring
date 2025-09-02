package com.example.demo.mappers;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.domains.Goods;

@Mapper
public interface GoodsMapper {
	List<Goods> all();
	List<Goods> findByItemName(String key);
}