package org.example.amazon.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "stock must be not empty")
    @Column(columnDefinition = "int not null")
    private Integer stock;

    @NotNull
    @Column(columnDefinition = "int not null")
    private Integer productId;

    @NotNull
    @Column(columnDefinition = "int not null")
    private Integer merchantId;


}
