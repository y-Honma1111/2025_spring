package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll() // ログイン画面だけは誰でも見れるようにする
						.requestMatchers("/user/**").hasRole("ADMIN")
						.anyRequest().authenticated() // それ以外はログインが必要
				)
				.formLogin(login -> login
						.loginPage("/login") // 自作の /login を使うと宣言
						.defaultSuccessUrl("/", true) // ログイン成功後にどこへ行くか
						.permitAll())
				.logout(logout -> logout
						.logoutUrl("/logout") // ログアウトを実行するURL
						.logoutSuccessUrl("/login?logout") // 成功した後の遷移先
						.invalidateHttpSession(true) // セッションを無効化
						.deleteCookies("JSESSIONID") // クッキーを削除
						.permitAll());
		return http.build();
	}

	// SecurityConfig.java の中に追加
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(); // BCryptという方式で暗号化パスワードを照合する
	}
}