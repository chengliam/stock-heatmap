package com.bootcamp.project.project_stock_data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.project.project_stock_data.entity.StockEntity;

@Repository
public interface StockRepository extends JpaRepository<StockEntity, Long> {
  
}
