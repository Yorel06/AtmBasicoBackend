package com.example.demo.controller;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CrearCuentaDTO;
import com.example.demo.dto.LoginDTO;
import com.example.demo.dto.OperacionDTO;
import com.example.demo.dto.TransferenciaDTO;
import com.example.demo.service.cuentaService.CuentaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cajero")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CajeroController {
	
	private final CuentaService cuentaService;
	
	//Login
	@PostMapping("/login")
	public ResponseEntity<?> login (@RequestBody LoginDTO dto){
		
		return ResponseEntity.ok(
				cuentaService.login(dto.getNumeroCuenta(), dto.getPin())
				);				
	}
	
	//crear cuenta
	@PostMapping("/crear-cuenta")
	public ResponseEntity<?> crearCuenta(@RequestBody CrearCuentaDTO dto){
		
		return ResponseEntity.ok(
				cuentaService.crearCuenta(dto.getClienteId(),dto.getPin())
				);
		
	}
	
	//consultar saldo
	@GetMapping("/saldo/{numeroCuenta}")
	public ResponseEntity<?> saldo(@PathVariable String numeroCuenta){
		return ResponseEntity.ok(
				cuentaService.consultarSaldo(numeroCuenta)
				);				
	}
	
	
	 // DEPOSITAR
    @PostMapping("/depositar")
    public ResponseEntity<?> depositar(@RequestBody OperacionDTO dto) {

        cuentaService.depositar(dto.getNumeroCuenta(), dto.getMonto());

        return ResponseEntity.ok(Map.of("mensaje", "Depósito realizado"));
    }
    
    // RETIRAR
    @PostMapping("/retirar")
    public ResponseEntity<?> retirar(@RequestBody OperacionDTO dto) {

        cuentaService.retirar(dto.getNumeroCuenta(), dto.getMonto());

        return ResponseEntity.ok(Map.of("mensaje", "Retiro realizado"));
    }
	
	//tranferencia
	@PostMapping("/transferir")
	public ResponseEntity<?> transferir(@RequestBody TransferenciaDTO dto){
		
		cuentaService.transferencia(
				dto.getCuentaOrigen(),
				dto.getCuentaDestino(),
				dto.getMonto()
				);
		
		return ResponseEntity.ok(Map.of("mensaje", "Transferencia realizada"));
	}
	
	//movimientos
	@GetMapping("movimientos/{numeroCuenta}")
	public ResponseEntity<?> movimientos(@PathVariable String numeroCuenta){
		
		return ResponseEntity.ok(
				cuentaService.movimientos(numeroCuenta)
				);
	}
	
	

}
