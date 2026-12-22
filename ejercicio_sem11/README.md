# Ejercicio (semestre 11)

`comentarios-mvc/` es una aplicación web que recibe y lista comentarios, hecha con
**Java MVC 1.0 (JSR 371)**, CDI y Bean Validation. Parte de la plantilla
[mvc-1.0-blank](https://github.com/making/mvc-1.0-blank).

- `CommentController`: muestra y recibe el formulario, con protección CSRF
- `CommentForm`: valida el comentario (de 1 a 10 letras o números)
- `Comments`: guarda los comentarios en memoria

`Main.java` y `Mensaje.java` son archivos sueltos de práctica.

## Uso

Requiere Maven y un JDK 8 o superior.

```
cd comentarios-mvc
mvn package
```

El archivo `target/comentarios-mvc-1.0.war` se despliega en un servidor Java EE 7.

## Contexto

Curso CSI, semestre 11, Ingeniería de Sistemas.
