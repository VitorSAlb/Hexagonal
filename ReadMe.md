# Anotações do Projeto

## Estrutura do Projeto

**Pastas**
- **Application** - Fica concentrado toda a lógica de aplicação, como serviços, casos de uso e regras de negócio.
  - **core** - Fica a definição dos elementos centrais da aplicação.
    - **domain** - Fica a definição das entidades e objetos de valor do domínio.
    - **usecase** - Fica a definição dos casos de uso da aplicação.
  - **ports** - Fica a definição das portas de entrada e saída da aplicação.
    - **in** - Fica a definição das “interfaces” que a aplicação expõe para o mundo externo (controladores, adaptadores).
    - **out** - Fica a definição das “interfaces” que a aplicação usa para se comunicar com o mundo externo (repositórios, serviços externos).
- **Adapters** - Fica concentrado toda a implementação das portas definidas na camada de Application.
  - **in** - Fica a implementação das portas de entrada da aplicação (controladores, adaptadores).
    - **consumer/consumidores** - Fica a implementação dos consumidores de mensagens (ex: filas, tópicos).
    - **controller** - Fica a implementação dos controladores (ex: REST, GraphQL).
  - **out** - Fica a implementação das portas de saída da aplicação (repositórios, serviços externos).
    - **client** - Fica a implementação dos clientes para serviços externos (ex: APIs, serviços de terceiros).
    - **repository** - Fica a implementação dos repositórios de dados (ex: bancos de dados, sistemas de arquivos).
- **infrastructure** - Fica concentrado toda a configuração e infraestrutura do projeto.
  - **config** - Fica a configuração geral do projeto (ex: variáveis de ambiente, configuração de bibliotecas).
