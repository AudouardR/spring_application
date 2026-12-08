package fr.fms.demo.dao;

import fr.fms.demo.entities.Article;
import fr.fms.demo.entities.Category;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
	List<Article> findAll(Sort sort);
	Page<Article> findAll(Pageable pageable);
	List<Article> findAllById(Long id);
	List<Article> findByBrand(String brand);
	List<Article> findByBrandContainsAndNameContains(String brand, String name);
	List<Article> findByBrandContains(String brand);
	List<Article> findByBrandAndPrice(String brand, double price);
	List<Article> findByCategory(Category category);
	
	void deleteById(Long Id);
}
