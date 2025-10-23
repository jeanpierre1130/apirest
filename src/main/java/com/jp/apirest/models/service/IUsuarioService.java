package com.jp.apirest.models.service;

import com.jp.apirest.models.entity.Usuario;

public interface IUsuarioService {

    public Usuario findByUsername(String username);

}