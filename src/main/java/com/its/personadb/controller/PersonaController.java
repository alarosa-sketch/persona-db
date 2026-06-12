package com.its.personadb.controller;

import com.its.personadb.dto.PersonaDTO;
import com.its.personadb.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/persone")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping
    public ResponseEntity<List<PersonaDTO>> getAll() {
        return ResponseEntity.ok(personaService.ottieniTutti());
    }

    @PostMapping("/salva")
    public ResponseEntity<PersonaDTO> create(@RequestBody PersonaDTO dto) {
        return ResponseEntity.ok(personaService.inserisci(dto));
    }

    @PutMapping("/modifica")
    public ResponseEntity<PersonaDTO> update(@RequestBody PersonaDTO dto) {
        return ResponseEntity.ok(personaService.modifica(dto));
    }

    @DeleteMapping("/elimina/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return ResponseEntity.ok(personaService.delete(id));
    }

    @DeleteMapping("/svuota")
    public ResponseEntity<String> svuotaTutto() {
        personaService.svuotaTutto();
        return ResponseEntity.ok("Database svuotato e ID resettato a 1");
    }
}