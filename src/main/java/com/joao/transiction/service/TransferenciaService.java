package com.joao.transiction.service;

import com.joao.transiction.DTOs.TransacoesDTO;
import com.joao.transiction.exceptions.UserNotAuthorized;
import com.joao.transiction.exceptions.UserNotSaldo;
import com.joao.transiction.model.Usuario;
import com.joao.transiction.model.UsuarioTipo;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TransferenciaService {

    private final UsuarioService service;
    private final AuthService authService;


    public TransferenciaService(UsuarioService service, AuthService authService) {
        this.service = service;
        this.authService = authService;
    }


    @Transactional
    public void transferirValor(TransacoesDTO transacoesDTO){
       Usuario pagador = service.buscarUsuario(transacoesDTO.pagador());
       Usuario recebedor = service.buscarUsuario(transacoesDTO.recebedor());

       validaPagaLojista(pagador);
       validaSaldo(pagador, transacoesDTO.valor());
       validarTrasnferencia();

    }

    private void validaPagaLojista(Usuario usuario){
        try {
            if (usuario.getUsuarioTipo().equals(UsuarioTipo.LOJISTA)){
                throw new UserNotAuthorized("Transação não autorizada para este tipo de usuário");
            }
        }catch (Exception e){
            throw new UserNotAuthorized(e.getMessage());
        }
    }

    private void validaSaldo(Usuario usuario, BigDecimal valor){
        try {
            if(usuario.getCarteira().getSaldo().compareTo(valor) < 0){
                throw new UserNotSaldo("Saldo insuficiente");
            }
        }catch (Exception e) {
            throw new UserNotSaldo(e.getMessage());
        }

    }

    private void validarTrasnferencia(){
        try {
            if (!authService.validarAuth()){
                throw new IllegalArgumentException("Transaçãp não autorizada pela API");
            }
        }catch (Exception e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
