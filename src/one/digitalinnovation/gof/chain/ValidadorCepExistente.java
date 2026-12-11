package one.digitalinnovation.gof.chain;

import subsistema2.cep.CepApi;

/**
 * Terceiro elo da cadeia: o CEP precisa existir na base do subsistema de CEP.
 *
 * <p>Detalhe didático da integração entre padrões: este elo consulta o
 * Singleton {@link CepApi} — ou seja, o Chain of Responsibility usa o
 * Singleton internamente para decidir se a requisição segue na cadeia.</p>
 *
 * @author Gabriel Sanches
 */
public class ValidadorCepExistente extends ValidadorCliente {

	@Override
	protected String validarRegra(String nome, String cep) {
		if (CepApi.getInstancia().recuperarCidade(cep) == null) {
			return "CEP " + cep + " não encontrado na base de endereços.";
		}
		return null;
	}
}
