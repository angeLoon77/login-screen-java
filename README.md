# Sistema de Login e Cadastro em Java

Meu primeiro projeto em Java, construído do zero em 2 dias sem conhecimento prévio da linguagem. Uma aplicação desktop de autenticação feita em Java puro para praticar sintaxe, arquitetura em camadas, manipulação de arquivos e hashing de senhas.

## Funcionalidades

- **Cadastro (`Sign-Up`):** Validação de tamanho mínimo de senha e bloqueio de e-mails já registrados.
- **Autenticação (`Sign-In`):** Verificação de credenciais com feedback visual na interface.
- **Segurança:** Senhas armazenadas em formato hash **SHA-256** (`java.security.MessageDigest`).
- **Persistência:** Dados salvos localmente em `users.csv` utilizando **Java NIO.2** (`Files` e `Path`), mantendo um `HashMap` em memória como cache.
- **Interface Gráfica:** Tela construída com **Java Swing**.

## Estrutura do Projeto

- `Main.java` — Inicializa as dependências e abre a aplicação.
- `User.java` — `record` imutável que representa os dados do usuário.
- `UserRepository.java` — Gerencia o cache em memória (`HashMap`) e a sincronização com o arquivo `users.csv`.
- `AuthService.java` — Regras de validação, autenticação e geração do hash SHA-256.
- `LoginScreen.java` — Tela em Swing e tratamento dos eventos dos botões.
   ```