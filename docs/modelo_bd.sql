-- Mi Diccionario (DiccionarioApp) - Modelo de base de datos
-- ISW211 Programación de Dispositivos Móviles - UPAEP
-- Integrantes: José Ramón López Gasca y Joaquín Blanca Barranco
--
-- Base de datos SQLite: Diccionario.db (versión 2)
-- La crea DbHelper.onCreate() la primera vez que se abre la app.

CREATE TABLE t_palabras (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    palabra    TEXT NOT NULL,
    definicion TEXT NOT NULL,
    latitud    REAL,   -- GPS: dónde se registró la palabra (NULL si no hubo ubicación)
    longitud   REAL
);

-- Migración de la versión 1 a la 2 (DbHelper.onUpgrade), conserva las palabras existentes:
-- ALTER TABLE t_palabras ADD COLUMN latitud REAL;
-- ALTER TABLE t_palabras ADD COLUMN longitud REAL;
