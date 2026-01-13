package com.sit.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sit.entity.Product;
import com.sit.exception.RecordNotFoundeException;
import com.sit.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repository;

	public void createProduct(Product pro) {
		repository.createProduct(pro);

	}

	public List<Product> getAllProducts() {
		List<Product> list = repository.getAllProducts();
		return list;
	}

	public Product getProduct(String id) {
		int objId = Integer.parseInt(id);
		if(repository.getProduct(objId)==null)
		{
			throw new RecordNotFoundeException("Record not found");
		}
		Product pro = repository.getProduct(objId);
		return pro;
	}

	public Product updateProduct(String id, Product pro) {
		int objId = Integer.parseInt(id);
		Product empObj = repository.updateProduct(objId, pro);
		return empObj;
	}

	public void deleteProduct(String id) {
		int objId = Integer.parseInt(id);
		repository.deleteProduct(objId);

	}

	public List<Product> getAllProductPriceWise(String price) {
		double uPrice = Double.parseDouble(price);
		List<Product> list = repository.getAllProductPriceWise();
		List<Product> slist = new ArrayList<Product>();
		for (Product p : list) {
			Double pSalary = p.getPrice();
			if (pSalary > uPrice) {
				slist.add(p);
			}

		}
		return slist;
	}

	public List<Product> getAllProductCategoryWise(String category, String price) {
		double uPrice = Double.parseDouble(price);
		List<Product> list = repository.getAllProductCategoryWise();
		List<Product> slist = new ArrayList<Product>();
		for (Product p : list) {
			String pCategory = p.getCategory();
			Double pSalary = p.getPrice();
			if (pCategory.equalsIgnoreCase(category) && pSalary>uPrice) {
				slist.add(p);
			}

		}
		return slist;
	}

}
