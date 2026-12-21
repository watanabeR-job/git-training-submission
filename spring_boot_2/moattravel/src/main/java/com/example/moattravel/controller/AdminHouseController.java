package com.example.moattravel.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.moattravel.entity.House;
import com.example.moattravel.form.HouseEditForm;
import com.example.moattravel.form.HouseRegisterForm;
import com.example.moattravel.repository.HouseRepository;
import com.example.moattravel.service.HouseService;

@Controller
@RequestMapping("/admin/houses")
public class AdminHouseController
{
	// 依存性を注入するリポジトリ（初期化後に変更しないため final を付与）
	private final HouseRepository houseRepository;

	private final HouseService houseService;


	// コンストラクタが1つのため @Autowired は省略可能
	public AdminHouseController(HouseRepository houseRepository, HouseService houseService)
	{
		this.houseRepository = houseRepository;
		this.houseService    = houseService;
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

	// DB登録
	@PostMapping("/create")
	public String create(@ModelAttribute @Validated HouseRegisterForm houseRegisterForm, BindingResult bindingResult,
			RedirectAttributes redirectAttributes)
	{
		// 入力値エラーチェック
		if (bindingResult.hasErrors())
		{
			// 作成画面に差し戻し
			return "admin/houses/register";
		}

		// 登録
		// addFlashAttribute 一時メッセージ送信
		houseService.create(houseRegisterForm);
		redirectAttributes.addFlashAttribute("successMessage", "民宿を登録しました。");

		// 一覧へ
		return "redirect:/admin/houses";
	}

	// 民宿データ更新ページへ
	@GetMapping("/{id}/edit")
	public String edit(@PathVariable(name = "id") Integer id, Model model)
	{
		// 元データを取得
		House  house     = houseRepository.getReferenceById(id);
		String imageName = house.getImageName();

		// 元データを設定
		HouseEditForm houseEditForm = new HouseEditForm(house.getId(), house.getName(), null, house.getDescription(),
				house.getPrice(), house.getCapacity(), house.getPostalCode(), house.getAddress(),
				house.getPhoneNumber());

		// 初期データとしてセット
		model.addAttribute("imageName", imageName);
		model.addAttribute("houseEditForm", houseEditForm);

		return "admin/houses/edit";
	}

	// 民泊データの更新
	@PostMapping("/{id}/update")
	public String update(@ModelAttribute @Validated HouseEditForm houseEditForm, BindingResult bindingResult,
			RedirectAttributes redirectAttributes)
	{
		// エラー
		if (bindingResult.hasErrors())
		{
			// フォーム編集画面へ
			return "admin/houses/edit";
		}

		// 更新処理
		houseService.update(houseEditForm);
		redirectAttributes.addFlashAttribute("successMessage", "民宿情報を編集しました。");

		// 一覧へ
		return "redirect:/admin/houses";
	}

	// 民泊データ削除
	@PostMapping("/{id}/delete")
	public String delete(@PathVariable(name = "id") Integer id, RedirectAttributes redirectAttributes)
	{
		houseRepository.deleteById(id);

		redirectAttributes.addFlashAttribute("successMessage", "民宿を削除しました。");

		// 一覧へ
		return "redirect:/admin/houses";
	}
}
