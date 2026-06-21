package com.event.driven.systeam.service;

import org.springframework.stereotype.Component;

import com.event.driven.systeam.model.CreatProductRequest;
@Component
public interface ProductService {
	String creatProducts(CreatProductRequest creatProductRequest);
}
