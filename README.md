# SportLife-PreParcial

# Matriz de Trazabilidad de Funcionalidades — Sistema SportLife

## 1. Identificación de Funcionalidades

| ID  | Funcionalidad                 | Descripción breve                                                                                                         |
|-----|-------------------------------|---------------------------------------------------------------------------------------------------------------------------|
| F01 | Registro de usuarios          | El usuario debe poder registrarse en la plataforma con su información básica para poder realizar sus compras              |
| F02 | Autenticación de usuarios     | El usuario registrado debe poder iniciar sesión en la plataforma para acceder a sus funcionalidades                       |
| F03 | Gestión de productos          | El sistema debe permitir crear, editar y cambiar el estado (activo/inactivo) de los productos del catálogo                |
| F04 | Catálogo de productos         | El sistema debe mostrar al usuario un catálogo con los productos disponibles que ofrece la plataforma                     |
| F05 | Filtros de búsqueda           | El sistema debe permitir a los usuarios realizar consultas con filtros de búsqueda por categoría o nombre                 |
| F06 | Detalle de productos          | El sistema debe permitir al usuario ver la información completa de un producto: precio, descripción y disponibilidad      |
| F07 | Carrito de compras            | El sistema debe permitir al usuario agregar productos a su carrito y definir las cantidades deseadas                      |
| F08 | Validación de stock           | El sistema debe validar la disponibilidad en stock al momento de agregar un producto al carrito                           |
| F09 | Resumen del carrito           | El sistema debe mostrar al usuario el resumen de productos seleccionados con cantidades, subtotales y total               |
| F10 | Proceso de pago               | El sistema debe validar el contenido del carrito, calcular el total a pagar e iniciar el proceso de pago                  |
| F11 | Generación de orden de compra | El sistema debe generar una orden de compra al momento en que el usuario inicia el proceso de pago                        |
| F12 | Pago aprobado                 | Si el pago es aprobado, la orden cambia a PAID, se actualiza el stock y se muestra confirmación al usuario                |
| F13 | Pago rechazado                | Si el pago es rechazado, la orden cambia a REJECTED, no se afecta el stock y se permite reintentar el pago                |
| F14 | Identificador de transacción  | El sistema debe generar un identificador único por cada transacción aprobada                                              |

---

## 2. Matriz de Trazabilidad

| ID  | Funcionalidad                 | Prioridad      | Depende de   | Bloquea a        |
|-----|-------------------------------|----------------|--------------|------------------|
| F01 | Registro de usuarios          |  Alta        | —            | F02              |
| F02 | Autenticación de usuarios     |  Alta        | F01          | F07, F10, F11    | 
| F03 | Gestión de productos          |  Alta        | —            | F04              | 
| F04 | Catálogo de productos         |  Alta        | F03          | F05, F06         |
| F05 | Filtros de búsqueda           |  Media       | F04          | —                | 
| F06 | Detalle de productos          |  Alta        | F04          | F07              | 
| F07 | Carrito de compras            |  Alta        | F02, F06, F08| F09, F10         | 
| F08 | Validación de stock           |  Alta        | F03          | F07              | 
| F09 | Resumen del carrito           |  Alta        | F07          | F10              | 
| F10 | Proceso de pago               |  Alta        | F02, F09     | F11              | 
| F11 | Generación de orden de compra |  Alta        | F10          | F12, F13         | 
| F12 | Pago aprobado                 |  Alta        | F11          | F14              | 
| F13 | Pago rechazado                |  Alta        | F11          | —                | 
| F14 | Identificador de transacción  |  Alta        | F12          | —                | 


## 2. Especificacion Tecnica de Funcionalidades 

---

### F01 - Registro de usuarios 

**a. Verbo HTTP:** POST

**b. Es idempotente:** No

**c. Razon tecnica:** Cada llamada crea un nuevo usuario, enviar la misma peticion dos veces genera conflicto

**d. Datos de entrada y salida**

*Entrada:*

| Campo    | Tipo   | Obligatorio |
|----------|--------|-------------|
| nombre   | String | Si          |
| correo   | String | Si          |
| password | String | Si          |

*Salida:*

| Campo    | Tipo   | Obligatorio |
|----------|--------|-------------|
| id       | UUID   | Si          |
| nombre   | String | Si          |
| correo   | String | Si          |
| password | String | Si          |

**e. Ejemplo**

*Request*
```json
{

    "nombre": "Cristian Guerrero",

    "correo": "Cove@email.com",

    "password": "Cove1234"
}
```

*Response*
```json
{

    "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",

    "nombre": "Cristian Guerrero",

    "correo": "Cove@email.com",

    "password": "Cove1234"
}
```

**f. Validaciones**

*Input*
- `nombre` no puede estar vacio 
- `correo` debe ser un formato valido
- `password` debe tener minimo 8 caracteres 

*De negocio*
- El correo no puede estar registrado ya en el sistema 

