package com.kodilla.kodillajms.domain;

import java.math.BigDecimal;

public class Order {

    private Long orderId;
    private String productName;
    private int quantity;
    private BigDecimal price;

    public Order() {
    }

    public Order(Long orderId, String productName, int quantity, BigDecimal price) {
        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public BigDecimal getPrice() {
    	return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	@Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", price=" + price + 
                '}';
    }
}