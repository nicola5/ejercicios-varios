# Métodos numéricos

`EliminacionGauss` resuelve sistemas de ecuaciones lineales por **eliminación de
Gauss** con pivoteo parcial. El ejercicio original estaba en C++.

## Uso

Requiere Maven y un JDK 8 o superior.

```
mvn test
java -cp target/classes metodos.EliminacionGauss
```

El programa pide la cantidad de ecuaciones y la matriz aumentada. Por ejemplo, para
`2x + y = 5` y `x - y = 1`:

```
2
2 1 5
1 -1 1
```

Resultado: `x1 = 2.000000`, `x2 = 1.000000`.

## Contexto

Curso de Métodos Numéricos, semestre 5, Ingeniería de Sistemas.
