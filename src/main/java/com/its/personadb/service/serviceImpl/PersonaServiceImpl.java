package com.its.personadb.service.serviceImpl;

import com.its.personadb.dto.PersonaDTO;
import com.its.personadb.entity.Persona;
import com.its.personadb.repository.PersonaRepository;
import com.its.personadb.service.PersonaService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<PersonaDTO> ottieniTutti() {
        return personaRepository.findAll().stream()
                .map(p -> new PersonaDTO(p.getId(), p.getNome(), p.getCognome(), p.getEta(), p.getMail(), p.getIndirizzo()))
                .collect(Collectors.toList());
    }

    @Override
    public PersonaDTO inserisci(PersonaDTO dto) {
        Persona p = new Persona();
        p.setNome(dto.getNome() != null ? dto.getNome().toUpperCase() : "NON SPECIFICATO");
        p.setCognome(dto.getCognome() != null ? dto.getCognome() : "NON SPECIFICATO");
        p.setEta(dto.getEta() != null ? dto.getEta() : 0);
        p.setMail(dto.getMail());
        p.setIndirizzo(dto.getIndirizzo());

        Persona salvata = personaRepository.save(p);
        return new PersonaDTO(salvata.getId(), salvata.getNome(), salvata.getCognome(), salvata.getEta(), salvata.getMail(), salvata.getIndirizzo());
    }

    @Override
    public PersonaDTO modifica(PersonaDTO dto) {
        Optional<Persona> personaOpt = personaRepository.findById(dto.getId());
        if (personaOpt.isPresent()) {
            Persona p = personaOpt.get();
            if (dto.getNome() != null) p.setNome(dto.getNome().toUpperCase());
            if (dto.getCognome() != null) p.setCognome(dto.getCognome());
            if (dto.getEta() != null) p.setEta(dto.getEta());
            if (dto.getMail() != null) p.setMail(dto.getMail());
            if (dto.getIndirizzo() != null) p.setIndirizzo(dto.getIndirizzo());

            p = personaRepository.save(p);
            return new PersonaDTO(p.getId(), p.getNome(), p.getCognome(), p.getEta(), p.getMail(), p.getIndirizzo());
        }
        return null;
    }

    @Override
    public String delete(Long id) {
        if (personaRepository.existsById(id)) {
            personaRepository.deleteById(id);
            return "Persona eliminata";
        }
        return "Persona non trovata";
    }

    @Override
    @Transactional
    public void svuotaTutto() {
        personaRepository.deleteAll();
        entityManager.createNativeQuery("TRUNCATE TABLE persona RESTART IDENTITY").executeUpdate();
    }
}