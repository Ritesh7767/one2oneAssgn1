package com.ritesh.service;

import com.ritesh.Entity.Laptop;
import com.ritesh.repository.LaptopRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LaptopService {

    private final LaptopRepository laptopRepository;

    public void save(Laptop laptop){
        laptopRepository.save(laptop);
    }

    public List<Laptop> findAll(){
        return laptopRepository.findAll();
    }

    public Laptop findByBrand(String brand){
        return laptopRepository.findByBrand(brand);
    }

    public Laptop findById(int id){
        return laptopRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Laptop does not exist"));
    }

    public Laptop deleteByBrand(String brand){
        return laptopRepository.deleteByBrand(brand);
    }

}
