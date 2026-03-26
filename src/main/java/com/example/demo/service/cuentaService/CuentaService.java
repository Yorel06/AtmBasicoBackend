package com.example.demo.service.cuentaService;

import java.math.BigDecimal;
import java.util.List;

import com.example.demo.entity.Cuenta;
import com.example.demo.entity.Movimiento;

public interface CuentaService {
	
	Cuenta login(String numeroCuenta, String pin);
	Cuenta crearCuenta(int id, String pin);
	BigDecimal consultarSaldo(String numeroCuenta);
	void depositar(String numeroCuenta, BigDecimal monto);
	void retirar(String numeroCuenta, BigDecimal monto);
	void transferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto);
	List<Movimiento> movimientos(String numeroCuenta);

}
