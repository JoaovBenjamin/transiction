package com.joao.transiction.repository;

import com.joao.transiction.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrasacaoRepository extends JpaRepository<Transacao, Long> {
}
