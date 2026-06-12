package com.its.personadb.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {
    private Long id;
    private String nome;
    private String cognome;
    private Integer eta;

    // Con WRITE_ONLY, il dato viene ricevuto in ingresso ma omesso in uscita
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String mail;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String indirizzo;
}