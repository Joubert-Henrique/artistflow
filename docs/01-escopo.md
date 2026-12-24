# ARTISTFLOW
## Documento de Escopo — Versão 1.0

**Status:** Aprovado para planejamento  
**Versão:** 1.0  
**Tipo:** Documento de requisitos do projeto

---

## 1. Objetivo do Projeto

O ArtistFlow é um sistema inteligente de atendimento e gestão de contratações para artistas musicais.

A plataforma tem como objetivo automatizar o atendimento inicial de potenciais contratantes pelo WhatsApp, organizar solicitações de apresentações, gerenciar clientes e eventos e facilitar a administração da agenda do artista.

O sistema utilizará inteligência artificial para interpretar mensagens, coletar informações e conduzir conversas de maneira natural, respeitando regras comerciais e operacionais definidas pelo artista.

## 2. Escopo Funcional

O ArtistFlow 1.0 será composto por dois ambientes principais: atendimento pelo WhatsApp e plataforma web de gerenciamento.

### 2.1 Atendimento pelo WhatsApp

- Atendimento automatizado utilizando inteligência artificial.
- Interpretação de mensagens em linguagem natural.
- Identificação de clientes pelo número de telefone.
- Identificação de clientes recorrentes.
- Coleta progressiva de informações sobre eventos.
- Registro de novas solicitações.
- Recuperação do histórico de atendimentos anteriores.
- Identificação de informações pendentes.
- Registro de informações adicionais fornecidas pelo cliente.
- Encaminhamento de dúvidas que dependam de confirmação do artista.
- Notificação do artista sobre novas solicitações.

### 2.2 Plataforma Web

- Dashboard com indicadores de atendimento.
- Gestão de clientes.
- Gestão de solicitações.
- Gestão de eventos.
- Consulta ao histórico de conversas.
- Calendário integrado ao Google Calendar.
- Visualização de possíveis conflitos na agenda.
- Configuração do agente de inteligência artificial.
- Cadastro e atualização do perfil profissional do artista.
- Controle manual dos atendimentos.
- Autenticação e controle de acesso.

### 2.3 Gestão de Eventos

- Registro de apresentações confirmadas.
- Cadastro de eventos diretamente pelo artista.
- Associação de eventos às solicitações de origem, quando aplicável.
- Consulta de compromissos.
- Cancelamento de eventos preservando seu histórico.

### 2.4 Inteligência Artificial

- Interpretação de mensagens.
- Extração automática de informações.
- Identificação de correções e informações contraditórias.
- Interpretação de datas relativas.
- Condução adaptativa das conversas.
- Geração de resumos das solicitações.
- Utilização das informações cadastradas no perfil do artista.
- Identificação de perguntas sem resposta conhecida.
- Sugestão de atualização do conhecimento do agente, mediante aprovação do artista.

## 3. Regras de Negócio

### 3.1 Clientes e Solicitações

- Um cliente poderá possuir várias solicitações.
- Cada solicitação representará uma oportunidade independente de contratação.
- O telefone será utilizado para identificar clientes recorrentes.
- Quando um cliente retornar, o sistema deverá recuperar seu cadastro e histórico.
- Se houver solicitações em andamento, a IA deverá identificar a situação e perguntar qual delas o cliente deseja continuar.
- Quando houver várias solicitações em andamento, o agente deverá apresentar um resumo de cada uma.
- A alteração do telefone exigirá confirmação de identidade.

### 3.2 Coleta de Informações

- A IA deverá aproveitar todas as informações fornecidas espontaneamente pelo cliente.
- O agente deverá fazer uma pergunta por vez.
- Informações já fornecidas não deverão ser solicitadas novamente sem necessidade.
- Correções explícitas e inequívocas deverão atualizar os dados anteriores.
- Informações ambíguas deverão ser esclarecidas antes de sua atualização.
- Datas passadas deverão ser identificadas e corrigidas durante o atendimento.
- Expressões temporais deverão ser interpretadas utilizando a data atual como referência.
- O endereço completo e as informações adicionais serão complementares, não impedindo o encaminhamento da solicitação.
- Horários exatos, aproximados, períodos do dia e horários não definidos deverão ser aceitos.

### 3.3 Limites da Inteligência Artificial

- A IA não poderá negociar valores.
- Não poderá oferecer descontos ou condições comerciais.
- Não poderá confirmar contratações.
- Não poderá aceitar ou recusar eventos.
- Não poderá informar disponibilidade ao cliente.
- Não poderá inventar informações sobre o artista.
- Dúvidas sem resposta conhecida deverão ser encaminhadas ao artista.
- Alterações no conhecimento oficial dependerão de aprovação do artista.

### 3.4 Agenda e Eventos

