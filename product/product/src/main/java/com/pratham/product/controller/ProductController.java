package com.pratham.product.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.pratham.product.dao.ProductDao;
import com.pratham.product.services.ProductService;

import lombok.RequiredArgsConstructor;


@Controller
@RequiredArgsConstructor
@RequestMapping("/api/products/")
public class ProductController {
	final ProductService productService;
	
	@GetMapping("getProducts")
	public ResponseEntity<List<ProductDao>> getProducts(){
		try {
			List<ProductDao> products = productService.getProducts(); 
			
			return ResponseEntity
					.status(201)
					.body(products);			
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity
					.status(400)
					.body(null);
		}
	}
}
