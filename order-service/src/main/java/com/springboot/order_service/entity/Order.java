package com.springboot.order_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive
    private Long userId;

    @Positive
    private Long productId;

    @Positive
    private Integer quantity;

    @Positive
    private Double totalPrice;

    @NotBlank
    private String orderStatus;
}