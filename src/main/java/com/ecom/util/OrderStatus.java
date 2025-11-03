package com.ecom.util;

public enum OrderStatus {

	IN_PROGRESS(1, "In Progress"),
	ORDER_RECIVED(2, "Order Received"),
	PRODUCT_PACKED(3, "Product Packed"),
	OUT_FOR_DELIVERY(4, "Shipped"),
	DELIVERED(5, "Delivered"),
	CANCEL(6, "Cancelled"),
	ORDER_SUCCESS(7, "Order ");

	private Integer id;

	private String name;

	private OrderStatus(Integer id, String name) {
		this.id = id;
		this.name = name;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
