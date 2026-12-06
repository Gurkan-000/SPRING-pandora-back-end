package com.example.pandora_back_end.entities;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Producto {

    private UUID id;
    private String nombre;
    private double precio;
    private String categoria;

}
