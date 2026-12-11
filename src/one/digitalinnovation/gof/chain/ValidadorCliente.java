package one.digitalinnovation.gof.chain;

/**
 * Base da cadeia de responsabilidade (Chain of Responsibility): cada validador
 * conhece apenas o próximo elo da cadeia. Se a sua regra passar, ele repassa a
 * requisição adiante; se falhar, a cadeia para e devolve a mensagem de erro.
 *
 * @author Gabriel Sanches
 */
public abstract class ValidadorCliente {

	private ValidadorCliente proximo;

	/**
	 * Encadeia o próximo validador e o devolve, permitindo montar a cadeia
	 * de forma fluente: a.setProximo(b).setProximo(c).
	 */
	public ValidadorCliente setProximo(ValidadorCliente proximo) {
		this.proximo = proximo;
		return proximo;
	}

	/**
	 * Percorre a cadeia: para no primeiro elo que rejeitar (retorna a mensagem
	 * de erro) ou chega ao fim com null, o que significa "cliente válido".
	 */
	public String validar(String nome, String cep) {
		String erro = validarRegra(nome, cep);
		if (erro != null) {
			return erro;
		}
		return (proximo != null) ? proximo.validar(nome, cep) : null;
	}

	protected abstract String validarRegra(String nome, String cep);
}
