package com.jsp.hibernate.Shopping_Cart.Dao;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import org.hibernate.internal.build.AllowSysOut;

import com.jsp.hibernate.Shopping_Cart.entity.Cart;
import com.jsp.hibernate.Shopping_Cart.entity.Product;
import com.jsp.hibernate.Shopping_Cart.entity.User;

public class ShoppingCartDao {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");
	Scanner sc = new Scanner(System.in);

	public void addProduct() {
		Product p = new Product();
		System.out.println("enter the product title");
		p.setTitle(sc.next());
		System.out.println("enter the product brand");
		p.setBrand(sc.next());
		System.out.println("Enter the product price");
		p.setPrice(sc.nextInt());

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		em.persist(p);
		et.commit();
		em.close();
	}

	public void addUserWithCart() {
		User u = new User();
		System.out.println("Enter the username");
		u.setUsername(sc.next());
		System.out.println("Enter the Email");
		u.setEmail(sc.next());
		System.out.println("enter the city");
		u.setCity(sc.next());
		Cart c = new Cart();
		u.setCart(c);
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();

		em.persist(u);
		em.persist(c);
		et.commit();
		em.close();

	}

	public void addProductToUserCart() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		System.out.println("enter the user id");
		User u = em.find(User.class, sc.nextInt());// yha hum user id find kiye
		if (u != null) {
			Cart cart = u.getCart();// yha user id se card id nikla or cart refrence me store hua
			List<Product> pList = cart.getProducts();// yha cart se product find ho rha

			// Fetching the Product available;
			System.out.println("\n All Product Details");
			Query query = em.createQuery("FROM Product");
			List<Product> products = query.getResultList();
			for (Product product : products) {
				System.out.println(product);// yha jo cart ki id hai us hisab product print ho rha

			}
			System.out.println("\nEnter the Product Ids separated with a comma");
			String ids = sc.next();// yha String le rha jaise (1 2 3)
			for (String id : ids.split(",")) {// yha jo String (1 2 3) liye hai use Split is form me kargea(1,2,3)
				int productId = Integer.parseInt(id); // ab jo spilited string data hai usko integer me convert kar rha
				Product product = em.find(Product.class, productId);
				pList.add(product);
			}
			et.begin();
			em.merge(cart);
			et.commit();
			em.close();
			System.out.println("\nProduct added to the cart successfully");
		} else {
			System.err.println("User not found by Id");
		}

	}

	public void removeProductsFromUserCart() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		System.out.println("enter the user id");

		User u = em.find(User.class, sc.nextInt());
		if (u != null) {
			Cart cart = u.getCart();
			List<Product> pList = cart.getProducts();

			System.out.println("\n All product details");
			Query query = em.createQuery("FROM Product");
			List<Product> products = query.getResultList();
			for (Product product : products) {
				System.out.println(product);
			}
			System.out.println("\nEnter the Product Ids separated with a comma");
			String ids = sc.next();// yha String le rha jaise (1 2 3)
			for (String id : ids.split(",")) {// yha jo String (1 2 3) liye hai use Split is form me kargea(1,2,3)
				int productId = Integer.parseInt(id); // ab jo spilited string data hai usko integer me convert kar rha
				Product product = em.find(Product.class, productId);
				pList.remove(product);
			}
			et.begin();
			em.merge(cart);
			et.commit();
			em.close();
			System.out.println("\n product remove to the succesful");

		} else {
			System.err.println("User not found by Id");
		}

	}
	public void findAllProductsInUserCart() {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		System.out.println("enter the user id");

		User u = em.find(User.class, sc.nextInt());
		if (u != null) {
			Cart cart = u.getCart();
			List<Product> pList = cart.getProducts();

			System.out.println("\n All product details");
			Query query = em.createQuery("FROM Product");
			List<Product> products = query.getResultList();
			for (Product product : products) {
				System.out.println(product);
			}
			et.begin();
			em.merge(cart);
			et.commit();
			em.close();
			System.out.println("\n product remove to the succesful");

		} else {
			System.err.println("User not found by Id");
		}
			
	}
}
