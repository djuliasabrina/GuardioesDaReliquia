# 🛡️ Guardiões da Relíquia

Jogo de aventura tática por turnos, feito em **Java Swing**. Um jogador enfrenta o computador em uma jornada de **três encontros** para proteger a relíquia sagrada.

Projeto desenvolvido em dupla para a disciplina de **Programação Orientada a Objetos**.

---

## 📖 Sobre o jogo

Você escolhe um Guardião (**Guerreiro**, **Arqueiro** ou **Mago**), dá um nome a ele e atravessa 3 encontros contra inimigos controlados pelo computador. A cada turno você decide entre **atacar**, **defender**, usar a **habilidade** da sua classe ou beber uma **poção**. Vença os três encontros para proteger a relíquia e entrar no ranking.

> A vida e o recurso (energia/mana) do Guardião **não são restaurados** entre os encontros. Só as poções recuperam vida, então gaste com cuidado.

## ✨ Funcionalidades

- Combate tático por turnos (jogador × computador)
- 3 classes jogáveis: Guerreiro, Arqueiro e Mago
- 3 tipos de inimigo, cada um com comportamento próprio: Zumbi, Esqueleto e Pirata
- 3 encontros em sequência
- Inventário com poções
- Salvar e carregar a partida em arquivo
- Ranking dos 10 melhores, gravado em arquivo
- Pasta de dados configurável pelo próprio jogo
- Interface gráfica com Java Swing (5 telas, janela 1024×576)
- 25 testes unitários com JUnit 5
- Documentação com Javadoc
- Distribuição em `.jar` executável

---

## 🎮 Como jogar

### Telas

| Tela | O que tem |
|---|---|
| **Inicial** | Novo Jogo, Carregar Jogo, Ranking, Pasta de dados, Sair |
| **Escolha seu Guardião** | Mago, Guerreiro ou Arqueiro e o nome do herói |
| **Batalha** | Barras de vida/recurso, poções, log do combate e botões de ação |
| **Fim de jogo** | Vitória ou Derrota, pontuação e turnos |
| **Ranking dos Guardiões** | Tabela com posição, jogador, classe, pontuação e resultado |

### Ações no turno

| Ação | Efeito |
|---|---|
| **Atacar** | Causa dano igual ao ataque do Guardião |
| **Defender** | Reduz **pela metade** o próximo dano recebido (vale uma vez) |
| **Habilidade** | Ataque especial da classe; gasta Energia ou Mana |
| **Poção** | Recupera **30** de vida (começa com **2** poções) |

Depois da sua ação, o inimigo responde. Ao derrotar um inimigo, o botão **Próximo encontro** leva ao desafio seguinte. Uma ação inválida (por exemplo, habilidade sem recurso ou poção sem estoque) é recusada com aviso e **não consome o turno**.

### Guardiões

| Classe | Vida | Ataque | Recurso | Habilidade | Custo | Efeito |
|---|---|---|---|---|---|---|
| **Guerreiro** | 120 | 15 | 30 de Energia | Golpe Poderoso | 10 | Dano = 2 × ataque |
| **Arqueiro** | 90 | 18 | 30 de Energia | Tiro Duplo | 10 | Dois golpes de dano = ataque |
| **Mago** | 70 | 12 | 40 de Mana | Bola de Fogo | 15 | Dano = 3 × ataque |

### Inimigos

| Encontro | Inimigo | Vida | Ataque | Comportamento |
|---|---|---|---|---|
| 1 | **Zumbi** | 85 | 10 | Sempre ataca |
| 2 | **Esqueleto** | 65 | 12 | Se defende quando a vida cai abaixo da metade; senão, ataca com a espada |
| 3 | **Pirata** | 75 | 14 | Ataca com o gancho; a cada 3ª ação faz um **ataque forte** (dano dobrado) |

### Pontuação

Calculada em `CalcularPontuacao`:

- **+200** por encontro vencido
- **+500** de bônus pela vitória na partida, mais **+5** por ponto de vida restante (só em caso de vitória)
- **−5** por turno
- Nunca fica negativa (mínimo 0)

---

## 🚀 Como executar

### Requisitos

