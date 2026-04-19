import pandas as pd
from sklearn.linear_model import LogisticRegression
from sklearn.pipeline import Pipeline
from sklearn.preprocessing import StandardScaler
import joblib
import os

DATA_PATH = os.path.join(os.path.dirname(__file__), "data", "titanic.csv")
MODEL_PATH = os.path.join(os.path.dirname(__file__), "model", "model.joblib")

FEATURES = ["Pclass", "Sex", "Age", "SibSp", "Parch", "Fare", "Embarked_Q", "Embarked_S"]


def load_and_prepare(path: str) -> tuple:
    df = pd.read_csv(path)
    df = df.dropna(subset=["Age", "Embarked"])

    df["Sex"] = df["Sex"].map({"male": 1, "female": 0})
    embarked_dummies = pd.get_dummies(df["Embarked"], prefix="Embarked", drop_first=True)
    df = pd.concat([df, embarked_dummies], axis=1)

    # Ensure both dummy columns exist even if only one value was in the data
    for col in ["Embarked_Q", "Embarked_S"]:
        if col not in df.columns:
            df[col] = 0

    X = df[FEATURES]
    y = df["Survived"]
    return X, y


def main():
    print(f"Loading data from {DATA_PATH}...")
    X, y = load_and_prepare(DATA_PATH)

    print(f"Training on {len(X)} samples with features: {FEATURES}")
    pipeline = Pipeline([
        ("scaler", StandardScaler()),
        ("clf", LogisticRegression(max_iter=1000, C=1.0, random_state=42)),
    ])
    pipeline.fit(X, y)

    os.makedirs(os.path.dirname(MODEL_PATH), exist_ok=True)
    joblib.dump(pipeline, MODEL_PATH)
    print(f"Model saved to {MODEL_PATH}")

    score = pipeline.score(X, y)
    print(f"Training accuracy: {score:.4f}")


if __name__ == "__main__":
    main()
