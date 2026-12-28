# Arquitetura do Sistema — ArtistFlow

## 1. Visão Geral da Arquitetura

O ArtistFlow será desenvolvido utilizando uma arquitetura de monólito modular, com backend em Java e Spring Boot e banco de dados PostgreSQL.

A aplicação será organizada em módulos com responsabilidades bem definidas, permitindo a separação das funcionalidades e facilitando a manutenção e a evolução do sistema.

A escolha por um monólito modular considera o escopo inicial do projeto, voltado ao atendimento e à gestão de contratações de um único artista. Essa abordagem reduz a complexidade de desenvolvimento, implantação e manutenção, sem impedir futuras evoluções arquiteturais.

A aplicação será dividida em duas partes principais:

- **Backend:** responsável pelas regras de negócio, processamento das solicitações, integração com serviços externos, persistência dos dados e comunicação com a inteligência artificial.
- **Frontend:** responsável pela interface web utilizada pelo artista para administrar clientes, solicitações, eventos, configurações e demais funcionalidades da plataforma.

## 2. Tecnologias e Ferramentas

### 2.1 Backend

- **Java:** linguagem de programação principal.
- **Spring Boot:** framework utilizado para estruturar e desenvolver a aplicação backend.
- **Spring Data JPA:** responsável pela camada de persistência e acesso aos dados.
- **Hibernate:** implementação ORM utilizada para o mapeamento entre objetos Java e tabelas do banco de dados.

### 2.2 Banco de Dados

- **PostgreSQL:** sistema gerenciador de banco de dados relacional utilizado para armazenar os dados da aplicação.

### 2.3 Integrações Externas

- **WhatsApp Business Platform:** comunicação com clientes por meio do WhatsApp.
- **Google Calendar API:** consulta de disponibilidade e gerenciamento de eventos na agenda.
- **API de modelo de linguagem (LLM):** interpretação das mensagens dos clientes e geração de respostas pelo agente de inteligência artificial,fornecedor será escolhido posteriormente.

### 2.4 Comunicação entre Aplicações

- **API REST:** comunicação entre frontend e backend, utilizando requisições HTTP e dados no formato JSON.
- **Webhooks:** recebimento de notificações e mensagens enviadas pelo WhatsApp.

### 2.5 Controle de Versão

- **Git:** controle de versão do código e dos documentos do projeto.
- **GitHub:** hospedagem do repositório e gerenciamento do histórico de alterações.

### 2.6 Tecnologias Ainda Não Definidas

As seguintes escolhas serão realizadas durante o planejamento técnico:

- Tecnologia do frontend.
- Serviço de hospedagem e infraestrutura.
- Provedor da API de modelo de linguagem.
- Estratégia de implantação e execução em produção.

## 3. Organização em Módulos

O backend será organizado em módulos funcionais, cada um responsável por um conjunto específico de funcionalidades do sistema.

A separação modular busca reduzir o acoplamento entre componentes, facilitar a manutenção e permitir a evolução independente das responsabilidades de cada parte da aplicação.

Os módulos inicialmente previstos são:

| Módulo | Responsabilidade |
|---|---|
| Autenticação e Usuários | Gerenciar acesso à plataforma, autenticação e controle de usuários. |
| Artista | Armazenar e administrar o perfil e as informações oficiais do artista. |
| Clientes | Cadastrar, identificar e consultar os clientes pelo número de telefone. |
| Solicitações | Gerenciar oportunidades de contratação e seus respectivos estados. |
| Eventos | Registrar apresentações confirmadas, cancelamentos e informações da agenda. |
| Mensagens | Armazenar e organizar o histórico de comunicação entre clientes, artista e agente. |
| Dúvidas | Registrar perguntas que não puderam ser respondidas com as informações disponíveis e acompanhar suas respostas. |
| Agente de IA | Coordenar a interpretação das mensagens e a geração de respostas, respeitando as regras de negócio. |
| Integração WhatsApp | Receber e enviar mensagens por meio da WhatsApp Business Platform. |
| Integração Google Calendar | Consultar a agenda e sincronizar eventos com o Google Calendar. |
| Configurações do Agente | Gerenciar personalidade, instruções e configurações de atendimento da inteligência artificial. |
| Notificações | Gerenciar alertas e notificações destinados ao artista. |

Os módulos serão organizados dentro de uma única aplicação backend, compartilhando a infraestrutura necessária, mas mantendo suas responsabilidades separadas.

