package subsistema2.cep;

import java.util.Map;

/**
 * Subsistema de consulta de CEP, no formato de um Singleton "apressado".
 *
 * <p><b>Evolução em relação ao lab original:</b> em vez de responder
 * Araraquara/SP para qualquer CEP, agora mantém uma mini-base de CEPs
 * conhecidos — o que permite ao Chain of Responsibility rejeitar CEPs
 * desconhecidos antes da migração.</p>
 *
 * @author falvojr (lab original), Gabriel Sanches (evolução com base de CEPs)
 */
public class CepApi {

	private static final Map<String, String[]> BASE_CEPS = Map.of(
			"14801788", new String[] { "Araraquara", "SP" },
			"01001000", new String[] { "São Paulo", "SP" },
			"20040020", new String[] { "Rio de Janeiro", "RJ" },
			"30130010", new String[] { "Belo Horizonte", "MG" },
			"80010010", new String[] { "Curitiba", "PR" },
			"59022000", new String[] { "Natal", "RN" });

	private static CepApi instancia = new CepApi();

	private CepApi() {
		super();
	}

	public static CepApi getInstancia() {
		return instancia;
	}

	public String recuperarCidade(String cep) {
		String[] endereco = BASE_CEPS.get(cep);
		return (endereco != null) ? endereco[0] : null;
	}

	public String recuperarEstado(String cep) {
		String[] endereco = BASE_CEPS.get(cep);
		return (endereco != null) ? endereco[1] : null;
	}
}
