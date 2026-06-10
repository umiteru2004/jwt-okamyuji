package com.example.jwtokamyuji.repository.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jwtokamyuji.model.User;

/**
 * ユーザーリポジトリ
 */
public interface UserRepository extends JpaRepository<User, Integer> {

    /**
     * メールアドレスでユーザーを検索
     *
     * @param email メールアドレス
     * @return ユーザー
     */
    Optional<User> findByEmail(String email);
}
