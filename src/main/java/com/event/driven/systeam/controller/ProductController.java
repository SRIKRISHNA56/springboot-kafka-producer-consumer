package com.event.driven.systeam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.event.driven.systeam.model.CreatProductRequest;
import com.event.driven.systeam.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductService productService;

	@PostMapping("/creatProducts")
	public ResponseEntity<String> creatProducts(@RequestBody CreatProductRequest creatProductRequest) {
                   String productId = productService.creatProducts(creatProductRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(productService.creatProducts(creatProductRequest));

	}
}
