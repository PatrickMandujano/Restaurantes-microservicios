package com.restaurante.equipoRest.restaurante_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restaurante.equipoRest.restaurante_service.model.MenuItem;
import com.restaurante.equipoRest.restaurante_service.model.Restaurante   ;

import java.util.List;


public interface MenuItemRepository extends JpaRepository<MenuItem , Integer> {
    List<MenuItem> findByRestaurante(Restaurante restaurante);
}
