package com.pratham.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratham.product.dao.ProductDao;

@Repository
public interface ProductRepository extends JpaRepository<ProductDao, Long>{
	
}