A divisão apresentada representa a organização funcional inicial do backend. A estrutura definitiva dos módulos, pacotes e classes será refinada durante a implementação, conforme as necessidades técnicas identificadas, mantendo a separação de responsabilidades e o baixo acoplamento entre os componentes.

## 4. Organização das Camadas

A aplicação backend utilizará uma organização em camadas, separando as responsabilidades de comunicação, processamento das regras de negócio e acesso aos dados.

As principais camadas serão:

### 4.1 Controller

Responsável por receber as requisições HTTP, interpretar os dados recebidos e encaminhar as operações para a camada de serviço.

Também será responsável por retornar as respostas HTTP adequadas ao cliente da API.

### 4.2 Service

Responsável por executar as regras de negócio e coordenar as operações da aplicação.

Essa camada concentra as validações, decisões e processos necessários para atender às funcionalidades do sistema.

### 4.3 Repository

Responsável pelo acesso e pela persistência dos dados no banco de dados.

Utilizará Spring Data JPA para realizar operações de consulta, inclusão, atualização e exclusão de registros.

### 4.4 Entity

Representa as entidades do domínio da aplicação e seu mapeamento para as tabelas do banco de dados, utilizando JPA e Hibernate.

### 4.5 DTO (Data Transfer Object)

Responsável por definir os dados que serão recebidos e enviados pelas interfaces de comunicação da aplicação.

Os DTOs evitam a exposição direta das entidades do banco de dados e permitem controlar quais informações serão disponibilizadas em cada operação.

### 4.6 Tratamento de Exceções

A aplicação deverá possuir um mecanismo centralizado de tratamento de exceções, responsável por capturar erros ocorridos durante o processamento das requisições e convertê-los em respostas HTTP padronizadas.

Esse mecanismo deverá:

- Evitar a exposição de detalhes internos da aplicação nas respostas enviadas ao cliente.
- Padronizar as mensagens e os códigos HTTP de erro.
- Registrar informações relevantes para diagnóstico e monitoramento.
- Diferenciar erros de validação, regras de negócio e falhas internas.

A implementação deverá manter o tratamento de erros separado das responsabilidades dos Controllers e Services.

### 4.7 Integração entre as Camadas

O fluxo padrão de uma requisição será:

1. O Controller recebe a requisição.
2. O Controller encaminha os dados para o Service.
3. O Service executa as regras de negócio e solicita operações de persistência quando necessário.
4. O Repository realiza o acesso ao banco de dados.
5. O resultado retorna ao Service.
6. O Controller devolve a resposta ao solicitante.

Essa organização busca manter as responsabilidades bem definidas e reduzir o acoplamento entre as partes da aplicação.

## 5. Integrações Externas

O ArtistFlow utilizará serviços externos para viabilizar a comunicação com clientes, o gerenciamento da agenda e o processamento de mensagens por inteligência artificial.

### 5.1 WhatsApp Business Platform

A integração com o WhatsApp será realizada por meio da plataforma oficial WhatsApp Business.

O backend será responsável por:

- Receber mensagens e notificações por meio de webhooks.
- Validar a autenticidade das notificações recebidas.
- Identificar o cliente pelo número de telefone.
- Registrar as mensagens no banco de dados.
- Encaminhar as mensagens para processamento pelo agente de IA.
- Enviar respostas aos clientes por meio da API do WhatsApp.

O recebimento e o processamento das mensagens serão realizados de forma assíncrona, evitando que o recebimento de uma notificação dependa da conclusão de todo o processamento.

### 5.2 Google Calendar API

A integração com o Google Calendar permitirá consultar a agenda do artista e sincronizar os eventos registrados na plataforma.

O backend será responsável por:

- Consultar os compromissos existentes na agenda.
- Verificar possíveis conflitos de horário.
- Criar eventos no calendário após a confirmação do artista.
- Manter o registro dos resultados das operações de sincronização.

A indisponibilidade temporária da API não deverá impedir o registro de novas solicitações de contratação.

### 5.3 API de Inteligência Artificial

A comunicação com o modelo de linguagem será realizada por meio de uma API externa.

O backend será responsável por:

- Preparar o contexto da conversa.
- Enviar as informações relevantes do cliente e da solicitação.
- Fornecer as informações oficiais cadastradas pelo artista.
- Aplicar as instruções e configurações do agente.
- Interpretar a resposta recebida.
- Validar as operações solicitadas pelo modelo antes de executá-las.

