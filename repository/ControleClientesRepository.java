package com.projetoControleClientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoControleClientes.entity.ControleClientes;

public interface ControleClientesRepository extends JpaRepository<ControleClientes, Long> {

}
