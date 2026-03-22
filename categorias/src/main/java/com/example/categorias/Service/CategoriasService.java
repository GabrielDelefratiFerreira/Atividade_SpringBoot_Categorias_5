package com.example.categorias.Service;

import com.example.categorias.Model.CategoriasModel;
import com.example.categorias.Repository.CategoriasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriasService {

    @Autowired
    private CategoriasRepository categoriasRepository;

    public List<CategoriasModel> findAll(){
        return categoriasRepository.findAll();
    }

    public Optional<CategoriasModel> buscarPorId(Long id){
        return categoriasRepository.findById(id);
    }

    public CategoriasModel criarCategoria(CategoriasModel categoria){
        return categoriasRepository.save(categoria);
    }

    public void deletarCategoria(Long id){
        categoriasRepository.deleteById(id);
    }
}