**g. Codigos HTTP**

| Escenario                   | Codigo                      | Mensaje                                 |
|-----------------------------|-----------------------------|-----------------------------------------|
| Happy Path                  | `201 Created`               | Usuario creado exitosamente             |
| Correo ya registrado        | `409 Conflict`              | El correo ya se encuentra registrado    |
| Datos invalidos o faltantes | `400 Bad Request`           | Los datos proporcionados no son validos |
| Error interno del servidor  | `500 Internal Server Error` | Error inesperado                        |



---

### F02 - Autenticacion de usuarios 

**a. Verbo HTTP:** POST

**b. Es idempotente:** No

**c. Razon tecnica:** Cada llamada genera un nuevo token de sesion, enviar la misma peticion dos veces genera un token diferente

**d. Datos de entrada y salida**

*Entrada:*

| Campo    | Tipo   | Obligatorio |
|----------|--------|-------------|
| correo   | String | Si          |
| password | String | Si          |


*Salida:*

| Campo     | Tipo   | Obligatorio |
|-----------|--------|-------------|
| token     | String | Si          |
| user_id   | String | Si          |
| user_name | String | Si          |
| role      | String | Si          |

**e. Ejemplo**

*Request*

{

    "correo": "Cove@email.com",

    "password": "Cove1234"
}

*Response*

```json
{

    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",

    "user_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",

    "user_name": "Cristian Guerrero",

    "role": "Comprador"
}
```

**f. Validaciones**

*Input*
- `correo` no puede estar vacio
- `password` no puede estar vacio

*De negocio*
- El correo debe existir en el sistema
- La contraseña debe coincidir con la almacenada en base

**g. Codigos HTTP**

| Escenario                  | Codigo                      | Mensaje                                 |
|----------------------------|-----------------------------|-----------------------------------------|
| Happy Path                 | `200 Ok`                    | Autenticacion exitosa                   |
| Credenciales incorrectas   | `401 Unauthorized`          | Correo o contraseña incorrectos         |
| Datos faltantes            | `400 Bad Request`           | Los datos proporcionados no son validos |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado                        |


---

### F03 - Gestion de productos

**a. Verbo HTTP:** `POST` (crear) / `PUT` (editar) / `PATCH` (cambiar estado) 

**b. Es idempotente:** `POST`: No / `PUT`: Si / `PATCH`: Si

**c. Razon tecnica:** `POST` crea un nuevo recurso cada vez que se ejecuta, `PUT` reemplaza el recurso completo con los mismos datos siempre, `PATCH` cambia un estado y repetirlo produce el mismo estado

**d. Datos de entrada y salida**

*Entrada: (POST/PUT)*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| nombre      | String  | Si          |
| descripcion | String  | Si          |
| categoria   | String  | Si          |
| precio      | float   | Si          |
| stock       | Integer | Si          |
| imagenes    |         | No          |
| estado      | String  | Si          |

*Entrada: (PATCH)*

| Campo  | Tipo    | Obligatorio |
|--------|---------|-------------|
| estado | String  | Si          |


*Salida:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| id          | UUID    |  Sí       |
| nombre      | String  |  Sí       |
| descripcion | String  |  Sí       |
| categoria   | String  |  Sí       |
| precio      | Decimal |  Sí       |
| stock       | Integer |  Sí       |
| imagenes    | Array   |  No       |
| estado      | String  |  Sí       |

**e. Ejemplo**

*Request (POST):*

```json
{
  "nombre": "Camiseta Running Pro",
  "descripcion": "Camiseta técnica de alto rendimiento",
  "categoria": "running",
  "precio": 89900,
  "stock": 50,
  "imagenes": ["https://cdn.sportlife.com/img/cam-run-pro.jpg"]
}
```

*Response*
```json
{

    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",

    "user_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",

    "user_name": "Cristian Guerrero",

    "role": "Comprador"
}
```

**f. Validaciones**

*Input*
- `nombre` no puede estar vacío ni superar 150 caracteres
- `precio` debe ser un número mayor a 0
- `stock` debe ser un entero mayor o igual a 0
- `estado` solo acepta los valores `ACTIVO` o `INACTIVO`
- `categoria` debe corresponder a una categoría valida del sistema

*De negocio:*
- Solo un usuario con rol ADMINISTRADOR puede crear o editar productos
- No se puede crear un producto con nombre duplicado en la misma categoría

**g. Códigos HTTP**

| Escenario | Código | Mensaje |
|-----------|--------|---------|
| Happy Path (crear) | `201 Created` | Producto creado exitosamente |
| Happy Path (editar/estado) | `200 OK` | Producto actualizado exitosamente |
| Datos inválidos o faltantes | `400 Bad Request` | Los datos proporcionados no son válidos |
| Sin permisos de administrador | `403 Forbidden` | No tiene permisos para realizar esta acción |
| Producto no encontrado (PUT/PATCH) | `404 Not Found` | El producto especificado no existe |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde |


