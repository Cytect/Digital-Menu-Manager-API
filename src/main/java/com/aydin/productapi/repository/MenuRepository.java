package com.aydin.productapi.repository;

import com.aydin.productapi.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    // Spring automatically provides: findAll, findById, save, delete, etc.
}
