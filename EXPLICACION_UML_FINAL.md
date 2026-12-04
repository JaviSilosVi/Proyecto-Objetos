# EXPLICACIÓN COMPLETA DEL DIAGRAMA UML FINAL
**Proyecto:** Sistema de Gestión y Taquilla de Cines (`src/`)  
**Arquitectura:** Orientada a Objetos, Principios S.O.L.I.D., Persistencia en Archivos (`.txt`), Excepciones Personalizadas e Interfaz Gráfica (Swing).

---

## 1. Interfaces (Contratos / Polimorfismo)
* **`MetodoDePago`**: Define el contrato estándar `procesarPago(double monto)` para cualquier forma de pago. Permite agregar nuevos métodos de pago sin modificar la lógica de venta (Principio Abierto/Cerrado **OCP** e Inversión de Dependencias **DIP**).
* **`RepositorioArchivo`**: Define los métodos `guardar()` y `cargar() throws FormatoArchivoException` para cualquier clase encargada de guardar datos en disco (cumple **DIP** y **OCP**).

---

## 2. Jerarquía de Usuarios y Métodos de Pago
* **`Usuario`** *(Clase base)*: Almacena el atributo común `nombre` y su getter/setter.
* **`Administrador`** *(Hereda de `Usuario`)*: Agrega `pinAcceso` y `validarPin(String)`. Permite autenticar acceso y gestionar el catálogo de películas.
* **`Cliente`** *(Hereda de `Usuario`)*: Representa al comprador. Conserva el método `comprarBoleto(...)` del UML original delegando la transacción a `GestorVentas`.
* **`TarjetaCredito`**, **`Paypal`**, **`TransferenciaElectronica`** *(Implementan `MetodoDePago`)*: Implementaciones concretas del cobro polimórfico.

---

## 3. Clases del Dominio (Modelo del Negocio)
* **`Cine`**: Representa una sucursal física (`nombreCine`). Administra su mapa de salas (`Map<String, Sala>`) con métodos para agregar, obtener, modificar y eliminar salas, además de delegar la programación de funciones.
* **`Sala`**: Modela una sala física (`idSala`, `filas`, `asientosPorFila`, `tipoSala`, `precioBase`). Genera la matriz de butacas (`Map<String, Asiento>`) y administra la lista de funciones (`List<Funcion>`), validando que no haya empalmes de horario.
* **`Funcion`**: Representa una proyección específica (`fecha`, `horarioHrs`, `horarioMin`, `peliculaProyectada`). Mantiene una copia independiente de los asientos (`Map<String, Asiento>`) para controlar qué butacas se venden en esa función.
* **`Asiento`**: Modela una butaca individual (`identificador`, `tipoAsiento`, `precio`, `estadoAsiento`). Su método `vender()` cambia el estado a `"VENDIDO"` o lanza `AsientoOcupadoException` si ya fue vendido.
* **`Pelicula`**: Almacena los metadatos de cada película (`titulo`, `duracion`, `clasificacion`, `genero`, `director`, `actores`, `sinopsis`).
* **`Boleto`**: Comprobante de compra (`informacionPelicula`, `informacionSala`, `informacionFuncion`, `asientosAsignados`, `totalPagado`, `metodoPago`). Calcula el total sumando los precios de los asientos asignados.

---

## 4. Módulos Especializados S.O.L.I.D. y Fachada
* **`Sistema`** *(Patrón Fachada / Facade)*: Punto central de coordinación del backend. Delega todas las operaciones a sus cuatro módulos especializados y coordina la persistencia opcional (`activarPersistencia()`, `cargarDatos()`, `guardarCambios()`).
* **`ServicioAutenticacion`**: Responsabilidad Única (**SRP**) para registrar administradores y verificar sus PINs.
* **`GestorCines`**: Responsabilidad Única (**SRP**) para altas, bajas, modificaciones y consultas del mapa de cines.
* **`CatalogoPeliculas`**: Responsabilidad Única (**SRP**) para administrar el mapa de películas y realizar búsquedas por título, actor o clasificación.
* **`GestorVentas`**: Responsabilidad Única (**SRP**) para validar disponibilidad de asientos, procesar pagos con `MetodoDePago`, generar boletos, guardar el historial y calcular ingresos totales.
* **`FormateadorBoleto`**: Responsabilidad Única (**SRP**) para generar el texto formateado de un `Boleto` sin acoplarlo a la consola ni a la interfaz gráfica.

---

## 5. Capa de Persistencia en Archivos (`.txt`)
* **`GestorPersistencia`**: Coordina una lista de `RepositorioArchivo` para cargar y guardar todos los archivos del sistema en el orden correcto.
* **`ArchivoAdministradores`** *(Implementa `RepositorioArchivo`)*: Guarda y lee los administradores en `administradores.txt`.
* **`ArchivoPeliculas`** *(Implementa `RepositorioArchivo`)*: Guarda y lee el catálogo de películas en `peliculas.txt`.
* **`ArchivoInfraestructura`** *(Implementa `RepositorioArchivo`)*: Guarda y lee cines, salas, funciones y asientos vendidos en `infraestructura.txt`.

---

## 6. Excepciones Personalizadas (Programación Defensiva)
* **`AsientoOcupadoException`**: Se lanza si se intenta vender un asiento que ya está vendido.
* **`ConflictoHorarioException`**: Se lanza si se intenta programar una función en una sala y horario ya ocupados.
* **`EntidadNoEncontradaException`**: Se lanza al buscar, modificar o eliminar un cine, sala o película inexistente.
* **`FormatoArchivoException`**: Se lanza al detectar una línea corrupta o incompleta en los archivos `.txt`.

---

## 7. Capa de Presentación (Consola y Swing) y Pruebas
* **`Principal`**: Punto de entrada (`main`). Activa la persistencia, carga datos iniciales si es la primera ejecución, ofrece el menú de consola modularizado con métodos auxiliares y permite lanzar la interfaz gráfica.
* **`VentanaLogin`**: Pantalla inicial con inicio de sesión de Administrador (con selector desplegable de administradores registrados), registro de nuevo administrador y acceso directo como Cliente.
* **`VentanaAdmin`**: Panel de administración con tabla dinámica y gestión completa (Añadir, Modificar, Eliminar) de Cines, Salas, Películas y Funciones usando `JComboBox` y alertas visuales ante excepciones.
* **`VentanaCliente`**: Cartelera interactiva por cine, buscador con autocompletado en vivo, filtro dinámico por clasificación/género/actor, consulta de horarios, compra de boletos con selección de asientos y visualización de boletos comprados.
* **`TestRunner` y carpeta `test/`**: Suite de pruebas unitarias (16 pruebas en `TestRunner` + 41 pruebas JUnit 5 en 20 clases `*Test.java`) que validan caminos felices y tristes.
