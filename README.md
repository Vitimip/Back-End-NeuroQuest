# NeuroQuest Brasil — API REST (Back-end Spring Boot)

**Projeto Integrador 2026/2 — Faculdade SENAI FATESG**  
**Empresa / Equipe:** TechVG | **Produto:** NeuroQuest Brasil  
**Abordagem:** Museu Gamificado | **Eixo Temático:** Inteligência Artificial  
**Integrantes:** Vitor Inácio Prudente e Guilherme Costa

---

## 1. Visão Geral
Esta API RESTful em **Spring Boot 3 (Java 17)** registra e consulta a telemetria das interações dos visitantes no jogo educativo **NeuroQuest Brasil** (5 eras históricas da Inteligência Artificial + 6ª sala especial sobre a IA no Brasil), persistindo os eventos em banco relacional para **Learning Analytics**.

---

## 2. Como Executar a API e o App

### 2.1. Pré-requisitos
- **Java JDK 17+** e **Maven 3.8+** (ou wrapper `./mvnw`)
- **Node.js 18+** e **npm** (para executar o front-end React Native / Expo)

### 2.2. Executando a API (Back-end)
1. Clone o repositório e acesse a pasta do projeto:
   ```bash
   git clone [https://github.com/Vitimip/Back-End-NeuroQuest.git](https://github.com/Vitimip/Back-End-NeuroQuest.git)
   cd Back-End-NeuroQuest
   ```
2. Inicie o servidor Spring Boot:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(No Windows PowerShell, utilize `.\mvnw.cmd spring-boot:run` ou `mvn spring-boot:run`.)*
3. Acesse os serviços locais:
   - **API Base URL:** `http://localhost:8080/api/v1/interacoes`
   - **Console Banco H2:** `http://localhost:8080/h2-console`
     - **JDBC URL:** `jdbc:h2:mem:neuroquestdb`
     - **User Name:** `sa` | **Password:** *(em branco)*

### 2.3. Executando o Jogo (Front-end React Native / Expo)
1. Na pasta do projeto front-end (`neuroquest-frontend`), instale as dependências:
   ```bash
   npm install
   ```
2. Verifique se a URL base da API em `src/services/TelemetryService.ts` aponta para `http://localhost:8080/api/v1/interacoes` (ou o IP local da máquina na rede Wi-Fi caso teste em smartphone físico).
3. Inicie a aplicação:
   ```bash
   npx expo start --web
   ```
   *(Ou pressione `a` / escaneie o QR Code no aplicativo **Expo Go** para rodar em dispositivos móveis.)*

---

## 3. Modelo de Dados (Analytics)

As interações são persistidas na tabela **`interacoes`** (entidade JPA `Interacao`), estruturada para rastrear sessão, fase/sala, tipo de ação e timestamp:

| Campo | Tipo (Java / SQL) | Obrigatório | Descrição |
| :--- | :--- | :---: | :--- |
| `id` | `UUID` (`PK`) | Sim | Identificador único gerado automaticamente pela API |
| `sessaoId` | `String` (`VARCHAR`) | Sim | Código identificador da sessão do visitante (ex.: `SES-9F2A1C`) |
| `periodoHistorico` | `Integer` (`INT`) | Sim | Número da sala/fase visitada (`1` a `5` Eras da IA, `6` IA no Brasil) |
| `eixoTematico` | `String` (`VARCHAR`) | Sim | Eixo curricular do museu (`INTELIGENCIA_ARTIFICIAL`) |
| `abordagem` | `String` (`VARCHAR`) | Sim | Modalidade pedagógica (`MUSEU_GAMIFICADO`) |
| `tipoEvento` | `String` (`VARCHAR`) | Sim | Ação executada (ex.: `ENTROU_SALA`, `RESPOSTA_MINIGAME`, `CONCLUIU_MINIGAME_PORTA`) |
| `acertou` | `Boolean` (`BOOLEAN`) | Não | Indica sucesso ou erro em desafios e perguntas (`true` / `false`) |
| `pontuacaoAtual` | `Integer` (`INT`) | Sim | Pontuação acumulada (`XP`) do jogador no momento do evento |
| `detalhes` | `String` (`TEXT / JSON`) | Não | Metadados contextuais da ação (nome da sala, alternativa escolhida, etc.) |
| `dataHora` | `LocalDateTime` (`TIMESTAMP`) | Sim | Data e hora exata do registro (preenchida automaticamente caso omitida) |

---

## 4. Endpoints da API REST

| Método | Endpoint | Descrição | Status HTTP |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/interacoes` | Valida e grava uma nova interação do visitante no banco | `201 Created` / `400 Bad Request` |
| `GET` | `/api/v1/interacoes` | Lista todas as interações registradas | `200 OK` |
| `GET` | `/api/v1/interacoes/{id}` | Busca uma interação específica pelo `UUID` | `200 OK` / `404 Not Found` |
| `GET` | `/api/v1/interacoes/sessao/{sessaoId}` | Retorna a linha do tempo de ações de uma sessão | `200 OK` |
| `GET` | `/api/v1/interacoes/analytics/resumo` | Retorna métricas agregadas de uso, acertos e salas | `200 OK` |

### Exemplos de Requisição e Resposta

**Requisição — `POST /api/v1/interacoes`**
```json
{
  "sessaoId": "SES-9F2A1C",
  "salaid": 1,
  "eixoTematico": "INTELIGENCIA_ARTIFICIAL",
  "abordagem": "MUSEU_GAMIFICADO",
  "tipoEvento": "CONCLUIU_MINIGAME_PORTA",
  "acertou": true,
  "pontuacaoAtual": 150,
  "detalhes": {
    "sala": "Primórdios da Lógica",
    "xp": 150
  },
  "dataHora": "2026-12-06T14:55:00.000Z"
}
```

**Resposta — `GET /api/v1/interacoes/analytics/resumo` (`200 OK`)**
```json
{
  "totalInteracoes": 42,
  "totalSessoesUnicas": 7,
  "taxaAcertoPercentual": 85.7,
  "pontuacaoMedia": 620.0
}
```

---

## 5. Como Executar os Testes Unitários (JUnit 5)
```bash
./mvnw test
```
