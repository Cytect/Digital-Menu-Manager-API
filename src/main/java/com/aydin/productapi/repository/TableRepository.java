package com.aydin.productapi.repository;

import com.aydin.productapi.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableRepository extends JpaRepository<RestaurantTable, Long> {

    List<RestaurantTable> findByStatus(RestaurantTable.TableStatus status);
}
