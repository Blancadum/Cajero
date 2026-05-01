/**
 * ================================================
 * CLASE CUENTA - Representa una cuenta bancaria
 * ================================================
 *
 * ¿QUÉ ES?
 * --------
 * Una Cuenta es una cuenta bancaria personal.
 * Tiene un titular (quién es el dueño) y un saldo (cuánto dinero tiene).
 *
 * ¿PARA QUÉ SIRVE?
 * ----------------
 * - Guardar dinero de forma segura (en la bóveda)
 * - Permitir sacar y meter dinero (de forma controlada)
 * - Ver cuánto dinero tengo (sin poder tocarlo directamente)
 * - Hacer transacciones sin riesgo
 *
 * ¿POR QUÉ LOS DATOS SON PRIVADOS?
 * --------------------------------
 * Si alguien pudiera hacer: cuenta.saldo = -500
 * El banco colapsaría. Por eso:
 * - saldo es PRIVATE (nadie accede directamente)
 * - Solo tenemos métodos CONTROLADOS para cambiar saldo
 *
 * ANALOGÍA: La cuenta es como una CAJA FUERTE del banco
 * - El dinero está DENTRO (private)
 * - Tú no entras (no acceso directo)
 * - El banquero (métodos) te ayuda de forma segura
 *
 * ================================================
 */
public class Cuenta {

    // ================================================
    // ENCAPSULACIÓN: ATRIBUTOS PRIVADOS
    // ================================================
    // Estos datos están en una CAJA FUERTE 🔒
    // Solo esta clase (Cuenta) puede acceder
    // Otras clases NO pueden hacer: cuenta.saldo = -500
    //
    private String titular;      // Nombre de quién es dueño de la cuenta
    private double saldo;        // Dinero en la cuenta (¡CAJA FUERTE!)

    // ================================================
    // PASO 1: CONSTRUCTOR - Crear una cuenta nueva
    // ================================================
    // ¿POR QUÉ?
    // Cuando abres una cuenta en el banco, necesitas:
    // 1. Un nombre (titular)
    // 2. Dinero inicial (primer depósito)
    //
    // ¿PARA QUÉ?
    // Para crear una cuenta VÁLIDA desde el inicio.
    // No puedes tener una cuenta "sin titular" o sin saber cuánto tienes.
    //
    // ¿CÓMO FUNCIONA?
    // El constructor guarda el nombre y el dinero inicial.
    //
    // ANALOGÍA: Como llenar un FORMULARIO DE REGISTRO:
    // - Nombre: _________________ (obligatorio)
    // - Dinero inicial: ________ (obligatorio, puede ser 0)
    //
    // ¿PASO A PASO?
    // 1. Recibe dos parámetros: titular y saldo
    // 2. Guarda el titular en el atributo private
    // 3. Guarda el saldo en el atributo private
    //
    // ¿EJEMPLO?
    // Cuenta c1 = new Cuenta("Juan", 1000);
    // → titular = "Juan", saldo = 1000
    //
    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // ================================================
    // PASO 2: GETTERS - Leer información de forma SEGURA
    // ================================================
    // ¿POR QUÉ?
    // Los atributos son PRIVATE → no puedes acceder directamente.
    // cuenta.saldo ❌ NO FUNCIONA
    // cuenta.getSaldo() ✅ FUNCIONA
    //
    // ¿PARA QUÉ?
    // - getTitular() → saber quién es el dueño
    // - getSaldo() → ver cuánto dinero tengo
    //
    // ¿CÓMO FUNCIONA?
    // Son métodos PUBLIC que solo LEEN (devuelven) el valor.
    // No lo cambian, solo lo muestran.
    //
    // ENCAPSULACIÓN: Solo LECTURA, sin riesgo.
    //
    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // ================================================
    // PASO 3: sacarDinero() - MÉTODO CONTROLADO
    // ================================================
    // ¿POR QUÉ?
    // Cuando quieres sacar dinero del banco, no puedes:
    // - Sacar dinero NEGATIVO (absurdo)
    // - Sacar MÁS dinero del que tienes (imposible)
    //
    // El método CONTROLA estas situaciones.
    //
    // ¿PARA QUÉ?
    // Sacar dinero de forma SEGURA.
    // Solo si tengo suficiente dinero, resto del saldo.
    //
    // ¿CÓMO FUNCIONA?
    // 1. Valida: ¿la cantidad es positiva?
    // 2. Valida: ¿tengo suficiente dinero?
    // 3. Si pasa ambas: resta del saldo
    // 4. Si falla: rechaza la operación
    //
    // ENCAPSULACIÓN: El método CONTROLA qué cambios se permiten.
    // No puedes hacer cambios ilegales (saldo negativo).
    //
    // ¿POR QUÉ ESTO NO ES UN SETTER?
    // Un setter sería: public void setSaldo(double nuevoSaldo)
    // Eso permitiría: setSaldo(-500) ❌ PELIGRO
    // sacarDinero VALIDA primero ✅ SEGURO
    //
    // ¿PASO A PASO?
    // 1. Comprobar: ¿cantidad > 0? Si no, rechazar
    // 2. Comprobar: ¿saldo >= cantidad? Si no, rechazar
    // 3. Si pasó ambas: saldo = saldo - cantidad
    // 4. Mostrar resultado (éxito o error)
    //
    // ¿EJEMPLO?
    // Cuenta c = new Cuenta("Juan", 1000);
    // c.sacarDinero(-500);   // ❌ Rechazado: cantidad negativa
    // c.sacarDinero(10000);  // ❌ Rechazado: no tienes suficiente
    // c.sacarDinero(100);    // ✅ Aceptado: tienes dinero
    //
    public void sacarDinero(double cantidad) {
        // VALIDACIÓN 1: ¿La cantidad es positiva?
        if (cantidad <= 0) {
            System.out.println("❌ ERROR: No puedes sacar cantidad negativa o cero");
            return;  // Salir del método, no hacer nada
        }

        // VALIDACIÓN 2: ¿Tengo suficiente dinero?
        if (cantidad > saldo) {
            System.out.println("❌ ERROR: No tienes suficiente dinero");
            System.out.println("   Tu saldo: " + saldo + "€");
            System.out.println("   Intentaste sacar: " + cantidad + "€");
            return;  // Salir del método, no hacer nada
        }

        // Si llegamos aquí, TODAS las validaciones pasaron
        // ENTONCES podemos hacer el cambio de forma SEGURA
        saldo = saldo - cantidad;
        System.out.println("✅ ÉXITO: Sacaste " + cantidad + "€");
        System.out.println("   Tu nuevo saldo: " + saldo + "€");
    }