---

### F04 — Catálogo de productos

**a. Verbo HTTP:** `GET`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** `GET` es de solo lectura y no modifica ningún recurso, siempre retorna el mismo resultado dado el mismo estado de datos.

**d. Datos de entrada y salida**

*Entrada:*

| Campo     | Tipo    | Obligatorio |
|-----------|---------|-------------|
| page      | Integer | No          |
| page_size | Integer | No          |

*Salida:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| id          | UUID    | Sí          |
| nombre      | String  | Sí          |
| descripcion | String  | Sí          |
| categoria   | String  | Sí          |
| precio      | Decimal | Sí          |
| stock       | Integer | Sí          |
| imagenes    | Array   | No          |
| estado      | String  | Sí          |

**e. Ejemplo**

*Request:*
```
GET /api/productos?page=1&page_size=10
```

*Response:*
```json
{
  "page": 1,
  "page_size": 10,
  "total": 2,
  "productos": [
    {
      "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
      "nombre": "Camiseta Running Pro",
      "descripcion": "Camiseta técnica de alto rendimiento",
      "categoria": "running",
      "precio": 89900,
      "stock": 50,
      "imagenes": ["https://cdn.sportlife.com/img/cam-run-pro.jpg"],
      "estado": "ACTIVO"
    }
  ]
}
```

**f. Validaciones**

*Input:*
- `page` debe ser un entero mayor a 0, por defecto 1
- `page_size` debe ser un entero entre 1 y 100, por defecto 10

*De negocio:*
- Solo se retornan productos con estado `ACTIVO`

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                    |
|----------------------------|-----------------------------|--------------------------------------------|
| Happy Path                 | `200 OK`                    | Listado de productos obtenido exitosamente |
| Parámetros inválidos       | `400 Bad Request`           | Los parámetros proporcionados no son válidos |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde        |

---

### F05 — Filtros de búsqueda

**a. Verbo HTTP:** `GET`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** `GET` es de solo lectura y no altera ningún recurso; la misma consulta con los mismos filtros siempre devuelve el mismo resultado.

**d. Datos de entrada y salida**

*Entrada:*

| Campo     | Tipo    | Obligatorio |
|-----------|---------|-------------|
| categoria | String  | No          |
| nombre    | String  | No          |
| page      | Integer | No          |
| page_size | Integer | No          |

*Salida:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| id          | UUID    | Sí          |
| nombre      | String  | Sí          |
| descripcion | String  | Sí          |
| categoria   | String  | Sí          |
| precio      | Decimal | Sí          |
| stock       | Integer | Sí          |
| imagenes    | Array   | No          |
| estado      | String  | Sí          |

**e. Ejemplo**

*Request:*
```
GET /api/productos?categoria=running&nombre=camiseta&page=1&page_size=10
```

*Response:*
```json
{
  "page": 1,
  "page_size": 10,
  "total": 1,
  "productos": [
    {
      "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
      "nombre": "Camiseta Running Pro",
      "descripcion": "Camiseta técnica de alto rendimiento",
      "categoria": "running",
      "precio": 89900,
      "stock": 50,
      "imagenes": ["https://cdn.sportlife.com/img/cam-run-pro.jpg"],
      "estado": "ACTIVO"
    }
  ]
}
```

**f. Validaciones**

*Input:*
- `categoria` debe corresponder a una categoría válida del sistema si se proporciona
- `nombre` no puede superar 150 caracteres si se proporciona
- `page` debe ser un entero mayor a 0, por defecto 1
- `page_size` debe ser un entero entre 1 y 100, por defecto 10

*De negocio:*
- Al menos uno de los filtros (`categoria` o `nombre`) debe ser proporcionado
- Solo se retornan productos con estado `ACTIVO`
- La búsqueda por `nombre` es parcial e insensible a mayúsculas

**g. Códigos HTTP**

| Escenario                    | Código                      | Mensaje                                      |
|------------------------------|-----------------------------|----------------------------------------------|
| Happy Path                   | `200 OK`                    | Resultados obtenidos exitosamente            |
| Sin filtros proporcionados   | `400 Bad Request`           | Debe proporcionar al menos un filtro         |
| Categoría inválida           | `400 Bad Request`           | La categoría especificada no es válida       |
| Sin resultados               | `200 OK`                    | `"productos": []`                            |
| Error interno del servidor   | `500 Internal Server Error` | Error inesperado, intente más tarde          |

---

### F06 — Detalle de producto

**a. Verbo HTTP:** `GET`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** `GET` es de solo lectura; consultar el mismo producto múltiples veces siempre retorna el mismo recurso sin modificarlo.

**d. Datos de entrada y salida**

*Entrada (path param):*

| Campo | Tipo | Obligatorio |
|-------|------|-------------|
| id    | UUID | Sí          |

