package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.SpringQueryProjectApplication;
import com.test.model.Product;
import com.test.repository.ProductRepository;
import com.test.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	
	private final SpringQueryProjectApplication springQueryProjectApplication;

	@Autowired
	ProductRepository repository;
	
	@Autowired
	ProductService service;
	
	
	public ProductController(ProductRepository repository, ProductService service, SpringQueryProjectApplication springQueryProjectApplication) {
		super();
		this.repository = repository;
		this.service = service;
		this.springQueryProjectApplication = springQueryProjectApplication;
	}



	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome to Spring Query Project ";
	}
	
	
	
	@PostMapping("/add")
	public Product addProduct(@RequestBody Product product) {

		System.out.println("Product Saved as-: "+product);
		return repository.save(product);	
	}
	
	@GetMapping("/all")
	public List<Product> allProducts() {
		System.out.println("You got all Product Details ");
		return repository.findAll();
	}	
	
	
	
	  @GetMapping("/category/{category}") 
	  public List<Product> getByCategory(@PathVariable String category) { 
		  return repository.findByCategory(category); 
	  }
	  
	  // Endpoint for JPQL Query
	  
	  @GetMapping("/expensive") 
	  public List<Product> getExpensiveProducts(@RequestParam Double price) { 
		  return  repository.findProductsExpensiveThan(price); }
	 
	    // Endpoint for Native Query
	    @GetMapping("/search")
	    public List<Product> searchProducts(@RequestParam String name) {
	        return repository.searchByNameKeyword(name);
	    }
	
	   @GetMapping("/data/{id}") 
	   public Product productByIdData(@PathVariable long id) {
		return service.singleProductById(id);
     	}
	    
	   @PutMapping("/edit/{id}") 
	   public Product editProduct(@RequestBody Product product, @PathVariable long id) {
		return service.updateProduct(product, id);
	    }
	   
	   @DeleteMapping("/delete/{id}")
	   public void deleteProductData(@PathVariable long id) {
		System.out.println("Data Deleted SuccessFully as-: "+id);
		service.deleteProduct(id);
	   }
	
	
	
	
}
