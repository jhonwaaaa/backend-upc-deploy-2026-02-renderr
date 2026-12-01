package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empresa.entity.StockAlmacen;

public interface StockAlmacenRepository extends JpaRepository<StockAlmacen, Integer> {
}
