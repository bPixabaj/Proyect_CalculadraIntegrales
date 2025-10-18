# Calculadora de Derivadas e Integrales - Versión Completa

## Descripción

Aplicación de escritorio desarrollada en Java con interfaz gráfica (JForms) que permite calcular derivadas e integrales de funciones matemáticas tanto de forma simbólica como numérica.

## Características Completas

### ✅ Derivadas
- **Derivadas Simbólicas**: Calcula f'(x) de forma algebraica
- **Derivadas en un Punto**: Evalúa f'(a) y obtiene un valor numérico

### ✅ Integrales
- **Integrales Indefinidas**: Calcula ∫f(x)dx = F(x) + C
- **Integrales Definidas**: Calcula ∫[a,b]f(x)dx = F(b) - F(a) con resultado numérico

### ✅ Funcionalidades Generales
- Interfaz gráfica moderna e intuitiva
- Selección de variable de derivación/integración (x o y)
- Evaluador matemático completo que soporta expresiones complejas
- Soporte para funciones:
  - Polinomios (x^n)
  - Funciones trigonométricas (sin, cos, tan)
  - Función exponencial (e^x, exp(x))
  - Logaritmo natural (ln(x))
  - Operaciones aritméticas combinadas
- Arquitectura orientada a objetos con herencia y polimorfismo
- Validación de expresiones matemáticas

## Requisitos

- Java Development Kit (JDK) 8 o superior
- NetBeans IDE (opcional, para editar el proyecto)
- Apache Ant (para compilar desde línea de comandos)

## Estructura del Proyecto

```
CalculadoraDerivadasIntegrales/
├── src/
│   └── calculadora/
│       ├── ui/              → Interfaz gráfica (JForms)
│       │   ├── InterfazCalculadora.java (versión básica)
│       │   ├── InterfazCalculadora.form
│       │   └── InterfazCalculadoraMejorada.java (versión completa ⭐)
│       ├── logic/           → Lógica de operaciones
│       │   ├── Derivada.java
│       │   ├── DerivadaEnPunto.java ⭐ NUEVO
│       │   ├── Integral.java
│       │   └── IntegralDefinida.java ⭐ NUEVO
│       ├── model/           → Clases base
│       │   └── OperacionMatematica.java
│       ├── utils/           → Utilidades
│       │   ├── AnalizadorMatematico.java
│       │   └── Evaluador.java ⭐ NUEVO (evaluador numérico)
│       └── Main.java        → Punto de entrada (v2.0)
├── nbproject/               → Configuración NetBeans
├── build.xml                → Script de construcción Ant
├── manifest.mf              → Manifiesto del JAR
├── compilar.bat             → Script de compilación Windows
├── ejecutar.bat             → Script de ejecución Windows
└── limpiar.bat              → Script de limpieza Windows

```

## Cómo Compilar

### Usando NetBeans:
1. Abrir el proyecto en NetBeans
2. Click derecho en el proyecto → "Clean and Build"
3. El JAR se generará en `dist/CalculadoraDerivadasIntegrales.jar`

### Usando Ant (línea de comandos):
```bash
ant clean
ant compile
ant jar
```

## Cómo Ejecutar

### Desde NetBeans:
- Presionar F6 o click derecho → "Run"

### Desde línea de comandos:
```bash
ant run
```

### Ejecutar el JAR directamente:
```bash
java -jar dist/CalculadoraDerivadasIntegrales.jar
```

## Uso de la Aplicación

### Panel de Función
1. **Ingresar función**: Escribir la función matemática (ej: x^2)
2. **Seleccionar variable**: Elegir x o y del desplegable

### Panel de Parámetros
3. **Punto**: Para derivadas en un punto específico (ej: 3)
4. **Límites**: Para integrales definidas (ej: inferior=0, superior=2)

### Operaciones Disponibles
5. **Derivar (Simbólica)**: Calcula f'(x) algebraicamente
6. **Derivar en Punto**: Calcula f'(a) = valor numérico
7. **Integrar (Indefinida)**: Calcula ∫f(x)dx con constante + C
8. **Integrar (Definida)**: Calcula ∫[a,b]f(x)dx = resultado numérico

### Controles
9. **Limpiar**: Borra todos los campos
10. **Salir**: Cierra la aplicación
11. **Ayuda (?)**: Muestra sintaxis y ejemplos

## Ejemplos de Uso

### Ejemplo 1: Derivada Simbólica
```
Función: x^2
Variable: x
Operación: Derivar (Simbólica)

Resultado:
f'(x) = 2x
```

### Ejemplo 2: Derivada en un Punto
```
Función: x^2
Variable: x
Punto: 3
Operación: Derivar en Punto

Resultado:
f(3) = 9
f'(3) = 6
```

### Ejemplo 3: Integral Indefinida
```
Función: x^2
Variable: x
Operación: Integrar (Indefinida)

Resultado:
∫ x^2 dx = x^3/3 + C
```

### Ejemplo 4: Integral Definida
```
Función: x^2
Variable: x
Límite inferior: 0
Límite superior: 2
Operación: Integrar (Definida)

Resultado:
∫[0 a 2] x^2 dx = 2.666667
(Calcula automáticamente F(2) - F(0))
```

### Ejemplo 5: Polinomio Complejo
```
Función: 3x^2 + 2x - 1
Variable: x
Operación: Derivar (Simbólica)

Resultado:
f'(x) = 6x + 2
```

## Funciones Matemáticas Soportadas

- `x^2` → Potencia simple
- `3x^2 + 2x - 1` → Polinomio
- `sin(x)` → Seno
- `cos(x)` → Coseno
- `e^x` → Exponencial
- `ln(x)` → Logaritmo natural
- `1/x` → Inverso

## Arquitectura OOP

El proyecto implementa principios de programación orientada a objetos:

- **Abstracción**: Clase abstracta `OperacionMatematica`
- **Herencia**: `Derivada` e `Integral` heredan de `OperacionMatematica`
- **Polimorfismo**: Método `calcular()` implementado de forma diferente en cada clase
- **Encapsulación**: Métodos y atributos privados/protegidos

## Autor

Byron - Proyecto Académico

## Versión

**2.0 - Versión Completa** - Octubre 2025
- ✅ Derivadas simbólicas
- ✅ Derivadas en punto específico
- ✅ Integrales indefinidas
- ✅ Integrales definidas
- ✅ Evaluador matemático numérico
- ✅ Interfaz gráfica mejorada

1.0 - Versión Inicial (Derivadas e integrales simples)
