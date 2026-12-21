package com.example.moattravel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController
{
	// ログイン画面
	@GetMapping("/login")
	public String login()
	{
		return "auth/login";
	}
}
