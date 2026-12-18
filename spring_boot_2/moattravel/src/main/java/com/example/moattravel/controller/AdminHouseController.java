package com.example.moattravel.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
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
	// @PageableDefault ページ情報
	@GetMapping
	public String index(Model model,
			@PageableDefault(page = 0, size = 10, sort = "id", direction = Direction.ASC) Pageable pageable)
	{
		// ページング実装
		// List -> Page
		Page<House> housePage = houseRepository.findAll(pageable);

		// ビュー（Thymeleaf）から参照する名前でモデルへ格納
		model.addAttribute("housePage", housePage);

		return "admin/houses/index";
	}
}
