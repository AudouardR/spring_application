package fr.fms.demo;

import java.util.Scanner;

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
    	
    	createCategory("Autres");
    	createCategory("Smartphone");
    	createCategory("Console");
    	createCategory("Laptop");
    	createCategory("Enceinte");
    	
    	createArticle("GalaxyS42", "Samsung", 1000, 2);
    	createArticle("iPhone 28,5 Perfect Pro Max Super", "Apple", 1000, 2);
    	createArticle("iPhone 17", "Apple", 1200, 2);
    	createArticle("R510", "Asus", 2000, 4);
    	createArticle("MacBook Air", "Apple", 2500, 4);
    	createArticle("Xbox One", "Microsoft", 400, 3);
    	createArticle("Nintendo Switch 2", "Nintendo", 450, 3);
    	createArticle("Meta Quest 3S 128 Go", "Meta", 450, 1);
    	createArticle("Samsung S8", "Samsung", 1500, 2);
    	createArticle("iPhone 10", "Apple", 500, 2);
    	createArticle("PlayStation 5", "Sony", 600, 3);
    	createArticle("Xbox 360", "Microsoft", 300, 3);
    	
    	System.out.println("Exercice 1.2");
    	
    	findArticleById(1);
    	
    	findAllArticlesAsc();
    	
    	System.out.println("Exercice 1.3");
    	
    	findArticlesByBrandContainsAndNameContains("Apple", "iPhone");
    	
    	System.out.println("Exercice 1.4");
    	
    	deleteArticleById(1);
    	
    	System.out.println("Exercice 1.5");
    	
    	updateArticleById(2, "iPhone 28,5 Perfect Pro Max Super", "Apple", 1100, 2);
    	
    	System.out.println("Exercice 1.6");
    	
    	findAllCategoriesAsc();
    	findAllCategoriesDesc();
    	
    	System.out.println("Exercice 1.7");
    	
    	findAllArticlesPage(0, 5);
    	
    	// TP SHOP
    	
    	Scanner scan = new Scanner(System.in);
    	boolean shopping = true;
    	
    	long pIdArticle = 0;
    	String pName = "";
    	String pBrand = "";
    	double pPrice = 0;
    	long pIdCategory = 0;
    	int choice;
    	int pageNumber = 0;
    	int pageSize = 5;
    	String pageChoice;
    	String pageSelection;
    	
    	while (shopping) {
    		System.out.println();
    		System.out.println();
    		System.out.println("Bienvenue dans notre application de gestion d'articles ! vivement la couche web parce que...");
    		System.out.println(" 1: Afficher tous les articles sans pagination");
    		System.out.println(" 2: Afficher tous les articles avec pagination");
    		System.out.println(" ***********************");
    		System.out.println(" 3: Ajouter un article");
    		System.out.println(" 4: Afficher un article");
    		System.out.println(" 5: Supprimer un article");
    		System.out.println(" 6: Modifier un article");
    		System.out.println(" ***********************");
    		System.out.println(" 7: Ajouter une catégorie");
    		System.out.println(" 8: Afficher une catégorie");
    		System.out.println(" 9: Supprimer une catégorie");
    		System.out.println(" 10: Modifier une catégorie");
    		System.out.println(" 11: Afficher tous les articles d'une catégorie");
    		System.out.println(" ***********************");
    		System.out.println(" 12: Sortir du programme");

    		
    		if (scan.hasNextInt()) {
    			choice = scan.nextInt();
    			scan.nextLine();
    			
	    		switch (choice) {
	    			
		    		case(1) :
		    			findAllArticlesAsc();
		    			break;
		    		
		    		case(2) :
		    			pageChoice = "PAGE5";
		    			while (!pageChoice.equals("EXIT")) {
		    				switch (pageChoice) {
			    				case("NEXT"):
			    					if (pageNumber < (articleRepository.count() / pageSize)) {
			    						pageNumber += 1;
			    					}
			    					break;
			    				
			    				case("PREV"):
			    					if (pageNumber > 0) {
			    						pageNumber -= 1;
			    					}
			    					break;
			    				
			    				default:
			    					if (pageChoice.matches("^PAGE\\d+$")) {
			    						pageSize = Integer.parseInt(pageChoice.substring(4));
			    						pageNumber = 0;
			    					}
			    					else {
			    						System.out.println("Saisie invalide.");
			    					}
			    					break;
		    				}
		    				System.out.println();
		    				System.out.println();
		    				System.out.println("EXIT pour sortir de la pagination");
		    				System.out.println("PREV pour afficher la page précédente");
		    				System.out.println("NEXT pour afficher la page suivante");
		    				System.out.println("PAGE puis 7 pour afficher 7 articles par page (par défaut c'est 5)");
		    				System.out.println();
			    			findAllArticlesPage(pageNumber, pageSize);
			    			System.out.println();
			    			pageSelection = "PREV [ ";
			    			for (int i = 0; i < (articleRepository.count() / pageSize) + 1; i++) {
			    				if (i == pageNumber) {
			    					pageSelection += "{" + i + "} ";
			    				}
			    				else {
			    					pageSelection += i + " ";
			    				}
			    			}
			    			pageSelection += "] NEXT";
			    			System.out.println(pageSelection);
			    			pageChoice = scan.nextLine();
		    			}
		    			break;
		    		
		    		case(3) :
		    			pName = "";
			        	pBrand = "";
			        	pPrice = 0;
			        	pIdCategory = 1;
		    			System.out.println("Les valeurs invalides seront remplacées par des valeurs par défaut");
		    			
		    			System.out.println("Entrez le nom de l'article :");
		    			pName = scan.nextLine();
		    			
		    			System.out.println("Entrez la marque :");
		    			pBrand = scan.nextLine();
		    			
		    			System.out.println("Entrez le prix :");
		    			if (scan.hasNextDouble()) {
		    				pPrice = scan.nextDouble();
		    				scan.nextLine();
		    			}
		    			
		    			findAllCategoriesAsc();
		    			System.out.println("Entrez l'id de la catégorie :");
		    			if (scan.hasNextLong()) {
		    				pIdCategory = scan.nextLong();
		    				scan.nextLine();
		    			}
		    			if (categoryRepository.findAllById(pIdCategory).isEmpty()) {
		    				pIdCategory = 1;
		    			}
		    			
		    			createArticle(pName, pBrand, pPrice, pIdCategory);
		    			break;
		    		
		    		case(4) :
		    			System.out.println("Entrez l'id de l'article à afficher :");
		    			if (scan.hasNextLong()) {
		    				findArticleById(scan.nextLong());
		    			}
		    			else {
		    				System.out.println("Saisie invalide, veuillez entrer un entier.");
		    			}
		    			break;
		    			
		    		case(5) :
		    			findAllArticlesAsc();
		    			System.out.println("Entrez l'id de l'article à supprimer :");
		    			if (scan.hasNextLong()) {
	    					deleteArticleById(scan.nextLong());
		    			}
		    			else {
		    				System.out.println("Saisie invalide, veuillez entrer un entier.");
		    			}
		    			break;
		    			
		    		case(6) :
		    			pIdArticle = 0;
		    			findAllArticlesAsc();
		    			System.out.println("Entrez l'id de l'article à modifier :");
		    			if (scan.hasNextLong()) {
		    				pIdArticle = scan.nextLong();
		    				scan.nextLine();
		    				if (!articleRepository.findAllById(pIdArticle).isEmpty()) {
		    					System.out.println("Id introuvable.");
		    				}
		    				else {
		    					for (Article article : articleRepository.findAllById(pIdArticle)) {
		    						pName = article.getName();
		    			        	pBrand = article.getBrand();
		    			        	pPrice = article.getPrice();
		    			        	pIdCategory = article.getCategory().getId();
		    					}
		    					System.out.println("Les valeurs invalides resteront inchangées");
		    					
				    			System.out.println("Entrez le nom de l'article :");
				    			pName = scan.nextLine();
				    			
				    			System.out.println("Entrez la marque :");
				    			pBrand = scan.nextLine();
				    			
				    			System.out.println("Entrez le prix :");
				    			if (scan.hasNextDouble()) {
				    				pPrice = scan.nextDouble();
				    				scan.nextLine();
				    			}
				    			
				    			findAllCategoriesAsc();
				    			System.out.println("Entrez l'id de la catégorie :");
				    			if (scan.hasNextLong()) {
				    				pIdCategory = scan.nextLong();
				    				scan.nextLine();
				    			}
				    			if (categoryRepository.findAllById(pIdCategory).isEmpty()) {
				    				pIdCategory = 1;
				    			}
				    			
				    			updateArticleById(pIdArticle, pName, pBrand, pPrice, pIdCategory);
		    				}
		    				
		    			}
		    			break;
		    			
		    		case(7) :
		    			System.out.println("Entrez le nom de la catégorie :");
		    			createCategory(scan.nextLine());
		    			break;
		    			
		    		case(8) :
		    			System.out.println("Entrez l'id de la catégorie à afficher :");
		    			if (scan.hasNextLong()) {
		    				pIdCategory = scan.nextLong();
		    				scan.nextLine();
		    				findCategoryById(pIdCategory);
		    			}
		    			else {
		    				System.out.println("Saisie invalide, veuillez entrer un entier.");
		    			}
		    			break;
		    			
		    		case(9) :
		    			findAllCategoriesAsc();
		    			System.out.println("Entrez l'id de la catégorie à supprimer :");
		    			if (scan.hasNextLong()) {
		    				pIdCategory = scan.nextLong();
		    				scan.nextLine();
		    				if (pIdCategory == 1) {
		    					System.out.println("La catégorie 'Autres' ne peut pas être supprimée");
		    				}
		    				else {
		    					deleteCategoryById(pIdCategory);
		    				}
		    			}
		    			else {
		    				System.out.println("Saisie invalide, veuillez entrer un entier.");
		    			}
		    			break;
		    			
		    		case(10) :
		    			pIdCategory = 0;
		    			findAllCategoriesAsc();
		    			System.out.println("Entrez l'id de la catégorie à modifier :");
		    			if (scan.hasNextLong()) {
		    				pIdCategory = scan.nextLong();
		    				scan.nextLine();
		    				if (pIdCategory == 1) {
		    					System.out.println("La catégorie 'Autres' ne peut pas être modifiée");
		    				}
		    				else if (!categoryRepository.findAllById(pIdCategory).isEmpty()) {
		    					System.out.println("Id introuvable.");
		    				}
		    				else {
		    					for (Category category : categoryRepository.findAllById(pIdCategory)) {
		    						pName = category.getName();
		    					}
				    			System.out.println("Entrez le nom de la catégorie :");
				    			pName = scan.nextLine();
				    			
				    			updateCategoryById(pIdArticle, pName);
		    				}
		    				
		    			}
		    			break;
		    			
		    		case(11) :
		    			findAllCategoriesAsc();
		    			System.out.println("Entrez l'id de la catégorie :");
		    			if (scan.hasNextLong()) {
		    				findArticlesByCategory(scan.nextLong());
		    			}
		    			else {
		    				System.out.println("Saisie invalide, veuillez entrer un entier.");
		    			}
		    			break;
		    			
		    		case(12) :
		    			shopping = false;
		    			break;
		    			
		    		default:
		    			System.out.println("Saisie invalide");
		    			break;
		    		
	    		}
    		}
    		else {
    			System.out.println("Saisie invalide, veuillez entrer un entier.");
    		}
    		
    	}
    	
    	scan.close();
    	System.out.println("Au revoir.");
    	
    }

	private void createArticle(String name, String brand, double price, long idCategory) {
		for (Category category : categoryRepository.findAllById(idCategory)) {
			articleRepository.save(new Article(name, brand, price, category));
		}
	}
	
	private void createCategory(String name) {
		categoryRepository.save(new Category(name));
	}

	private void updateArticleById(long id, String name, String brand, double price, long idCategory) {
		for (Category category : categoryRepository.findAllById(idCategory)) {
			for (Article article : articleRepository.findAllById(id)) {
	    		if (name != article.getName()) { article.setName(name); }
	    		if (brand != article.getBrand()) { article.setBrand(brand); }
	    		if (price != article.getPrice()) { article.setPrice(price); }
	    		if (category != article.getCategory()) { article.setCategory(category); }
	    		articleRepository.save(article);
	    	}
		}
	}
	
	private void updateCategoryById(long id, String name) {
		for (Category category : categoryRepository.findAllById(id)) {
	    	if (name != category.getName()) { category.setName(name); }
	    	categoryRepository.save(category);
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
	
	private void deleteCategoryById(long id) {
		categoryRepository.deleteById(id);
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
	
	private void findArticlesByCategory(long idCategory) {
		for (Category category : categoryRepository.findAllById(idCategory)) {
			for (Article article : articleRepository.findByCategory(category)) {
	    		System.out.println(article);
	    	}
		}
	}

	private void findArticleById(long id) {
		for (Article article : articleRepository.findAllById(id)) {
    		System.out.println(article);
    	}
	}
	
	private void findCategoryById(long id) {
		for (Category category : categoryRepository.findAllById(id)) {
    		System.out.println(category);
    	}
	}
}