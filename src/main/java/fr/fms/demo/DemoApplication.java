package fr.fms.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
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
    	articleRepository.save(new Article("Xbox One", "Microsoft", 400, console));
    	
    	// Exercice 1.2
    	
    	for (Article article : articleRepository.findAllById((long) 1)) {
    		System.out.println(article);
    	}
    	
    	for (Article article : articleRepository.findAll(Sort.by(Sort.Direction.ASC, "id"))) {
    		System.out.println(article);
    	}
    	
    	// Exercice 1.3
    	
    	for (Article article : articleRepository.findByBrand("Apple")) {
    		System.out.println(article);
    	}
    	
    	// Exercice 1.4
    	
    	articleRepository.deleteById((long) 1);
    	
    	// Exercice 1.5
    	
    	for (Article article : articleRepository.findAllById((long) 2)) {
    		article.setPrice(1100);
    		articleRepository.save(article);
    	}
    	
    	// Exercice 1.6
    	
    	for (Category category : categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name"))) {
    		System.out.println(category);
    	}
    	for (Category category : categoryRepository.findAll(Sort.by(Sort.Direction.DESC, "name"))) {
    		System.out.println(category);
    	}
    	
    	// Exercice 1.7
    	
    	for (Article article : articleRepository.findByBrandAndPrice("Apple", 1000)) {
    		System.out.println(article);
    	}
    }
}