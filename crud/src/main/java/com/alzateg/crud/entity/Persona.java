package com.alzateg.crud.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "personas")
public class Persona {

    @Id
    private String documento;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 20)
    private String telefono;

    private Integer edad;

    @Column(length = 100)
    private String profesion;

    @Column(nullable = false)
    private String password;

    private Integer tipo;

    // Constructor vacío (obligatorio para JPA)
    public Persona() {
    }

    // Constructor con todos los campos
    public Persona(String documento, String nombre, String telefono, Integer edad,
                   String profesion, String password, Integer tipo) {
        this.documento = documento;
        this.nombre = nombre;
        this.telefono = telefono;
        this.edad = edad;
        this.profesion = profesion;
        this.password = password;
        this.tipo = tipo;
    }

    // Getters y Setters
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public String getProfesion() { return profesion; }
    public void setProfesion(String profesion) { this.profesion = profesion; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Integer getTipo() { return tipo; }
    public void setTipo(Integer tipo) { this.tipo = tipo; }
}