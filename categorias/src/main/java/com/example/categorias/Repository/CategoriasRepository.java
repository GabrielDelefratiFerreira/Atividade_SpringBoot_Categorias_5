package com.example.categorias.Repository;

import com.example.categorias.Model.CategoriasModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriasRepository extends JpaRepository<CategoriasModel, Long> {
}
