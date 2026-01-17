package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.domains.LoginUser;
import com.example.demo.mappers.UserMapper;

@Service // ← これが重要！
public class CustomUserDetailsService implements UserDetailsService {

	private final UserMapper userMapper;

	@Autowired // PasswordEncoderをここでも使えるようにする
	private PasswordEncoder passwordEncoder;

	// コンストラクタで Mapper を注入
	public CustomUserDetailsService(UserMapper userMapper) {
		this.userMapper = userMapper;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// 1. MyBatis を使って DB からユーザーを取得
		LoginUser user = userMapper.findByUsername(username);

		// 2. ユーザーが見つからない場合はエラーを投げる
		if (user == null) {
			throw new UsernameNotFoundException("ユーザーが見つかりません: " + username);
		}

		//		パスワード設定用
		String collectHash = passwordEncoder.encode("password");
		System.out.println(collectHash);

		// 3. Spring Security 専用のユーザー情報オブジェクト（UserDetails）を組み立てて返す
		return User.withUsername(user.getUsername())
				.password(user.getPassword()) // DBに保存されている暗号化済みパスワード
				.roles(user.getRole()) // 権限（例: "USER"）
				.build();
	}
}