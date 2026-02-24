package org.spring.example.onetomany2.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    @Id
    private String orderId;
    private String orderDetails;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

}
