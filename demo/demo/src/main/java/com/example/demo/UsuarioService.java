package com.example.demo;

import com.example.demo.IUsuarioService;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements IUsuarioService {

    @Override
    @Cacheable("usuarios")
    public String obtenerUsuario(int id) {
        System.out.println("Consultando usuario REAL...");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        return "Usuario " + id;
    }
}