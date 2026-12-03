# U3-ejercicio36
# Sistema de Gestión de Vehículos de Emergencia

## Objetivo principal del ejercicio

Desarrollar un sistema en Java que represente distintos vehículos de emergencia mediante herencia, permitiendo reutilizar atributos comunes y especializar sus comportamientos según el tipo de operativo.

## Descripción

Se creó una clase base llamada `VehiculoEmergencia`, que contiene los atributos patente, estación base y estado de servicio.

A partir de esta clase se desarrollaron tres clases hijas:

- `Ambulancia`: incorpora stock de oxígeno y médicos a bordo.
- `CamionBomberos`: incorpora capacidad de agua y longitud de escala.
- `PatrullaPolicial`: incorpora cantidad de efectivos y tipo de blindaje.

Cada clase hija sobrescribe el método `activarAlerta()` para representar el protocolo de emergencia correspondiente.

También se implementó el método `despachar()`, que permite simular el envío de los vehículos ante distintas emergencias.

## Conceptos aplicados

- Herencia.
- Encapsulamiento.
- Constructores.
- Sobrescritura de métodos.
- Uso de `super`.
- Polimorfismo.

## Resultado

El programa crea diferentes vehículos de emergencia, muestra sus características técnicas y simula despachos mediante mensajes específicos para cada tipo de operativo.

![U3 ejercicio36](U3%20ejercicio36.png)
