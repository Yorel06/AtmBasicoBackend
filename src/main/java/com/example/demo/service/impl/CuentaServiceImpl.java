package com.example.demo.service.impl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Cliente;
import com.example.demo.entity.Cuenta;
import com.example.demo.entity.Movimiento;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.repository.CuentaRepository;
import com.example.demo.repository.MovimientoRepository;
import com.example.demo.service.cuentaService.CuentaService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaService {
	
	private final CuentaRepository cuentaRepository;
	private final MovimientoRepository movimientoRespository;
	private final ClienteRepository clienteRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	public Cuenta login(String numeroCuenta, String pin) {
		
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new RuntimeException("Cuenta no existe"));
		
		if(!passwordEncoder.matches(pin, cuenta.getPin()))
			throw new RuntimeException("PIN Incorrecto");
		
		return cuenta;
	}

	@Override
	public BigDecimal consultarSaldo(String numeroCuenta) {
		
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new RuntimeException("Cuenta no Existe"));
		
		return cuenta.getSaldo();
	}

	@Override
	public void depositar(String numeroCuenta, BigDecimal monto) {
		
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new RuntimeException("Cuenta no Existe"));
		
		cuenta.setSaldo(cuenta.getSaldo().add(monto));
		cuentaRepository.save(cuenta);
		
		Movimiento mov = new Movimiento();
		mov.setTipo("DEPOSITO");
		mov.setMonto(monto);
		mov.setFecha(LocalDateTime.now());
		mov.setCuenta(cuenta);
		
		movimientoRespository.save(mov);
		
	}

	@Override
	public void retirar(String numeroCuenta, BigDecimal monto) {
		
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new RuntimeException("Cuenta no Existe"));
		
		if(cuenta.getSaldo().compareTo(monto) < 0)
			throw new RuntimeException("Saldo Insuficiente");
		
		cuenta.setSaldo(cuenta.getSaldo().subtract(monto));
		cuentaRepository.save(cuenta);
		
		Movimiento mov = new Movimiento();
		mov.setTipo("RETIRO");
		mov.setMonto(monto);
		mov.setFecha(LocalDateTime.now());
		mov.setCuenta(cuenta);
		
		movimientoRespository.save(mov);
		
	}

	@Override
	public List<Movimiento> movimientos(String numeroCuenta) {
		
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new RuntimeException("Cuenta no Existe"));		
				
		return movimientoRespository.findByCuentaId(cuenta.getId());
	}
	
	
	//metodo que genera numero de cuenta aleatorio sin duplicados
	private String generarNumeroCuenta() {

	    String numero;

	    do {
	        LocalDate hoy = LocalDate.now();

	        String mes = String.format("%02d", hoy.getMonthValue());
	        String anio = String.valueOf(hoy.getYear());

	        int random = (int) (Math.random() * 900000) + 100000;

	        numero = mes + anio + random;

	    } while (cuentaRepository.findByNumeroCuenta(numero).isPresent());

	    return numero;
	}
	

	@Override
	public Cuenta crearCuenta(int id, String pin) {
		
		Cliente cliente = clienteRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cliente no Existe"));
		
		Cuenta cuenta = new Cuenta();
		cuenta.setNumeroCuenta(generarNumeroCuenta());
		cuenta.setPin(passwordEncoder.encode(pin));
		cuenta.setSaldo(BigDecimal.ZERO);
		cuenta.setEstado(true);
		cuenta.setCliente(cliente);
		
		return cuentaRepository.save(cuenta);
	}

	@Override
	@Transactional
	public void transferencia(String origen, String destino, BigDecimal monto) {
		
		Cuenta cuentaOrigen = cuentaRepository.findByNumeroCuenta(origen)
				.orElseThrow(() -> new RuntimeException("Cuenta origen no Existe"));
		
		Cuenta cuentaDestino = cuentaRepository.findByNumeroCuenta(destino)
				.orElseThrow(() -> new RuntimeException("Cuenta destino no Existe"));
		
		if (cuentaOrigen.getSaldo().compareTo(monto) < 0)
			throw new RuntimeException("Saldo insuficiente");
		
		cuentaOrigen.setSaldo(cuentaOrigen.getSaldo().subtract(monto));
	    cuentaDestino.setSaldo(cuentaDestino.getSaldo().add(monto));
		
		cuentaRepository.save(cuentaOrigen);
		cuentaRepository.save(cuentaDestino);
		
		Movimiento mov = new Movimiento();
		mov.setTipo("TRANSFERENCIA");
		mov.setMonto(monto);
		mov.setFecha(LocalDateTime.now());
		mov.setCuenta(cuentaOrigen);
		
		movimientoRespository.save(mov);
		
	}

}
