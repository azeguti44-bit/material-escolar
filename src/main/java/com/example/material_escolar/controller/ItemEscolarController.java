package com.example.material_escolar.controller;

import com.example.material_escolar.business.ItemEscolarService;
import com.example.material_escolar.dto.ItemEscolarDto;
import com.example.material_escolar.dto.ItemEscolarResponseDto;
import com.example.material_escolar.infrastructure.repository.ItemEscolarRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping ("/ItemEscolar")
@RestController
public class ItemEscolarController {

    //Onde guardamos a "caixa"
    private final ItemEscolarService itemEscolarService;
    private final ItemEscolarRepository itemEscolarRepository;

    // o Constructor recebe a CAIXA (Service) inteira
    public ItemEscolarController(ItemEscolarService itemEscolarService,
                                 ItemEscolarRepository itemEscolarRepository) {
        this.itemEscolarService = itemEscolarService;
        this.itemEscolarRepository = itemEscolarRepository;
    }


    @PostMapping("/{usuarioId}")
    public ResponseEntity<Void> salvarItemEscolar(
            @PathVariable Long usuarioId,
            @RequestBody @Valid ItemEscolarDto dto) {

        itemEscolarService.salvarItemEscolar(dto, usuarioId);
        return ResponseEntity.status(201).build();
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<List<ItemEscolarResponseDto>> buscarTodosItens(@PathVariable Long usuarioId) {

        List<ItemEscolarResponseDto> lista = itemEscolarService.buscarTodosItensEscolares(usuarioId);
        return ResponseEntity.ok(lista);

    }

    @DeleteMapping("/{email}/{material}")
    public ResponseEntity<Void> deletarItemEscolarPorMaterial(
            @PathVariable String material,
            @PathVariable String email
    ) {
        itemEscolarService.deletarItemEscolarPorMaterial(email, material);
        return ResponseEntity.noContent().build();
    }



    @PutMapping("/{usuarioId}/{id}")
    public ResponseEntity<Void> atualizarItemEscolar(@PathVariable Long usuarioId, @PathVariable Integer id, @RequestBody @Valid ItemEscolarDto dto) {
        itemEscolarService.atualizarMaterialPorId(id, dto, usuarioId);
        return ResponseEntity.accepted().build();

    }

    @GetMapping("/{material}/{usuarioId}")
    public ResponseEntity<ItemEscolarResponseDto> buscarSomenteUmMaterial(
            @PathVariable String material,
            @PathVariable Long usuarioId){

        ItemEscolarResponseDto somenteUmMaterial = itemEscolarService.buscarSomenteUmMaterial(usuarioId, material);

        return ResponseEntity.ok(somenteUmMaterial);
    }

}
