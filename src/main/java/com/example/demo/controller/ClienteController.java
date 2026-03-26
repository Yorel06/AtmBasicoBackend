package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ClienteDTO;
import com.example.demo.entity.Cliente;
import com.example.demo.mapper.ClienteMapper;
import com.example.demo.service.cuentaService.ClienteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ClienteController {
	
	private final ClienteService clienteService;
	private final ClienteMapper clienteMapper;
	
	@PostMapping
	public ResponseEntity<?> registrar(@RequestBody ClienteDTO dto){
		Cliente cliente = clienteMapper.toEntity(dto);
		return ResponseEntity.ok(clienteService.registrarCliente(cliente));
	}

}