*Salida:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| id          | UUID    | Sí          |
| nombre      | String  | Sí          |
| descripcion | String  | Sí          |
| categoria   | String  | Sí          |
| precio      | Decimal | Sí          |
| stock       | Integer | Sí          |
| imagenes    | Array   | No          |
| estado      | String  | Sí          |

**e. Ejemplo**

*Request:*
```
GET /api/productos/a1b2c3d4-e5f6-7890-abcd-ef1234567890
```

*Response:*
```json
{
  "id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "nombre": "Camiseta Running Pro",
  "descripcion": "Camiseta técnica de alto rendimiento",
  "categoria": "running",
  "precio": 89900,
  "stock": 50,
  "imagenes": ["https://cdn.sportlife.com/img/cam-run-pro.jpg"],
  "estado": "ACTIVO"
}
```

**f. Validaciones**

*Input:*
- `id` debe ser un UUID válido

*De negocio:*
- El producto debe existir en el sistema
- El producto debe tener estado `ACTIVO` para ser visible por usuarios

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                 |
|----------------------------|-----------------------------|-----------------------------------------|
| Happy Path                 | `200 OK`                    | Producto obtenido exitosamente          |
| ID inválido                | `400 Bad Request`           | El identificador proporcionado no es válido |
| Producto no encontrado     | `404 Not Found`             | El producto especificado no existe      |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde     |

---

### F07 — Carrito de compras

**a. Verbo HTTP:** `POST` (agregar producto) / `PUT` (actualizar cantidad) / `DELETE` (eliminar producto)

**b. ¿Es idempotente?** `POST`: No / `PUT`: Sí / `DELETE`: Sí

**c. Razón técnica:** `POST` agrega un nuevo ítem al carrito cada vez que se llama; `PUT` reemplaza la cantidad del ítem con el mismo valor produciendo el mismo estado; `DELETE` elimina el ítem y repetirlo no cambia el resultado.

**d. Datos de entrada y salida**

*Entrada (POST/PUT):*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| producto_id | UUID    | Sí          |
| cantidad    | Integer | Sí          |

*Entrada (DELETE - path param):*

| Campo       | Tipo | Obligatorio |
|-------------|------|-------------|
| producto_id | UUID | Sí          |

*Salida:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| carrito_id  | UUID    | Sí          |
| user_id     | UUID    | Sí          |
| items       | Array   | Sí          |
| total       | Decimal | Sí          |

*Estructura de cada ítem en `items`:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| producto_id | UUID    | Sí          |
| nombre      | String  | Sí          |
| precio      | Decimal | Sí          |
| cantidad    | Integer | Sí          |
| subtotal    | Decimal | Sí          |

**e. Ejemplo**

*Request (POST):*
```json
{
  "producto_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "cantidad": 2
}
```

*Response:*
```json
{
  "carrito_id": "c1d2e3f4-a5b6-7890-cdef-123456789012",
  "user_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "items": [
    {
      "producto_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
      "nombre": "Camiseta Running Pro",
      "precio": 89900,
      "cantidad": 2,
      "subtotal": 179800
    }
  ],
  "total": 179800
}
```

**f. Validaciones**

*Input:*
- `producto_id` debe ser un UUID válido
- `cantidad` debe ser un entero mayor a 0

*De negocio:*
- El usuario debe estar autenticado
- El producto debe existir y tener estado `ACTIVO`
- La cantidad solicitada no puede superar el stock disponible (ver F08)

**g. Códigos HTTP**

| Escenario                    | Código                      | Mensaje                                      |
|------------------------------|-----------------------------|----------------------------------------------|
| Happy Path                   | `200 OK`                    | Carrito actualizado exitosamente             |
| Stock insuficiente           | `409 Conflict`              | No hay suficiente stock disponible           |
| Producto no encontrado       | `404 Not Found`             | El producto especificado no existe           |
| Datos inválidos o faltantes  | `400 Bad Request`           | Los datos proporcionados no son válidos      |
| Usuario no autenticado       | `401 Unauthorized`          | Debe iniciar sesión para continuar           |
| Error interno del servidor   | `500 Internal Server Error` | Error inesperado, intente más tarde          |

---

### F08 — Validación de stock

**a. Verbo HTTP:** `GET`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** `GET` es de solo lectura; consultar el stock del mismo producto múltiples veces no altera el recurso.

**d. Datos de entrada y salida**

*Entrada (path param):*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| producto_id | UUID    | Sí          |
| cantidad    | Integer | Sí          |

*Salida:*

| Campo        | Tipo    | Obligatorio |
|--------------|---------|-------------|
| producto_id  | UUID    | Sí          |
| disponible   | Boolean | Sí          |
| stock_actual | Integer | Sí          |

**e. Ejemplo**

*Request:*
```
GET /api/productos/a1b2c3d4-e5f6-7890-abcd-ef1234567890/stock?cantidad=2
```

