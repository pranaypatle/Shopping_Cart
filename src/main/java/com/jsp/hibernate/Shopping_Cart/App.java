package com.jsp.hibernate.Shopping_Cart;

import com.jsp.hibernate.Shopping_Cart.Dao.ShoppingCartDao;

public class App {
public static void main(String[] args) {
	ShoppingCartDao scd=new ShoppingCartDao();
//	scd.addProduct();
//	scd.addUserWithCart();
//	scd.addProductToUserCart();
//	scd.removeProductsFromUserCart();
	scd.findAllProductsInUserCart();
}
}
