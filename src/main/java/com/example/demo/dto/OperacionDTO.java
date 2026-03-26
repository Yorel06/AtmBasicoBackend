package com.example.demo.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OperacionDTO {
	
	private String numeroCuenta;
	private BigDecimal monto;

}
