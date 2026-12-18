package com.example.moattravel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.moattravel.entity.House;

// JpaRepository<エンティティの型, 主キーの型> を継承してCRUD操作を可能にする
public interface HouseRepository extends JpaRepository<House, Integer>
{

}
