package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.domains.Goods;
import com.example.demo.domains.LoginUser;
import com.example.demo.mappers.GoodsMapper;
import com.example.demo.mappers.UserMapper;

@Controller
public class GoodsController {

	private final GoodsMapper goodsMapper;
	private final UserMapper userMapper;
	private PasswordEncoder passwordEncoder;

	@Autowired
	public GoodsController(GoodsMapper goodsMapper, UserMapper userMapper, PasswordEncoder passwordEncoder) {
		this.goodsMapper = goodsMapper;
		this.userMapper = userMapper;
		this.passwordEncoder = passwordEncoder;
	}

	@GetMapping("/login")
	public String showLoginPage() {
		return "login"; // src/main/resources/templates/login.html を返す
	}

	//一旦検索ページに飛ばす
	@GetMapping("/")
	public String homeRedirect() {
		return "home";
	}

	//検索ページ初期表示
	@GetMapping("/search")
	public String index(Model model) {
		List<Goods> goods = goodsMapper.all();
		model.addAttribute("goods", goods);
		return "search";
	}

	//検索処理
	@GetMapping("/api/goods/")
	@ResponseBody
	public List<Goods> find_all() {
		List<Goods> goods = goodsMapper.all();
		return goods;
	}

	//検索処理
	@GetMapping("/api/goods/{key}")
	@ResponseBody
	public List<Goods> find(@PathVariable String key) {
		List<Goods> goods = goodsMapper.findByItemName(key);
		return goods;
	}

	@GetMapping("/add")
	public String add(Model model) {
		return "add";
	}

	@PostMapping("/addItem")
	public String addGoods(@RequestParam String name, @RequestParam String effect,
			RedirectAttributes redirectAttributes) {

		try {
			Goods newGoods = new Goods(name, effect);
			goodsMapper.insert(newGoods);
			// フラッシュ属性に成功メッセージを追加
			redirectAttributes.addFlashAttribute("success", true);
		} catch (Exception e) {
			// フラッシュ属性に失敗メッセージを追加
			redirectAttributes.addFlashAttribute("success", true);
		}

		return "redirect:/add";
	}

	//編集ページ
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable int id, Model model) {
		Goods goods = goodsMapper.findById(id);
		model.addAttribute("goods", goods);
		return "edit"; // edit.html を表示
	}

	//更新処理
	@PostMapping("/update")
	public String updateGoods(@RequestParam int id,
			@RequestParam String name,
			@RequestParam String effect,
			RedirectAttributes redirectAttributes) {
		try {
			Goods goods = new Goods(name, effect);
			goods.setId(id);
			goodsMapper.update(goods);
			redirectAttributes.addFlashAttribute("success", true);
		} catch (Exception e) {
			// フラッシュ属性に失敗メッセージを追加
			redirectAttributes.addFlashAttribute("success", true);
		}

		return "redirect:/search";
	}

	//削除処理
	@PostMapping("/delete")
	public String deleteGoods(@RequestParam int id, RedirectAttributes redirectAttributes) {
		try {
			goodsMapper.deleteById(id);
			redirectAttributes.addFlashAttribute("success", true);
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", true);
		}
		return "redirect:/search";
	}

	//ユーザーの登録
	// ユーザー登録画面の表示
	@GetMapping("/user/add")
	public String showUserAddForm() {
		return "user_add"; // 登録用HTMLの名前
	}

	// ユーザー登録処理
	@PostMapping("/user/register")
	public String registerUser(@RequestParam String username,
			@RequestParam String password,
			@RequestParam String role,
			RedirectAttributes redirectAttributes) {
		try {
			// 1. ユーザー名の重複チェック
			if (userMapper.findByUsername(username) != null) {
				redirectAttributes.addFlashAttribute("error", "このユーザー名は既に存在します");
				return "redirect:/user/add";
			}

			// 2. パスワードのハッシュ化
			String hashedPassword = passwordEncoder.encode(password);

			// 3. 保存用オブジェクトの作成（roleは一般的な"ROLE_USER"に設定）
			LoginUser newUser = new LoginUser();
			newUser.setUsername(username);
			newUser.setPassword(hashedPassword);
			newUser.setRole(role);

			userMapper.insert(newUser);

			redirectAttributes.addFlashAttribute("success", "ユーザー登録が完了しました。");
			redirectAttributes.addFlashAttribute("showPopup", true);
			return "redirect:/";

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("error", "登録中にエラーが発生しました");
			return "redirect:/user/add";
		}
	}

}
