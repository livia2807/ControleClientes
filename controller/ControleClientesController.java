package com.projetoControleClientes.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoControleClientes.entity.ControleClientes;
import com.projetoControleClientes.service.ControleClientesService;

@RestController
@RequestMapping("/controleClientes")
public class ControleClientesController {

	@Autowired
	private ControleClientesService controleClientesService;

	public ControleClientesController(ControleClientesService controleClientesService) {
		this.controleClientesService = controleClientesService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<ControleClientes> buscarControleClientesId(@PathVariable Long id) {
		ControleClientes cliente = controleClientesService.consultarControleClientesId(id);
		if (cliente != null) {
			return ResponseEntity.ok(cliente);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<ControleClientes>> buscarTodosControleClientes() {
		List<ControleClientes> clientes = controleClientesService.buscarClientes();
		return ResponseEntity.ok(clientes);
	}

	@PostMapping("/")
	public ResponseEntity<ControleClientes> salvaControleClientes(@RequestBody ControleClientes cliente) {
		ControleClientes saveCliente = controleClientesService.salvarCliente(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveCliente);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ControleClientes> alteraControleClientes(@PathVariable Long id,
			@RequestBody ControleClientes cliente) {
		ControleClientes atualizaCliente = controleClientesService.alterarCliente(id, cliente);
		if (atualizaCliente != null) {
			return ResponseEntity.ok(atualizaCliente);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaControleClientes(@PathVariable Long id) {
		boolean apagado = controleClientesService.deletarControleClientes(id);
		if (apagado) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}