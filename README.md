# LlanquihueTourApp - Servicio de Tours

Aplicación de Llanquihue Tour desarrollada en Java que permite modelar distintos servicios turísticos mediante una jerarquía de clases. El sistema representa rutas gastronómicas, paseos lacustres y excursiones culturales, aplicando herencia, reutilización de atributos comunes y sobrescritura de métodos como toString().


# Estructura

src/

ui/Main.java

data/GestorServicios.java

model/ServicioTuristico.java

model/RutaGastronomica.java

model/PaseoLacustre.java

model/ExcursionCultural.java


# Clases

ServicioTuristico: clase base que contiene los atributos base nombre y duracionHoras.

RutaGastronomica: extiende de ServicioTuristico y agrega el atributo numeroDeParadas.

PaseoLacustre: extiende de ServicioTuristico y agrega el atributo tipoEmbarcacion.

ExcursionCultural: extiende de ServicioTuristico y agrega el atributo lugarHistorico.

GestorServicios: clase encargada de crear instancias de prueba de cada tipo de servicio turístico.

Main: clase principal encargada de ejecutar el sistema y mostrar la información en consola utilizando toString().

# Ejecución

Para ejecutar la aplicación, se debe abrir el proyecto en IntelliJ IDEA y ejecutar la clase Main.

El sistema generará automáticamente instancias de cada tipo de servicio turístico desde GestorServicios, mostrando la información completa en consola gracias a la sobrescritura del método toString() en cada subclase.

Alvaro Moreno

Duoc UC