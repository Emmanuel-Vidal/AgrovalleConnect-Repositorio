package com.agrovalle.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    private String cedula;
    private String nombre;
    private String correo;
    private String password;
    private String rol;

    public Usuario() {}

    // Getters y Setters explícitos
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public String getPassword() 
    {
    return password;
    }

      public void setPassword(String password) {
    this.password = password;
      }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    
}