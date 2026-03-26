package com.example.demo.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class CuentaDTO {
	
	private String numeroCuenta;
	private BigDecimal saldo;
	private boolean estado;

}