*Response:*
```json
{
  "producto_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "disponible": true,
  "stock_actual": 50
}
```

**f. Validaciones**

*Input:*
- `producto_id` debe ser un UUID válido
- `cantidad` debe ser un entero mayor a 0

*De negocio:*
- El producto debe existir en el sistema
- `disponible` será `true` solo si `stock_actual >= cantidad` solicitada

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                      |
|----------------------------|-----------------------------|----------------------------------------------|
| Happy Path                 | `200 OK`                    | Validación de stock exitosa                  |
| Producto no encontrado     | `404 Not Found`             | El producto especificado no existe           |
| Datos inválidos            | `400 Bad Request`           | Los datos proporcionados no son válidos      |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde          |

---

### F09 — Resumen del carrito

**a. Verbo HTTP:** `GET`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** `GET` es de solo lectura; consultar el resumen del carrito múltiples veces no modifica ningún recurso.

**d. Datos de entrada y salida**

*Entrada (header):*

| Campo         | Tipo   | Obligatorio |
|---------------|--------|-------------|
| Authorization | String | Sí          |

*Salida:*

| Campo      | Tipo    | Obligatorio |
|------------|---------|-------------|
| carrito_id | UUID    | Sí          |
| user_id    | UUID    | Sí          |
| items      | Array   | Sí          |
| total      | Decimal | Sí          |

*Estructura de cada ítem en `items`:*

| Campo       | Tipo    | Obligatorio |
|-------------|---------|-------------|
| producto_id | UUID    | Sí          |
| nombre      | String  | Sí          |
| precio      | Decimal | Sí          |
| cantidad    | Integer | Sí          |
| subtotal    | Decimal | Sí          |

**e. Ejemplo**

