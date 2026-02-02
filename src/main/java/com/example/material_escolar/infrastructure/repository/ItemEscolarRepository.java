package com.example.material_escolar.infrastructure.repository;

import com.example.material_escolar.infrastructure.entity.ItemEscolar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


//save() (para criar e atualizar)
//        findAll() (para listar tudo)
//        findById() (para buscar um item específico)
//        deleteById() (para remover)

public interface ItemEscolarRepository extends JpaRepository<ItemEscolar, Integer> {

    Optional<ItemEscolar> findByMaterial(String material);


    Optional<ItemEscolar> findByMaterialAndUsuarioId(String material, Long usuarioId);

    @Transactional
    void deleteByMaterial(String material);

    List<ItemEscolar> findByUsuarioId(Long usuarioId);


}




