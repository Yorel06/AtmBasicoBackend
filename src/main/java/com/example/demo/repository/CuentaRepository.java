package com.example.demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Integer> {
	Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);

}
