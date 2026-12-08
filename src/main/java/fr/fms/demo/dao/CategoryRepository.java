package fr.fms.demo.dao;

import fr.fms.demo.entities.Category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	List<Category> findAllById(Long id);
	List<Category> findByOrderByNameAsc();
	List<Category> findByOrderByNameDesc();
	
	void deleteById(Long Id);
}
