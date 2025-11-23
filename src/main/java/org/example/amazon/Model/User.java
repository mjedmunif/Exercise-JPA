package org.example.amazon.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "name must be not empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String username;

    @Email(message = "email must be has @")
    @Column(columnDefinition = "varchar(30) not null")
    private String email;

    @Pattern(regexp = "^admin|customer$" , message = "role must be admin or user")
    @Column(columnDefinition = "varchar(9) not null check(role='admin' or role='customer') ")
    private String role;

    @NotEmpty(message = "password must not be empty")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotNull(message = "balance must be not null")
    @PositiveOrZero(message = "balance must be a positive number")
    @Column(columnDefinition = "int not null")
    private Integer balance;
}
