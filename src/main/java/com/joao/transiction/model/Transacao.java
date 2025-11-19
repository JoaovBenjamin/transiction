package com.joao.transiction.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal valor;

    @JoinColumn(name = "recebe_id")
    @ManyToOne
    private Usuario recebeUsuario;

    @JoinColumn(name = "pagador_id")
    @ManyToOne
    private Usuario pagadorUsuario;

    private LocalDateTime dateTime;

    @PrePersist
    void prePersist(){
        dateTime = LocalDateTime.now();
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getRecebeUsuario() {
        return recebeUsuario;
    }

    public void setRecebeUsuario(Usuario recebeUsuario) {
        this.recebeUsuario = recebeUsuario;
    }

    public Usuario getPagadorUsuario() {
        return pagadorUsuario;
    }

    public void setPagadorUsuario(Usuario pagadorUsuario) {
        this.pagadorUsuario = pagadorUsuario;
    }
}
