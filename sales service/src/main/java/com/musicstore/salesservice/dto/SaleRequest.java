package com.musicstore.salesservice.dto;

import java.util.List;

public class SaleRequest {

    private Long customerId;
    private Long employeeId;
    private String paymentMethod;
    private List<SaleDetailRequest> details;

    public SaleRequest() {}

    public Long getCustomerId()                    { return customerId; }
    public Long getEmployeeId()                    { return employeeId; }
    public String getPaymentMethod()               { return paymentMethod; }
    public List<SaleDetailRequest> getDetails()    { return details; }

    public void setCustomerId(Long customerId)             { this.customerId = customerId; }
    public void setEmployeeId(Long employeeId)             { this.employeeId = employeeId; }
    public void setPaymentMethod(String paymentMethod)     { this.paymentMethod = paymentMethod; }
    public void setDetails(List<SaleDetailRequest> details){ this.details = details; }
}
