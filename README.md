# 🧩 Lab Padrões de Projetos Java — Fork Evoluído

![Java](https://img.shields.io/badge/Java-21%2B-orange) ![Paradigma](https://img.shields.io/badge/estilo-Java%20puro-blue) ![Padrões](https://img.shields.io/badge/padrões-4%20GoF-green)

Repositório do desafio **"Explorando Padrões de Projetos na Prática com Java"** (Digital Innovation One), entregue na abordagem **Reproduzir e Evoluir**: um fork do [lab oficial](https://github.com/digitalinnovationone/lab-padroes-projeto-java) que reproduz os padrões vistos em aula — **Singleton**, **Strategy** e **Facade** — e evolui o projeto com o **Chain of Responsibility**, uma nova variação de Singleton e uma base de CEPs de verdade, tudo em **Java puro**, sem dependências.

## 📋 Padrões aplicados

| Padrão | Categoria GoF | Onde está | Origem |
|---|---|---|---|
| Singleton (Lazy, Eager, Lazy Holder e Enum) | Criacional | `singleton/` | Lab + 1 evolução |
| Strategy | Comportamental | `strategy/` | Lab original |
| Facade | Estrutural | `facade/` | Lab, evoluído |
| **Chain of Responsibility** | Comportamental | `chain/` | **Evolução deste fork** |

> 💡 Os diagramas abaixo são UML (Mermaid) — o GitHub renderiza direto no arquivo.

## 🔖 Singleton — Criacional

**Intenção:** garantir uma única instância da classe e um ponto de acesso global a ela.

O construtor é `private` (ninguém consegue fazer `new`) e a instância é obtida sempre pelo método estático `getInstancia()`. O lab mostra 3 variações; este fork adiciona uma 4ª:

- **`SingletonLazy`** — cria a instância só na primeira chamada, mas sem sincronização (didático; em ambiente concorrente pode criar mais de uma instância);
- **`SingletonEager`** — cria a instância já na carga da classe ("apressado");
- **`SingletonLazyHolder`** — o melhor dos dois mundos: preguiçoso *e* thread-safe sem `synchronized`, porque a JVM só carrega a classe interna `InstanceHolder` quando ela é usada pela primeira vez;
- **`SingletonEnum`** *(evolução)* — a própria linguagem garante a instância única; é a forma mais simples e segura, até contra reflexão e serialização (*Effective Java*, Item 3).

```mermaid
classDiagram
    class SingletonLazy {
        -SingletonLazy instancia$
        -SingletonLazy()
        +getInstancia()$ SingletonLazy
    }
    class SingletonEager {
        -SingletonEager instancia$
        -SingletonEager()
        +getInstancia()$ SingletonEager
    }
    class SingletonLazyHolder {
        +getInstancia()$ SingletonLazyHolder
    }
    class InstanceHolder {
        +SingletonLazyHolder instancia$
    }
    class SingletonEnum {
        <<enumeration>>
        INSTANCIA
    }
    SingletonLazyHolder *-- "1" InstanceHolder : classe interna
```

Na saída do programa, cada `println` mostra o hashcode: **os dois prints de cada variante são iguais**, provando que a instância é a mesma.

## 🔖 Strategy — Comportamental

**Intenção:** definir uma família de algoritmos intercambiáveis e permitir trocá-los em tempo de execução, sem `if/else`.

O `Robo` não sabe mover sozinho: ele **delega** o movimento para um `Comportamento` injetado via `setComportamento()`. Assim o robô muda de comportamento (normal, defensivo, agressivo) sem alterar seu código.

```mermaid
classDiagram
    class Comportamento {
        <<interface>>
        +mover()
    }
    class Robo {
        -Comportamento comportamento
        +setComportamento(Comportamento)
        +mover()
    }
    class ComportamentoNormal {
        +mover()
    }
    class ComportamentoDefensivo {
        +mover()
    }
    class ComportamentoAgressivo {
        +mover()
    }
    Comportamento <|.. ComportamentoNormal
    Comportamento <|.. ComportamentoDefensivo
    Comportamento <|.. ComportamentoAgressivo
    Robo o-- "1" Comportamento : delega mover()
```

## 🔖 Facade — Estrutural

**Intenção:** expor uma interface simples que esconde a complexidade de um subsistema.

Migrar um cliente envolve vários passos: consultar a API de CEP para descobrir cidade/estado e gravar o cliente no CRM. Quem chama a `Facade` só vê **um método**: `migrarCliente(nome, cep)`.

```mermaid
classDiagram
    class Facade {
        -ValidadorCliente cadeiaDeValidacao
        +migrarCliente(nome, cep)
    }
    class CepApi {
        <<Singleton>>
        +recuperarCidade(cep) String
        +recuperarEstado(cep) String
    }
    class CrmService {
        +gravarCliente(nome, cep, cidade, estado)$
    }
    Facade --> CepApi : consulta endereço
    Facade --> CrmService : grava cliente
```

## 🔖 Chain of Responsibility — Comportamental 🆕

**Intenção:** evitar acoplar quem faz a requisição a quem a trata, encadeando objetos que cada um processa uma regra e repassa a requisição ao próximo elo.

Este fork usa a cadeia para **validar o cliente antes da migração** — o padrão citado no enunciado do desafio. A cadeia é montada na `Facade` de forma fluente:

```java
ValidadorCliente validadorNome = new ValidadorNome();
validadorNome.setProximo(new ValidadorCep()).setProximo(new ValidadorCepExistente());
```

| Elo | Regra | Rejeita quando |
|---|---|---|
| `ValidadorNome` | nome obrigatório | nome nulo ou com menos de 2 caracteres |
| `ValidadorCep` | formato do CEP | CEP diferente de 8 dígitos numéricos |
| `ValidadorCepExistente` | CEP deve existir | CEP não encontrado na base (consulta o Singleton `CepApi`) |

```mermaid
classDiagram
    class ValidadorCliente {
        <<abstract>>
        -ValidadorCliente proximo
        +setProximo(ValidadorCliente) ValidadorCliente
        +validar(nome, cep) String
        #validarRegra(nome, cep)* String
    }
    class ValidadorNome {
        #validarRegra(nome, cep) String
    }
    class ValidadorCep {
        #validarRegra(nome, cep) String
    }
    class ValidadorCepExistente {
        #validarRegra(nome, cep) String
    }
    ValidadorCliente <|-- ValidadorNome
    ValidadorCliente <|-- ValidadorCep
    ValidadorCliente <|-- ValidadorCepExistente
    ValidadorCliente o-- "0..1" ValidadorCliente : próximo elo
```

Para adicionar uma nova regra (ex.: idade mínima), basta criar um novo elo e pendurá-lo na cadeia — **nenhum elo existente muda**. É o princípio aberto/fechado na prática.

## 🔗 Como os padrões se integram

O grande diferencial deste fork é que os padrões não vivem isolados — a migração de cliente atravessa os quatro:

```mermaid
flowchart TD
    T["Test: facade.migrarCliente(nome, cep)"] --> F[Facade]
    F --> V1[ValidadorNome]
    V1 -->|ok| V2[ValidadorCep]
    V2 -->|ok| V3[ValidadorCepExistente]
    V1 -->|nome inválido| X[Migração cancelada ❌]
    V2 -->|formato inválido| X
    V3 -->|CEP inexistente| X
    V3 -->|"ok (consulta o Singleton CepApi)"| A[CepApi: resolve cidade e estado]
    A --> C[CrmService: grava o cliente ✅]
```

A `Facade` (estrutural) orquestra o fluxo, o **Chain of Responsibility** (comportamental) valida a entrada, e a validação final consulta a API de CEP, que é um **Singleton** (criacional).

## ▶️ Como executar

Não precisa de IDE, Maven ou Gradle — só do JDK 21+:

**Linux / macOS / Git Bash (Windows):**

```bash
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin one.digitalinnovation.gof.Test
```

**Windows (cmd/PowerShell, com acentuação correta no console):**

```powershell
javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse -Filter *.java -Path src).FullName
java -Dstdout.encoding=UTF-8 -cp bin one.digitalinnovation.gof.Test
```

Também dá para importar o projeto no IntelliJ IDEA, Eclipse ou VS Code e rodar a classe `one.digitalinnovation.gof.Test` diretamente.

## 🆙 Evoluções em relação ao lab original

1. **Chain of Responsibility** validando o cliente antes da migração (o lab original gravava no CRM qualquer coisa, até `nome` vazio);
2. **`SingletonEnum`** — 4ª variação de Singleton, a recomendada pelo *Effective Java*;
3. **`CepApi` com base real** — o lab retornava "Araraquara/SP" para qualquer CEP; agora há uma mini-base (Araraquara, São Paulo, Rio de Janeiro, Belo Horizonte, Curitiba e Natal) e CEP desconhecido retorna `null`;
4. **Diagramas UML** de todos os padrões neste README;
5. **Encoding padronizado em UTF-8** (o lab original tinha mojibake em `SingletonLazy`) e remoção dos arquivos de IDE do controle de versão.

## 🙏 Créditos

- Lab original: [digitalinnovationone/lab-padroes-projeto-java](https://github.com/digitalinnovationone/lab-padroes-projeto-java) (autoria de [@falvojr](https://github.com/falvojr)).
- Evoluções deste fork: [@Biel-Sanches](https://github.com/Biel-Sanches) — desafio final do módulo de Padrões de Projetos (DIO).
