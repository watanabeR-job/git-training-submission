package com.example.moattravel.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.moattravel.entity.House;

// JpaRepository<エンティティの型, 主キーの型> を継承してCRUD操作を可能にする
public interface HouseRepository extends JpaRepository<House, Integer>
{
	//あいまい検索用のSQL生成
	public Page<House> findByNameLike(String keyword, Pageable pageable);
	
	
	//名前（曖昧）or アドレス（曖昧）検索
	public Page<House> findByNameLikeOrAddressLike(String nameKeyword, String addressKeyword, Pageable pageable);
    
	//アドレス（曖昧）検索
	public Page<House> findByAddressLike(String area, Pageable pageable);
    
	//値段<= 検索
	public Page<House> findByPriceLessThanEqual(Integer price, Pageable pageable);
}