*Request:*
```
GET /api/carrito
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

*Response:*
```json
{
  "carrito_id": "c1d2e3f4-a5b6-7890-cdef-123456789012",
  "user_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "items": [
    {
      "producto_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
      "nombre": "Camiseta Running Pro",
      "precio": 89900,
      "cantidad": 2,
      "subtotal": 179800
    },
    {
      "producto_id": "b2c3d4e5-f6a7-8901-bcde-f12345678901",
      "nombre": "Guantes de Ciclismo",
      "precio": 45000,
      "cantidad": 1,
      "subtotal": 45000
    }
  ],
  "total": 224800
}
```

**f. Validaciones**

*Input:*
- El token de autorización debe ser válido y no haber expirado

*De negocio:*
- El usuario debe tener un carrito activo
- Si el carrito está vacío se retorna `"items": []` y `"total": 0`

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                 |
|----------------------------|-----------------------------|-----------------------------------------|
| Happy Path                 | `200 OK`                    | Resumen del carrito obtenido exitosamente |
| Usuario no autenticado     | `401 Unauthorized`          | Debe iniciar sesión para continuar      |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde     |

---

### F10 — Proceso de pago

**a. Verbo HTTP:** `POST`

**b. ¿Es idempotente?** No

**c. Razón técnica:** Cada llamada inicia un nuevo proceso de pago y genera una nueva orden de compra; enviar la misma petición dos veces generaría órdenes duplicadas.

**d. Datos de entrada y salida**

*Entrada:*

| Campo           | Tipo   | Obligatorio |
|-----------------|--------|-------------|
| carrito_id      | UUID   | Sí          |
| metodo_pago     | String | Sí          |
| datos_pago      | Object | Sí          |

*Estructura de `datos_pago`:*

| Campo           | Tipo   | Obligatorio |
|-----------------|--------|-------------|
| numero_tarjeta  | String | Sí          |
| fecha_expiracion| String | Sí          |
| cvv             | String | Sí          |
| nombre_titular  | String | Sí          |

*Salida:*

| Campo    | Tipo   | Obligatorio |
|----------|--------|-------------|
| orden_id | UUID   | Sí          |
| estado   | String | Sí          |
| total    | Decimal| Sí          |

**e. Ejemplo**

*Request:*
```json
{
  "carrito_id": "c1d2e3f4-a5b6-7890-cdef-123456789012",
  "metodo_pago": "TARJETA_CREDITO",
  "datos_pago": {
    "numero_tarjeta": "4111111111111111",
    "fecha_expiracion": "12/27",
    "cvv": "123",
    "nombre_titular": "Cristian Guerrero"
  }
}
```

*Response:*
```json
{
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "estado": "PENDING",
  "total": 224800
}
```

**f. Validaciones**

*Input:*
- `carrito_id` debe ser un UUID válido
- `metodo_pago` solo acepta valores permitidos: `TARJETA_CREDITO`, `TARJETA_DEBITO`
- `numero_tarjeta` debe tener 16 dígitos
- `fecha_expiracion` debe tener formato `MM/YY` y no estar vencida
- `cvv` debe tener 3 o 4 dígitos

*De negocio:*
- El usuario debe estar autenticado
- El carrito debe pertenecer al usuario autenticado
- El carrito no puede estar vacío
- El stock de todos los productos debe estar disponible al momento del pago

**g. Códigos HTTP**

| Escenario                   | Código                      | Mensaje                                      |
|-----------------------------|-----------------------------|----------------------------------------------|
| Happy Path                  | `200 OK`                    | Proceso de pago iniciado exitosamente        |
| Carrito vacío               | `400 Bad Request`           | El carrito no contiene productos             |
| Stock insuficiente          | `409 Conflict`              | Uno o más productos no tienen stock suficiente |
| Datos de pago inválidos     | `400 Bad Request`           | Los datos de pago proporcionados no son válidos |
| Usuario no autenticado      | `401 Unauthorized`          | Debe iniciar sesión para continuar           |
| Carrito no encontrado       | `404 Not Found`             | El carrito especificado no existe            |
| Error interno del servidor  | `500 Internal Server Error` | Error inesperado, intente más tarde          |

---

### F11 — Generación de orden de compra

**a. Verbo HTTP:** `POST`

**b. ¿Es idempotente?** No

**c. Razón técnica:** Cada llamada genera una nueva orden con un identificador único; repetir la petición crearía órdenes duplicadas.

**d. Datos de entrada y salida**

*Entrada (generada internamente desde F10):*

| Campo      | Tipo    | Obligatorio |
|------------|---------|-------------|
| user_id    | UUID    | Sí          |
| carrito_id | UUID    | Sí          |
| total      | Decimal | Sí          |

*Salida:*

| Campo       | Tipo     | Obligatorio |
|-------------|----------|-------------|
| orden_id    | UUID     | Sí          |
| user_id     | UUID     | Sí          |
| items       | Array    | Sí          |
| total       | Decimal  | Sí          |
| estado      | String   | Sí          |
| fecha       | DateTime | Sí          |

**e. Ejemplo**

*Response:*
```json
{
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "user_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "items": [
    {
      "producto_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
      "nombre": "Camiseta Running Pro",
      "precio": 89900,
      "cantidad": 2,
      "subtotal": 179800
    }
  ],
  "total": 179800,
  "estado": "PENDING",
  "fecha": "2025-04-09T14:30:00Z"
}
```

**f. Validaciones**

*De negocio:*
- La orden solo se genera si el carrito tiene al menos un producto
- La orden se crea con estado `PENDING` mientras se procesa el pago
- El total de la orden debe coincidir con el total calculado del carrito

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                 |
|----------------------------|-----------------------------|-----------------------------------------|
| Happy Path                 | `201 Created`               | Orden de compra generada exitosamente   |
| Carrito inválido           | `400 Bad Request`           | El carrito no es válido o está vacío    |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde     |

---

### F12 — Pago aprobado

**a. Verbo HTTP:** `PATCH`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** Actualizar una orden al estado `PAID` múltiples veces produce el mismo resultado; una orden ya pagada no cambia de estado al recibir la misma notificación.

**d. Datos de entrada y salida**

*Entrada:*

| Campo            | Tipo   | Obligatorio |
|------------------|--------|-------------|
| orden_id         | UUID   | Sí          |
| estado_pago      | String | Sí          |
| referencia_pago  | String | Sí          |

*Salida:*

| Campo              | Tipo     | Obligatorio |
|--------------------|----------|-------------|
| orden_id           | UUID     | Sí          |
| estado             | String   | Sí          |
| total              | Decimal  | Sí          |
| fecha              | DateTime | Sí          |
| transaction_id     | UUID     | Sí          |
| items              | Array    | Sí          |

**e. Ejemplo**

*Request:*
```json
{
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "estado_pago": "APPROVED",
  "referencia_pago": "REF-20250409-98765"
}
```

*Response:*
```json
{
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "estado": "PAID",
  "total": 179800,
  "fecha": "2025-04-09T14:31:00Z",
  "transaction_id": "e5f6a7b8-c9d0-1234-efab-345678901234",
  "items": [
    {
      "producto_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
      "nombre": "Camiseta Running Pro",
      "cantidad": 2,
      "subtotal": 179800
    }
  ]
}
```

**f. Validaciones**

*Input:*
- `orden_id` debe ser un UUID válido y existir en el sistema
- `estado_pago` debe ser `APPROVED`
- `referencia_pago` no puede estar vacío

*De negocio:*
- La orden debe estar en estado `PENDING` para poder ser actualizada a `PAID`
- Al aprobar el pago se descuenta el stock de cada producto de la orden
- Se debe generar un `transaction_id` único (ver F14)
- El carrito asociado debe limpiarse tras la aprobación

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                 |
|----------------------------|-----------------------------|-----------------------------------------|
| Happy Path                 | `200 OK`                    | Pago aprobado, orden actualizada        |
| Orden no encontrada        | `404 Not Found`             | La orden especificada no existe         |
| Estado de orden inválido   | `409 Conflict`              | La orden no se encuentra en estado PENDING |
| Datos inválidos            | `400 Bad Request`           | Los datos proporcionados no son válidos |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde     |

---

### F13 — Pago rechazado

**a. Verbo HTTP:** `PATCH`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** Actualizar una orden al estado `REJECTED` múltiples veces produce el mismo resultado; el stock no se ve afectado en ninguna de las llamadas.

**d. Datos de entrada y salida**

*Entrada:*

| Campo           | Tipo   | Obligatorio |
|-----------------|--------|-------------|
| orden_id        | UUID   | Sí          |
| estado_pago     | String | Sí          |
| motivo_rechazo  | String | No          |

*Salida:*

| Campo          | Tipo     | Obligatorio |
|----------------|----------|-------------|
| orden_id       | UUID     | Sí          |
| estado         | String   | Sí          |
| motivo_rechazo | String   | No          |
| fecha          | DateTime | Sí          |
| puede_reintentar | Boolean | Sí         |

**e. Ejemplo**

*Request:*
```json
{
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "estado_pago": "REJECTED",
  "motivo_rechazo": "Fondos insuficientes"
}
```

*Response:*
```json
{
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "estado": "REJECTED",
  "motivo_rechazo": "Fondos insuficientes",
  "fecha": "2025-04-09T14:31:00Z",
  "puede_reintentar": true
}
```

**f. Validaciones**

*Input:*
- `orden_id` debe ser un UUID válido y existir en el sistema
- `estado_pago` debe ser `REJECTED`

*De negocio:*
- La orden debe estar en estado `PENDING` para poder ser rechazada
- El stock de los productos no se modifica
- El carrito del usuario se conserva para permitir reintentar el pago

**g. Códigos HTTP**

| Escenario                  | Código                      | Mensaje                                     |
|----------------------------|-----------------------------|---------------------------------------------|
| Happy Path                 | `200 OK`                    | Pago rechazado, puede reintentar el proceso |
| Orden no encontrada        | `404 Not Found`             | La orden especificada no existe             |
| Estado de orden inválido   | `409 Conflict`              | La orden no se encuentra en estado PENDING  |
| Datos inválidos            | `400 Bad Request`           | Los datos proporcionados no son válidos     |
| Error interno del servidor | `500 Internal Server Error` | Error inesperado, intente más tarde         |

---

### F14 — Identificador de transacción

**a. Verbo HTTP:** `GET`

**b. ¿Es idempotente?** Sí

**c. Razón técnica:** `GET` es de solo lectura; consultar el identificador de una transacción ya existente siempre retorna el mismo valor sin modificar ningún recurso.

**d. Datos de entrada y salida**

*Entrada (path param):*

| Campo    | Tipo | Obligatorio |
|----------|------|-------------|
| orden_id | UUID | Sí          |

*Salida:*

| Campo          | Tipo     | Obligatorio |
|----------------|----------|-------------|
| transaction_id | UUID     | Sí          |
| orden_id       | UUID     | Sí          |
| user_id        | UUID     | Sí          |
| total          | Decimal  | Sí          |
| fecha          | DateTime | Sí          |
| estado         | String   | Sí          |

**e. Ejemplo**

*Request:*
```
GET /api/ordenes/d4e5f6a7-b8c9-0123-defa-234567890123/transaccion
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

