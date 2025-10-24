package com.restaurante.equipoRest.restaurante_service.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.restaurante.equipoRest.restaurante_service.projection.RestauranteProjection;
import com.restaurante.equipoRest.restaurante_service.model.Restaurante;

@Repository
public interface RestauranteRepository extends JpaRepository<Restaurante, Integer> {
    @Query("SELECT r FROM Restaurante r " +
            "WHERE (:keyword IS NULL OR LOWER(r.nombre) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(r.address) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Restaurante> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
}
