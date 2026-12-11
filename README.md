

|Principio|Clase y método|Problema identificado|Cambio futuro que se vuelve<br />difícil|
|-|-|-|-|
|S|ParqueaderoService|La clase hace muchas cosas a la vez: calcula tarifas, cobra, imprime los tiquetes, lleva la caja y arma los reportes.|Cambiar el formato del tiquete obliga a tocar la misma clase que calcula el valor y maneja la caja.|
|O|ParqueaderoService.registrarSalida|La tarifa por tipo de vehículo y los medios de pago están en cadenas de if y switch.|Para aceptar camionetas o pagos con Daviplata hay que modificar un método que ya funcionaba.|
|L|Bicicleta.getPlaca|Vehiculo promete una placa, pero Bicicleta lanza UnsupportedOperationException.|Cualquier código que reciba un Vehiculo puede fallar al ejecutarse.|
|I|OperacionesParqueadero (Taquillero y Administrador)|La interfaz tiene cinco métodos y cada rol deja vacíos o lanza excepción en los que no le corresponden.|Agregar una operación nueva obliga a modificar todos los roles, aunque no la usen.|
|D|ParqueaderoService (atributos repositorio y notificador)|La clase crea con new un RepositorioMemoria y un NotificadorCorreo concretos.|Cambiar a una base de datos o notificar por SMS obliga a modificar la lógica de negocio.|

## Parte 2. Cambios realizados

Después de cada cambio compilé y comparé la salida con `salida-esperada.txt`, y siempre dio idéntica.

### S, Responsabilidad única
- **Tiquetes y formato de moneda:** el servicio imprimía los tiquetes y repetía el formato de los pesos en varios lugares, así que los saqué a `ImpresoraTiquetes` y a `FormatoMoneda`, y ahora si cambia cómo se ve un tiquete solo se toca la impresora.
- **Caja y reporte mensual:** el servicio también llevaba la caja y armaba el reporte, y cada cosa pasó a su propia clase, `Caja` y `ReporteMensual`, para que el servicio solo coordine.

### O, Abierto/cerrado
- **Vehículos con su tarifa y su cupo:** antes había un if para la tarifa y un switch para los cupos según el tipo de vehículo, y ahora cada vehículo (`Carro`, `Moto`, `Bicicleta`) sabe cuánto cobra y cuántos caben, de modo que el servicio solo le pregunta.
- **Medios de pago como clases:** el pago tenía un switch con el recargo y la referencia de cada medio, y ahora cada uno (`PagoEfectivo`, `PagoTarjeta`, `PagoNequi`) es una clase que sabe lo suyo, así que para un medio nuevo se crea una clase y no se toca el servicio.
- **Reporte con líneas configurables:** el reporte tenía un if por tipo de vehículo, y ahora recibe desde `Main` la lista de líneas que debe mostrar y cuenta sin preguntar el tipo.

### L, Sustitución de Liskov
- **Identificador del vehículo:** la bicicleta lanzaba una excepción al pedirle la placa y el servicio tenía que revisar si era bicicleta, pero ahora todos los vehículos dan un identificador, que es la placa o el código de ficha, y la bicicleta ya no falla ni hay que preguntar su tipo.
- **Cliente con mensualidad:** el cliente con mensualidad lanzaba una excepción al pagar y el servicio lo trataba aparte, y ahora el cliente sabe cuánto se le cobra y cómo se muestra su valor, así que el de mensualidad responde 0 y "Mensualidad" sin excepciones ni preguntas por el tipo.

### I, Segregación de interfaces
- **Taquilla y administración separadas:** había una interfaz grande y cada rol dejaba vacíos o con excepción los métodos que no le tocaban, por eso la partí en `OperacionesTaquilla` y `OperacionesAdministracion` y cada rol implementa solo lo suyo.

### D, Inversión de dependencias
- **Dependencias desde Main:** el servicio creaba con new el repositorio y el notificador, y ahora usa interfaces (`Repositorio` y `Notificador`) y recibe todo ya armado desde `Main`, lo que permite cambiar a una base de datos o a SMS sin tocar el servicio.

## Parte 3. Extensión

- **Camioneta y Daviplata:** agregué `Camioneta` (5.000 por hora y 1 cupo) y `PagoDaviplata` (sin recargo y con referencias desde 2001) como clases nuevas y las registré en `Main`, sin tocar el servicio ni agregar ningún if por tipo de vehículo o medio de pago, y con el escenario de la camioneta JKL321 el resultado es $15.000, un total de $30.654 y `Camionetas: 1` en el reporte.

## Verificación

La salida del programa refactorizado era idéntica a `salida-esperada.txt` antes de agregar la extensión, y con la extensión las únicas diferencias son las de la camioneta y Daviplata. En el código ya no hay `UnsupportedOperationException` ni `instanceof`, y las dependencias solo se crean con `new` en `Main`.