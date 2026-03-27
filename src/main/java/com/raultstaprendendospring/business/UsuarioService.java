package com.raultstaprendendospring.business;

import com.raultstaprendendospring.infrastructure.entity.Usuario;
import com.raultstaprendendospring.infrastructure.exceptions.ConflictExceptions;
import com.raultstaprendendospring.infrastructure.exceptions.ResourceNotFoundException;
import com.raultstaprendendospring.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static com.raultstaprendendospring.infrastructure.repository.UsuarioRepository.*;

@Service
@RequiredArgsConstructor
public class UsuarioService {


    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
 //O METODO ABAIXO É USADO PARA SALVAR O USUÁRIO NO BANCO DE DADOS, E FOI USADO UMA REGRA DE
 //NEGOCIO NELE QUE SE O EMAIL FOR EXISTENTE THROW CONFLICT EXCEPTION CRIADA EM EXCEPTION
    public Usuario salvaUsuario(Usuario usuario) {
        //ABAIXO A REGRA DE NEGOCIO
        try {
        emailExistente(usuario.getEmail());
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        return usuarioRepository.save(usuario);
        } catch (ConflictExceptions e ) {
        throw new ConflictExceptions("Email já cadastrado."+ e.getCause());
        }
    }

//ESSE METODO FOI CRIADO PARA VERIFICAR SE O EMAIL EXISTE E CASO EXISTA GERE UMA EXCEPTION
    public boolean verificaEmailExistente(String email) {
        return usuarioRepository.existsByEmail(email);
    }

//ESSE METODO É O RESPONSÁVEL POR CHAMAR DENTRO DA REPOSITORY O VERIFICADOR, E FOI CRIADO
//FORA DA CLASSE PARA QUE POSSA SER USADO EM OUTROS CONTEXTOS
    public void emailExistente(String email) {
        try {
            boolean existe = verificaEmailExistente(email);
            if (existe) {
                throw new ConflictExceptions("Email já cadastrado");
            }
        } catch (ConflictExceptions e) {
            throw new ConflictExceptions("Email já cadastrado" + e.getCause());
        }
    }
    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("Email não encontrado"));
    }
    public void deletaUsuarioPorEmail(String email){
    usuarioRepository.deleteByEmail(email);
    }
}
