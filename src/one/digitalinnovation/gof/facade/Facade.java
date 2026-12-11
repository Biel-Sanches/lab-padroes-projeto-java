package one.digitalinnovation.gof.facade;

import one.digitalinnovation.gof.chain.ValidadorCliente;
import one.digitalinnovation.gof.chain.ValidadorCep;
import one.digitalinnovation.gof.chain.ValidadorCepExistente;
import one.digitalinnovation.gof.chain.ValidadorNome;
import subsistema1.crm.CrmService;
import subsistema2.cep.CepApi;

/**
 * Fachada que simplifica a migração de um cliente, escondendo os subsistemas
 * (CRM e API de CEP) de quem a chama.
 *
 * <p><b>Evolução em relação ao lab original:</b> antes de tocar nos
 * subsistemas, a fachada valida o cliente com uma cadeia de responsabilidade
 * (Chain of Responsibility) — cliente inválido não é mais gravado no CRM.</p>
 *
 * @author falvojr (lab original), Gabriel Sanches (evolução com validação)
 */
public class Facade {

	private final ValidadorCliente cadeiaDeValidacao = montarCadeiaDeValidacao();

	public void migrarCliente(String nome, String cep) {
		String erro = cadeiaDeValidacao.validar(nome, cep);
		if (erro != null) {
			System.out.println("Migração cancelada: " + erro);
			return;
		}

		String cidade = CepApi.getInstancia().recuperarCidade(cep);
		String estado = CepApi.getInstancia().recuperarEstado(cep);

		CrmService.gravarCliente(nome, cep, cidade, estado);
	}

	private ValidadorCliente montarCadeiaDeValidacao() {
		ValidadorCliente validadorNome = new ValidadorNome();
		validadorNome.setProximo(new ValidadorCep()).setProximo(new ValidadorCepExistente());
		return validadorNome;
	}
}
