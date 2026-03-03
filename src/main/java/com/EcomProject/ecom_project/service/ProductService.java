package com.EcomProject.ecom_project.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.EcomProject.ecom_project.model.Product;
import com.EcomProject.ecom_project.repository.ProductRepository;

@Service
public class ProductService {

	private ProductRepository productRepo;
	
	public ProductService(ProductRepository repo) {
		productRepo = repo;
	}
	
	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	public Product getProductById(int id) {
		return productRepo.findById(id).orElse(null);
	}

	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageSource(imageFile.getBytes());
		
		return productRepo.save(product);
	}

	public boolean deleteProductById(int id) {
		if(productRepo.existsById(id)) {
			productRepo.deleteById(id);
			return true;
		}
		return false;
	}

	public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException{
		product.setImageSource(imageFile.getBytes());
		product.setImageName(imageFile.getName());
		product.setImageType(imageFile.getContentType());
		
		return productRepo.save(product);
	}

	public List<Product> searchProducts(String keyword) {
		return productRepo.searchProduct(keyword);
	}
}
















