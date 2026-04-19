# Titanic Survival Predictor

A microservice application that predicts Titanic passenger survival using a logistic regression model. A Python/FastAPI service handles ML inference, and a Spring Boot service acts as a REST gateway.

## Architecture

```
Client → Spring Boot (8080) → Python FastAPI (8000)
```

- **python-service** — trains and serves a scikit-learn logistic regression model via FastAPI
- **springboot-service** — Spring Boot REST gateway that proxies prediction requests to the Python service

## Getting Started

### Prerequisites

- Docker & Docker Compose
- Python 3.11+ (for local training only)

### 1. Train the model

Before running the app, you need to train the model and generate `model/model.joblib`:

```bash
cd python-service
pip install -r requirements.txt
# Place titanic.csv in python-service/data/
python train.py
```

### 2. Run with Docker Compose

```bash
docker-compose up --build
```

The Spring Boot gateway will be available at `http://localhost:8080`.

## API

### Predict survival

**POST** `http://localhost:8080/predict`

```json
{
  "pclass": 3,
  "sex": "male",
  "age": 22.0,
  "sibsp": 1,
  "parch": 0,
  "fare": 7.25,
  "embarked": "S"
}
```

**Response:**

```json
{
  "survived": 0,
  "survival_probability": 0.1234,
  "died_probability": 0.8766
}
```

| Field | Description |
|---|---|
| `pclass` | Passenger class: 1, 2, or 3 |
| `sex` | `"male"` or `"female"` |
| `age` | Age in years |
| `sibsp` | Number of siblings/spouses aboard |
| `parch` | Number of parents/children aboard |
| `fare` | Ticket fare |
| `embarked` | Port of embarkation: `S` (Southampton), `C` (Cherbourg), `Q` (Queenstown) |

### Health check

**GET** `http://localhost:8080/health`

```json
{
  "status": "ok",
  "model_loaded": true
}
```

## Tech Stack

- Python 3.11, FastAPI, scikit-learn, pandas, joblib
- Java 17, Spring Boot 3.2
- Docker Compose
