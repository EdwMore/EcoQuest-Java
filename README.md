# 🌿 EcoQuest

**EcoQuest** es una aplicación de consola desarrollada en Java que permite gestionar misiones ecológicas y registrar la participación de voluntarios. 

---

## 🛠 Tecnologías utilizadas

- Java 21
- Programación orientada a objetos (POO)
- Colecciones de Java (`HashMap`, `ArrayList`, `List`, etc.)
- Manejo de excepciones personalizadas

---

## 🚀 Funcionalidades principales

- Registrar voluntarios con habilidades específicas.
- Registrar misiones ecológicas con dificultad.
- Asignar voluntarios a misiones (evitando repeticiones).
- Marcar misiones como completadas y otorgar puntos eco.
- Buscar voluntarios por habilidad o por misiones completadas.
- Reportar voluntarios con más misiones realizadas, misiones pendientes, completada y estadisticas de impacto.
- Validación de entrada del usuario (menús interactivos, opciones limitadas, etc.)

---

## 📌 Notas

- El menú es interactivo y basado en consola.
- El sistema valida que el usuario seleccione opciones correctas (por ejemplo: dificultad debe ser "Baja", "Media" o "Alta").
- Los datos no se guardan en archivos ni en bases de datos (persistencia en memoria).

---

## 📸 Ejemplo de uso

```
========== ECOQUEST MENU ==========
1. Registrar Voluntario.
2. Registrar Misiones.
3. Registrar Puntos Eco.
4. Asignar Voluntarios a Misión.
5. Completar Misión.
6. Buscar Voluntarios.
7. Buscar Voluntarios Por Habilidad.
8. Buscar Voluntarios Por Misión.
9. Reportes.
10. Salir.

Seleccione una opción: 1

========== REGISTRAR VOLUNTARIO ==========
ID: V001
Nombre: EDWIN
Habilidades (separadas por comas): ALTO
Voluntario registrado con exito.
Presione Enter para Continuar.

Seleccione una opción: 2

========== REGISTRAR MISIÓN ==========
ID: M001
Descripcion: PLANTAR
Ubicacion: RIO
Dificultad (Baja, Media, Alta): MEDIA

Tipo Mision.
1. Plantación.
2. Limpieza.
3. Educacion.
Seleccione una opcion: 2
Metros a limpiar: 40
Mision registrada con exito.
Presione Enter para Continuar.

Seleccione una opción: 4

========== ASIGNAR VOLUNTARIOS ==========
ID Voluntario: V001
ID Mision: M001
Voluntario asignado a la mision.
Presione Enter para Continuar.

Seleccione una opción: 5

========== COMPLETAR MISIÓN ==========
ID Mision: M001
EDWIN Ganaste 20 puntos
Mision M001 completada con exito.
Presione Enter para Continuar.

Seleccione una opción: 6

========== VOLUNTARIOS ==========

ID         | Nombre               | Habilidades          | Misiones             | Total      | Puntos
---------------------------------------------------------------------------------------------------
V001       | EDWIN                | ALTO                 | M001                 | 1          | 20        
Presione Enter para Continuar.

Seleccione una opción: 7

Habilidad a buscar: ALTO

========== HABILIDAD ==========

ID         | Nombre               | Habilidades          | Misiones             | Total      | Puntos
---------------------------------------------------------------------------------------------------
V001       | EDWIN                | ALTO                 | M001                 | 1          | 20
Presione Enter para Continuar.

Seleccione una opción: 8

ID mision: M001

========== MISIONES ==========

ID         | Nombre               | Habilidades          | Misiones             | Total      | Puntos
---------------------------------------------------------------------------------------------------
V001       | EDWIN                | ALTO                 | M001                 | 1          | 20
Presione Enter para Continuar.

Seleccione una opción: 9

========== MÁS MISIONES ==========

ID         | Nombre               | Habilidades          | Misiones             | Total      | Puntos    
---------------------------------------------------------------------------------------------------
V001       | EDWIN                | ALTO                 | M001                 | 1          | 20

No hay misiones pendientes.

========== COMPLETADAS ==========

DIFICULTAD: MEDIA
ID       | DESCRIPCION                    | FECHA
-----------------------------------------------------------------------
M001     | PLANTAR                        | 2025-08-07

========= ESTADISTICAS DE IMPACTO =========

ARBOLES PLANTADOS         | METROS LIMPIOS            | PERSONAS CONCIENTIZADAS
-------------------------------------------------------------------------------
0                         | 40                        | 0
Presione Enter para Continuar.

Seleccione una opción: 10
Saliendo...
Gracias por usar EcoQuest.
```

---

## ✍️ Autor

- **[Edwin Moreno]**
- Estudiante de Ingeniería de Software
- Año: 2025

---