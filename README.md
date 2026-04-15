# Projeto: Padrões GRASP em Java

Este projeto tem como objetivo demonstrar, na prática, a aplicação dos padrões GRASP (General Responsibility Assignment Software Patterns) utilizando a linguagem Java.

---

## Objetivo

Comparar dois cenários:

* Código SEM GRASP (desorganizado e com problemas)
* Código COM GRASP (organizado e de fácil manutenção)

---

## O que é GRASP?

GRASP é um conjunto de princípios que ajudam a definir quem deve fazer o quê dentro de um sistema orientado a objetos.

### Padrões utilizados:

* Information Expert (Especialista)
* Creator (Criador)
* Low Coupling (Baixo Acoplamento)
* Controller (Controlador)

---

## Código SEM GRASP

Neste cenário, a classe `Main` faz tudo:

* Cria objetos
* Manipula dados diretamente
* Realiza cálculos

Isso gera:

* Alto acoplamento
* Código difícil de manter
* Falta de organização

---

## Testes realizados no código SEM GRASP

### Teste 1: Alteração na regra de negócio (desconto)

Alteração feita:

```java
faturamento += c.medico.valorConsulta * 0.9;
```

Print do teste:
(adicione aqui)

Problema:
Foi necessário alterar a classe `Main`, mostrando que a regra está no lugar errado.

---

### Teste 2: Encapsulamento

Alteração feita:

```java
private double valorConsulta;
```

Print do erro:
(adicione aqui)

Problema:
O sistema quebrou ao proteger os dados, indicando alto acoplamento.

---

### Teste 3: Mudança no nome do médico

Alteração feita:

```java
Medico m1 = new Medico("Dr. João", 200.0);
```

Print do resultado:
(adicione aqui)

Problema:
O faturamento retornou 0, pois o sistema dependia de texto fixo.

---

## Código COM GRASP

Neste cenário, as responsabilidades foram distribuídas corretamente:

* `Clinica` controla o sistema (Controller)
* `Consulta` calcula seu valor (Information Expert)
* `Clinica` cria consultas (Creator)

---

## Testes realizados no código COM GRASP

### Teste 1: Alteração na regra de negócio

Alteração feita:

```java
return medico.getValorConsulta() * 0.9;
```

Print do teste:
(adicione aqui)

Resultado:
Funcionou sem precisar alterar a `Main`.

---

### Teste 2: Encapsulamento

Print:
(adicione aqui)

Resultado:
O sistema continuou funcionando normalmente.

---

### Teste 3: Mudança no nome do médico

Print:
(adicione aqui)

Resultado:
O sistema continuou funcionando corretamente.

---

## Comparação Final

| Sem GRASP          | Com GRASP                      |
| ------------------ | ------------------------------ |
| Main faz tudo      | Responsabilidades distribuídas |
| Alto acoplamento   | Baixo acoplamento              |
| Difícil manutenção | Fácil manutenção               |
| Código frágil      | Código robusto                 |

---

## Conclusão

A utilização dos padrões GRASP melhora significativamente a organização do código, tornando o sistema:

* Mais modular
* Mais reutilizável
* Mais fácil de manter



