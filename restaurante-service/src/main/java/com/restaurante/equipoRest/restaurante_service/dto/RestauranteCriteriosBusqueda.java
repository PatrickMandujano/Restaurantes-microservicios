package com.restaurante.equipoRest.restaurante_service.dto;

import lombok.Data;

@Data
public class RestauranteCriteriosBusqueda {
    private String nombre;
    private String direccion;
    private int page = 0;
    private int size = 10;
    private String sortBy = "nombre";
    private String sortDirection = "asc";

}
