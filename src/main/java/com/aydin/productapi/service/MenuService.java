package com.aydin.productapi.service;

import com.aydin.productapi.model.Menu;
import com.aydin.productapi.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final MenuRepository menuRepository;

    public List<Menu> getAllMenuItems() {
        return menuRepository.findAll();
    }

    public Optional<Menu> getMenuItemById(Long id) {
        return menuRepository.findById(id);
    }

    public Menu createMenuItem(Menu menu) {
        return menuRepository.save(menu);
    }

    public Menu updateMenuItem(Long id, Menu menuDetails) {
        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found with id: " + id));

        menu.setName(menuDetails.getName());
        menu.setDescription(menuDetails.getDescription());
        menu.setPrice(menuDetails.getPrice());
        menu.setImage(menuDetails.getImage());

        return menuRepository.save(menu);
    }

    // Batch create - Input array of objects (Bonus Point!)
    public List<Menu> createMenuItems(List<Menu> menuItems) {
        return menuRepository.saveAll(menuItems);
    }

    public void deleteMenuItem(Long id) {
        menuRepository.deleteById(id);
    }
}
