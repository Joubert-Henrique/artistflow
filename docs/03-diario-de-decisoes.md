# 03 — Diário de Decisões

## 1. Objetivo do Documento

Este documento registra as principais decisões tomadas durante o desenvolvimento do ArtistFlow, incluindo suas justificativas, alternativas consideradas e possíveis impactos na evolução do projeto.

O objetivo é manter um histórico técnico e facilitar a compreensão dos motivos que levaram às escolhas de arquitetura, tecnologias e regras de negócio.

## 2. Registro de Decisões

As decisões serão registradas individualmente, seguindo esta estrutura:

- **Decisão:** o que foi definido.
- **Contexto:** qual problema ou necessidade motivou a decisão.
- **Justificativa:** por que essa abordagem foi escolhida.
- **Alternativas consideradas:** outras possibilidades avaliadas.
- **Impactos:** consequências da decisão para o projeto.
- **Status:** situação atual da decisão.

### Decisão 001 — Adoção de Monólito Modular

- **Decisão:** desenvolver o ArtistFlow utilizando uma arquitetura de monólito modular, com Java e Spring Boot.

- **Contexto:** o ArtistFlow precisa integrar diferentes funcionalidades, como gerenciamento de clientes, solicitações, eventos, mensagens e comunicação com serviços externos.

- **Justificativa:** essa arquitetura permite manter a aplicação em uma única unidade de implantação, mas com responsabilidades organizadas em módulos independentes. Isso reduz a complexidade operacional inicial e facilita a manutenção e a evolução do sistema.

- **Alternativas consideradas:** arquitetura de microsserviços.

- **Impactos:** o desenvolvimento e a implantação inicial ficam mais simples. A separação modular também permite evoluir partes específicas do sistema sem exigir, necessariamente, a divisão em serviços independentes.

- **Status:** adotada.

### Decisão 002 — Utilização do PostgreSQL

- **Decisão:** utilizar PostgreSQL como sistema de gerenciamento de banco de dados do ArtistFlow.

- **Contexto:** a aplicação precisa armazenar e relacionar informações de clientes, solicitações, eventos, mensagens e dúvidas, mantendo a integridade dos dados.

- **Justificativa:** o PostgreSQL é um banco de dados relacional robusto, oferece suporte a transações e permite definir relacionamentos e restrições para preservar a consistência das informações.

- **Alternativas consideradas:** bancos de dados não relacionais (NoSQL), como MongoDB.

- **Impactos:** a estrutura de dados será organizada em tabelas relacionadas. O acesso e a persistência serão implementados utilizando Spring Data JPA e Hibernate.

- **Status:** adotada.

### Decisão 003 — Organização em Camadas

- **Decisão:** organizar a aplicação em camadas, utilizando Controllers, Services e Repositories.

- **Contexto:** o ArtistFlow possui diferentes responsabilidades, como receber requisições, executar regras de negócio e acessar o banco de dados.

- **Justificativa:** a separação de responsabilidades reduz o acoplamento entre componentes, facilita a manutenção e permite testar partes específicas da aplicação.

- **Alternativas consideradas:** concentrar as responsabilidades em poucas classes ou adotar outras formas de organização arquitetural.

- **Impactos:** Controllers serão responsáveis por receber e responder às requisições; Services concentrarão as regras de negócio; Repositories serão responsáveis pelo acesso aos dados.

### Decisão 004 — Processamento Assíncrono de Mensagens

- **Decisão:** utilizar processamento assíncrono para tratar mensagens recebidas pelo WhatsApp.

- **Contexto:** o recebimento de mensagens envolve validação, persistência, processamento pela IA e eventual envio de respostas. Essas operações podem levar tempo e não devem bloquear a resposta inicial ao webhook.

- **Justificativa:** separar o recebimento do processamento permite responder rapidamente ao webhook, reduzindo o risco de atrasos e novas tentativas de envio pela plataforma do WhatsApp.

- **Alternativas consideradas:** realizar todo o processamento de forma síncrona durante a requisição do webhook.

- **Impactos:** as mensagens serão persistidas antes do processamento e tratadas posteriormente por mecanismos internos de execução assíncrona. O sistema também precisará controlar estados, falhas e tentativas de reprocessamento.

- **Status:** adotada.

### Decisão 005 — Controle de Idempotência

- **Decisão:** utilizar o identificador externo de cada mensagem para impedir o processamento duplicado de notificações recebidas pelo webhook.

- **Contexto:** plataformas externas podem reenviar notificações quando ocorre uma falha de comunicação ou quando não recebem a confirmação esperada.

