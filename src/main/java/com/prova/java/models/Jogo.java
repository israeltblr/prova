package com.prova.java.models;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Jogo {
    private UUID id;
    private LocalDateTime data;
    private Arbitro arbitro;
    private Time timeMandante;
    private Time timeVisitante;
    private Estadio estadio;
}
