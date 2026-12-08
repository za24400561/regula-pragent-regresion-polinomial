# 📈 Agente de Regresión Polinomial (PRAgent)

> Agente en **JADE** que ajusta un polinomio a un conjunto de datos usando **mínimos cuadrados**.

**Materia:** Simulación · **Escuela:** UA Zapopan
**Autora:** Alma Belén Villalobos Alvarado
**Evaluación:** Regularización (1.er / 2.º parcial)

---

## 🎯 ¿Qué hace?

El agente `PRAgent` recibe pares de datos `(x, y)` y un grado `n`, y encuentra el polinomio

```
y = b0 + b1·x + b2·x² + ... + bn·xⁿ
```

que mejor se ajusta a los datos. Después calcula qué tan bueno es el ajuste (R²) y hace una predicción para un valor nuevo de `x`.

## ⚙️ ¿Cómo funciona?

1. **Arma el sistema de ecuaciones normales** `(XᵀX)·b = Xᵀy` a partir de los datos.
2. **Lo resuelve** con eliminación de Gauss con pivoteo parcial.
3. **Evalúa el polinomio** con los coeficientes obtenidos.
4. **Calcula R²** para medir la calidad del ajuste.
5. **Predice** el valor de `y` para un `x` nuevo.

Todo corre dentro de un `OneShotBehaviour`: el agente se inicia, hace el cálculo, imprime los resultados y termina.

## 📊 Datos de ejemplo

| x | 1   | 2   | 3   | 4    | 5    | 6    | 7    | 8    |
|---|-----|-----|-----|------|------|------|------|------|
| y | 2.1 | 4.8 | 9.2 | 15.9 | 25.1 | 36.2 | 49.0 | 64.1 |

Grado del polinomio: **2**

## ✅ Resultado obtenido

```
Agente pr iniciado: Regresion Polinomial
Grado del polinomio: 2
Coeficientes:
  b0 = 1.592857
  b1 = -0.557143
  b2 = 1.047619
Ecuacion: y = 1.5929 - 0.5571x + 1.0476x^2
R^2 = 0.999953
Prediccion para x = 9.0 -> y = 81.4357
Agente pr finalizado.
```

Los datos siguen casi una parábola `y = x²`, por eso `b2 ≈ 1` y **R² ≈ 0.99995**.

## 🛠️ Requisitos

- Java JDK instalado
- [JADE 4.6.0](https://jade.tilab.com/) (`jade.jar`)

## ▶️ Cómo ejecutarlo

1. Descarga o clona este repositorio.
2. Copia `jade.jar` en la misma carpeta que `PRAgent.java`.
3. Abre una terminal en esa carpeta y compila:

```bash
javac -cp jade.jar PRAgent.java
```

4. Ejecuta:

**Windows**
```bash
java -cp "jade.jar;." jade.Boot -agents pr:PRAgent
```

**Linux / macOS**
```bash
java -cp "jade.jar:." jade.Boot -agents pr:PRAgent
```

5. Para detener JADE, pulsa `Ctrl + C`.

## 🔧 Personalización

En `PRAgent.java` puedes cambiar:

| Variable | Qué controla |
|----------|--------------|
| `x`, `y` | Los datos que se ajustan |
| `grado`  | El grado del polinomio |
| `xNuevo` | El valor para el que se hace la predicción |

## 📁 Contenido del repositorio

```
├── PRAgent.java   # Código del agente
└── README.md      # Este archivo
```

---

*Proyecto desarrollado para la materia de Simulación.*
<img width="1362" height="1128" alt="image" src="https://github.com/user-attachments/assets/b36666ed-de1c-4d98-87b2-c95359552c3b" />

