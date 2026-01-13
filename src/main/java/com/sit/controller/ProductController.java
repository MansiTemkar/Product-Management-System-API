package com.sit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sit.entity.Product;
import com.sit.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService service;

	// http://localhost:8080/create

	@PostMapping("create")
	public String createProduct(@RequestBody Product pro) {
		service.createProduct(pro);
		return "Product Added Successfully.";
	}

	// http://localhost:8080/getAll

	@GetMapping("getAll")
	public List<Product> getAllProducts() {
		List<Product> list = service.getAllProducts();
		return list;
	}

	// http://localhost:8080/get?id=11

	@GetMapping("get")
	public Product getById(@RequestParam(name = "id") String id) {
		Product emp = service.getProduct(id);
		return emp;
	}

	// http://localhost:8080/update?id=11

	@PutMapping("update")
	public String updateProduct(@RequestParam(name = "id") String id, @RequestBody Product pro) {
		service.updateProduct(id, pro);
		return "Product Updateed Successfully.";
	}

	// http://localhost:8080/delete?id=11

	@DeleteMapping("delete")
	public String deleteProduct(@RequestParam(name = "id") String id) {
		service.deleteProduct(id);
		return "Product delete successfully.";
	}

	// http://localhost:8080/getAllProductPriceWise?price=10000

	@GetMapping("getAllProductPriceWise")
	public List<Product> getAllProductPriceWise(@RequestParam(name = "price") String price) {
		List<Product> list = service.getAllProductPriceWise(price);
		return list;
	}

	// http://localhost:8080/getAllProductCategoryWise?category=electronics?price=1000

	@GetMapping("getAllProductCategoryWise")
	public List<Product> getAllProductCategoryWise(@RequestParam(name = "category") String category,@RequestParam(name = "price") String price) {
		List<Product> list = service.getAllProductCategoryWise(category,price);
		return list;
	}

}
