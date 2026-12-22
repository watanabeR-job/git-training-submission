package com.example.moattravel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.moattravel.entity.VerificationToken;

// メール認証用
public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Integer>
{
	// メール認証トークン検索
	public VerificationToken findByToken(String token);
}
