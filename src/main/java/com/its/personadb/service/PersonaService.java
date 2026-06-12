package com.its.personadb.service;

import com.its.personadb.dto.PersonaDTO;
import java.util.List;

public interface PersonaService {
    List<PersonaDTO> ottieniTutti();
    PersonaDTO inserisci(PersonaDTO dto);
    PersonaDTO modifica(PersonaDTO dto);
    String delete(Long id);
    void svuotaTutto();
}