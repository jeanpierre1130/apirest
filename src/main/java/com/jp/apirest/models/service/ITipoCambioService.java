package com.jp.apirest.models.service;

import com.jp.apirest.models.entity.TipoCambio;
import com.jp.apirest.models.entity.TipoCambioId;

public interface ITipoCambioService {

    public TipoCambio findById(TipoCambioId id);

}