O modelo de linguagem será responsável pela interpretação das mensagens e pela geração de respostas, enquanto o backend manterá o controle das regras de negócio, validações e alterações nos dados.

### 5.4 Comunicação e Tratamento de Falhas

As integrações externas estarão sujeitas a falhas de comunicação, indisponibilidade temporária e limitações dos serviços utilizados.

O sistema deverá implementar mecanismos de tratamento de erros, registro de falhas e novas tentativas quando aplicável.

Operações que não puderem ser concluídas deverão permanecer registradas para permitir recuperação e acompanhamento.

## 6. Processamento Assíncrono e Concorrência

O ArtistFlow utilizará processamento assíncrono para operações que não precisam ser concluídas durante o recebimento de uma requisição HTTP.

Essa abordagem será aplicada principalmente ao recebimento e processamento de mensagens do WhatsApp, envio de respostas e comunicação com serviços externos.

### 6.1 Recebimento de Mensagens

Quando uma mensagem for recebida pelo WhatsApp, o backend deverá:

1. Receber a notificação por meio do webhook.
2. Validar a autenticidade da notificação.
3. Verificar se a mensagem já foi recebida anteriormente.
4. Registrar a mensagem no banco de dados.
5. Registrar a tarefa de processamento.
6. Retornar uma confirmação HTTP ao serviço externo.

O processamento da mensagem ocorrerá posteriormente, sem manter a requisição HTTP aberta durante a execução da inteligência artificial.

### 6.2 Processamento em Segundo Plano

As mensagens registradas serão processadas por tarefas executadas em segundo plano.

O sistema deverá controlar os estados das tarefas, permitindo identificar mensagens pendentes, em processamento, processadas ou que apresentaram falha.

As tarefas pendentes deverão permanecer registradas de forma persistente, permitindo sua recuperação após reinicializações da aplicação.

### 6.3 Controle de Concorrência

O sistema permitirá o processamento simultâneo de mensagens pertencentes a conversas diferentes.

Entretanto, mensagens de uma mesma conversa deverão respeitar a ordem de recebimento e processamento, evitando respostas fora de sequência e alterações conflitantes nos dados da solicitação.

### 6.4 Idempotência

O recebimento de notificações deverá utilizar identificadores externos para impedir que uma mesma mensagem seja registrada ou processada mais de uma vez.

O envio de respostas também deverá possuir controle de estado e mecanismos de recuperação para reduzir o risco de mensagens duplicadas.

### 6.5 Tratamento de Falhas e Retentativas

Falhas temporárias nas operações deverão permitir novas tentativas automáticas, respeitando limites e intervalos progressivos.

Falhas persistentes deverão ser registradas e disponibilizadas para acompanhamento pelo artista.

O sistema deverá considerar situações em que uma operação externa pode ter sido concluída, mesmo sem uma confirmação de recebimento, evitando reenvios indiscriminados.

## 7. Segurança e Proteção de Dados

O ArtistFlow deverá implementar mecanismos de segurança para proteger as informações armazenadas, controlar o acesso à plataforma e garantir a integridade dos dados.

### 7.1 Autenticação e Controle de Acesso

O acesso à plataforma será restrito a usuários autenticados.

O sistema deverá implementar:

- Autenticação por credenciais.
- Armazenamento seguro de senhas utilizando algoritmos de hash apropriados.
- Controle de sessões e autenticação.
- Recuperação de acesso.
- Autorização para restringir operações conforme as permissões do usuário.

### 7.2 Proteção das Comunicações

A comunicação entre o frontend, backend e serviços externos deverá utilizar conexões seguras por HTTPS quando aplicável.

Os webhooks recebidos deverão passar por validação de autenticidade antes de serem processados.

Credenciais, tokens e chaves de API deverão ser armazenados de forma segura, sem exposição no código-fonte ou no repositório GitHub.

### 7.3 Proteção dos Dados

O sistema deverá proteger os dados pessoais dos clientes e limitar o acesso às informações conforme a necessidade operacional.

As operações de alteração e exclusão deverão respeitar as regras de negócio e os requisitos de integridade dos registros.

### 7.4 Privacidade e LGPD

O tratamento dos dados pessoais deverá observar os princípios e requisitos da Lei Geral de Proteção de Dados (LGPD).

O sistema deverá prever:

- Finalidade definida para a coleta e utilização dos dados.
- Acesso restrito às informações pessoais.
- Política de retenção de dados.
- Procedimentos de exclusão ou anonimização quando aplicáveis.
- Proteção dos dados armazenados e transmitidos.