- **Java 17** ou superior (JDK) para compilar; **Java 21** ou superior para o `.jar` pronto
- **Maven** 3.x (só para compilar e testar)

### Rodando o `.jar` pronto

O executável está na raiz do repositório, em `GuardioesDaReliquia.jar` (compilado com Java 21, então precisa do **Java 21 ou superior** para rodar):

```bash
java -jar GuardioesDaReliquia.jar
```

### Compilando com Maven

Para gerar o `.jar` a partir do código-fonte (funciona com Java 17+):

```bash
cd guardioes-da-reliquia
mvn clean package
java -jar target/guardioes-da-reliquia-1.0-SNAPSHOT.jar
```

A classe principal configurada no manifesto do `.jar` é `com.guardioes.view.JanelaPrincipal`.

### Rodando os testes

```bash
cd guardioes-da-reliquia
mvn test
```

### Documentação (Javadoc)

O Javadoc já está gerado em `docs/javadoc/`. Abra `docs/javadoc/index.html` no navegador.

Para gerar de novo, a partir da pasta `guardioes-da-reliquia`, com o `javadoc` do JDK:

```bash
javadoc -d ../docs/javadoc -encoding UTF-8 -docencoding UTF-8 -charset UTF-8 -sourcepath src/main/java -subpackages com.guardioes
```

---

## 🗂️ Estrutura do projeto

```
GuardioesDaReliquia/
├── README.md
├── GuardioesDaReliquia.jar                  # executável (Java 21+)
├── docs/javadoc/                            # documentação Javadoc (index.html)
└── guardioes-da-reliquia/
    ├── pom.xml
    └── src/
        ├── main/
        │   ├── java/com/guardioes/
        │   │   ├── exception/
        │   │   │   ├── AcaoInvalidaException
        │   │   │   ├── CampoDeveSerPreenchidoException
        │   │   │   └── ValorDeveSerPositivoException
        │   │   ├── model/
        │   │   │   ├── Personagem (abstrata)
        │   │   │   ├── Jogador (abstrata): Guerreiro, Arqueiro, Mago
        │   │   │   ├── Inimigo (abstrata): Zumbi, Esqueleto, Pirata
        │   │   │   ├── Partida, Inventario, CalcularPontuacao
        │   │   │   ├── FabricaDeJogadores, FabricaDeInimigos
        │   │   │   └── Acao, Resultado, Fase (enums)
        │   │   ├── persistence/
        │   │   │   ├── RepositorioPartida, Ranking
        │   │   │   ├── Configuracao, ArquivoSeguro
        │   │   └── view/
        │   │       ├── JanelaPrincipal (main)
        │   │       ├── TelaInicial, TelaEscolhaGuardiao, TelaBatalha
        │   │       ├── TelaFimDeJogo, TelaRanking
        │   │       └── FundoPanel, EstiloBotao
        │   └── resources/                   # imagens de fundo das telas
        └── test/java/com/guardioes/
            ├── model/        (PersonagemTest, JogadorTest, HabilidadePolimorficaTest, PartidaTest)
            └── persistence/  (RepositorioPartidaTest)
```

---

## 🧱 Arquitetura e POO

O código é dividido em quatro pacotes, com a lógica do jogo totalmente separada da interface.

- **`model`**: regras do jogo, sem nenhuma dependência de Swing.
- **`view`**: telas Swing. A `JanelaPrincipal` usa `CardLayout` para alternar entre as telas e liga os botões à lógica.
- **`persistence`**: leitura e gravação de arquivos (save e ranking).
- **`exception`**: exceções próprias do domínio.

### Hierarquia de classes

```
Personagem (abstrata)
├── Jogador (abstrata)
│   ├── Guerreiro
│   ├── Arqueiro
│   └── Mago
└── Inimigo (abstrata)
    ├── Zumbi
    ├── Esqueleto
    └── Pirata
```

### Conceitos aplicados

