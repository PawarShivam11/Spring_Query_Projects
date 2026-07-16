package com.test.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.Product;
import com.test.repository.ProductRepository;
import com.test.service.ProductService;

@Service
public class ServiceImpl implements ProductService{

	@Autowired
	ProductRepository  repository;

	public ServiceImpl(ProductRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
	public Product saveProduct(Product product) {
		// TODO Auto-generated method stub
		return repository.save(product);
	}

	@Override
	public List<Product> allProductsHere() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Product singleProductById(long id) {
		// TODO Auto-generated method stub
		return repository.findById(id).get();
	}

	@Override
	public Product updateProduct(Product product, long id) {
		// TODO Auto-generated method stub
		return repository.save(product);
	}

	@Override
	public void deleteProduct(long id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
	}
	
	
	
	
}
