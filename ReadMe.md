11. ¿Cuál es la diferencia entre @RestController y 
@Controller en Spring Boot?

La principal diferencia es el tipo de respuesta que 
envían.

@Controller

Se utiliza para aplicaciones web que muestran páginas 
HTML.

@RestController

Se utiliza para crear APIs REST. En lugar de devolver
una página HTML, devuelve datos como JSON.

12. ¿Por qué se usan DTOs en lugar de exponer 
directamente la entidad JPA?


Se utilizan DTOs (Objetos de Transferencia de Datos) en 
lugar de exponer entidades JPA directamente para lograr 
una separación de responsabilidades y un encapsulamiento 
efectivo. Las entidades representan el modelo de base de 
datos, mientras que los DTOs están diseñados 
específicamente para el intercambio de datos con el 
cliente o entre capas de software.

13. ¿Qué ventaja tiene @PrePersist sobre asignar la 
fecha en el constructor de la entidad?

13. ¿Qué ventaja tiene @PrePersist sobre asignar la 
fecha en el constructor de la entidad?

@PrePersist ejecuta un método justo antes de guardar la 
entidad en la base de datos.

Ventajas
Siempre asigna la fecha al guardar el registro.
No depende de que el programador recuerde hacerlo.
Mantiene el código más limpio.
Evita errores cuando una entidad se crea de distintas 
maneras.

14. ¿Qué diferencia hay entre spring.jpa.hibernate.
ddl-auto=update y ddl-auto=create? ¿Cuál usarías en 
producción y por qué?
ddl-auto=create

Cada vez que inicia la aplicación:

Borra todas las tablas.
Las vuelve a crear.
Se pierden todos los datos.

Es útil para pruebas y desarrollo.

ddl-auto=update

Cuando inicia la aplicación:

Mantiene las tablas existentes.
Solo agrega o modifica columnas cuando es necesario.
Conserva los datos.

Es útil durante el desarrollo porque no elimina la 
información.

¿Cuál usaría en producción?

En producción no usaría create, porque eliminaría toda 
la información de los usuarios.

15. Si esta API fuera a producción con usuarios reales, 
menciona al menos 3 cambios que harías en la 
configuración o arquitectura.

Haría, por ejemplo, los siguientes cambios:

1. Implementar seguridad

Usaría Spring Security con autenticación mediante JWT 
para que solo los usuarios autorizados puedan acceder a 
la API.

2. Agregar validaciones con @Valid para verificar que los datos enviados sean correctos.

3. Documentar la API con Swagger para que otros desarrolladores puedan entender y probar los endpoints fácilmente.

