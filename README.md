# NeuroQuest Brasil — API REST (Back-end Spring Boot)

**Projeto Integrador 2026/2 — Faculdade SENAI FATESG**  
**Abordagem:** Museu Gamificado | **Eixo Temático:** Inteligência Artificial  
**Integrantes:** Vitor Inácio Prudente e Guilherme Costa

---

## 1. Visão Geral
Esta API RESTful em **Spring Boot 3 (Java 17)** registra e consulta as interações dos visitantes no jogo educativo **NeuroQuest Brasil** (as 5 eras históricas da Inteligência Artificial + a 6ª sala especial do Brasil), fornecendo dados estruturados para **Learning Analytics**.

---

## 2. Como Executar o Projeto

### Pré-requisitos
- **Java JDK 17+** instalado
- **Maven 3.8+** (ou utilize sua IDE: IntelliJ IDEA, VS Code ou Eclipse)

### Passos para iniciar
1. Extraia o arquivo `neuroquest-backend.zip`.
2. Abra o terminal na pasta `neuroquest-backend` e execute:
   ```bash
   mvn spring-boot:run
   ```
3. A API estará disponível em: `http://localhost:8080`
4. Console visual do banco H2: `http://localhost:8080/h2-console`
    - **JDBC URL:** `jdbc:h2:mem:neuroquestdb`
    - **User Name:** `sa` | **Password:** *(em branco)*

---

## 3. Endpoints Disponíveis

| Método | Endpoint | Descrição | Status HTTP |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/v1/interacoes` | Grava uma nova interação do jogador no banco | `201 Created` / `400 Bad Request` |
| `GET` | `/api/v1/interacoes` | Lista todas as interações registradas | `200 OK` |
| `GET` | `/api/v1/interacoes/{id}` | Busca uma interação específica pelo UUID | `200 OK` / `404 Not Found` |
| `GET` | `/api/v1/interacoes/sessao/{sessaoId}` | Lista a linha do tempo de ações de uma sessão | `200 OK` |
| `GET` | `/api/v1/interacoes/analytics/resumo` | Retorna métricas agregadas para Analytics | `200 OK` |

---

## 4. Exemplo de Payload JSON (`POST /api/v1/interacoes`)

```json
{
  "sessaoId": "SES-9F2A1C",
  "periodoHistorico": 1,
  "eixoTematico": "INTELIGENCIA_ARTIFICIAL",
  "abordagem": "MUSEU_GAMIFICADO",
  "tipoEvento": "CONCLUIU_MINIGAME_PORTA",
  "acertou": true,
  "pontuacaoAtual": 150,
  "detalhes": {
    "sala": "Primórdios da Lógica",
    "xp": 150
  },
  "dataHora": "2026-12-01T14:55:00.000Z"
}
```

---

## 5. Como Executar os Testes Unitários (JUnit 5)
```bash
.\mvnw test
```