- **Justificativa:** garantir que uma mesma mensagem não seja registrada ou processada repetidamente, evitando duplicidade de dados e efeitos indesejados no atendimento.

- **Alternativas consideradas:** aceitar todas as notificações sem verificar se a mensagem já foi recebida.

- **Impactos:** o sistema deverá armazenar o identificador externo de cada mensagem e verificar sua existência antes de registrar uma nova ocorrência. O identificador deverá possuir uma restrição de unicidade no banco de dados.

- **Status:** adotada.

### Decisão 006 — Utilização da API Oficial do WhatsApp Business Platform

- **Decisão:** utilizar a API oficial do WhatsApp Business Platform para integrar o ArtistFlow ao WhatsApp.

- **Contexto:** o WhatsApp será o principal canal de comunicação entre os clientes e o agente de atendimento do ArtistFlow.

- **Justificativa:** a integração oficial oferece mecanismos próprios para recebimento e envio de mensagens, utilização de webhooks e gerenciamento da comunicação empresarial, reduzindo a dependência de soluções não oficiais.

- **Alternativas consideradas:** bibliotecas e ferramentas não oficiais que automatizam o WhatsApp Web.

- **Impactos:** será necessário configurar uma conta empresarial, obter credenciais de acesso e implementar a comunicação por meio dos recursos disponibilizados pela plataforma oficial.

- **Status:** adotada.

### Decisão 007 — Separação entre Solicitações e Eventos

- **Decisão:** representar solicitações e eventos como entidades distintas no sistema.

- **Contexto:** nem toda solicitação recebida pelo ArtistFlow resultará em uma contratação. Além disso, o sistema precisa manter o histórico das oportunidades e gerenciar separadamente as apresentações confirmadas.

- **Justificativa:** separar essas entidades permite acompanhar o processo comercial sem confundir oportunidades com compromissos efetivamente assumidos pelo artista.

- **Alternativas consideradas:** utilizar uma única entidade para representar tanto solicitações quanto eventos, diferenciando-os apenas por seus status.

- **Impactos:** solicitações poderão ser concluídas como contratadas ou não contratadas. Quando houver contratação, o artista poderá criar um evento associado à solicitação. Na versão 1.0, uma solicitação poderá originar, no máximo, um evento.

- **Status:** adotada.

### Decisão 008 — Limites de Atuação do Agente de IA

- **Decisão:** limitar a atuação da IA à condução do atendimento inicial, coleta de informações, esclarecimento de dúvidas com base no conhecimento cadastrado e organização das solicitações.

- **Contexto:** o ArtistFlow precisa automatizar parte do atendimento sem retirar do artista o controle sobre decisões comerciais e compromissos profissionais.

- **Justificativa:** manter as decisões comerciais sob responsabilidade do artista reduz o risco de informações incorretas, negociações indevidas e confirmações não autorizadas.

- **Alternativas consideradas:** permitir que a IA negocie valores, conceda descontos, aceite ou recuse solicitações e confirme contratações automaticamente.

- **Impactos:** dúvidas sem resposta cadastrada serão encaminhadas ao artista. A IA não poderá negociar preços, informar disponibilidade, confirmar contratações ou assumir compromissos em nome do artista.

- **Status:** adotada.

### Decisão 009 — Utilização de Contexto Estruturado na Integração com IA

- **Decisão:** utilizar informações estruturadas e relevantes do banco de dados para fornecer contexto à IA, sem implementar uma arquitetura RAG na versão 1.0.

- **Contexto:** o agente precisa acessar informações sobre o artista, regras de atendimento, solicitações e dados necessários para conduzir as conversas.

- **Justificativa:** o volume inicial de informações previsto permite trabalhar com contexto estruturado enviado diretamente à API do modelo de IA, evitando a complexidade adicional de implementar mecanismos de busca semântica e bancos vetoriais.

- **Alternativas consideradas:** implementar RAG (Retrieval-Augmented Generation), utilizando recuperação de informações em uma base de conhecimento.

- **Impactos:** o backend será responsável por selecionar e organizar as informações relevantes antes de enviá-las ao modelo. A arquitetura poderá evoluir para RAG caso o volume e a complexidade da base de conhecimento justifiquem essa mudança.

- **Status:** adotada para a versão 1.0.

### Decisão 010 — Integração com Google Calendar

- **Decisão:** utilizar a API do Google Calendar para consultar a agenda do artista e registrar eventos confirmados.

