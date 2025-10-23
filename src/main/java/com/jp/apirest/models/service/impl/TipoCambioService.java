package com.jp.apirest.models.service.impl;

import com.jp.apirest.models.dao.ITipoCambioDao;
import com.jp.apirest.models.entity.TipoCambio;
import com.jp.apirest.models.entity.TipoCambioId;
import com.jp.apirest.models.service.ITipoCambioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TipoCambioService implements ITipoCambioService {

    @Autowired
    private ITipoCambioDao tipoCambioDao;

    @Override
    public TipoCambio findById(TipoCambioId id) {
        return tipoCambioDao.findById(id).orElse(null);
    }

}