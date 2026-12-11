package one.digitalinnovation.gof.singleton;

/**
 * Singleton via "enum": a própria JVM garante uma única instância por padrão.
 * É a variação mais simples e segura de todas — inclusive contra ataques de
 * reflexão e serialização, como recomenda o Effective Java (Item 3).
 *
 * @author Gabriel Sanches
 */
public enum SingletonEnum {
	INSTANCIA
}
