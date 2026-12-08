package com.ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
	
// custom method if exists true otherwise false	
	public Boolean existsByName(String name);
	
	
	// get list of categories
	public List<Category> findByIsActiveTrue();

}
