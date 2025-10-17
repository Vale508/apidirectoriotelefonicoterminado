package com.example.demo.controller;

import com.example.demo.model.Contacto;
import com.example.demo.repository.ContactoRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.*;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "http://localhost:3000") // permite peticiones desde React
public class ContactoController {

    private final ContactoRepository contactoRepository;

    public ContactoController(ContactoRepository contactoRepository) {
        this.contactoRepository = contactoRepository;
    }

    // ✅ Obtener todos los contactos
    @GetMapping
    public ResponseEntity<?> obtenerContactos() {
        try {
            List<Contacto> contactos = contactoRepository.findAll();
            return ResponseEntity.ok(Map.of("success", true, "data", contactos));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "Error al obtener los contactos"
            ));
        }
    }

    // ✅ Obtener un contacto por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerContactoPorId(@PathVariable Integer id) {
        try {
            Optional<Contacto> contactoOpt = contactoRepository.findById(id);

            if (contactoOpt.isPresent()) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "data", contactoOpt.get()
                ));
            } else {
                return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "message", "Contacto con ID " + id + " no encontrado"
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "Error al obtener el contacto: " + e.getMessage()
            ));
        }
    }

    // ✅ Crear nuevo contacto
    @PostMapping
    public ResponseEntity<?> crearContacto(@RequestBody Contacto contacto) {
        try {
            Contacto nuevo = contactoRepository.save(contacto);
            return ResponseEntity.status(201).body(Map.of(
                "success", true,
                "data", nuevo
            ));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "Error al crear el contacto"
            ));
        }
    }

    // ✅ Actualizar contacto
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarContacto(@PathVariable Integer id, @RequestBody Contacto contacto) {
        try {
            Optional<Contacto> existente = contactoRepository.findById(id);
            if (existente.isPresent()) {
                Contacto actualizar = existente.get();
                actualizar.setNombre(contacto.getNombre());
                actualizar.setCargo(contacto.getCargo());
                actualizar.setTelefono(contacto.getTelefono());
                actualizar.setCiudad(contacto.getCiudad());
                actualizar.setImagen(contacto.getImagen());

                contactoRepository.save(actualizar);

                return ResponseEntity.ok(Map.of("success", true, "data", actualizar));
            } else {
                return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "message", "Contacto no encontrado"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "Error al actualizar el contacto"
            ));
        }
    }

    // ✅ Eliminar contacto
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarContacto(@PathVariable Integer id) {
        try {
            if (contactoRepository.existsById(id)) {
                contactoRepository.deleteById(id);
                return ResponseEntity.ok(Map.of("success", true, "message", "Contacto eliminado"));
            } else {
                return ResponseEntity.status(404).body(Map.of(
                    "success", false,
                    "message", "Contacto no encontrado"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                "success", false,
                "message", "Error al eliminar el contacto"
            ));
        }
    }
      
}