# 🔐 Secure Login Simulator

Projeto desenvolvido em Java com o objetivo de simular um sistema de autenticação com mecanismos básicos de defesa contra ataques de força bruta.

## 📌 Objetivo

Demonstrar conceitos fundamentais de segurança da informação aplicados em um sistema simples:

- Criptografia de senha com SHA-256
- Controle de tentativas de login
- Bloqueio automático após múltiplas falhas
- Registro de logs de segurança
- Simulação de IP de origem
- Persistência de logs em arquivo

---

## 🏗 Estrutura do Projeto

```
src
 ├── model
 │    └── User.java
 ├── service
 │    └── LoginService.java
 ├── util
 │    ├── PasswordUtil.java
 │    └── SecurityLogger.java
 └── Main.java
```

---

## ⚙️ Tecnologias Utilizadas

- Java 17+
- IntelliJ IDEA
- SHA-256 (java.security)
- Manipulação de arquivos (java.io)

---

## 🚀 Como Executar

1. Abrir o projeto no IntelliJ
2. Executar a classe `Main`
3. Usuário padrão:
    - Usuário: `admin`
    - Senha: `123456`

Após 3 tentativas inválidas, a conta é bloqueada.

---

## 📁 Log de Segurança

O sistema gera automaticamente um arquivo:

```
security.log
```

Contendo:

- Data e hora
- Tipo de evento
- Usuário
- IP de origem

---

## 🎯 Versão

v1.0 - Simulação básica de autenticação segura

---

## 💻 Desenvolvedor 

Desenvolvido por *Vinicius Oliveira* - Desenvolvedor de Sistemas.