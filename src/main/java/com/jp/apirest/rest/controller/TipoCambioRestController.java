package com.jp.apirest.rest.controller;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import com.jp.apirest.models.entity.TipoCambio;
import com.jp.apirest.models.entity.TipoCambioId;
import com.jp.apirest.models.service.ITipoCambioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@CrossOrigin(origins = { "http://localhost:4200", "*" })
@RestController
@RequestMapping("/api")
public class TipoCambioRestController {

    @Autowired
    private ITipoCambioService tipoCambioService;

    @GetMapping("/convertir")
    public ResponseEntity<?> convertirMoneda(@RequestParam("idMonedaOrigen") Long idMonedaOrigen,
            @RequestParam("idMonedaDestino") Long idMonedaDestino, @RequestParam("monto") Double monto) {
        Map<String, Object> response = new HashMap<>();

        TipoCambio cambioEntity = tipoCambioService
                .findById(new TipoCambioId(new Date(), idMonedaOrigen, idMonedaDestino));

        if (cambioEntity == null) {
            response.put("error", "No hay tipo de cambio existente al día de hoy para las monedas seleccionadas");
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        Double montoConvertido = monto * cambioEntity.getRatio();

        response.put("monto", monto);
        response.put("montoConvertido", montoConvertido);
        response.put("montoConvertido", montoConvertido);
        response.put("tipoCambio", cambioEntity.getRatio());
        response.put("monedaOrigen", cambioEntity.getMonedaOrigen().getNombre());
        response.put("monedaDestino", cambioEntity.getMonedaDestino().getNombre());

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

}