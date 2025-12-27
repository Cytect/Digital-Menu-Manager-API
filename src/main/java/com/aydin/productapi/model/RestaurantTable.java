package com.aydin.productapi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_tables")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "table_id")
    private Long id;

    @Column(name = "table_number", nullable = false, unique = true)
    private String tableNumber;

    @Column(nullable = false)
    private Integer capacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TableStatus status = TableStatus.available;

    @Column(length = 50)
    private String location = "Main Hall";

    @Column(columnDefinition = "TEXT")
    private String description;

    public enum TableStatus {
        available, occupied, reserved, cleaning
    }
}
