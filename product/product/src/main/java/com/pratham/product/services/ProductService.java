package com.pratham.product.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pratham.product.dao.ProductDao;
import com.pratham.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	final ProductRepository productRepo;
	
	public List<ProductDao> getProducts() throws Exception{
		return productRepo
				.findAll();
	}
	

}
