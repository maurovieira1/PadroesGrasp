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

<img width="1201" height="735" alt="image" src="https://github.com/user-attachments/assets/039a5834-92fa-4052-8032-2fec77fe2bb5" />
<img width="1839" height="168" alt="image" src="https://github.com/user-attachments/assets/aee0b1cd-8882-4ac1-ad64-0b0a9c7a111e" />

Problema:
Foi necessário alterar a classe `Main`, mostrando que a regra está no lugar errado.

---

### Teste 2: Encapsulamento

Alteração feita:

```java
private double valorConsulta;
```

Print do erro:

<img width="1025" height="247" alt="image" src="https://github.com/user-attachments/assets/26bab4a1-269e-43a7-b68b-b16c1a36d88b" />
<img width="1821" height="220" alt="image" src="https://github.com/user-attachments/assets/f375f0f4-bc64-4080-99ad-41d8e14ddf51" />

Problema:
O sistema quebrou ao proteger os dados, indicando alto acoplamento.

---

### Teste 3: Mudança no nome do médico

Alteração feita:

```java
Medico m1 = new Medico("Dr. João", 200.0);
```

Print do resultado:

<img width="757" height="107" alt="image" src="https://github.com/user-attachments/assets/67af404e-06be-4f32-bef5-ef6205f5b00f" />
<img width="1267" height="183" alt="image" src="https://github.com/user-attachments/assets/78ab3dfc-cdd9-4067-b427-85a96e2118fa" />
<img width="1023" height="150" alt="image" src="https://github.com/user-attachments/assets/93c88625-299e-4dcd-b93f-63e8bf7ac705" />
<img width="1454" height="184" alt="image" src="https://github.com/user-attachments/assets/b561c2fd-f2b9-4f16-a80b-f21a141abceb" />
Problema:
O faturamento retornou 0, pois o sistema dependia de texto fixo.

---

## Código COM GRASP

Neste cenário, as responsabilidades foram distribuídas corretamente:

* `Clinica` controla o sistema (Controller)
* `Consulta` calcula seu valor (Information Expert)
* `Clinica` cria consultas (Creator)
* `Medico` protege dados e reduz dependências diretas da Main (Low Coupling)

---

## Testes realizados no código COM GRASP

### Teste 1: Alteração na regra de negócio

Alteração feita:

```java
return medico.getValorConsulta() * 0.9;
```

Print do teste:

<img width="1021" height="445" alt="image" src="https://github.com/user-attachments/assets/69f3c951-0b9c-43f4-9d0f-5b114beab6db" />
<img width="1583" height="173" alt="image" src="https://github.com/user-attachments/assets/14e10937-9eaa-43a2-a2a9-5571b6e96b33" />


<img width="1036" height="365" alt="image" src="https://github.com/user-attachments/assets/0d019d50-c45a-4a14-94c7-91947554746b" />
<img width="1490" height="152" alt="image" src="https://github.com/user-attachments/assets/8d2571ed-a2ab-42d0-90a5-fb6e038b0def" />

Resultado:
Funcionou sem precisar alterar a `Main`.

---

### Teste 2: Encapsulamento

Print:

<img width="966" height="563" alt="image" src="https://github.com/user-attachments/assets/c70104b2-88fa-45e7-9f5c-28b63bf4a6cc" />
<img width="1302" height="189" alt="image" src="https://github.com/user-attachments/assets/bd3b2bdd-f55a-41e5-984a-4f349675bdd6" />

Resultado:
O sistema continuou funcionando normalmente.

---

### Teste 3: Mudança no nome do médico

Print:

<img width="814" height="363" alt="image" src="https://github.com/user-attachments/assets/3b2172a2-7261-4fed-a1cf-495c62aafe6b" />
<img width="773" height="182" alt="image" src="https://github.com/user-attachments/assets/f28991ef-7013-4fc6-b8ab-f6d6cf873632" />
<img width="816" height="359" alt="image" src="https://github.com/user-attachments/assets/1b2c01df-3323-4c36-b728-6bc7cb22fa76" />
<img width="794" height="194" alt="image" src="https://github.com/user-attachments/assets/80ca3e15-393d-4ad4-9331-d08c3733374b" />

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



