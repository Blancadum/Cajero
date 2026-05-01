# Preguntas de Evaluación - Proyecto Cajero

Este documento contiene preguntas para evaluar la comprensión de **Encapsulación**, **Abstracción** y **Métodos Controlados** usando el proyecto Cajero.

---

## 📚 NIVEL 1: CONCEPTOS BÁSICOS

### Pregunta 1.1 - Atributos Privados
**Pregunta:**
¿Qué ocurriría si intentas ejecutar el siguiente código en Main.java?

```java
Cuenta c = new Cuenta("Juan", 1000);
c.saldo = 500;  // Intentar cambiar saldo directamente
System.out.println(c.saldo);
```

**Opciones:**
- A) Imprime 500 (el saldo cambió exitosamente)
- B) Error de compilación: "saldo has private access in Cuenta"
- C) Imprime 1000 (el saldo no cambió)
- D) Excepción en tiempo de ejecución

**Respuesta correcta:** B

**Explicación:**
Los atributos `private` en la clase Cuenta bloquean el acceso directo desde otras clases. El compilador rechaza cualquier intento de acceder a `saldo` directamente fuera de Cuenta. Esto es **Encapsulación**.

---

### Pregunta 1.2 - Getters (Lectura Segura)
**Pregunta:**
¿Cuál es la diferencia FUNDAMENTAL entre acceder a datos mediante getters vs. acceso directo?

```java
// Opción A:
double saldo = cuenta.getSaldo();

// Opción B (si fuera posible):
double saldo = cuenta.saldo;
```

**Respuesta esperada:**
El getter (Opción A) es un método que **SOLO LEE** el dato. El compilador controla que solo la clase Cuenta puede modificar `saldo`. Con acceso directo (Opción B), cualquiera podría cambiar el saldo sin validación.

**Criterio de evaluación:**
- ✅ Excelente: Menciona que getters = lectura sin cambio de datos
- ✅ Bueno: Explica que getters son más seguros
- ❌ Incorrecto: Dice que getters modifican datos o que son lo mismo

---

### Pregunta 1.3 - ¿Por qué private?
**Pregunta:**
Si tienes esta clase sin encapsulación:

```java
public class CuentaMala {
    public String titular;
    public double saldo;
}
```

¿Qué operación FRAUDULENTA podría hacer alguien en Main.java?

**Respuesta esperada:**
Cualquiera de estas:
- `cuenta.saldo = -999999;` (saldo negativo)
- `cuenta.saldo = 0;` (perder dinero)
- `cuenta.titular = null;` (sin propietario)
- `cuenta.saldo = Double.POSITIVE_INFINITY;` (dinero infinito)

**Criterio:**
- ✅ Excelente: Da 2+ ejemplos concretos
- ✅ Bueno: Da 1 ejemplo claro
- ❌ Incorrecto: No entiende por qué es peligroso

---

## 🔒 NIVEL 2: ENCAPSULACIÓN vs CONTROL

### Pregunta 2.1 - Setter Peligroso
**Pregunta:**
Si Cuenta tuviera un método setter así:

```java
public void setSaldo(double nuevoSaldo) {
    this.saldo = nuevoSaldo;  // Sin validación
}
```

¿Por qué esto es diferente a `sacarDinero()`?

**Respuesta esperada:**
- `setSaldo()` cambia el saldo **directamente sin preguntar nada**. Puede establecer valores ilegales.
- `sacarDinero()` **VALIDA primero**: ¿cantidad positiva? ¿Tengo dinero? Solo si ambas son verdad, modifica.

El setter es un "cambio ciego", el método controlado es un "cambio inteligente".

**Criterio:**
- ✅ Excelente: Explica validación + diferencia de seguridad
- ✅ Bueno: Menciona que sacarDinero valida y setSaldo no
- ❌ Incorrecto: Dice que son iguales o no entiende la diferencia

---

### Pregunta 2.2 - Análisis de sacarDinero()
**Pregunta:**
Lee este código:

```java
public void sacarDinero(double cantidad) {
    if (cantidad <= 0) {
        System.out.println("❌ ERROR: No puedes sacar cantidad negativa o cero");
        return;
    }

    if (cantidad > saldo) {
        System.out.println("❌ ERROR: No tienes suficiente dinero");
        return;
    }

    saldo = saldo - cantidad;
    System.out.println("✅ ÉXITO");
}
```

¿Cuántas validaciones tiene? ¿Cuál es el propósito de cada una?

