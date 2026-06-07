# Testes exigidos no enunciado

Este arquivo apresenta tres exemplos de testes com entrada e saida produzida pelo programa.

---

## Teste 1 - Gramatica com simbolo infertil

### Entrada

```text
Símbolo inicial = S
Produções
S -> A B
A -> a
B -> b B
```

### Saida produzida pelo programa

```text
=== GRAMATICA ORIGINAL ===
Simbolo inicial = S
VN = {A, B, S}
VT = {a, b}
Producoes:
S -> A B
A -> a
B -> b B


=== ETAPA 1: ELIMINACAO DE SIMBOLOS INFERTEIS ===
Iteracao 1:
Novos ferteis: {A}
Ferteis acumulados: {A}

Iteracao 2:
Novos ferteis: {}
Ferteis acumulados: {A}

Simbolos inferteis removidos: {B, S}
Producoes removidas nesta etapa:
- S -> A B
- B -> b B

Gramatica apos remover inferteis:
Simbolo inicial = S
VN = {A}
VT = {a}
Producoes:
A -> a


=== ETAPA 2: ELIMINACAO DE SIMBOLOS INALCANCAVEIS ===
Iteracao 1:
Novos nao-terminais alcancaveis: {}
Novos terminais alcancaveis: {}
VN alcancaveis acumulados: {S}
VT alcancaveis acumulados: {}

Simbolos inalcancaveis removidos: {A}
Producoes removidas nesta etapa:
- A -> a

=== GRAMATICA SIMPLIFICADA ===
Simbolo inicial = S
VN = {}
VT = {}
Producoes:
[nenhuma producao]

```

---

## Teste 2 - Gramatica com simbolo inalcançavel

### Entrada

```text
Símbolo inicial = S
Produções
S -> a A
A -> b
B -> c
```

### Saida produzida pelo programa

```text
=== GRAMATICA ORIGINAL ===
Simbolo inicial = S
VN = {A, B, S}
VT = {a, b, c}
Producoes:
S -> a A
A -> b
B -> c


=== ETAPA 1: ELIMINACAO DE SIMBOLOS INFERTEIS ===
Iteracao 1:
Novos ferteis: {A, B}
Ferteis acumulados: {A, B}

Iteracao 2:
Novos ferteis: {S}
Ferteis acumulados: {A, B, S}

Iteracao 3:
Novos ferteis: {}
Ferteis acumulados: {A, B, S}

Simbolos inferteis removidos: {}
Producoes removidas nesta etapa:
[nenhuma producao removida]

Gramatica apos remover inferteis:
Simbolo inicial = S
VN = {A, B, S}
VT = {a, b, c}
Producoes:
S -> a A
A -> b
B -> c


=== ETAPA 2: ELIMINACAO DE SIMBOLOS INALCANCAVEIS ===
Iteracao 1:
Novos nao-terminais alcancaveis: {A}
Novos terminais alcancaveis: {a, b}
VN alcancaveis acumulados: {A, S}
VT alcancaveis acumulados: {a, b}

Iteracao 2:
Novos nao-terminais alcancaveis: {}
Novos terminais alcancaveis: {}
VN alcancaveis acumulados: {A, S}
VT alcancaveis acumulados: {a, b}

Simbolos inalcancaveis removidos: {B}
Producoes removidas nesta etapa:
- B -> c

=== GRAMATICA SIMPLIFICADA ===
Simbolo inicial = S
VN = {A, S}
VT = {a, b}
Producoes:
S -> a A
A -> b

```

---

## Teste 3 - Gramatica em que a simplificacao remove mais de uma producao

### Entrada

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

### Saida produzida pelo programa

```text
=== GRAMATICA ORIGINAL ===
Simbolo inicial = S
VN = {A, B, C, D, E, S}
VT = {a, b, c, d, e}
Producoes:
S -> A B | C
A -> a A | a
B -> b
C -> c D
D -> d D
E -> e


=== ETAPA 1: ELIMINACAO DE SIMBOLOS INFERTEIS ===
Iteracao 1:
Novos ferteis: {A, B, E}
Ferteis acumulados: {A, B, E}

Iteracao 2:
Novos ferteis: {S}
Ferteis acumulados: {A, B, E, S}

Iteracao 3:
Novos ferteis: {}
Ferteis acumulados: {A, B, E, S}

Simbolos inferteis removidos: {C, D}
Producoes removidas nesta etapa:
- S -> C
- C -> c D
- D -> d D

Gramatica apos remover inferteis:
Simbolo inicial = S
VN = {A, B, E, S}
VT = {a, b, e}
Producoes:
S -> A B
A -> a A | a
B -> b
E -> e


=== ETAPA 2: ELIMINACAO DE SIMBOLOS INALCANCAVEIS ===
Iteracao 1:
Novos nao-terminais alcancaveis: {A, B}
Novos terminais alcancaveis: {a, b}
VN alcancaveis acumulados: {A, B, S}
VT alcancaveis acumulados: {a, b}

Iteracao 2:
Novos nao-terminais alcancaveis: {}
Novos terminais alcancaveis: {}
VN alcancaveis acumulados: {A, B, S}
VT alcancaveis acumulados: {a, b}

Simbolos inalcancaveis removidos: {E}
Producoes removidas nesta etapa:
- E -> e

=== GRAMATICA SIMPLIFICADA ===
Simbolo inicial = S
VN = {A, B, S}
VT = {a, b}
Producoes:
S -> A B
A -> a A | a
B -> b

```
