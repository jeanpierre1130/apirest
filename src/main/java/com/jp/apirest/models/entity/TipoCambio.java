package com.jp.apirest.models.entity;

import java.io.Serializable;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class TipoCambio implements Serializable {

    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private TipoCambioId id;
    private Double ratio;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId(value = "idMonedaOrigen")
    private Moneda monedaOrigen;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId(value = "idMonedaDestino")
    private Moneda monedaDestino;

}