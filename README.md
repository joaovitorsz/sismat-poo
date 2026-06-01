# SISMAT - Sistema de Requisição de Materiais

Projeto Java baseado no padrão do repositório `pet-dogui-2026`.

## Estrutura

```text
br.unipar.sismat
├── domains
├── enums
├── exceptions
├── infrastructure
├── repositories
│   └── interfaces
├── services
└── Main.java
```

## Casos de uso contemplados

- UC.001 - Realizar Requisição de Material
- UC.003 - Analisar Requisição
- UC.004 - Entregar Material
- UC.005 - Gerenciar Produtos
- UC.008 - Gerenciar Usuários

## Banco de dados

Os scripts estão na pasta `sql`.

1. Execute `01_create_tables.sql`
2. Execute `02_insert_base.sql`

Banco esperado no `ConnectionFactory`:

```text
Banco: sismat
Usuário: postgres
Senha: postgres
```

Altere a classe `ConnectionFactory` caso seu PostgreSQL use outro usuário/senha.
