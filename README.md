# Trabalho 3 - Eliminação de Símbolos Inúteis em uma GLC

Este projeto implementa uma solução em Java para receber uma Gramática Livre de Contexto (GLC), identificar símbolos inúteis e gerar uma gramática simplificada.

A aplicação remove:

1. Símbolos inférteis: símbolos que não conseguem gerar cadeias formadas apenas por terminais.
2. Símbolos inalcançáveis: símbolos que não podem ser alcançados a partir do símbolo inicial.

A saída apresenta:

- gramática original;
- etapa de identificação dos símbolos férteis;
- símbolos inférteis removidos;
- produções removidas por infertilidade;
- etapa de identificação dos símbolos alcançáveis;
- símbolos inalcançáveis removidos;
- produções removidas por inalcançabilidade;
- gramática simplificada final.

## Linguagem utilizada

Java.

## Classe principal

`elimina_simbolo_inuteis.Tela`

## Como executar pela interface gráfica

1. Abra o projeto em uma IDE Java, como Eclipse, IntelliJ IDEA ou VS Code.
2. Compile os arquivos da pasta `src`.
3. Execute a classe `Tela.java`.
4. Digite o símbolo inicial e as produções da gramática.
5. Clique em `Analisar`.
6. O resultado aparecerá na área de saída com o passo a passo.

## Como executar pelo terminal

Dentro da pasta do projeto, execute:

```bash
javac -encoding UTF-8 -d bin src/elimina_simbolo_inuteis/*.java
java -cp bin elimina_simbolo_inuteis.Tela
```

Para executar o exemplo padrao diretamente no console:

```bash
java -cp bin elimina_simbolo_inuteis.Tela --console
```

## Como executar pelo arquivo JAR

Dentro da pasta do projeto, execute:

```bash
java -jar elimina_simbolos_inuteis.jar
```

Para executar o exemplo padrao pelo console:

```bash
java -jar elimina_simbolos_inuteis.jar --console
```

## Formato da entrada

A entrada deve seguir este formato:

```text
Símbolo inicial = S
Produções
S -> A B | C
A -> a A | a
B -> b
C -> c D
D -> d D
E -> e
```

Também é aceito informar apenas o símbolo inicial na primeira linha:

```text
S
S -> A B | C
A -> a A | a
B -> b
```

O programa aceita produções com espaços entre os símbolos, como `A B`, e também produções sem espaços, como `AB`.

## Observação

O nome do pacote foi mantido como `elimina_simbolo_inuteis` para preservar a estrutura original do projeto enviado.

## Arquivos de teste

A pasta `testes` contem as entradas e saidas produzidas pelo programa para os tres casos exigidos no enunciado.

Exemplo de execucao de um teste pelo terminal:

```bash
java -cp bin elimina_simbolo_inuteis.Tela --console < testes/teste1_entrada.txt
```
