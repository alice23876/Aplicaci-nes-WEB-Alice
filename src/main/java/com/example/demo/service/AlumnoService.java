package com.example.demo.service;

import com.example.demo.model.Alumno;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class AlumnoService {

    private List<Alumno> listaAlumnos = Arrays.asList(
            new Alumno(1, "Alice Tapia"),
            new Alumno(2, "Marlen Garcia"),
            new Alumno(3, "Emilio Campos")
    );

    public List<Alumno> obtenerTodos() {
        return listaAlumnos;
    }

    public Alumno obtenerPorId(int id) {
        return listaAlumnos.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
