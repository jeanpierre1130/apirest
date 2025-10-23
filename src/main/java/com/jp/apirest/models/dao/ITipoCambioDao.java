package com.jp.apirest.models.dao;

import com.jp.apirest.models.entity.TipoCambio;
import com.jp.apirest.models.entity.TipoCambioId;

import org.springframework.data.repository.CrudRepository;

public interface ITipoCambioDao extends CrudRepository<TipoCambio, TipoCambioId> {
    
}