package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.dto.ClienteDTO;
import com.example.demo.entity.Cliente;

@Component
public class ClienteMapper {
	
	public Cliente toEntity(ClienteDTO dto) {
		
		Cliente cliente = new Cliente();
		
		cliente.setNombres(dto.getNombres());
		cliente.setDni(dto.getDni());
		cliente.setTelefono(dto.getTelefono());
		
		return cliente;
		
	}

}
