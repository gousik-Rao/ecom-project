package com.EcomProject.ecom_project.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.EcomProject.ecom_project.model.Product;
import com.EcomProject.ecom_project.service.ProductService;

@RestController @CrossOrigin
@RequestMapping("/api")
public class ProductController {

	private ProductService productService;
	
	public ProductController(ProductService service) {
		productService = service;
	}
	
	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllProducts(){
		return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
	}
	
	@GetMapping("/product/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable int id) {
		Product product = productService.getProductById(id);
		
		if(product != null)
			return new ResponseEntity<>(product, HttpStatus.OK);
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PostMapping("/product")
	public ResponseEntity<?> addProduct(@RequestPart Product product,		// RequestBody get whole data
										@RequestPart MultipartFile imageFile){ // RequestPart gets specific parts of the data as objects
		System.out.println(product.getReleaseDate());
		try {
			Product savedProduct = productService.addProduct(product, imageFile);
			return new ResponseEntity<>(savedProduct, HttpStatus.ACCEPTED);
		}catch(Exception ex) {
			return new ResponseEntity<>("Product not Added", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/product/{productId}/image")
	public ResponseEntity<byte[]> getImageByProductId(@PathVariable int productId){
		Product product = productService.getProductById(productId);
		byte[] imageFile = product.getImageSource();
		
		return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType()))
				.body(imageFile);
	}
	
	@PutMapping("/product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable int id, 
										   @RequestPart Product product,
										   @RequestPart MultipartFile imageFile){
		Product updatedProduct = null;
		try {
			updatedProduct = productService.updateProduct(id, product, imageFile);
		}catch(IOException ex) {
			return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
		}
		
		if(updatedProduct != null)
			return new ResponseEntity<>("Updated successfully", HttpStatus.OK);
		return new ResponseEntity<>("Failed to update", HttpStatus.BAD_REQUEST);
	}
	
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> deleteProductbyId(@PathVariable int id){
		boolean deleted = productService.deleteProductById(id);

		if(deleted) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Status 204
		}
		return new ResponseEntity<>("Product not found with ID: " + id, HttpStatus.NOT_FOUND); // Status 404
	}
	
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
		System.out.println("Searching with ".concat(keyword));
		
		List<Product> results = productService.searchProducts(keyword);
		return new ResponseEntity<>(results, HttpStatus.OK);
	}
}
  