Os dados não deverão ser excluídos automaticamente apenas porque uma solicitação foi concluída.

### 7.5 Registro e Monitoramento

O sistema deverá registrar informações relevantes sobre falhas, operações críticas e alterações administrativas.

Esses registros deverão permitir identificar problemas operacionais e auxiliar na investigação de incidentes, evitando armazenar informações sensíveis desnecessárias.

## 8. Estrutura de Dados e Relacionamentos

O ArtistFlow utilizará um banco de dados relacional PostgreSQL. A estrutura será organizada em entidades que representam os principais elementos do domínio da aplicação.

### 8.1 Principais Entidades

As entidades inicialmente previstas são:

| Entidade | Responsabilidade |
|---|---|
| Usuário | Representar os usuários autorizados a acessar a plataforma. |
| Artista | Armazenar o perfil e as informações oficiais do artista. |
| Cliente | Armazenar os dados de identificação e contato dos clientes. |
| Solicitação | Representar uma oportunidade de contratação iniciada por um cliente. |
| Evento | Representar uma apresentação efetivamente registrada na agenda. |
| Mensagem | Armazenar o histórico de comunicação entre cliente, agente e artista. |
| Dúvida | Registrar perguntas que dependem de esclarecimento ou resposta do artista. |
| Configuração do Agente | Armazenar as configurações de personalidade e comportamento da inteligência artificial. |

### 8.2 Relacionamentos Principais

Os relacionamentos previstos são:

- Um cliente poderá possuir várias solicitações.
- Uma solicitação pertencerá a um único cliente.
- Uma solicitação poderá possuir várias mensagens.
- Uma solicitação poderá possuir várias dúvidas.
- Uma solicitação poderá originar no máximo um evento na versão 1.0, mantendo a possibilidade de nenhum evento associado caso a contratação não seja concretizada.
- Um evento deverá estar associado a um cliente, podendo possuir uma solicitação de origem.
- Um artista poderá possuir várias configurações do agente ao longo do tempo, caso seja necessário preservar o histórico de alterações.

### 8.3 Integridade e Consistência dos Dados

Os relacionamentos serão implementados utilizando os mecanismos de associação e integridade referencial do banco de dados.

As operações de criação, atualização e exclusão deverão respeitar as regras de negócio e preservar o histórico necessário para a rastreabilidade das solicitações e dos eventos.

As entidades e seus atributos definitivos serão detalhados durante a modelagem do banco de dados e a implementação das classes de domínio.

## 9. Decisões Arquiteturais e Evolução

As decisões arquiteturais do ArtistFlow consideram o escopo da primeira versão, a necessidade de manutenção simplificada e a possibilidade de evolução futura.

### 9.1 Decisões da Versão 1.0

As seguintes decisões foram estabelecidas para a primeira versão:

- Utilização de arquitetura de monólito modular.
- Backend desenvolvido em Java com Spring Boot.
- Banco de dados PostgreSQL.
- Persistência e acesso aos dados utilizando Spring Data JPA e Hibernate.
- Comunicação entre frontend e backend por meio de API REST.
- Integração oficial com a WhatsApp Business Platform.
- Integração com Google Calendar API.
- Utilização de uma API externa de modelo de linguagem.
- Processamento assíncrono de mensagens e tarefas em segundo plano.
- Organização do backend em módulos e camadas.
- Controle das regras de negócio centralizado no backend.

### 9.2 Limites Arquiteturais da Versão 1.0

Para evitar complexidade desnecessária, não serão adotadas inicialmente as seguintes abordagens:

- Arquitetura de microsserviços.
- Comunicação baseada em RabbitMQ ou Kafka.
- Banco de dados não relacional.
- Arquitetura multiartista ou modelo SaaS.
- Implementação de um modelo próprio de inteligência artificial.
- Sistema de recuperação de informações baseado em RAG.

### 9.3 Possibilidades de Evolução

A arquitetura deverá permitir futuras melhorias conforme as necessidades do sistema aumentarem.

Entre as possibilidades estão:

- Separação de módulos em serviços independentes, caso exista necessidade real.
- Introdução de ferramentas especializadas de mensageria.
- Ampliação das integrações externas.
- Suporte a múltiplos artistas.
- Implementação de mecanismos avançados de recuperação de informações.
- Expansão das funcionalidades administrativas.

Essas evoluções não fazem parte do compromisso de entrega da versão 1.0 e dependerão de necessidades identificadas durante a utilização do sistema.