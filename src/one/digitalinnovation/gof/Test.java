package one.digitalinnovation.gof;

import one.digitalinnovation.gof.facade.Facade;
import one.digitalinnovation.gof.singleton.SingletonEager;
import one.digitalinnovation.gof.singleton.SingletonEnum;
import one.digitalinnovation.gof.singleton.SingletonLazy;
import one.digitalinnovation.gof.singleton.SingletonLazyHolder;
import one.digitalinnovation.gof.strategy.Comportamento;
import one.digitalinnovation.gof.strategy.ComportamentoAgressivo;
import one.digitalinnovation.gof.strategy.ComportamentoDefensivo;
import one.digitalinnovation.gof.strategy.ComportamentoNormal;
import one.digitalinnovation.gof.strategy.Robo;

public class Test {

	public static void main(String[] args) {

		// Singleton

		SingletonLazy lazy = SingletonLazy.getInstancia();
		System.out.println(lazy);
		lazy = SingletonLazy.getInstancia();
		System.out.println(lazy);

		SingletonEager eager = SingletonEager.getInstancia();
		System.out.println(eager);
		eager = SingletonEager.getInstancia();
		System.out.println(eager);

		SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
		System.out.println(lazyHolder);
		lazyHolder = SingletonLazyHolder.getInstancia();
		System.out.println(lazyHolder);

		// SingletonEnum (evolução: a 4ª variação, via enum)

		SingletonEnum enumSingleton = SingletonEnum.INSTANCIA;
		System.out.println(enumSingleton);
		enumSingleton = SingletonEnum.INSTANCIA;
		System.out.println(enumSingleton);

		// Strategy

		Comportamento defensivo = new ComportamentoDefensivo();
		Comportamento normal = new ComportamentoNormal();
		Comportamento agressivo = new ComportamentoAgressivo();

		Robo robo = new Robo();
		robo.setComportamento(normal);
		robo.mover();
		robo.mover();
		robo.setComportamento(defensivo);
		robo.mover();
		robo.setComportamento(agressivo);
		robo.mover();
		robo.mover();
		robo.mover();

		// Facade (evolução: Chain of Responsibility valida o cliente antes de migrar)

		Facade facade = new Facade();
		System.out.println();
		System.out.println("--- Migração válida (reprodução do lab original) ---");
		facade.migrarCliente("Venilton", "14801788");

		System.out.println();
		System.out.println("--- Chain of Responsibility barrando migrações inválidas ---");
		facade.migrarCliente("V", "14801788");
		facade.migrarCliente("Biel", "14801");
		facade.migrarCliente("Biel", "99999999");
		facade.migrarCliente("Biel", "01001000");
	}

}