- Toda solicitação deverá ser registrada, mesmo quando houver possível conflito na agenda.
- O resultado da consulta ao Google Calendar será apresentado exclusivamente ao artista.
- Falhas temporárias na integração não deverão impedir o registro da solicitação.
- Somente o artista poderá autorizar a criação de eventos confirmados.
- Antes da criação, o sistema deverá apresentar um resumo para confirmação explícita.
- Eventos existentes não poderão ser sobrescritos automaticamente.
- Eventos cancelados deverão permanecer registrados.

### 3.5 Controle de Atendimento

- O artista poderá assumir uma conversa por meio de um botão na plataforma.
- A IA será suspensa imediatamente naquela conversa.
- As demais conversas continuarão funcionando normalmente.
- O artista poderá devolver o atendimento à IA com um único clique.
- A IA deverá recuperar o histórico e os dados estruturados ao retomar o atendimento.
- Todas as transferências deverão ser registradas.

### 3.6 Histórico e Privacidade

- As mensagens deverão ser armazenadas cronologicamente.
- O artista poderá consultar históricos anteriores, respeitando as regras de retenção.
- A conclusão de uma solicitação não implicará exclusão automática dos dados.
- O sistema deverá permitir exclusão ou anonimização quando aplicável, conforme a LGPD.

## 4. Fluxos Operacionais

### 4.1 Atendimento de um novo cliente

1. Cliente inicia uma conversa pelo WhatsApp.
2. WhatsApp envia uma notificação ao ArtistFlow.
3. Backend identifica o número do remetente.
4. Sistema verifica se o cliente já possui cadastro.
5. Se necessário, cria um novo cadastro.
6. A IA interpreta a mensagem e identifica as informações fornecidas.
7. O agente conduz a coleta progressivamente.
8. As informações são registradas na solicitação.
9. O backend consulta o Google Calendar.
10. Ao concluir a coleta possível, o sistema registra a solicitação.
11. O artista recebe uma notificação com o resumo.
12. O cliente é informado de que suas informações foram encaminhadas ao artista.

### 4.2 Retorno de um cliente existente

1. Cliente entra em contato pelo mesmo número.
2. Sistema recupera seu cadastro e histórico.
3. Verifica se existem solicitações em andamento.
4. Se houver uma solicitação, pergunta se deseja continuá-la ou iniciar outra.
5. Se houver várias, apresenta um resumo de cada uma.
6. Conforme a escolha, recupera o contexto anterior ou cria uma nova solicitação.

### 4.3 Atendimento manual pelo artista

1. Artista acessa a solicitação na plataforma.
2. Clica em ASSUMIR ATENDIMENTO.
3. Backend suspende a IA naquela conversa.
4. Artista conduz a negociação diretamente pelo WhatsApp.
5. As mensagens continuam sendo registradas.
6. Ao finalizar, artista clica em RETOMAR COM IA, caso deseje devolver o atendimento.
7. IA recupera o histórico e continua a conversa.

### 4.4 Registro de evento pelo artista

1. Artista inicia uma interação administrativa pelo WhatsApp.
2. Sistema identifica o número autorizado.
3. Agente coleta ou recupera os dados do evento.
4. Backend consulta o Google Calendar.
5. Agente apresenta um resumo ao artista.
6. Artista confirma explicitamente o registro.
7. Backend cria o evento no Google Calendar e atualiza o ArtistFlow.
8. Sistema confirma o registro ao artista.

### 4.5 Tratamento de dúvidas

1. Cliente faz uma pergunta que não pode ser respondida com as informações disponíveis.
2. IA informa que precisa confirmar com o artista.
3. Sistema registra a dúvida como PENDENTE.
4. Artista recebe uma notificação.
5. Artista fornece a resposta.
6. Sistema atualiza a dúvida para RESPONDIDA.
7. A resposta é preservada no histórico.

## 5. Funcionalidades Fora do Escopo — Versão 1.0

As funcionalidades abaixo não serão desenvolvidas na primeira versão do ArtistFlow.

### 5.1 Gestão Financeira

- Controle de receitas e despesas.
- Gestão de fluxo de caixa.
- Relatórios financeiros.
- Controle de pagamentos recebidos.

### 5.2 Gestão Comercial Avançada

- Negociação automática de valores.
- Precificação inteligente.
- Aplicação automática de descontos.
- Geração e assinatura de contratos.

### 5.3 Expansão da Plataforma

- Suporte a múltiplos artistas independentes.
- Gestão de equipes e representantes.
- Aplicativo mobile próprio.
- Comercialização da plataforma como SaaS.

### 5.4 Inteligência Artificial Avançada

- Treinamento de modelos próprios.
- Implementação de base de conhecimento RAG.
- Aprendizado autônomo sem aprovação do artista.

### 5.5 Outras Funcionalidades

- Emissão de notas fiscais.
- Gestão de pagamentos e cobranças.
- Integrações adicionais não previstas no escopo inicial.

