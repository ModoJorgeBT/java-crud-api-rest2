package com.jorgebermudez.apirest.apirest.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jorgebermudez.apirest.apirest.Entities.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}