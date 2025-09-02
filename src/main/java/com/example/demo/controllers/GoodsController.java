package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.domains.Goods;
import com.example.demo.mappers.GoodsMapper;

@Controller
public class GoodsController {
	
	private final GoodsMapper goodsMapper;
	
	@Autowired
	public GoodsController(GoodsMapper goodsMapper) {
		this.goodsMapper = goodsMapper;
	}
	
	@GetMapping("/search")
	public String index(Model model) {
		List<Goods> goods = goodsMapper.all();
//		List<Goods> goods = new ArrayList<>();
//		goods.add(new Goods("ひのきのぼう","こうげき"));
		
		model.addAttribute("goods",goods);
		return "index";
	}
}