- **Classe abstrata e herança**: `Personagem` concentra nome, vida, ataque e defesa; `Jogador` acrescenta recurso e inventário; `Inimigo` conta as ações realizadas.
- **Polimorfismo**: `Jogador.usarHabilidade(...)` e `Inimigo.agir(...)` são abstratos e cada subclasse tem sua versão. A `Partida` trabalha só com os tipos abstratos.
- **Encapsulamento**: atributos privados com validação nos setters.
- **Factory**: `FabricaDeJogadores.criar(tipo, nome)` e `FabricaDeInimigos.criar(encontro)` centralizam a criação dos objetos.
- **Tratamento de exceções**: `AcaoInvalidaException`, `CampoDeveSerPreenchidoException` e `ValorDeveSerPositivoException` deixam as regras explícitas; a interface mostra a mensagem em vez de quebrar.
- **Enums**: `Acao` (`ATACAR`, `DEFENDER`, `HABILIDADE`, `POCAO`), `Resultado` (`EM_ANDAMENTO`, `VITORIA`, `DERROTA`) e `Fase`.

A classe `Partida` guarda o estado do jogo (jogador, inimigo, encontro atual, turno, resultado e histórico) e controla o fluxo com `executarAcao(Acao)`, `acaoPermitida(Acao)`, `proximoEncontro()`, `terminou()` e `calcularPontuacao()`.

---

## 💾 Persistência de dados

Os arquivos ficam por padrão em `~/.guardioes` (pasta do usuário no Windows, Linux e macOS). Na tela inicial, o botão **Pasta de dados** permite escolher outra pasta; a escolha é guardada em `config.properties` (chave `pasta.dados`).

| Arquivo | Conteúdo | Formato | Classe |
|---|---|---|---|
| `partida.dat` | Jogo salvo | Binário (`DataOutputStream` / `DataInputStream`), com número de versão | `RepositorioPartida` |
| `ranking.txt` | Top 10 pontuações | Texto UTF-8, uma linha por entrada: `nome;classe;pontuacao;resultado` | `Ranking` |
| `config.properties` | Pasta de dados escolhida | `java.util.Properties` | `Configuracao` |

**Salvamento seguro:** o `ArquivoSeguro` grava primeiro em um arquivo temporário (`.tmp`) e só substitui o arquivo definitivo quando a gravação termina sem erro. Se algo falhar, o save ou ranking anterior continua intacto.

**Validação ao carregar:** arquivo corrompido, versão incompatível ou dados inconsistentes (por exemplo, vida acima do máximo) geram uma `IOException` tratável. A partida atual não é afetada.

**Ranking:** ordenado por pontuação decrescente, mantém apenas as 10 melhores; em caso de empate, quem já estava no ranking fica na frente.

---

## 🧪 Testes

São **25 testes** com JUnit 5 (`junit-jupiter` 5.11.3), cobrindo casos positivos e negativos:

| Classe de teste | Testes | O que cobre |
|---|---|---|
| `JogadorTest` | 3 | Construção de Guerreiro, Arqueiro e Mago com os atributos corretos |
| `PersonagemTest` | 7 | Ataque e dano, defesa reduzindo o próximo dano pela metade, cura limitada à vida máxima, vida nunca negativa, validação de valores inválidos e recurso insuficiente |
| `HabilidadePolimorficaTest` | 2 | Habilidade chamada pela referência abstrata (polimorfismo) e comportamento próprio de cada inimigo |
| `PartidaTest` | 8 | Turno completo, habilidade sem recurso, poção sem estoque, transição de encontro, bloqueio de avanço com inimigo vivo, vitória no 3º encontro, ações bloqueadas após a derrota, pontuação nunca negativa |
| `RepositorioPartidaTest` | 5 | Salvar e carregar preservando o estado, arquivo corrompido, dados inconsistentes, arquivo inexistente, ranking ordenado e persistente |

---

## 🌿 Fluxo de trabalho

Desenvolvimento em equipe com Git/GitHub:

- `main`: versão final e estável
- `dev`: integração do trabalho das duas autoras
- `djulia_sabrina` e `thais`: branches individuais de funcionalidades
- Cada entrega entra por **Pull Request** revisado pela colega

---

## 👩‍💻 Autoras

- **Djúlia Sabrina Preti**: [@djuliasabrina](https://github.com/djuliasabrina)
- **Thaís Regina Tallmann**: [@thaistlmn](https://github.com/thaistlmn)

## 📄 Licença

Projeto acadêmico, sem fins comerciais.