*Response:*
```json
{
  "transaction_id": "e5f6a7b8-c9d0-1234-efab-345678901234",
  "orden_id": "d4e5f6a7-b8c9-0123-defa-234567890123",
  "user_id": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
  "total": 179800,
  "fecha": "2025-04-09T14:31:00Z",
  "estado": "PAID"
}
```

**f. Validaciones**

*Input:*
- `orden_id` debe ser un UUID válido

*De negocio:*
- La orden debe existir y pertenecer al usuario autenticado
- Solo las órdenes con estado `PAID` tienen un `transaction_id` asociado
- El usuario debe estar autenticado para consultar sus transacciones

**g. Códigos HTTP**

| Escenario                       | Código                      | Mensaje                                      |
|---------------------------------|-----------------------------|----------------------------------------------|
| Happy Path                      | `200 OK`                    | Transacción obtenida exitosamente            |
| Orden no encontrada             | `404 Not Found`             | La orden especificada no existe              |
| Orden no tiene pago aprobado    | `409 Conflict`              | La orden no cuenta con una transacción aprobada |
| Usuario no autenticado          | `401 Unauthorized`          | Debe iniciar sesión para continuar           |
| Sin permisos sobre la orden     | `403 Forbidden`             | No tiene permisos para consultar esta orden  |
| Error interno del servidor      | `500 Internal Server Error` | Error inesperado, intente más tarde          |


# 3. Genere el diagrama de componentes general del sistema SportLife

![img.png](docs/uml/img.png)

