# Resolución de Ejercicios - Programación Cafetería

## Ejercicio 1 — Variables y tipos de dato

```text
String nombreProducto = "Capuchino";
double precioUnitario = 5500.50;
int cantidadInventario = 20;
boolean disponibleHoy = true;
char codigoProducto = 'A';

System.out.println(String.format("Producto: %s | Precio: %.2f | Stock: %d | Disponible: %b | Código: %c", 
    nombreProducto, precioUnitario, cantidadInventario, disponibleHoy, codigoProducto));

```

### Pregunta 1 ¿Por qué usas double para el precio y no int? ¿Qué pasaría si declaras el precio como int y le asignas 3.50?
- R: Porque el double se usa para decimales con mayor precicion por lo que es la mejor opcion para temas de dinero
 en cambio el int es para numeros enteros y daria error porque un entero no puede tener decimales 


## Ejercicio 2 - Operadores

```text
double subtotal = 42500.0;
double porcentajeDescuento = 0.15;
double descuento = 0.0;
boolean tieneDescuento = subtotal > 30000;

if (tieneDescuento) {
    descuento = subtotal * porcentajeDescuento;
}

double totalPagar = subtotal - descuento;

System.out.printf("Descuento: $%.2f%n", descuento);
System.out.printf("Total a pagar: $%.2f%n", totalPagar);
System.out.printf("¿Aplica descuento?: %b%n", tieneDescuento);
```

### pregunta 2 ¿Qué operador usaste para determinar si aplica el descuento? ¿Qué tipo de dato devuelve ese operador?
- R: Use el operador de comparacion el "mayor que >" y regresa un boolenao osea true o false


## Ejercicio 3 - Switch

```text
char categoria = 'B';
double iva = 0;
String descripcion = "";

switch (categoria) {
    case 'B' -> { descripcion = "Bebida caliente"; iva = 0; }
    case 'F' -> { descripcion = "Bebida fría"; iva = 0.05; }
    case 'C' -> { descripcion = "Comida"; iva = 0.08; }
    case 'P' -> { descripcion = "Postre"; iva = 0.08; }
    default -> descripcion = "Categoría no reconocida";
}
System.out.println("Categoría: " + descripcion + " | IVA: " + (iva * 100) + "%");

```

### Pregunta 3  ¿En qué situación preferirías usar switch en lugar de una cadena de if-else?
- R: Es la mejor opcion cuando hay varias opciones claras o fijas, como en los casos de menu, para estos casos
es mas ordenado que los if-else


## Ejercicio 4 - While

```text
int inventario = 50;
int consumoPorPedido = 3;

while (inventario >= 10) {
    System.out.println("Inventario actual: " + inventario);
    inventario -= consumoPorPedido;
}
System.out.println("Alerta: Inventario bajo (" + inventario + ")");
```


### Pregunta 4 ¿Qué ocurre si la condición del while nunca se vuelve falsa?
- R: El false es necesario para romper el bucle si nnunca se vuelve false nunca rompe el bucle 


## Ejercicio 5 - Do While

```text
double montoApertura = -50;

do {
    System.out.println("Intentando abrir caja con: $" + montoApertura);
    if (montoApertura <= 0) {
        System.out.println("Error: El monto debe ser mayor a 0.");
        montoApertura = 10000; 
    }
} while (montoApertura <= 0);
```

### Pregunta 5 ¿Por qué do-while es más apropiado que while aquí?
- R: Porque ejecuta primero, preguntas luego, entonces si o si el codigo se ejecuta una vez 



## Ejercicio 6 - For y Arrays

```text
String[] productos = {"Café americano", "Capuchino", "Jugo de naranja", "Tostada", "Brownie"};
double[] precios = {3500, 5000, 4000, 4500, 6000};
double suma = 0;

for (int i = 0; i < productos.length; i++) {
    System.out.println((i + 1) + ". " + productos[i] + " - $" + precios[i]);
    suma += precios[i];
}

System.out.println("Precio promedio: $" + (suma / productos.length));
```

### Pregunta 6 ¿Qué tiene el for que lo hace más conveniente cuando conoces el número de elementos?
- R: porque cuando sabes cuantas veces se puede repetir usando el for en un codigo mas simple
 inicias pones la condicion y si aumenta o decrementa

  

## Ejercicio 7 - Debugging

```text
public class CajaRegistradora { 
    public static void main(String[] args) { 
        int cantidadVendida = 5;
        double precioUnitario = 4500; 
        double total = cantidadVendida * precioUnitario;
        boolean aplicaDescuento = (total > 20000); 
        
        if (aplicaDescuento) { 
            total = total - (total * 0.10); 
        } 
        System.out.println("Total: " + total); 
    } 
}
```

### Pregunta 7 ¿Cuántos errores encontraste? Clasifícalos
- R: Primero el 5 estaba en "" lo cual es incompatible porque la variable es int, y con "" el cotenido seria string (compilacion)
- en total le faltaba el ; y sin eso no compila en java (compilacion)
- en aplicar descuento ponia = que asigna el valor como tal, en vez de hacer comparacion, al ser true siempre se ejecuta el if (Logico)