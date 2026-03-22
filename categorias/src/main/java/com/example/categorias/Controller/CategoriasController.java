package com.example.categorias.Controller;

import com.example.categorias.Model.CategoriasModel;
import com.example.categorias.Service.CategoriasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/categorias")
public class CategoriasController {

    @Autowired
    private CategoriasService categoriasService;

    @GetMapping
    public List<CategoriasModel> findAll(){
        return categoriasService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<CategoriasModel> buscarPorId(@PathVariable Long id){
        return categoriasService.buscarPorId(id);
    }

    @PostMapping
    public CategoriasModel criarCategoria(@RequestBody CategoriasModel categoria){
        return categoriasService.criarCategoria(categoria);
    }

    @DeleteMapping("/{id}")
    public void deletarCategoria(@PathVariable Long id){
        categoriasService.deletarCategoria(id);
    }
}