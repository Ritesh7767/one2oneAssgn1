package com.ritesh.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Entity
@NoArgsConstructor
public class Laptop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotBlank(message = "Brand cannot be blank")
    private String brand;

    @NotNull(message = "Price cannot be null")
    @Min(value = 10000, message = "Minimum value should be of 10k")
    private double price;

    @ToString.Exclude
    @OneToOne(mappedBy = "laptop")
//    @JsonBackReference
    @JsonIgnore
    private Employee employee;
}
