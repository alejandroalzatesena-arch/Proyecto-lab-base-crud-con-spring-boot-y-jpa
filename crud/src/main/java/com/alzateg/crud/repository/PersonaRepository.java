package com.alzateg.crud.repository;

import com.alzateg.crud.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, String> {

    Optional<Persona> findByDocumentoAndPassword(String documento, String password);
}