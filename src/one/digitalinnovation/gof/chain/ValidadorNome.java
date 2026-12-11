package one.digitalinnovation.gof.chain;

/**
 * Primeiro elo da cadeia: o nome do cliente é obrigatório e precisa ter
 * pelo menos 2 caracteres.
 *
 * @author Gabriel Sanches
 */
public class ValidadorNome extends ValidadorCliente {

	@Override
	protected String validarRegra(String nome, String cep) {
		if (nome == null || nome.trim().length() < 2) {
			return "Nome do cliente é obrigatório (mínimo de 2 caracteres).";
		}
		return null;
	}
}
