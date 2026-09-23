package com.autobots.automanager.modelo;

import java.util.List;
import java.util.Objects;

import com.autobots.automanager.entidades.Telefone;

public class TelefoneAtualizador {
	private StringVerificadorNulo verificador = new StringVerificadorNulo();

	public void atualizar(Telefone telefone, Telefone atualizacao) {
		if (atualizacao != null) {
			if (!verificador.verificar(atualizacao.getDdd())) {
				telefone.setDdd(atualizacao.getDdd());
			}
			if (!verificador.verificar(atualizacao.getNumero())) {
				telefone.setNumero(atualizacao.getNumero());
			}
		}
	}

	public void atualizar(List<Telefone> telefones, List<Telefone> atualizacoes) {
		if (atualizacoes == null) {
			return;
		}
		if (telefones == null) {
			return;
		}
		for (Telefone atualizacao : atualizacoes) {
			if (atualizacao == null) {
				continue;
			}
			for (Telefone telefone : telefones) {
				if (atualizacao.getId() != null) {
					if (Objects.equals(atualizacao.getId(), telefone.getId())) {
						atualizar(telefone, atualizacao);
					}
				}
			}
		}
	}
}
