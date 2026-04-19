import os
import joblib
import pandas as pd
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel, Field

MODEL_PATH = os.path.join(os.path.dirname(__file__), "model", "model.joblib")

app = FastAPI(title="Titanic Survival Predictor", version="1.0.0")

pipeline = None
if os.path.exists(MODEL_PATH):
    pipeline = joblib.load(MODEL_PATH)
else:
    print(f"WARNING: Model not found at {MODEL_PATH}. Run train.py first.")

FEATURES = ["Pclass", "Sex", "Age", "SibSp", "Parch", "Fare", "Embarked_Q", "Embarked_S"]


class PassengerFeatures(BaseModel):
    pclass: int = Field(..., ge=1, le=3, description="Passenger class (1, 2, or 3)")
    sex: str = Field(..., pattern="^(male|female)$", description="Gender: 'male' or 'female'")
    age: float = Field(..., ge=0.0, description="Age in years")
    sibsp: int = Field(..., ge=0, description="Number of siblings/spouses aboard")
    parch: int = Field(..., ge=0, description="Number of parents/children aboard")
    fare: float = Field(..., ge=0.0, description="Ticket fare")
    embarked: str = Field(..., pattern="^[SCQ]$", description="Port of embarkation: S, C, or Q")


class PredictionResult(BaseModel):
    survived: int
    survival_probability: float
    died_probability: float


class HealthResult(BaseModel):
    status: str
    model_loaded: bool


def build_features(p: PassengerFeatures) -> pd.DataFrame:
    sex_encoded = 1 if p.sex == "male" else 0
    embarked_q = 1 if p.embarked == "Q" else 0
    embarked_s = 1 if p.embarked == "S" else 0
    data = {
        "Pclass": [p.pclass],
        "Sex": [sex_encoded],
        "Age": [p.age],
        "SibSp": [p.sibsp],
        "Parch": [p.parch],
        "Fare": [p.fare],
        "Embarked_Q": [embarked_q],
        "Embarked_S": [embarked_s],
    }
    return pd.DataFrame(data, columns=FEATURES)


@app.post("/predict", response_model=PredictionResult)
def predict(passenger: PassengerFeatures):
    if pipeline is None:
        raise HTTPException(status_code=503, detail="Model not loaded. Run train.py first.")
    X = build_features(passenger)
    proba = pipeline.predict_proba(X)[0]
    survived = int(pipeline.predict(X)[0])
    return PredictionResult(
        survived=survived,
        survival_probability=round(float(proba[1]), 4),
        died_probability=round(float(proba[0]), 4),
    )


@app.get("/health", response_model=HealthResult)
def health():
    return HealthResult(status="ok", model_loaded=pipeline is not None)
