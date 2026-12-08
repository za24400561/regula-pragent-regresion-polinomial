# Villalobos Alvarado Alma Belen

# Agente de Regresión Polinomial (PRAgent)

Agente en JADE que ajusta modelos polinomiales por mínimos cuadrados y los aplica a un caso de estudio de eficiencia operacional: **Tamaño de Lote (X) vs. Eficiencia de Máquina (Y)**.

## ¿Qué hace?

1. Toma los datos (x, y) del caso de estudio.
2. Ajusta modelos de grado 1, 2 y 3 resolviendo la ecuación normal:

   β̂ = (XᵀX)⁻¹ Xᵀy

   El sistema (XᵀX)β = Xᵀy se arma con las sumas de xⁱ⁺ʲ y se resuelve por eliminación gaussiana con pivoteo.
3. Para cada modelo reporta la ecuación, R², R² ajustado, el estadístico F y el p-value de la prueba F global.
4. Predice la eficiencia para un lote nuevo (por defecto X = 65) con el modelo cúbico.
5. Calcula los residuos del modelo cúbico y su promedio (debe ser ≈ 0).

## Datos del caso de estudio

| Observación | Tamaño de lote (X) | Eficiencia (Y, %) |
|:-:|:-:|:-:|
| 1 | 25 | 60 |
| 2 | 40 | 68 |
| 3 | 55 | 74 |
| 4 | 65 | 78 |
| 5 | 80 | 88 |
| 6 | 100 | 95 |
| 7 | 115 | 96 |

> Los modelos son válidos solo para X en [25, 115]. Fuera de ese rango las predicciones no son confiables, y el agente muestra un aviso si se pide una.

## Cómo ejecutarlo

Se necesita un JDK (con `javac`) y `jade.jar` en la misma carpeta que `PRAgent.java`.

Compilar:

```
javac -cp jade.jar PRAgent.java
```

Ejecutar en Windows:

```
java -cp "jade.jar;." jade.Boot -agents pr:PRAgent
```

Ejecutar en Linux o macOS:

```
java -cp "jade.jar:." jade.Boot -agents pr:PRAgent
```

JADE sigue abierto al terminar; se cierra con `Ctrl + C`.

## Resultados

| Grado | Ecuación | R² | R² ajustado | F | p-value |
|:-:|---|:-:|:-:|:-:|:-:|
| 1 | Y = 50.939954 + 0.421709X | 0.9745 | 0.9694 | 190.99 | 0.000036 |
| 2 | Y = 43.677775 + 0.672438X − 0.001778X² | 0.9868 | 0.9801 | 149.12 | 0.000175 |
| 3 | Y = 57.845804 − 0.134799X + 0.011315X² − 0.000063X³ | 0.9948 | 0.9896 | 190.41 | 0.000640 |

El modelo cúbico tiene el mayor R² ajustado, por lo que se usa para la predicción.

**Predicción (modelo de grado 3):** para un lote X = 65, la eficiencia estimada es **79.61 %**.

**Residuos (modelo de grado 3):**

| X | Y | Ŷ | Residuo |
|:-:|:-:|:-:|:-:|
| 25 | 60 | 60.564 | −0.5645 |
| 40 | 68 | 66.530 | 1.4697 |
| 55 | 74 | 74.190 | −0.1895 |
| 65 | 78 | 79.607 | −1.6070 |
| 80 | 88 | 87.256 | 0.7438 |
| 100 | 95 | 94.582 | 0.4177 |
| 115 | 96 | 96.270 | −0.2702 |

Promedio de residuos ≈ 0.

Captura de la ejecución:

![Resultado de la ejecución](resultado.png)

## Archivos

- `PRAgent.java`: código del agente.
- `README.md`: este documento.
- `resultado.png`: captura de la salida del agente.

## Limitaciones

- Con solo 7 observaciones, un modelo cúbico (4 parámetros) deja pocos grados de libertad, así que conviene interpretarlo con cautela.
- El agente no genera gráficas ni pruebas formales de normalidad u homocedasticidad de los residuos.
- Solo maneja una variable independiente (no es regresión múltiple).

<img width="921" height="1032" alt="image" src="https://github.com/user-attachments/assets/233ac884-1f09-436e-8751-3272b066720e" />
