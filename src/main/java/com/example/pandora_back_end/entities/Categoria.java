package com.example.pandora_back_end.entities;

import lombok.*;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Categoria {

    private UUID id;
    private String nombre;
}