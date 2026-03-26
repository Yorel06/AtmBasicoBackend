package com.example.demo.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name= "cuenta")
@Data
public class Cuenta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name="numero_cuenta", unique = true)
	private String numeroCuenta;
	
	private String pin;
	private BigDecimal saldo;
	private Boolean estado;
	
	@ManyToOne
	@JoinColumn(name="cliente_id")
	private Cliente cliente;

}
