package com.SIGPROD.app.dto;

import com.SIGPROD.app.model.RoleEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserDto {

    @NotBlank(message = "El nombre es requerido")
    private String nombre;

    @NotBlank(message = "El apellido es requerido")
    private String apellido;

    @Email(message = "Formato de correo inválido")
    @NotBlank(message = "El correo es requerido")
    private String correo;

    private String password;

    private String telefono;

    @NotNull(message = "El rol es requerido")
    private RoleEnum rol;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public RoleEnum getRol() { return rol; }
    public void setRol(RoleEnum rol) { this.rol = rol; }
}