**Observação:** essas funcionalidades poderão ser avaliadas em versões futuras, conforme as necessidades identificadas durante o uso do ArtistFlow.

## 6. Premissas e Restrições

### 6.1 Premissas

- O artista utilizará um número de WhatsApp Business para os atendimentos.
- A integração com o WhatsApp utilizará a plataforma oficial disponibilizada pela Meta.
- O artista possuirá uma conta Google com acesso ao Google Calendar.
- O artista será responsável por manter atualizado seu perfil profissional.
- O artista será responsável pelas decisões comerciais e confirmações de contratação.
- O sistema utilizará um serviço externo de inteligência artificial.
- O backend será responsável por centralizar as regras de negócio e os dados oficiais.

### 6.2 Restrições Técnicas

- O funcionamento das integrações dependerá da disponibilidade dos serviços externos.
- O envio e recebimento de mensagens dependerá das regras e limitações da plataforma WhatsApp Business.
- O acesso ao Google Calendar dependerá de autorização concedida pelo artista.
- O processamento da inteligência artificial dependerá da disponibilidade e das condições de uso da API contratada.
- O sistema deverá controlar falhas de comunicação e evitar perda de informações.
- A plataforma deverá proteger dados pessoais e respeitar a legislação aplicável, especialmente a LGPD.

### 6.3 Restrições de Escopo

- A primeira versão atenderá um único artista.
- O desenvolvimento priorizará uma aplicação monolítica modular.
- A plataforma será inicialmente disponibilizada como aplicação web.
- Não haverá negociação comercial automatizada.
- Não haverá confirmação automática de contratações.
- A expansão para múltiplos artistas dependerá de uma versão futura.

## 7. Critérios de Aceitação

O ArtistFlow 1.0 será considerado funcional quando atender aos seguintes critérios:

### 7.1 Atendimento e Clientes

- O sistema deverá receber mensagens pelo WhatsApp.
- Deverá identificar clientes pelo número de telefone.
- Deverá reutilizar cadastros existentes quando identificar clientes recorrentes.
- Deverá permitir múltiplas solicitações associadas ao mesmo cliente.
- Deverá recuperar o histórico de solicitações anteriores.

### 7.2 Coleta de Informações

- A IA deverá identificar informações fornecidas espontaneamente.
- Deverá evitar perguntas repetidas quando os dados já estiverem disponíveis.
- Deverá identificar informações contraditórias e solicitar esclarecimentos quando necessário.
- Deverá interpretar datas relativas corretamente.
- Deverá permitir horários aproximados e períodos do dia.
- Deverá registrar informações adicionais relevantes.
- Deverá permitir encaminhar solicitações mesmo com dados complementares pendentes.

### 7.3 Gestão de Solicitações

- Toda solicitação deverá estar associada a um cliente.
- Novas solicitações deverão iniciar com status NOVA.
- O artista deverá conseguir alterar o status para EM_ANDAMENTO.
- Solicitações concluídas deverão possuir resultado comercial.
- O sistema deverá permitir distinguir solicitações contratadas e não contratadas.

### 7.4 Inteligência Artificial

- A IA deverá respeitar as configurações do agente.
- Deverá utilizar as informações cadastradas no perfil do artista.
- Não deverá negociar valores ou confirmar contratações.
- Não deverá inventar informações.
- Deverá registrar dúvidas que dependam de confirmação do artista.
- Deverá recuperar o contexto ao retomar um atendimento.

### 7.5 Agenda e Eventos

- O sistema deverá consultar o Google Calendar.
- Deverá identificar possíveis conflitos.
- Conflitos não deverão impedir o registro de solicitações.
- Deverá permitir registrar eventos mediante confirmação explícita do artista.
- Deverá preservar eventos cancelados no histórico.

### 7.6 Confiabilidade

- Mensagens duplicadas recebidas não deverão gerar registros duplicados.
- Tarefas pendentes deverão ser recuperáveis após reinicializações.
- Falhas temporárias de envio deverão permitir novas tentativas.
- Falhas persistentes deverão gerar notificações ao artista.
- Mensagens da mesma conversa deverão respeitar a ordem de processamento.

### 7.7 Plataforma Web

- O artista deverá conseguir acessar a plataforma mediante autenticação.
- Deverá visualizar solicitações e seus respectivos status.
- Deverá consultar clientes e históricos.
- Deverá visualizar eventos e possíveis conflitos.
- Deverá assumir e devolver atendimentos à IA.
- Deverá configurar o agente pela interface.

### 7.8 Privacidade

- O sistema deverá restringir o acesso aos dados.
- Deverá implementar mecanismos de exclusão ou anonimização quando aplicáveis.
- Deverá respeitar a política de retenção de dados definida para o projeto.