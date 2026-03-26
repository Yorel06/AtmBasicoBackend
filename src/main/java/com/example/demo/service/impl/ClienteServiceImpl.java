package com.example.demo.service.impl;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Cliente;
import com.example.demo.repository.ClienteRepository;
import com.example.demo.service.cuentaService.ClienteService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {
	
	private final ClienteRepository clienteRepository;

	@Override
	public Cliente registrarCliente(Cliente cliente) {
		
		return clienteRepository.save(cliente);
	}
	
	

}
