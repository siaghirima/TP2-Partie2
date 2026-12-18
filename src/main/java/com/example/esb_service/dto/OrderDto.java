package com.example.esb_service.dto;

import java.util.List;

public class OrderDto {
    private Long id;
    private Long clientId;
    private List<Long> productIds;
    private Double total;
    private String status;

    public OrderDto() {
    }

    public OrderDto(Long id, Long clientId, List<Long> productIds, Double total, String status) {
        this.id = id;
        this.clientId = clientId;
        this.productIds = productIds;
        this.total = total;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public void setProductIds(List<Long> productIds) {
        this.productIds = productIds;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}