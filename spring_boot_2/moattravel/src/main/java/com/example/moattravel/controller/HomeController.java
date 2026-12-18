package com.example.moattravel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController
{
	// 「～/」でアクセスされた場合に自動で実行
	// index.htmlを表示する
	@GetMapping("/")
	public String index()
	{

		// 呼び出すページ（html）
		return "index";

	}

}
