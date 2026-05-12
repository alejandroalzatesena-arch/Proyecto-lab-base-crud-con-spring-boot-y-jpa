package com.alzateg.crud.service;

import com.alzateg.crud.dto.PersonaDto;
import com.alzateg.crud.entity.Persona;
import com.alzateg.crud.repository.PersonaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public PersonaDto obtenerPersonaPorDocumento(String documento) {
        return personaRepository.findById(documento)
                .map(this::convertToDto)
                .orElse(null);
    }

    public PersonaDto consultarPersonaIdProfesion(String documento, String profesion) {
        return personaRepository.findById(documento)
                .filter(p -> p.getProfesion() != null && p.getProfesion().equals(profesion))
                .map(this::convertToDto)
                .orElse(null);
    }

    public List<PersonaDto> obtenerListaPersonas() {
        return personaRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public PersonaDto registrarPersona(PersonaDto dto) {
        if (dto == null || dto.getDocumento() == null || dto.getDocumento().trim().isEmpty()) {
            return null;
        }

        if (personaRepository.existsById(dto.getDocumento())) {
            return null;
        }

        Persona persona = new Persona();
        persona.setDocumento(dto.getDocumento());
        persona.setNombre(dto.getNombre());
        persona.setTelefono(dto.getTelefono());
        persona.setEdad(dto.getEdad());
        persona.setProfesion(dto.getProfesion());
        persona.setPassword(dto.getDocumento());
        persona.setTipo(dto.getTipo());

        Persona saved = personaRepository.save(persona);
        return convertToDto(saved);
    }

    public PersonaDto consultarLogin(PersonaDto dto) {
        if (dto == null || dto.getDocumento() == null) return null;

        return personaRepository.findByDocumentoAndPassword(dto.getDocumento(), dto.getPassword())
                .map(this::convertToDto)
                .orElse(null);
    }

    @Transactional
    public PersonaDto actualizarPersona(PersonaDto dto) {
        if (dto == null || dto.getDocumento() == null) return null;

        return personaRepository.findById(dto.getDocumento())
                .map(existing -> {
                    existing.setNombre(dto.getNombre());
                    existing.setTelefono(dto.getTelefono());
                    existing.setEdad(dto.getEdad());
                    existing.setProfesion(dto.getProfesion());
                    existing.setPassword(dto.getPassword());
                    existing.setTipo(dto.getTipo());
                    return convertToDto(personaRepository.save(existing));
                })
                .orElse(null);
    }

    @Transactional
    public boolean eliminarPersona(String documento) {
        if (personaRepository.existsById(documento)) {
            personaRepository.deleteById(documento);
            return true;
        }
        return false;
    }

    private PersonaDto convertToDto(Persona entity) {
        return new PersonaDto(
                entity.getDocumento(),
                entity.getNombre(),
                entity.getTelefono(),
                entity.getEdad() != null ? entity.getEdad() : 0,
                entity.getProfesion(),
                entity.getPassword(),
                entity.getTipo() != null ? entity.getTipo() : 0
        );
    }
}