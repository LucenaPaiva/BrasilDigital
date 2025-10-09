Perfeito, Filipe 👌
Aqui está o **README.md** completo, com o tom técnico e natural que você pediu — ideal para o GitHub, mas também com uma pegada organizada o suficiente para apresentar academicamente.

---

```markdown
# 🏦 Banco **Brasil Digital**
### 💬 *"O seu banco em todo lugar."*

---

## 💡 Sobre o Projeto

O **Brasil Digital** é um sistema bancário desenvolvido em **Java**, executado via **console**, com o objetivo de gerenciar contas de clientes de forma simples, modular e escalável.  
O sistema permite **criar contas**, realizar **depósitos, saques, transferências** e calcular **tributos** específicos conforme o tipo de conta.  

Este projeto foi desenvolvido como atividade prática da disciplina **Linguagem de Programação II**, do **Bacharelado em Tecnologia da Informação - UFRN**.

---

## ⚙️ Funcionalidades Principais

1. **Criar Conta**  
   - Escolha entre **Conta Corrente** ou **Conta Poupança**  
   - Geração automática e sequencial do número da conta (ex: 101, 102, 103...)  
   - Armazenamento em uma lista única de contas  

2. **Realizar Depósito**  
   - Localiza a conta e adiciona o valor ao saldo  

3. **Realizar Saque**  
   - Conta Corrente: aplica taxa de **5%** sobre o valor  
   - Conta Poupança: sem taxa  
   - Bloqueia saques com saldo insuficiente  

4. **Realizar Transferência**  
   - Aplica as mesmas regras do saque na conta de origem  
   - Transfere o valor líquido para a conta de destino  

5. **Listar Contas**  
   - Exibe todas as contas cadastradas com número, nome, saldo e tipo  

6. **Calcular Total de Tributos**  
   - Apenas contas correntes são tributáveis  
   - Tributo: **1%** do saldo atual  
   - Mostra o total consolidado  

7. **Sair do Sistema**  
   - Encerra a execução de forma segura  

---

## 🧱 Estrutura do Projeto

```

src/
├─ app/
│   └─ Main.java               → Ponto de entrada da aplicação (menu e fluxo principal)
│
├─ model/
│   ├─ Conta.java              → Classe abstrata base com atributos e métodos comuns
│   ├─ ContaCorrente.java      → Herda de Conta, implementa ITributavel (possui taxa e tributo)
│   ├─ ContaPoupanca.java      → Herda de Conta, sem taxas nem tributos
│   └─ ITributavel.java        → Interface que define o método calculaTributos()
│
├─ service/
│   └─ Banco.java              → Regras de negócio e operações sobre as contas (depósito, saque, etc.)
│
└─ util/
└─ GeradorNumeroConta.java → Gera números de conta automaticamente e de forma sequencial

````

---

## 💻 Como Executar o Projeto

### 🔧 Pré-requisitos
- Java JDK 17 ou superior
- Terminal ou IDE (Eclipse, IntelliJ, VS Code com extensão Java)

### ▶️ Execução via Terminal
1. Navegue até a pasta `src`
2. Compile o projeto:
   ```bash
   javac br/com/brasildigital/**/*.java
````

3. Execute a aplicação:

   ```bash
   java br.com.brasildigital.app.Main
   ```

### 🧠 Execução via IDE

* Importe o projeto como **Java Project**
* Localize e execute o arquivo `Main.java`

---

## 🧩 Conceitos de POO Aplicados

| Conceito           | Implementação no Projeto                                       |
| ------------------ | -------------------------------------------------------------- |
| **Abstração**      | Classe abstrata `Conta` define atributos e métodos comuns      |
| **Herança**        | `ContaCorrente` e `ContaPoupanca` herdam de `Conta`            |
| **Polimorfismo**   | A lista `ArrayList<Conta>` armazena diferentes tipos de contas |
| **Encapsulamento** | Atributos privados com getters/setters controlam o acesso      |
| **Interface**      | `ITributavel` define o contrato para contas que pagam tributos |

---

## 🧾 Exemplo de Execução (via Console)

```
=== Banco Brasil Digital ===
1. Criar Conta
2. Realizar Depósito
3. Realizar Saque
4. Realizar Transferência
5. Listar Contas
6. Calcular Total de Tributos
7. Sair
Escolha uma opção:
```

---

## 🧑‍💻 Autor

**Filipe de Lucena Paiva**
Bacharelado em Tecnologia da Informação - **UFRN**
Disciplina: **Linguagem de Programação II**
Professor: **João Anísio Marinho da Nóbrega**

📅 *Natal/RN – 2025*

---

## 📚 Licença

Projeto desenvolvido exclusivamente para fins acadêmicos.
Todos os direitos reservados © 2025 - Filipe de Lucena Paiva.

```
