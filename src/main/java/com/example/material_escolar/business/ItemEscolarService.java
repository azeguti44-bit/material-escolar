package com.example.material_escolar.business;

import com.example.material_escolar.dto.ItemEscolarDto;
import com.example.material_escolar.dto.ItemEscolarResponseDto;
import com.example.material_escolar.infrastructure.entity.ItemEscolar;
import com.example.material_escolar.infrastructure.entity.Usuario;
import com.example.material_escolar.infrastructure.repository.ItemEscolarRepository;
import com.example.material_escolar.infrastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ItemEscolarService {

    private final ItemEscolarRepository repository;
    private final UsuarioRepository usuarioRepository;

    public ItemEscolarService(ItemEscolarRepository repository,
                              UsuarioRepository usuarioRepository){
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    // Agora recebe DTO e transforma em Entity para salvar
    //SALVAR
    @Transactional
    public void salvarItemEscolar(ItemEscolarDto dto, Long usuarioId){
        Usuario dono = usuarioRepository.findById(usuarioId)
                .orElseThrow(()-> new RuntimeException("Usuário Não existente!"));
        ItemEscolar itemEscolar = ItemEscolar.builder()

                .material(dto.material())
                .quantidade(dto.quantidade())
                .preco(dto.preco())
                .comprado(dto.comprado())
                .usuario(dono)
                .build();
        repository.saveAndFlush(itemEscolar);
    }

    public ItemEscolar buscarItemEscolarporMaterial (String material) {

        return repository.findByMaterial(material).orElseThrow(
                () -> new RuntimeException("Material não encontrado!")

        );
    }

    //DELETAR
    @Transactional
    public void deletarItemEscolarPorMaterial(String email, String material){

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário Não autenticado"));

        ItemEscolar item = repository.findByMaterialAndUsuarioId(material, usuario.getId())
                .orElseThrow(() -> new RuntimeException("Esse material não pertence a você"));

        repository.delete(item);

    }

    //ATUALIZAR
    public void atualizarMaterialPorId(Integer id, ItemEscolarDto dto, Long usuarioId){

        ItemEscolar itemEscolarEntity = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Item Escolar não encontrado!")
        );

       // VALIDAÇÃO DE SEGURANÇA: O dono desse item é o mesmo que está tentando editar?
        // pega o material, o dono do material e o ID do Dono
        if (!itemEscolarEntity.getUsuario().getId().equals(usuarioId)){
              throw new RuntimeException("Acesso negado");
        }

        ItemEscolar ItemEscolarAtualizado = ItemEscolar.builder()
                .id(itemEscolarEntity.getId())
                .material(dto.material()!= null ?
                        dto.material() : itemEscolarEntity.getMaterial())
                .quantidade(dto.quantidade()!= null ?
                        dto.quantidade() : itemEscolarEntity.getQuantidade())
                .preco((dto.preco()!= null ?
                        dto.preco() : itemEscolarEntity.getPreco()))
                .comprado((dto.comprado()!= null ?
                        dto.comprado() : itemEscolarEntity.getComprado()))
                // usuario:
                .usuario(itemEscolarEntity.getUsuario())
                .build();


        repository.saveAndFlush(ItemEscolarAtualizado);


    }

    //BUSCAR TODOS
    public List<ItemEscolarResponseDto> buscarTodosItensEscolares(Long usuarioId){

        // Busca direta dos itens que pertencem a esse ID
        List<ItemEscolar> itens = repository.findByUsuarioId(usuarioId);

        // Garantir que o usuário existe antes de listar (opcional)
        if (itens.isEmpty() && !usuarioRepository.existsById(usuarioId)) {
            throw new RuntimeException("Usuário não encontrado");
        }

        return  repository.findByUsuarioId(usuarioId).stream()
                .map(item -> new ItemEscolarResponseDto(
                        item.getId(),
                        item.getMaterial(),
                        item.getQuantidade(),
                        item.getPreco(),
                        item.getComprado(),
                        item.getValorTotal()
                ))
                .collect(Collectors.toList());

    }

    //BUSCAR SÓ UM MATERIAL
    public ItemEscolarResponseDto buscarSomenteUmMaterial(Long usuarioId, String material){

        ItemEscolar item = repository.findByMaterialAndUsuarioId(material, usuarioId).
                orElseThrow(() -> new RuntimeException("Usuário não existe!"));


        return  new ItemEscolarResponseDto(
                        item.getId(),
                        item.getMaterial(),
                        item.getQuantidade(),
                        item.getPreco(),
                        item.getComprado(),
                        item.getValorTotal()
                );


    }


}
