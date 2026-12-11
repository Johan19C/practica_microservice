package com.practica.svc_orders.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "orders")

public class Order {
    @Id
    private String Id;
    private String status;
    private String date;
    private String description;
    private Long userId;
}
