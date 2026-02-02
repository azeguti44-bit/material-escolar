package com.example.material_escolar.infrastructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;


@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "material")


public class ItemEscolar {


        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        @Column(name = "material", unique = true, nullable = false)
        private String material;

        @Column (name ="quantidade")
        private Integer quantidade;

        @Column(name = "preco")
        private BigDecimal preco;

        @Builder.Default
        @Column(name = "comprado")
        private Boolean comprado = false;


        public BigDecimal getValorTotal() {
                if (this.preco != null && this.quantidade != null) {
                        return this.preco.multiply(new BigDecimal(this.quantidade));
                }
                return BigDecimal.ZERO;
        }

        @ManyToOne // Muitos itens para um usuário
        @JoinColumn(name = "usuario_id") // Nome da coluna que será criada no MySQL
        private Usuario usuario;



}





