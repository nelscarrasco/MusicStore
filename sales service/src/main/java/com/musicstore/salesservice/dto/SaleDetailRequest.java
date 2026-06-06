package com.musicstore.salesservice.dto;

public class SaleDetailRequest {

    private Long productId;
    private Integer quantity;

    public SaleDetailRequest() {}

    public Long getProductId()     { return productId; }
    public Integer getQuantity()   { return quantity; }

    public void setProductId(Long productId)   { this.productId = productId; }
    public void setQuantity(Integer quantity)  { this.quantity = quantity; }
}
