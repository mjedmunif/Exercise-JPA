package org.example.amazon.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @Positive(message = "price must be positive number")
    @NotNull(message = "price must be not empty")
    @Column(columnDefinition = "int not null")
    private Integer price;

    @NotNull(message = "category id must be not null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;
}
