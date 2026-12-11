package one.digitalinnovation.gof.chain;

/**
 * Segundo elo da cadeia: o CEP precisa ter exatamente 8 dígitos numéricos.
 *
 * @author Gabriel Sanches
 */
public class ValidadorCep extends ValidadorCliente {

	@Override
	protected String validarRegra(String nome, String cep) {
		if (cep == null || !cep.matches("\\d{8}")) {
			return "CEP inválido: informe exatamente 8 dígitos numéricos.";
		}
		return null;
	}
}
