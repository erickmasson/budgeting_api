# Smart Budgeting API — IA Multimodal & Tool Calling

Este projeto é uma API inteligente de gerenciamento de orçamento (Budgeting) desenvolvida com **Spring Boot** e **Spring AI**. A aplicação é capaz de processar comandos de voz em português, interpretar a intenção do usuário utilizando modelos de linguagem (LLMs), executar ações automáticas no banco de dados e responder ao usuário também por voz.

---

## O que o projeto faz

A API simplifica o registro de despesas financeiras através de interações multimodais. O fluxo principal consiste em:
1. O usuário envia um arquivo de áudio descrevendo um gasto (ex: *"Acabei de gastar 180 reais de gasolina no Posto Ipiranga"*).
2. O **Gemini 2.5 Flash** ouve o áudio diretamente, interpreta o contexto e a categoria do gasto.
3. Utilizando **Tool Calling**, o modelo de IA aciona de forma autônoma o caso de uso correspondente no Java para salvar a transação no banco.
4. O sistema gera uma resposta textual amigável confirmando a ação, que é convertida em um arquivo `.mp3` através do modelo Text-to-Speech da OpenAI, permitindo que o usuário ouça o feedback do sistema.
5. Cada ação tomada pela IA é registrada em uma tabela exclusiva de auditoria.

---

## Tecnologias Utilizadas

* **Java 25** (Amazon Corretto)
* **Spring Boot 4.0.6**
* **Spring AI 2.0.0-M8**
* **Google Gemini 2.5 Flash** (Processamento Multimodal de Áudio)
* **OpenAI Audio Speech** (Text-to-Speech - Geração de Voz)
* **Spring Data JPA** & **Hibernate** (Persistência)
* **MySQL 9.6** (Executado no Docker)
* **Lombok**

---

## Organização Arquitetural

O projeto adota uma divisão arquitetural baseada em **Clean Architecture**, dividida em três grandes ecossistemas:
* **`domain` (Coração):** Contém as entidades puras do negócio (`Transaction`, `AuditLog`), enums (`Category`) e contratos de repositórios. Totalmente isolada de frameworks ou infraestrutura.
* **`application` (Casos de Uso):** Contém a lógica das ações do sistema (`PersistTransactionUseCase` e `ListTransactionsByCategoryUseCase`). É nesta camada que as anotações `@Tool` do Spring AI estão mapeadas, transformando serviços Java em ferramentas para a IA.
* **`infrastructure` (Ferramentas Externas):** O mundo externo. Contém os controladores REST (`http`), as entidades do banco de dados e repositórios JPA (`persistence`).

---

## Melhorias Implementadas no Desafio

Além da base estrutural das aulas, evoluímos a aplicação resolvendo problemas críticos de engenharia e adicionando novas camadas:

1. **Correção de Mapeamento de Entidades (Bugfix):** Corrigido o construtor da classe `TransactionEntity` que estava vazio e salvando campos nulos no banco. Ajustado o método `toDomain()` para preservar o UUID original do MySQL, evitando a regeneração aleatória de IDs ao ler registros antigos.
2. **Camada de Auditoria Completa (`AuditLog`):** Desenvolvido um fluxo isolado de auditoria. Toda vez que a inteligência artificial toma uma decisão ou executa uma ferramenta, o comando do usuário, a resposta da IA e o carimbo de data/hora são persistidos em uma tabela dedicada (`audit_log_entity`), garantindo governança e segurança.
3. **Resiliência contra Rate Limits (HTTP 429):** Configurado o mecanismo do `Spring Retry` no `application.properties` para lidar com limites de cota da camada gratuita da API do Google, evitando erros inesperados para o usuário.

---

## Como Executar a Aplicação

### Pré-requisitos
* Docker e Docker Compose instalados.
* Chaves de API das plataformas Google AI Studio (`GEMINI_API_KEY`) e OpenAI (`OPENAI_API_KEY`).

### Passo 1: Subir o Banco de Dados
Na raiz do projeto (onde está o arquivo `docker-compose.yml`), execute o comando para iniciar o MySQL isolado no Docker:
```bash
docker compose up -d
```

### Passo 2: Configurar as Variáveis de Ambiente
Configure as variáveis no seu sistema operacional ou diretamente no ambiente de execução da sua IDE:
```bash
export GEMINI_API_KEY="sua_chave_aqui"
export OPENAI_API_KEY="sua_chave_aqui"
```

### Passo 3: Compilar e Rodar o Spring Boot
Execute a aplicação através do Maven ou pelo botão de Play do IntelliJ:
```bash
mvn spring-boot:run
```

---

## Como Testar o Fluxo Principal

Com a aplicação de pé, você pode enviar um arquivo de áudio real (`.m4a`, `.mp3` ou `.wav`) gravado no seu celular para testar a inteligência artificial.

### Opção 1: Usando o Postman (Visual)
1. Abra o Postman e crie uma nova requisição como **`POST`**.
2. Insira a URL do endpoint: `http://localhost:8080/transactions/ai`.
3. Vá até a aba **`Body`** (abaixo da barra de endereço) e selecione a opção **`form-data`**.
4. No campo **`KEY`**, digite `file`. Ao passar o mouse sobre o campo, mude o tipo de dado de *Text* para **`File`** no menu que aparece.
5. No campo **`VALUE`**, clique em *Select Files* e escolha o arquivo de áudio do seu computador.
6. **Truque para o Áudio:** Em vez de clicar apenas em *Send*, clique na **seta ao lado do botão Send** e escolha **`Send and Download`**. Isso fará o Postman processar o áudio e abrir a janela para você salvar a resposta diretamente como um arquivo `.mp3` funcional!

### Opção 2: Usando o HTTPie (Terminal)
```bash
http --form POST :8080/transactions/ai file@/Caminho/Para/Seu/audio1.m4a
```

---

## O que aprendi durante o desafio

* **Isolamento com Docker:** Entendi a diferença prática entre ter um banco local instalado na máquina física e instanciar um serviço isolado em container, compreendendo o uso de portas (`3307:3306`) e a persistência por volumes.
* **Desacoplamento Arquitetural:** Compreendi como e por que separar o código em `domain`, `application` e `infrastructure`. Proteger o domínio impede que mudanças de fornecedores de IA ou de banco de dados estraguem as regras do negócio.
* **O Poder do Tool Calling:** Aprendi que os modelos de IA modernos não servem apenas para responder textos chatos, mas podem atuar como agentes ativos disparando códigos Java reais e estruturados com base em voz humana.
* **Governança de IA:** Entendi a importância de auditar decisões automatizadas. Criar logs de interações com LLMs é vital para rastrear bugs e garantir a consistência financeira dos dados gravados.