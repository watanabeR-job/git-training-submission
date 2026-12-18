package com.example.moattravel.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.moattravel.entity.House;
import com.example.moattravel.repository.HouseRepository;

@Controller
@RequestMapping("/admin/houses")
public class AdminHouseController
{
	// 依存性を注入するリポジトリ（初期化後に変更しないため final を付与）
	private final HouseRepository houseRepository;


	// コンストラクタが1つのため @Autowired は省略可能
	public AdminHouseController(HouseRepository houseRepository)
	{
		this.houseRepository = houseRepository;
	}

	// GET /admin/houses：民宿一覧を取得してビューへ渡す
	@GetMapping
	public String index(Model model)
	{
		List<House> houses = houseRepository.findAll();

		// ビュー（Thymeleaf）から参照する名前でモデルへ格納
		model.addAttribute("houses", houses);

		return "admin/houses/index";
	}
}
