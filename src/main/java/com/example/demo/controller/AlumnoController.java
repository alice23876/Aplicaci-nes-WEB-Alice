package com.example.demo.controller;

import com.example.demo.model.Alumno;
import com.example.demo.service.AlumnoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    private final AlumnoService alumnoService;

    public AlumnoController(AlumnoService alumnoService) {
        this.alumnoService = alumnoService;
    }
    @GetMapping
    public List<Alumno> listarTodos() {
        return alumnoService.obtenerTodos();
    }
    @GetMapping("/{id}")
    public Alumno buscarPorId(@PathVariable int id) { // Este es el único que se queda
        return alumnoService.obtenerPorId(id);
    }
}