**Respuesta esperada:**
- **2 validaciones:**
  1. `cantidad <= 0`: Evita cantidades negativas o cero (previene fraude)
  2. `cantidad > saldo`: Evita sobregiro (previene insolvencia)

- **Propósito:** Garantizar que el saldo NUNCA sea negativo y que solo se permitan operaciones válidas.

**Criterio:**
- ✅ Excelente: Identifica ambas validaciones + propósito de cada una
- ✅ Bueno: Identifica las 2 validaciones
- ❌ Incorrecto: Menciona menos de 2 o no entiende para qué sirven

---

### Pregunta 2.3 - Flujo de Control
**Pregunta:**
¿Qué ocurre exactamente cuando ejecutas esto?

```java
Cuenta c = new Cuenta("Ana", 500);
c.sacarDinero(-200);
System.out.println(c.getSaldo());
```

Describe paso a paso:

**Respuesta esperada:**
1. Se crea una cuenta con saldo 500
2. Se llama `sacarDinero(-200)`
3. El método valida: ¿-200 <= 0? **SÍ** → **RECHAZA y retorna**
4. El saldo NUNCA se modifica
5. `getSaldo()` devuelve **500** (el saldo original)

**Criterio:**
- ✅ Excelente: Explicación completa con validación y resultado
- ✅ Bueno: Entiende que se rechaza y saldo no cambia
- ❌ Incorrecto: Piensa que el saldo sería 700 o no se rechaza

---

## 🎯 NIVEL 3: APLICACIÓN Y RAZONAMIENTO

### Pregunta 3.1 - Comparación de Escenarios
**Pregunta:**
Compara estos dos escenarios:

**Escenario A - Encapsulado (como está):**
```java
Cuenta c = new Cuenta("Carlos", 1000);
c.sacarDinero(2000);  // Intenta sacar más de lo que tiene
```

**Escenario B - Sin Encapsulación (si fuera público):**
```java
Cuenta c = new Cuenta("Carlos", 1000);
c.saldo = -1000;  // Intenta poner saldo negativo
```

¿Cuál es más peligroso para el banco? ¿Por qué?

**Respuesta esperada:**
Ambos son peligrosos, pero:
- Escenario B es **irrecuperable** (saldo ya es negativo, imposible de controlar)
- Escenario A es **prevenido** (el método bloquea antes de que ocurra)

Conclusión: Encapsulación **previene** el problema antes que ocurra.

---

### Pregunta 3.2 - Diseño de Nueva Funcionalidad
**Pregunta:**
Tienes que agregar un método para **transferir dinero** entre dos cuentas:

```java
public void transferirA(Cuenta destino, double cantidad) {
    // Tu implementación aquí
}
```

¿Qué validaciones MÍNIMAS debería tener?

**Respuesta esperada:**
- ¿La cantidad es positiva?
- ¿Tengo suficiente dinero en mi cuenta?
- ¿La cuenta destino es válida (no null)?
- (Opcional: ¿cantidad no es cero?)

Luego:
- Sacar dinero de esta cuenta
- Ingresar dinero en la cuenta destino

**Criterio:**
- ✅ Excelente: 3+ validaciones + pasos lógicos
- ✅ Bueno: 2+ validaciones + lógica correcta
- ❌ Incorrecto: Sin validaciones o lógica errónea

---

### Pregunta 3.3 - Identificar Peligros
**Pregunta:**
Mira este método problemático:

```java
public void procesarOperacion(String tipo, double cantidad) {
    if (tipo.equals("sacar")) {
        saldo = saldo - cantidad;  // ❌ Sin validar
    } else if (tipo.equals("ingresar")) {
        saldo = saldo + cantidad;  // ❌ Sin validar
    }
}
```

¿Cuáles son los 3 problemas principales?

**Respuesta esperada:**
1. **Sin validación de cantidad:** Acepta números negativos, cero, infinito, NaN
2. **Sin rango de validación:** Podría crear saldos negativos o imposibles
3. **Sin encapsulación de cambio:** El cambio de saldo ocurre "a ciegas" sin control

Solución: Usar `sacarDinero()` e `ingresarDinero()` que tienen validaciones.

---

## 🧠 NIVEL 4: CONCEPTOS PROFUNDOS

### Pregunta 4.1 - Abstracción vs Encapsulación
**Pregunta:**
¿Cuál es la diferencia entre Abstracción y Encapsulación? Usa ejemplos del proyecto Cajero.

**Respuesta esperada:**

**Encapsulación:**
- Proteger datos con `private`
- Usar getters para lectura segura
- Usar métodos controlados para cambios seguros
- Ejemplo: `saldo` es private, no puedes verlo sin `getSaldo()`

