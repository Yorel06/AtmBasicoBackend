package com.example.demo.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TransferenciaDTO {
	
	private String cuentaOrigen;
	private String cuentaDestino;
	private BigDecimal monto;

}
