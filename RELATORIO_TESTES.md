# Relatório de Testes — Sistema de Gestão de Cantina
**Responsável:** Elias  
**Data:** a preencher antes da entrega  
**Versão testada:** v2.0

---

## 1. Ambiente de Teste

| Item | Valor |
|---|---|
| Servidor | Spring Boot embutido (Tomcat) — porta 8080 |
| Browser | Chrome / Firefox (última versão estável) |
| Utilizadores de teste | `funcionario` / `gerente` (definidos em SecurityConfig) |
| Base de dados | H2 em memória (modo desenvolvimento) |

---

## 2. Testes de Autenticação

### 2.1 — Login como Funcionário

**Passos:**
1. Aceder a `http://localhost:8080/login`
2. Inserir username: `funcionario`, password: `1234` (ou a password definida pelo Dorivaldo)
3. Clicar em *Entrar*

**Resultado esperado:** Redirecionamento para `dashboard-funcionario.html`. O menu deve mostrar apenas *Realizar Venda* e *Ver Estoque*.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

### 2.2 — Login como Gerente

**Passos:**
1. Aceder a `http://localhost:8080/login`
2. Inserir username: `gerente`, password: `1234`
3. Clicar em *Entrar*

**Resultado esperado:** Redirecionamento para `dashboard-gerente.html`. Todos os módulos visíveis no menu.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

### 2.3 — Logout

**Passos:**
1. Estar autenticado (qualquer perfil)
2. Clicar no botão *Sair* na navbar

**Resultado esperado:** Sessão terminada, redirecionamento para `/login`.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

## 3. Testes de Controlo de Acesso

### 3.1 — Funcionário tenta aceder a área restrita

**Passos:**
1. Fazer login como `funcionario`
2. Na barra de endereços, tentar aceder manualmente a:
   - `http://localhost:8080/relatorios`
   - `http://localhost:8080/cardapio`
   - `http://localhost:8080/historico`

**Resultado esperado:** Para cada URL, o sistema deve devolver erro 403 (acesso negado) ou redirecionar para uma página de erro. O funcionário **não deve ver** o conteúdo dessas páginas.

| URL testada | Resultado esperado | Resultado obtido | Estado |
|---|---|---|---|
| `/relatorios` | 403 / Erro | ___ | ☐ OK ☐ FALHOU |
| `/cardapio` | 403 / Erro | ___ | ☐ OK ☐ FALHOU |
| `/historico` | 403 / Erro | ___ | ☐ OK ☐ FALHOU |

---

### 3.2 — Funcionário tenta cancelar uma venda via URL direta

**Passos:**
1. Fazer login como `funcionario`
2. Tentar aceder a `http://localhost:8080/vendas/1/cancelar` via POST (usar extensão de browser ou curl)

**Resultado esperado:** 403 — acesso negado. O cancelamento é exclusivo do Gerente.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

## 4. Fluxo Completo de Venda

### 4.1 — Nova venda como Funcionário

**Passos:**
1. Fazer login como `funcionario`
2. Clicar em *Realizar Venda*
3. Pesquisar um produto por nome (ex.: "Água")
4. Adicionar 2 unidades
5. Pesquisar outro produto por ID (ex.: ID 3)
6. Adicionar 1 unidade
7. Verificar que o total está correto na tabela
8. Clicar em *Finalizar Venda*

**Resultado esperado:** O sistema redireciona para a fatura (`/vendas/{id}/fatura`). A fatura deve conter: nome do funcionário, data/hora, lista de itens e total. O stock dos produtos vendidos deve ter diminuído.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

### 4.2 — Cancelamento de venda como Gerente

**Passos:**
1. Fazer login como `gerente`
2. Aceder ao *Histórico*
3. Identificar a venda criada no passo 4.1
4. Clicar em *Cancelar*

**Resultado esperado:** Venda marcada como cancelada. O stock dos produtos é devolvido aos valores anteriores.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

## 5. Testes do Módulo de Relatórios (Elias)

### 5.1 — Acesso à página de relatórios

**Passos:**
1. Fazer login como `gerente`
2. Clicar em *Relatórios* no menu

**Resultado esperado:** Página carrega com os três blocos: *Vendas por Dia*, *Vendas por Funcionário*, *Produtos Mais Vendidos*. O total geral aparece no topo.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

### 5.2 — Filtro por intervalo de datas

**Passos:**
1. Na página de relatórios, definir uma data de início e fim que abranja as vendas criadas nos testes anteriores
2. Clicar em *Filtrar*

**Resultado esperado:** Os dados apresentados correspondem ao intervalo selecionado. O total geral reflete apenas as vendas desse período.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

### 5.3 — Relatórios com zero vendas

**Passos:**
1. Definir um intervalo de datas em que não há vendas (ex.: ano passado)
2. Clicar em *Filtrar*

**Resultado esperado:** As tabelas mostram a mensagem "Nenhuma venda registada." sem erros. O total geral aparece como 0,00 Kz.

**Resultado obtido:** _______________  
**Estado:** ☐ OK &nbsp; ☐ FALHOU

---

## 6. Resumo Final

| Categoria | Total de Testes | OK | Falharam |
|---|---|---|---|
| Autenticação | 3 | ___ | ___ |
| Controlo de Acesso | 4 | ___ | ___ |
| Fluxo de Venda | 2 | ___ | ___ |
| Relatórios | 3 | ___ | ___ |
| **TOTAL** | **12** | ___ | ___ |

**Observações / Bugs encontrados:**

___(preencher durante os testes)___

---

*Relatório preenchido por Elias — entregar junto com o README.md antes da apresentação.*
