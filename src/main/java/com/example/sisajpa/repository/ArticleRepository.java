package com.example.sisajpa.repository;

import com.example.sisajpa.model.Article;
import com.example.sisajpa.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article,Long> {
    List<Article> findByMember(Member member);
}
