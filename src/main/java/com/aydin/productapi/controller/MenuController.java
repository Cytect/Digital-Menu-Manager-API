package com.aydin.productapi.controller;

import com.aydin.productapi.model.Menu;
import com.aydin.productapi.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
@Tag(name = "Menu API", description = "API untuk manajemen menu makanan")
@CrossOrigin(origins = "*")
public class MenuController {

    private final MenuService menuService;

    @Operation(summary = "Ambil semua menu", description = "Mengembalikan list semua item menu")
    @GetMapping
    public List<Menu> getAllMenuItems() {
        return menuService.getAllMenuItems();
    }

    @Operation(summary = "Ambil menu berdasarkan ID")
    @GetMapping("/{id}")
    public ResponseEntity<Menu> getMenuItemById(@PathVariable Long id) {
        return menuService.getMenuItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Tambah menu baru")
    @PostMapping
    public ResponseEntity<Menu> createMenuItem(@RequestBody Menu menu) {
        Menu created = menuService.createMenuItem(menu);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Update menu")
    @PutMapping("/{id}")
    public ResponseEntity<Menu> updateMenuItem(@PathVariable Long id, @RequestBody Menu menu) {
        try {
            Menu updated = menuService.updateMenuItem(id, menu);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Hapus menu")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        menuService.deleteMenuItem(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Tambah banyak menu sekaligus (Batch)", description = "Input array of objects - Menambahkan beberapa menu sekaligus")
    @PostMapping("/batch")
    public ResponseEntity<List<Menu>> createMenuItems(@RequestBody List<Menu> menuItems) {
        List<Menu> created = menuService.createMenuItems(menuItems);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
