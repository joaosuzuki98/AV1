package com.autobots.automanager.modelo;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

import com.autobots.automanager.entidades.Cliente;

@Component
public class ClienteSelecionador {
	public Cliente selecionar(List<Cliente> clientes, long id) {
		Cliente selecionado = null;
		for (Cliente cliente : clientes) {
			if (Objects.equals(cliente.getId(), id)) {
				selecionado = cliente;
			}
		}
		return selecionado;
	}
}
