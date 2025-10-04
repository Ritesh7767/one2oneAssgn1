package com.ritesh.repository;

import com.ritesh.Entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepository extends JpaRepository<Laptop, Integer> {
    Laptop findByBrand(String brand);
    Laptop deleteByBrand(String brand);
}
