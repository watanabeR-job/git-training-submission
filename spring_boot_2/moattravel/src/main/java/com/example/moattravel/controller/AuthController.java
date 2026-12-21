package com.example.moattravel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.moattravel.form.SignupForm;

@Controller
public class AuthController
{
	// ログイン画面
	@GetMapping("/login")
	public String login()
	{
		return "auth/login";
	}

	// 新規登録
	@GetMapping("/signup")
	public String signup(Model model)
	{
		model.addAttribute("signupForm", new SignupForm());
		return "auth/signup";
	}
}
