package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class UsuarioProxy implements IUsuarioService {

    private final UsuarioService usuarioService;

    public UsuarioProxy(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @Override
    public String obtenerUsuario(int id) {
        System.out.println("PROXY: Antes");

        String result = usuarioService.obtenerUsuario(id);

        System.out.println("PROXY: Después");

        return result;
    }
}