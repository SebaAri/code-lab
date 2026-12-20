-- ============================================
-- 1. CREAR BASE DE DATOS
-- ============================================
create database prueba2;
use prueba2;

-- ============================================
-- 2. CREAR TABLAS
-- ============================================
CREATE TABLE t_prueba (
    id_prueba INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    peso DECIMAL(5,2),
    comentarios TEXT,
    fecha DATE
);

CREATE TABLE t_prueba2 (
    id_prueba INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    peso DECIMAL(5,2),
    comentarios TEXT,
    fecha DATE
);

-- ============================================
-- 3. INSERTAR DATOS (ANTES de consultar/modificar)
-- ============================================
INSERT INTO t_prueba (nombre, peso, comentarios, fecha) VALUES
('pepito', 55.5, 'es un tipo super grosero', '2022-01-04'),
('jose', 70.0, 'amigo de mexico', '2022-01-06'),
('maria', 65.5, 'vive en México', '2018-03-01'),
('pedro', 80.0, NULL, '2020-05-15'),
('luis', 58.0, '', '2019-08-22'),
('ana', 72.3, 'compañero', '2021-11-30');

INSERT INTO t_prueba2 (nombre, peso, comentarios, fecha) VALUES
('carlos', 75.0, 'prueba', '2022-02-10');

-- ============================================
-- 4. VERIFICAR QUE TODO ESTÁ BIEN
-- ============================================
show tables;
describe t_prueba;
select * from t_prueba;

-- ============================================
-- 5. CONSULTAS (SELECT)
-- ============================================
select * from t_prueba where id_prueba = 2;
select peso from t_prueba;
select nombre, peso from t_prueba;
select * from t_prueba where fecha = '2022-01-04';
select * from t_prueba where nombre = 'pepito';
select * from t_prueba;
select * from t_prueba where peso between 60 and 80;
select * from t_prueba where fecha between '2018-03-01' and '2022-01-04';
select fecha from t_prueba where fecha between '2018-03-01' and '2022-01-04';
select * from t_prueba where nombre like 'p%';
select * from t_prueba where nombre like '%o';
select * from t_prueba where comentarios like '%amigo%';
select * from t_prueba where comentarios like '%mexico%' OR comentarios like '%México%';
select * from t_prueba where fecha = '2022-01-06';
select * from t_prueba where fecha = '2022-01-04' OR fecha = '2018-03-01';
select * from t_prueba where fecha = '2022-01-04' and peso = 55.5;
select * from t_prueba where nombre <> 'jose';
select * from t_prueba where comentarios IS NOT NULL AND comentarios <> '';

-- ============================================
-- 6. ORDENAR (ORDER BY)
-- ============================================
select * from t_prueba order by nombre desc;
select * from t_prueba order by nombre asc;
select * from t_prueba order by peso asc;
select * from t_prueba order by fecha asc;

-- ============================================
-- 7. AGRUPAR (GROUP BY)
-- ============================================
select comentarios from t_prueba group by comentarios;
select comentarios, count(*) as total from t_prueba group by comentarios;

-- ============================================
-- 8. MODIFICAR DATOS (UPDATE)
-- ============================================
update t_prueba set comentarios = 'hacia falta' where id_prueba = 1;
update t_prueba set fecha = '2022-01-05' where id_prueba = 3;
update t_prueba set comentarios = 'hola chavo', peso = 22 where id_prueba = 4;

-- ============================================
-- 9. ELIMINAR DATOS (DELETE)
-- ============================================
delete from t_prueba where id_prueba = 5;

-- ============================================
-- 10. TRABAJAR CON t_prueba2
-- ============================================
describe t_prueba2;
select * from t_prueba2;
truncate table t_prueba2;

-- ============================================
-- 11. VER RESULTADO FINAL
-- ============================================
select * from t_prueba;
