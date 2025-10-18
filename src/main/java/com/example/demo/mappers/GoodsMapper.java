package com.example.demo.mappers;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.domains.Goods;

@Mapper
public interface GoodsMapper {
	//検索：全種取得
	List<Goods> all();
	//検索
	List<Goods> findByItemName(String key);
	//追加
	void insert(Goods goods);
	//編集ページ：情報取得
	Goods findById(int id);
	//更新処理
	void update(Goods goods);
	//削除処理
	void deleteById(int id);
}