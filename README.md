

|Principio|Clase y método|Problema identificado|Cambio futuro que se vuelve<br />difícil|
|-|-|-|-|
|S|ParqueaderoService|La clase hace muchas cosas a la vez: calcula tarifas, cobra, imprime los tiquetes, lleva la caja y arma los reportes.|Cambiar el formato del tiquete obliga a tocar la misma clase que calcula el valor y maneja la caja.|
|O|ParqueaderoService.registrarSalida|La tarifa por tipo de vehículo y los medios de pago están en cadenas de if y switch.|Para aceptar camionetas o pagos con Daviplata hay que modificar un método que ya funcionaba.|
|L|Bicicleta.getPlaca|Vehiculo promete una placa, pero Bicicleta lanza UnsupportedOperationException.|Cualquier código que reciba un Vehiculo puede fallar al ejecutarse.|
|I|OperacionesParqueadero (Taquillero y Administrador)|La interfaz tiene cinco métodos y cada rol deja vacíos o lanza excepción en los que no le corresponden.|Agregar una operación nueva obliga a modificar todos los roles, aunque no la usen.|
|D|ParqueaderoService (atributos repositorio y notificador)|La clase crea con new un RepositorioMemoria y un NotificadorCorreo concretos.|Cambiar a una base de datos o notificar por SMS obliga a modificar la lógica de negocio.|

## Parte 2. Cambios realizados

### S, Responsabilidad única
- **Tiquetes y formato de moneda**: ...
- **Caja y reporte mensual**: ...

### O, Abierto/cerrado
- **Vehículos con su tarifa y su cupo**: ...
- **Medios de pago como clases**: ...
- **Reporte con líneas configurables**: ...

### L, Sustitución de Liskov
- **Identificador del vehículo**: ...
- **Cliente con mensualidad**: ...

### I, Segregación de interfaces
- **Taquilla y administración separadas**: ...

### D, Inversión de dependencias
- **Dependencias desde Main**: ...

## Parte 3. Extensión
- **Camioneta y Daviplata**: ...


