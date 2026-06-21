package com.event.driven.systeam.service;

public class ProductCreatedEvent {
	public ProductCreatedEvent() {
	}

	private String titile;

	public ProductCreatedEvent(String productId, String titile, String price, String quantity) {
		super();
		this.titile = titile;
		this.price = price;
		this.productId = productId;
		this.quantity = quantity;
	}

	public String getTitile() {
		return titile;
	}

	public void setTitile(String titile) {
		this.titile = titile;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	private String price;
	private String quantity;
	private String productId;

}
