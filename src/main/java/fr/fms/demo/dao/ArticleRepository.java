package fr.fms.demo.dao;

import fr.fms.demo.entities.Article;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
	List<Article> findAll(Sort sort);
	List<Article> findAllById(Long id);
	List<Article> findByBrand(String brand);
	List<Article> findByBrandContains(String brand);
	List<Article> findByBrandAndPrice(String brand, double price);
	
	void deleteById(Long Id);
}
