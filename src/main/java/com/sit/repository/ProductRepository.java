package com.sit.repository;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.sit.entity.Product;

@Repository
public class ProductRepository {
	
	@Autowired
	SessionFactory factory;

	public void createProduct(Product pro) {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		session.save(pro);
		transaction.commit();
		session.close();
	}

	public List<Product> getAllProducts() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Criteria criteria = session.createCriteria(Product.class);
		List<Product> list = criteria.list();
		transaction.commit();
		session.close();

		return list;
	}

	public Product getProduct(int objId) {
		Session session = factory.openSession();
		Product emp = session.get(Product.class, objId);
		session.close();
		return emp;

	}

	public Product updateProduct(int objId, Product pro) {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

		Product product = session.get(Product.class, objId);
		product.setName(pro.getName());
		product.setCategory(pro.getCategory());
		product.setPrice(pro.getPrice());
		product.setQuantity(pro.getQuantity());

		session.update(product);
		transaction.commit();
		session.close();

		return product;
	}

	public void deleteProduct(int objId) {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Product employee = session.get(Product.class, objId);
		session.delete(employee);
		transaction.commit();
		session.close();

	}
	
	public List<Product> getAllProductPriceWise() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Criteria criteria = session.createCriteria(Product.class);
		// criteria.add(Restrictions.gt("salary", 10000));
		List<Product> list = criteria.list();
		transaction.commit();
		session.close();
		return list;
	}

	public List<Product> getAllProductCategoryWise() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Criteria criteria = session.createCriteria(Product.class);
		// criteria.add(Restrictions.gt("salary", 10000));
		List<Product> list = criteria.list();
		transaction.commit();
		session.close();
		return list;
	}

}
