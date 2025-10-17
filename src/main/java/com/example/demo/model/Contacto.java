package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "contactos")
public class Contacto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Id_Contacto") // 👈 importante: igual al nombre en la base
	private Integer idContacto;


    @Column(name = "Imagen")
    private String imagen;

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "Cargo")
    private String cargo;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "Ciudad")
    private String ciudad;

    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "correo")
    private String correo;

    // --- Getters y Setters ---
    public Integer getIdContacto() {
        return idContacto;
    }

    public void setIdContacto(Integer idContacto) {
        this.idContacto = idContacto;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getTelefono() {
        return telefono;
    }	

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
