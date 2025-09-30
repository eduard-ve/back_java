package com.adso.aprendiz.controller;


import com.adso.aprendiz.Entity.AprendizEntities;
import com.adso.aprendiz.repository.AprendizRepository;
import com.adso.aprendiz.service.AprendizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/aprendiz")
//@CrossOrigin("http://localhost:5173/")
@CrossOrigin
public class AprendizController {

    @Autowired
    private AprendizService aprendizService;

    @PostMapping
    public void crearAprendiz(@RequestBody AprendizEntities aprendiz) {
        aprendizService.crearAprendiz(aprendiz);
    }

    @GetMapping
    public List<AprendizEntities> obtenerAprendices() {
        return aprendizService.obtenerAprendices();
    }

    @GetMapping("/{id}")
    public AprendizEntities buscarPorId(@PathVariable Long id) {
        return aprendizService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarAprendiz(@PathVariable Long id) {
        aprendizService.eliminarAprendiz(id);
    }

    @PutMapping("/{id}")
    public AprendizEntities actualizarAprendiz(@PathVariable Long id, @RequestBody AprendizEntities aprendiz) {
        return aprendizService.actualizarAprendiz(id, aprendiz);
    }
}
