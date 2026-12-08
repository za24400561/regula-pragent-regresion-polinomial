#Villalobos Alvarado Alma Belen.

# Agente de Regresión Polinomial (PRAgent)

Agente en JADE que ajusta un polinomio a un conjunto de datos usando mínimos cuadrados.

## ¿Qué hace?

Toma datos (x, y) y un grado, calcula los coeficientes del polinomio, el R² y una predicción para un valor nuevo de x.

## Cómo ejecutarlo

Necesite Java y `jade.jar` en la misma carpeta que `PRAgent.java`.

Compilar:
javac -cp jade.jar PRAgent.java
java -cp "jade.jar;." jade.Boot -agents pr:PRAgent

## Resultado

```
Ecuacion: y = 1.5929 - 0.5571x + 1.0476x^2
R^2 = 0.999953
Prediccion para x = 9.0 -> y = 81.4357
```
<img width="1362" height="1128" alt="image" src="https://github.com/user-attachments/assets/b36666ed-de1c-4d98-87b2-c95359552c3b" />

