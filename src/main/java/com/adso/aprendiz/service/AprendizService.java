package com.adso.aprendiz.service;


import com.adso.aprendiz.Entity.AprendizEntities;
import com.adso.aprendiz.repository.AprendizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AprendizService {
    @Autowired
    private AprendizRepository aprendizRepository;

    public void crearAprendiz(AprendizEntities aprendiz) {
        aprendizRepository.save(aprendiz);
    }

    public List<AprendizEntities> obtenerAprendices() {
        return aprendizRepository.findAll();
    }

    public AprendizEntities buscarPorId(long id) {
        return aprendizRepository.findById(id).orElse(null);
    }

    public void eliminarAprendiz(long id) {
        aprendizRepository.deleteById(id);
    }

    public AprendizEntities actualizarAprendiz(Long id, AprendizEntities aprendiz) {
        AprendizEntities aprendizExistente = aprendizRepository.findById(id).orElse(null);
        return aprendizExistente != null ? aprendizRepository.save(aprendiz) : null;
    }
}
