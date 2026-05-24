# Sistema de Gestão de Cantina — v2.0

Projeto académico de gestão de cantina desenvolvido com Spring Boot.  
Equipa: Dorivaldo (Líder) · Flejon · Eduardo · Pitra · Elias

---

## Pré-requisitos

- Java 17 ou superior
- Maven 3.8+
- Git

Não é necessário instalar base de dados — o sistema usa H2 em memória durante o desenvolvimento.

---

## Como instalar e correr

**1. Clonar o repositório**
```bash
git clone https://github.com/<organização>/cantina.git
cd cantina
```

**2. Compilar e iniciar o servidor**
```bash
mvn spring-boot:run
```

**3. Abrir no browser**
```
http://localhost:8080/login
```

O servidor inicia em segundos. A base de dados é criada automaticamente na primeira execução.

---

## Utilizadores de Teste

| Username | Password | Perfil | O que pode fazer |
|---|---|---|---|
| `funcionario` | `1234` | Funcionário | Vendas, consulta de estoque |
| `gerente` | `1234` | Gerente | Acesso total ao sistema |

> As passwords podem ser alteradas em `SecurityConfig.java` pelo Dorivaldo.

---

## Estrutura de Pastas

```
src/
└── main/
    ├── java/com/cantina/
    │   ├── controlador/       → Controllers (rotas HTTP)
    │   ├── servico/           → Lógica de negócio
    │   ├── modelo/            → Entidades (Venda, Produto, etc.)
    │   └── repositorio/       → Acesso à base de dados
    └── resources/
        ├── templates/         → Páginas HTML (Thymeleaf)
        └── static/css/        → Folhas de estilo
```

---

## Módulos e Responsáveis

| Módulo | Responsável | Rotas principais |
|---|---|---|
| Autenticação + Segurança | Dorivaldo | `/login`, `/logout`, `/dashboard` |
| Interface e estilos | Pitra | `login.html`, dashboards, CSS |
| Cardápio e Estoque | Flejon | `/cardapio`, `/estoque` |
| Vendas e Faturas | Eduardo | `/vendas/*`, `/historico` |
| Relatórios e Testes | Elias | `/relatorios` |

---

## Fluxo de Venda (resumo)

1. Funcionário abre nova venda em `/vendas/nova`
2. Pesquisa produtos por nome ou ID e adiciona à venda
3. Finaliza — o sistema gera a fatura e deduz o stock automaticamente
4. Gerente pode cancelar vendas pelo histórico — o stock é devolvido

---

## Notas de Desenvolvimento

- Nunca trabalhar diretamente na branch `main`
- Criar sempre uma branch por funcionalidade: `feature/nome-da-tarefa`
- Fazer pull de `main` antes de abrir pull request

---

*Última actualização: Elias — v2.0*