- **Contexto:** o ArtistFlow precisa permitir que o artista visualize seus compromissos e identifique possíveis conflitos de horário durante a análise de solicitações.

- **Justificativa:** integrar uma agenda externa permite aproveitar uma ferramenta consolidada, evitando a necessidade de desenvolver inicialmente um sistema completo de calendário independente.

- **Alternativas consideradas:** desenvolver um calendário próprio sem integração externa ou utilizar outros serviços de agenda.

- **Impactos:** o backend será responsável pela comunicação com o Google Calendar. Falhas temporárias na integração não deverão impedir o recebimento de solicitações. A criação de compromissos dependerá da confirmação explícita do artista.

- **Status:** adotada.

### Decisão 011 — Utilização do PostgreSQL no Controle de Tarefas Assíncronas

- **Decisão:** utilizar inicialmente o PostgreSQL para persistir e controlar tarefas de processamento assíncrono, sem adicionar ferramentas externas de mensageria na versão 1.0.

- **Contexto:** o ArtistFlow precisa processar mensagens recebidas pelo WhatsApp em segundo plano, controlar tarefas pendentes e permitir a recuperação de operações após reinicializações.

- **Justificativa:** utilizar uma infraestrutura já necessária ao sistema reduz a complexidade operacional e evita adicionar dependências antes de existir uma necessidade concreta.

- **Alternativas consideradas:** utilizar ferramentas especializadas de mensageria, como RabbitMQ ou Apache Kafka.

- **Impactos:** o backend deverá implementar o controle de estados, concorrência, retentativas e recuperação de tarefas. A arquitetura poderá incorporar uma ferramenta especializada caso o volume de processamento justifique essa evolução.

- **Status:** adotada inicialmente para a versão 1.0.

### Decisão 012 — Transferência de Atendimento entre IA e Artista

- **Decisão:** implementar um mecanismo explícito para suspender e retomar a atuação da IA em cada conversa individualmente.

- **Contexto:** o artista precisa assumir manualmente conversas que exigem sua participação, sem interromper o funcionamento do agente nas demais conversas.

- **Justificativa:** a transferência individual de atendimento preserva o controle do artista e permite que a automação continue funcionando de forma independente para outros clientes.

- **Alternativas consideradas:** suspender globalmente o agente de IA sempre que o artista iniciar um atendimento manual ou permitir que IA e artista respondam simultaneamente.

- **Impactos:** cada conversa terá seu próprio estado de atendimento. Ao assumir uma conversa, a IA será suspensa imediatamente naquele atendimento. O artista poderá retomá-la manualmente, preservando o histórico e as informações já coletadas. O sistema também registrará quem realizou a transferência e quando ela ocorreu.

- **Status:** adotada.

### Decisão 013 — Segurança e Autenticação

- **Decisão:** implementar autenticação de usuários, armazenamento seguro de senhas e controle de acesso às funcionalidades administrativas do ArtistFlow.

- **Contexto:** a plataforma armazenará informações de clientes, solicitações, eventos e dados administrativos do artista, exigindo proteção contra acessos não autorizados.

- **Justificativa:** restringir o acesso aos dados e às operações do sistema reduz riscos de exposição de informações e alterações indevidas.

- **Alternativas consideradas:** permitir acesso à plataforma sem autenticação ou armazenar senhas em formato legível.

- **Impactos:** as senhas deverão ser armazenadas utilizando algoritmos apropriados de hash. O acesso às funcionalidades administrativas dependerá de autenticação e autorização.

- **Status:** adotada.

### Decisão 014 — Proteção e Retenção de Dados

- **Decisão:** implementar medidas de proteção, controle de acesso e gerenciamento do ciclo de vida dos dados pessoais armazenados pelo ArtistFlow.

- **Contexto:** o sistema armazenará dados pessoais de clientes e históricos de conversas, tornando necessário estabelecer critérios para tratamento, conservação e exclusão dessas informações.

- **Justificativa:** adotar práticas alinhadas à Lei Geral de Proteção de Dados (LGPD) reduz riscos relacionados ao tratamento inadequado de informações pessoais e estabelece critérios para sua utilização.

- **Alternativas consideradas:** manter todos os dados indefinidamente, sem critérios de retenção ou procedimentos de exclusão.

- **Impactos:** deverão ser definidos procedimentos de retenção, exclusão ou anonimização quando aplicáveis. A conclusão de uma solicitação não provocará exclusão automática dos dados. Também deverão ser considerados os dados mantidos em backups e integrações externas.

- **Status:** adotada como diretriz para a versão 1.0.

