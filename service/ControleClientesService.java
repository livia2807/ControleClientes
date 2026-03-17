package com.projetoControleClientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.projetoControleClientes.entity.ControleClientes;
import com.projetoControleClientes.repository.ControleClientesRepository;

@Service
public class ControleClientesService {

	final private ControleClientesRepository controleClientesRepository;

	public ControleClientesService(ControleClientesRepository controleClientesRepository) {
		this.controleClientesRepository = controleClientesRepository;
	}

	// Salvar
	public ControleClientes salvarCliente(ControleClientes controleclientes) {
		return controleClientesRepository.save(controleclientes);
	}

	// Deletar
	public Boolean deletarControleClientes(Long id) {
		Optional<ControleClientes> controleClientesExistente = controleClientesRepository.findById(id);
		if (controleClientesExistente.isPresent()) {
			controleClientesRepository.deleteById(id);
			return true;
		}
		return null;
	}

	// Atualizar
	public ControleClientes alterarCliente(Long id, ControleClientes alterarC) {
		Optional<ControleClientes> controleClientesExistente = controleClientesRepository.findById(id);
		if (controleClientesExistente.isPresent()) {
			ControleClientes controleClientes = controleClientesExistente.get();
			BeanUtils.copyProperties(alterarC, controleClientes, "id");
			return controleClientesRepository.save(controleClientes);
		}
		return null;
	}

	// Consultar por Id
	public ControleClientes consultarControleClientesId(Long id) {
		Optional<ControleClientes> controleClientes = controleClientesRepository.findById(id);
		return controleClientes.orElse(null);
	}

	// Listar
	public List<ControleClientes> buscarClientes() {
		return controleClientesRepository.findAll();
	}
}
