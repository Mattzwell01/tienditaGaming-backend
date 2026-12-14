# TienditaGaming · API (Spring Boot)

API REST de la tienda online **GameStart**. Sirve el catálogo, los pedidos, el blog,
el formulario de contacto y el panel de administración (usuarios y sesiones).

## 1. Cómo se ejecuta

```bash
./mvnw spring-boot:run      # levanta la API en http://localhost:8080
./mvnw test                 # corre las pruebas
./mvnw -DskipTests package  # genera target/tienditaGaming-backend-0.0.1-SNAPSHOT.jar
```

La base de datos es **H2 en memoria** (`jdbc:h2:mem:tienda`): los datos se crean de
cero en cada arranque a partir de `config/DatosIniciales.java` (productos, un
administrador y dos entradas de blog).

## 2. Credenciales de prueba

| Perfil | Correo | Contraseña |
|---|---|---|
| Administrador | `admin@duoc.cl` | `Admin123` |

## 3. Endpoints

### Productos
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/productos?categoria=` | Lista el catálogo; la categoría es opcional |
| GET | `/api/productos/{id}` | Detalle de un producto (404 si no existe) |
| POST | `/api/productos` | Crea un producto (201) |
| PUT | `/api/productos/{id}` | Actualiza un producto |
| DELETE | `/api/productos/{id}` | Elimina un producto (204) |

Cada producto trae además un campo `galeria`: las direcciones de sus miniaturas
separadas por coma. Se arma sola con la imagen del producto y las de otros
productos de la misma categoría; si viene vacía, la vista de detalle muestra solo
la imagen principal.

### Pedidos
| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/pedidos` | Crea el pedido y descuenta el stock (409 si no hay stock) |

### Sesiones (login propio + token)
| Método | Ruta | Descripción |
|---|---|---|
| POST | `/api/auth/registro` | Crea la cuenta y devuelve el token (201) |
| POST | `/api/auth/login` | Valida las credenciales y devuelve el token |
| GET | `/api/auth/yo` | Datos de la sesión abierta (401 si el token no sirve) |
| POST | `/api/auth/logout` | Cierra la sesión (204) |

El token viaja en el encabezado `Authorization: Bearer <token>`. Las sesiones viven
**en memoria** y vencen a las 8 horas: al reiniciar el backend hay que volver a
iniciar sesión.

### Permisos
El guard `GuardAdmin` (config/GuardAdmin.java) exige una sesión de **administrador**:

| Ruta | Sin token | Con token de cliente | Con token de administrador |
|---|---|---|---|
| `GET /api/productos` | 200 (catálogo público) | 200 | 200 |
| `POST`/`PUT`/`DELETE /api/productos` | 401 | 403 | permitido |
| `/api/usuarios` (todo) | 401 | 403 | permitido |

Se prueba así:

```bash
# sin token -> 401
curl -i -X POST -H 'Content-Type: application/json' \
  -d '{"nombre":"Prueba","categoria":"accesorio","precio":1000,"stock":1}' \
  http://localhost:8080/api/productos

# con token de administrador -> 201
TOKEN=$(curl -s -H 'Content-Type: application/json' \
  -d '{"correo":"admin@duoc.cl","password":"Admin123"}' \
  http://localhost:8080/api/auth/login | python3 -c 'import sys,json; print(json.load(sys.stdin)["token"])')

curl -i -X POST -H 'Content-Type: application/json' -H "Authorization: Bearer $TOKEN" \
  -d '{"nombre":"Prueba","categoria":"accesorio","precio":1000,"stock":1}' \
  http://localhost:8080/api/productos
```

> El preflight `OPTIONS` del navegador queda libre a propósito: no lleva credenciales y
> bloquearlo impide que el navegador envíe la petición real.

### Usuarios (panel de administración)
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/usuarios` | Lista los usuarios |
| GET | `/api/usuarios/{id}` | Muestra un usuario |
| POST | `/api/usuarios` | Crea un usuario (201) |
| PUT | `/api/usuarios/{id}` | Actualiza un usuario |
| DELETE | `/api/usuarios/{id}` | Elimina un usuario (204) |

### Blog y contacto
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/blogs` | Lista las entradas de blog (de la más nueva a la más antigua) |
| GET | `/api/blogs/{id}` | Detalle de una entrada (404 si no existe) |
| POST | `/api/contacto` | Guarda el mensaje del formulario (201) |

## 4. Formato de los errores

Todos los errores usan la misma estructura:

```json
{ "status": 400, "mensaje": "Revisa los datos marcados", "campos": { "correo": "..." } }
```

| Código | Cuándo |
|---|---|
| 400 | Faltan datos o no cumplen las reglas (el mapa `campos` dice qué corregir) |
| 401 | Credenciales incorrectas o token vencido |
| 404 | El recurso no existe |
| 409 | Correo ya registrado o stock insuficiente |

## 5. Reglas de validación que aplican en la API

- **Correo**: formato válido, máximo 100 caracteres y solo en los dominios
  `@duoc.cl`, `@profesor.duoc.cl` o `@gmail.com` (registro, login y contacto).
- **Contraseña**: obligatoria, entre 4 y 10 caracteres.
- **Nombre**: obligatorio, máximo 100 caracteres.
- **Región y comuna**: obligatorias en el registro.
- **Teléfono**: opcional, máximo 20 caracteres.
- **Producto**: nombre, categoría y precio mayores que cero; stock no negativo;
  descripción de hasta 300 caracteres.

## 6. Estructura

```
src/main/java/com/example/tienditaGaming_backend/
├── config/      CorsConfig y DatosIniciales (productos, admin y blogs)
├── controller/  AuthController, ProductoController, UsuarioController, BlogController, ContactoController, PedidoController
├── dto/         records de entrada y salida (RegistroRequest, AuthResponse, ...)
├── error/       ErrorApi, ManejadorErrores y las excepciones propias
├── model/       Producto, Pedido, Usuario, Rol, Blog, MensajeContacto
├── repository/  repositorios de JPA
├── service/     AuthService, TokenService, ProductoService, UsuarioService, BlogService, ContactoService
└── util/        HashUtil (hash de contraseñas)
```

## 7. Limitaciones conocidas

- Las sesiones están en memoria: reiniciar el backend cierra todas las sesiones.
- El hash es **SHA-256 con sal por usuario**, no BCrypt, para no agregar dependencias.
  Antes de usar esto en producción hay que migrar a Spring Security + BCrypt.
- H2 en memoria: al reiniciar se pierden los usuarios, pedidos y mensajes.
- `CorsConfig` permite solo `http://localhost:5173`, que es el origen del frontend
  en desarrollo.