# 4. Genere el diagrama de componentes específicos del sistema SportLife

![img_1.png](docs/uml/img_1.png)


# 5. Genere el diagrama de clases de los modelos

![img_2.png](docs/uml/img_2.png)


# 6. Genere el diagrama de Base de Datos:

   - a. Un modelo Relacional
   - ![img_3.png](docs/uml/img_3.png)

   - b. Un modelo No relacional 
   - ![img_4.png](docs/uml/img_4.png)

---

# 7. Tipo de seguridad a implementar

Para SportLife se recomienda implementar **JWT (JSON Web Token)** sobre **HTTPS** como mecanismo principal de seguridad, complementado con los siguientes elementos:

**Autenticación con JWT**
Cuando el usuario hace login, el servidor genera un token firmado que el cliente envía en cada petición en el header `Authorization: Bearer {token}`. El servidor valida ese token sin necesidad de consultar la base de datos en cada request, lo que lo hace eficiente para una API REST.

**Ventajas para SportLife:**

| Ventaja | Aplicación en SportLife |
|---------|------------------------|
| Sin estado (stateless) | El servidor no guarda sesiones, escala fácilmente ante múltiples usuarios simultáneos |
| Expiración controlada | El token expira automáticamente, reduciendo el riesgo si es interceptado |
| Información embebida | El token puede llevar el `rol` del usuario, evitando consultas extra a la BD para saber sus permisos |
| Firma digital | El token está firmado con una clave secreta, no puede ser alterado sin invalidarse |
| Protección de endpoints | Rutas como `/carrito`, `/ordenes` y `/pagos` quedan protegidas automáticamente |

**Complementos de seguridad recomendados:**
- Hash de contraseñas con **BCrypt** — nunca guardar contraseñas en texto plano
- **Rate limiting** — limitar intentos de login fallidos para evitar fuerza bruta
- **TLS/SSL** — cifrar todo el tráfico entre cliente y servidor 
- **CORS** — controlar qué dominios pueden consumir la API 

---

# 8. Roles y permisos

Se identifican **dos roles** en SportLife:

### COMPRADOR
Es el usuario final que navega y compra productos.

| Funcionalidad | Permiso |
|---------------|---------|
| Registro y login |  Permitido sin autenticación |
| Ver catálogo y filtros |  Permitido sin autenticación |
| Ver detalle de producto |  Permitido sin autenticación |
| Gestionar su carrito |  Requiere autenticación |
| Ver resumen del carrito |  Requiere autenticación |
| Realizar pago |  Requiere autenticación |
| Ver sus órdenes e historial |  Solo las propias |
| Gestionar productos |  Denegado |
| Ver órdenes de otros usuarios |  Denegado |

### ADMINISTRADOR
Es el usuario interno que gestiona el sistema.

| Funcionalidad | Permiso |
|---------------|---------|
| Crear, editar y desactivar productos |  Permitido |
| Ver todos los productos incluyendo inactivos |  Permitido |
| Ver todas las órdenes del sistema |  Permitido |
| Gestionar usuarios |  Permitido |
| Realizar compras como usuario normal |  No aplica para su rol |

# 9. TLS/SSL en una API REST

**¿Qué es?**
TLS (Transport Layer Security) es el protocolo que cifra la comunicación entre el cliente y el servidor. Cuando una API usa HTTPS en lugar de HTTP, está usando TLS por debajo.

**¿Cómo se implementa en Spring Boot?**

1. Se obtiene un certificado SSL
2. Se configura en `application.properties`:

```properties
server.port=8443
server.ssl.key-store=classpath:keystore.p12
server.ssl.key-store-password=tu_password
server.ssl.key-store-type=PKCS12
server.ssl.key-alias=sportlife
```

3. Opcionalmente se fuerza la redirección de HTTP a HTTPS para que ninguna petición viaje sin cifrar.

**Ventajas para SportLife:**

| Ventaja | Impacto en SportLife |
|---------|----------------------|
| Cifrado del tráfico | Los datos de tarjeta y contraseñas viajan cifrados, no legibles si se interceptan |
| Autenticidad del servidor | El cliente sabe que está hablando con SportLife y no con un impostor |
| Integridad de los datos | Garantiza que los datos no fueron alterados en tránsito |
| Confianza del usuario | El navegador muestra el candado, el usuario confía en hacer pagos |
| Requisito de pasarelas de pago | La mayoría de pasarelas de pago exigen HTTPS obligatoriamente |

Sin TLS, el JWT que viaja en cada request podría ser interceptado y usado por un atacante para suplantar al usuario.

# 10. Por qué es importante usar CORS en una API REST

**¿Qué es CORS?**
CORS (Cross-Origin Resource Sharing) es un mecanismo que controla qué dominios externos tienen permiso para consumir la 
API. Por defecto, los navegadores bloquean peticiones a dominios distintos al del frontend por seguridad.