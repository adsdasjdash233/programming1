package me.hspark.springdeveloper.repository;

import me.hspark.springdeveloper.dao.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {
    // fingBy(), findAll(), save() , saveAll(), deleteById(), deleteAll()
}
