
# UD03CP03 - Agenda Servidor y Cliente TCP

Proyecto en Java que implementa una arquitectura cliente-servidor TCP para la gestión de una agenda de contactos telefónicos.

## Características

- **Servidor TCP (`ServidorAgenda`)**:
    - Escucha en el puerto `5150`.
    - Mantiene los contactos en memoria utilizando una estructura concurrente (`ConcurrentHashMap<String, String>`).
    - Incluye contactos precargados al iniciar.
    - Procesa los comandos:
        - `ADD <nombre> <telefono>`: Guarda o actualiza el contacto y responde `OK_GUARDADO`.
        - `SEARCH <nombre>`: Busca el contacto en la agenda y responde `TELEFONO: <numero>` o `NO_ENCONTRADO`.
        - `LIST`: Devuelve todos los contactos en una sola línea separados por punto y coma (`;`), o `AGENDA_VACIA` si no hay contactos.
        - `EXIT`: Cierra la conexión con el cliente.
- **Cliente TCP (`ClienteAgenda`)**:
    - Conecta con el servidor en `127.0.0.1:5150`.
    - Dispone de un menú interactivo por consola para añadir, buscar, listar contactos o salir.
    - Envía los comandos correspondientes y muestra las respuestas del servidor.

## Ejecución

1. Compilar y ejecutar `ServidorAgenda` (escuchará en el puerto 5150).
2. Ejecutar `ClienteAgenda` e interactuar mediante el menú numérico (1-4) o escribiendo comandos directos.

## Ejemplo de Comandos
- `ADD Carlos 600112233`
- `SEARCH Juan`
- `SEARCH Inexistente`
- `EXIT` 