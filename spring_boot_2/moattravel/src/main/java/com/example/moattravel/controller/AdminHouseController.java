package com.example.moattravel.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.moattravel.entity.House;
import com.example.moattravel.form.HouseRegisterForm;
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
			@PageableDefault(page = 0, size = 10, sort = "id", direction = Direction.ASC) Pageable pageable,
			@RequestParam(name = "keyword", required = false) String keyword)
	{
		// ページング実装
		// List -> Page
		Page<House> housePage;

		// キーワードがない（or 初回起動）か
		if (keyword != null && !keyword.isEmpty())
		{
			housePage = houseRepository.findByNameLike("%" + keyword + "%", pageable);
		}
		else
		{
			housePage = houseRepository.findAll(pageable);
		}

		// ビュー（Thymeleaf）から参照する名前でモデルへ格納
		model.addAttribute("housePage", housePage);
		model.addAttribute("keyword", keyword);

		return "admin/houses/index";
	}

	// 民宿のid検索（詳細ボタン）
	// @PathVariable urlの一部を引き数へ
	@GetMapping("/{id}")
	public String show(@PathVariable(name = "id") Integer id, Model model)
	{
		House house = houseRepository.getReferenceById(id);

		model.addAttribute("house", house);

		return "admin/houses/show";
	}

	// new民宿フォーム入力
	@GetMapping("/register")
	public String register(Model model)
	{
		// 空のフォームを用意
		model.addAttribute("houseRegisterForm", new HouseRegisterForm());
		return "admin/houses/register";
	}

}
