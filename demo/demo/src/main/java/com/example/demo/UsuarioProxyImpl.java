package com.example.demo;

public class UsuarioProxyImpl implements IUsuarioService {

    private final UsuarioService usuarioService;

    public UsuarioProxyImpl(UsuarioService usuarioService) {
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