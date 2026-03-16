package com.iispl.utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.iispl.entity.Product;

public class SortingDemo {

	public static void main(String[] args) {
		
		
//		// TODO Auto-generated method stub
		//List<String> nameList = new ArrayList();
//		nameList.add("Nandu");
//		nameList.add("A");
//		nameList.add("B");
//		nameList.add("C");
//		Collections.sort(nameList);
//		System.out.println("Sorted Names: " + nameList);

		
		List<Product> productList = new ArrayList();
		productList.add(new Product("Watch"));
		productList.add(new Product("Mobile"));
		productList.add(new Product("Tablet"));
		productList.add(new Product("Laptop"));
		
		Collections.sort(productList);
		System.out.println("Sorted List :" + productList);
		
		
		
	}

}
