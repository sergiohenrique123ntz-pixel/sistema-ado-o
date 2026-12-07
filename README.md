# Sistema de Adoção de Animais (mini-projeto Java)

Sistema em modo texto para um abrigo de animais: cadastra cachorros e gatos, pesquisa,
registra adoções, remove animais e guarda tudo em um arquivo texto (`animais.txt`).

## Como compilar e executar (Java 11 ou superior)

Execute sempre **a partir da pasta raiz do projeto** (onde está o `animais.txt`).

**Windows (cmd):**
```
dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
java -cp out app.Menu
```
**Linux / macOS:**
```
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out app.Menu
```
**Eclipse / IntelliJ / VS Code:** importe a pasta como projeto Java (pasta `src` como source),
e execute a classe `app.Menu`. Se os acentos aparecerem estranhos no Windows, rode `chcp 65001` antes.

## Estrutura

```
src/
  modelo/   Animal (abstrata), Cachorro, Gato
  excecao/  AdocaoException
  servico/  SistemaAdocao (interface), AbrigoAnimais (implementação com ArrayList + arquivo)
  app/      Menu (main + tratamento de exceções)
animais.txt  arquivo de dados (editável em qualquer editor de texto)
```

## Onde está cada requisito

| Req. | Onde |
|------|------|
| 1 | `Animal.hashCode()` e `Animal.equals()` — critério: **código** do animal |
| 2 | Interface `SistemaAdocao` + classe `AbrigoAnimais` (usa `ArrayList<Animal>`) |
| 3 | `AdocaoException extends Exception`; `throws` em `SistemaAdocao`/`AbrigoAnimais`; `try/catch` em `Menu.executar()` |
| 4 | `AbrigoAnimais.salvar()` (`BufferedWriter`) e `carregar()` (`BufferedReader`) |
| 5 | `Menu` com 9 operações (cadastrar, 2 pesquisas, 2 listagens, adoção, remover, salvar, sair) |
| 6 | `Animal` é abstrata e é herdada por `Cachorro` e `Gato` |

## Formato do arquivo `animais.txt`

Uma linha por animal, campos separados por `;`. Linhas vazias são ignoradas.
Linhas com erro são puladas com um aviso (o programa não quebra).

Campos: `TIPO;CODIGO;NOME;IDADE;ADOTANTE;DETALHE`

- ADOTANTE vazio = animal disponível
- DETALHE = porte (cachorro) ou pelagem (gato)

```
CACHORRO;C001;Thor;3;;Grande
GATO;G001;Mia;2;Maria Silva;Siamesa
```

Ao iniciar, `carregar()` lê o arquivo linha a linha, faz `split(";")` e cria um `Cachorro` ou
`Gato` conforme o TIPO. Ao sair (opção 0) ou na opção 8, `salvar()` reescreve o arquivo inteiro
com `toLinhaArquivo()` de cada animal.

## Roteiro sugerido para a apresentação (3 a 10 min)

a) **Projeto funcionando:** cadastrar um animal → listar → pesquisar por código → registrar adoção →
   remover → sair e abrir `animais.txt` mostrando que os dados foram salvos.
b) **Gravação/recuperação:** mostrar `salvar()` e `carregar()` em `AbrigoAnimais` e o formato do arquivo.
c) **Método com exceção:** mostrar `AbrigoAnimais.cadastrar()` (usa `contains()` do ArrayList e lança
   `AdocaoException` para código repetido) e o `catch (AdocaoException e)` em `Menu.executar()`.
   Demonstre cadastrando o mesmo código duas vezes.
