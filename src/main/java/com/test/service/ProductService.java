package com.test.service;

import java.util.List;

import com.test.model.Product;

public interface ProductService {

	
	public Product saveProduct(Product product);
	public List<Product> allProductsHere();
	public Product singleProductById(long id);
	public Product updateProduct(Product product,long id);
	public void deleteProduct(long id);
	
	
	
	
}
