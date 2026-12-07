package fr.fms.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import fr.fms.demo.dao.ArticleRepository;
import fr.fms.demo.dao.CategoryRepository;
import fr.fms.demo.entities.Article;
import fr.fms.demo.entities.Category;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {
	
	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;
	
	public DemoApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}
	
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
    
    @Override
    public void run(String... args) {
    	
    	Category smartphone = categoryRepository.save(new Category("Smartphone"));
    	Category console = categoryRepository.save(new Category("Console"));
    	Category laptop = categoryRepository.save(new Category("Laptop"));
    	
    	articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
    	articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, smartphone));
    	articleRepository.save(new Article("iPhone 17", "Apple", 1200, smartphone));
    	articleRepository.save(new Article("R510", "Asus", 2000, laptop));
    	articleRepository.save(new Article("MacBook Air", "Apple", 2500, laptop));
    	articleRepository.save(new Article("Xbox One", "Microsoft", 400, console));
    	articleRepository.save(new Article("Nintendo Switch 2", "Nintendo", 450, console));
    	
    	// Exercice 1.2
    	
    	findAllArticlesById(1);
    	
    	findAllArticlesAsc();
    	
    	// Exercice 1.3
    	
    	findArticlesByBrandContainsAndNameContains("Apple", "iPhone");
    	
    	// Exercice 1.4
    	
    	deleteArticleById(1);
    	
    	// Exercice 1.5
    	
    	updateArticleById(2, "iPhone 28,5 Perfect Pro Max Super", "Apple", 1100, smartphone);
    	
    	// Exercice 1.6
    	
    	findAllCategoriesAsc();
    	findAllCategoriesDesc();
    	
    	// Exercice 1.7
    	
    	findAllArticlesPage(0, 5);
    	
    }

	private void updateArticleById(long id, String name, String brand, double price, Category category) {
		for (Article article : articleRepository.findAllById(id)) {
    		if (name != article.getName()) { article.setName(name); }
    		if (brand != article.getBrand()) { article.setBrand(brand); }
    		if (price != article.getPrice()) { article.setPrice(price); }
    		if (category != article.getCategory()) { article.setCategory(category); }
    		articleRepository.save(article);
    	}
	}

	private void findAllArticlesPage(int pageNumber, int pageSize) {
		for (Article article : articleRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(Sort.Direction.ASC, "name")))) {
    		System.out.println(article);
    	}
	}

	private void findAllCategoriesDesc() {
		for (Category category : categoryRepository.findByOrderByNameDesc()) {
    		System.out.println(category);
    	}
	}

	private void findAllCategoriesAsc() {
		for (Category category : categoryRepository.findByOrderByNameAsc()) {
    		System.out.println(category);
    	}
	}

	private void deleteArticleById(long id) {
		articleRepository.deleteById(id);
	}

	private void findArticlesByBrandContainsAndNameContains(String brandName, String name) {
		for (Article article : articleRepository.findByBrandContainsAndNameContains(brandName, name)) {
    		System.out.println(article);
    	}
	}

	private void findAllArticlesAsc() {
		for (Article article : articleRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))) {
    		System.out.println(article);
    	}
	}

	private void findAllArticlesById(long id) {
		for (Article article : articleRepository.findAllById(id)) {
    		System.out.println(article);
    	}
	}
}