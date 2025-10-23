package com.jp.apirest.models.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Embeddable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoCambioId implements Serializable {

    private static final long serialVersionUID = 1L;

    private Date fecha;
    private Long idMonedaOrigen;
    private Long idMonedaDestino;

}