**Abstracción:**
- Ocultar **CÓMO** funciona, mostrar **QUÉ** hace
- Ejemplo: `getResumen()` devuelve "Juan García | 1000€" sin mostrar cómo se construye
- Ejemplo: `sacarDinero(100)` resta el dinero sin que tengas que saber los pasos internos

**Analogía:**
- Encapsulación = cerradura en la puerta (protección)
- Abstracción = interfaz simple de un cajero automático (simplicidad)

**Criterio:**
- ✅ Excelente: Explica ambas + diferencia clara + ejemplos
- ✅ Bueno: Entiende la diferencia con algún ejemplo
- ❌ Incorrecto: Las confunde o piensa que son lo mismo

---

### Pregunta 4.2 - getResumen() es Abstracción
**Pregunta:**
¿Por qué `getResumen()` es un ejemplo de **Abstracción**?

```java
public String getResumen() {
    return "Titular: " + titular + " | Saldo: " + saldo + "€";
}
```

**Respuesta esperada:**
Porque:
1. **Oculta la complejidad:** Main no necesita saber cómo formatear titular + separador + saldo
2. **Presenta interfaz simple:** Main solo hace `System.out.println(cuenta.getResumen())`
3. **Abstrae el "CÓMO":** El usuario ve un string bonito, no el proceso de concatenación
4. **Reutilizable:** Si cambias el formato, cambias 1 método, no 100 líneas de Main

Esto es **Abstracción**: usar métodos complejos mediante interfaces simples.

---

### Pregunta 4.3 - Caso Real: ¿Qué debería ser private?
**Pregunta:**
Para una clase `CuentaBancaria` con atributos: `titular`, `saldo`, `numeroCuenta`, `pin`, `fechaApertura`, `limiteCredito`.

¿Cuáles deberían ser `private`? ¿Por qué?

**Respuesta esperada:**

**Deben ser private:**
- `saldo` ← CRÍTICO (no puedo dejar que alguien lo cambie)
- `pin` ← CRÍTICO (es secreto, nadie puede saberlo)
- `limiteCredito` ← IMPORTANTE (no quiero que se cambie sin autorización)
- `numeroCuenta` ← INMUTABLE (no debe cambiar después de crear)

**Pueden ser public getters:**
- `getTitular()` ← Solo lectura, no hay riesgo
- `getNumeroCuenta()` ← Información que el cliente debe conocer
- `getFechaApertura()` ← Información histórica

**Criterio:**
- ✅ Excelente: Diferencia entre crítico vs. información y justifica
- ✅ Bueno: Identifica datos críticos que necesitan protección
- ❌ Incorrecto: Piensa que todo debe ser private o que nada lo debe ser

---

## 📋 RUBRICA DE EVALUACIÓN

### Puntuación Global

| Nivel | Preguntas | Criterio de Éxito |
|-------|-----------|------------------|
| **Básico** | 1.1-1.3 | Entiende private, getters y por qué son necesarios (60%+) |
| **Intermedio** | 2.1-2.3 | Diferencia setter vs método controlado, entiende validación (70%+) |
| **Avanzado** | 3.1-3.3 | Diseña soluciones, identifica problemas (75%+) |
| **Experto** | 4.1-4.3 | Explica abstracción, diseña arquitectura segura (80%+) |

### Escala de Calificación

- **80-100%:** Domina completamente encapsulación, abstracción y métodos controlados
- **60-79%:** Comprende conceptos pero puede confundir algunos detalles
- **40-59%:** Entiende lo básico pero se pierde en aplicaciones complejas
- **0-39%:** Confunde conceptos o no comprende el material

---

## 🎓 PREGUNTAS BONUS (Retos Adicionales)

### Bonus 1: Método Avanzado
**Pregunta:**
¿Cómo harías un método `consultarSaldo()` que devuelva el saldo SOLO si el usuario introduce el PIN correcto?

```java
public double consultarSaldo(String pinIngresado) {
    // Tu implementación
}
```

---

### Bonus 2: Serialización Segura
**Pregunta:**
¿Por qué es importante que `saldo` sea `private` cuando guardas una Cuenta en un archivo o base de datos?

---

### Bonus 3: Multihilo
**Pregunta:**
¿Qué problema ocurriría si dos personas intentan sacar dinero de la misma cuenta al mismo tiempo?

```java
// Thread 1:
cuenta.sacarDinero(600);

// Thread 2 (al mismo tiempo):
cuenta.sacarDinero(600);
```

¿Es suficiente que los métodos tengan validación?
