package com.test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.test.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{

	
	
	    List<Product> findByCategory(String category);

	    // 2. JPQL Query (Operates on Java entities and properties instead of tables)
	    @Query("SELECT p FROM Product p WHERE p.price > :minPrice")
	    List<Product> findProductsExpensiveThan(@Param("minPrice") Double minPrice);

	    // 3. Native SQL Query (Raw database query for complex or optimized operations)
	    @Query(value = "SELECT * FROM product WHERE name LIKE name ", nativeQuery = true)
	    List<Product> searchByNameKeyword(@Param("keyword") String name);
	
	
	    
	    
}