    // ================================================
    // PASO 4: ingresarDinero() - OTRO MÉTODO CONTROLADO
    // ================================================
    // ¿POR QUÉ?
    // Cuando quieres ingresar dinero, tampoco puede ser:
    // - NEGATIVO (eso sería sacar, no ingresar)
    // - CERO (¿para qué ingresar 0?)
    //
    // ¿PARA QUÉ?
    // Agregar dinero a tu cuenta de forma SEGURA.
    //
    // ¿CÓMO FUNCIONA?
    // 1. Valida: ¿la cantidad es positiva?
    // 2. Si sí: suma al saldo
    // 3. Si no: rechaza
    //
    // ¿PASO A PASO?
    // 1. Comprobar: ¿cantidad > 0? Si no, rechazar
    // 2. Si sí: saldo = saldo + cantidad
    // 3. Mostrar resultado
    //
    // ¿EJEMPLO?
    // Cuenta c = new Cuenta("Juan", 1000);
    // c.ingresarDinero(-500);  // ❌ Rechazado: negativo
    // c.ingresarDinero(500);   // ✅ Aceptado
    //
    public void ingresarDinero(double cantidad) {
        // VALIDACIÓN: ¿La cantidad es positiva?
        if (cantidad <= 0) {
            System.out.println("❌ ERROR: No puedes ingresar cantidad negativa o cero");
            return;
        }

        // Validación pasó, hacer el cambio
        saldo = saldo + cantidad;
        System.out.println("✅ ÉXITO: Ingresaste " + cantidad + "€");
        System.out.println("   Tu nuevo saldo: " + saldo + "€");
    }

    // ================================================
    // PASO 5: getResumen() - ABSTRACCIÓN
    // ================================================
    // ¿POR QUÉ?
    // Cuando quieres ver tu información, no quieres:
    // - Llamar a getTitular()
    // - Llamar a getSaldo()
    // - Formatear todo manualmente
    //
    // Quieres UN MÉTODO que te lo dé todo listo.
    //
    // ¿PARA QUÉ?
    // Mostrar la información de forma BONITA y LEGIBLE.
    // Main no necesita saber HOW se formatea, solo PEDIR el resultado.
    //
    // ABSTRACCIÓN: Escondemos la complejidad de formatear.
    // Main solo hace: System.out.println(cuenta.getResumen())
    //
    // ¿CÓMO FUNCIONA?
    // Concatena titular y saldo de forma bonita.
    //
    // ¿EJEMPLO?
    // getResumen() devuelve: "Juan | Saldo: 1000€"
    //
    public String getResumen() {
        return "Titular: " + titular + " | Saldo: " + saldo + "€";
    }
}
