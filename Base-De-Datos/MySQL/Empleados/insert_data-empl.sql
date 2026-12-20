-- Inserción de departamentos
INSERT INTO departamentos VALUES('MARK','Marketing', 'Buenos Aires', 'Rodriguez01');
INSERT INTO departamentos VALUES('SIST','Sistemas', 'Cordoba', 'Fernandez03');
INSERT INTO departamentos VALUES('REHU','Recursos Humanos','Entre Rios', 'Gutierrez04');
INSERT INTO departamentos VALUES('INGE','Ingenieria','La Plata', 'Marcos09');
INSERT INTO departamentos VALUES('CONT','Contabilidad', 'Buenos Aires', 'Suarez07');

-- Inserción de empleados
INSERT INTO empleados VALUES('G8752124H', 'Marta García', 'F', '1985-09-24', '2006-01-11', 2500.00, 500.00, 'Vendedor', NULL, 'MARK');
INSERT INTO empleados VALUES('Rodriguez01', 'Juan Rodriguez', 'M', '1978-03-15', '2000-05-20', 4500.00, 800.00, 'Director', NULL, 'MARK');
INSERT INTO empleados VALUES('Fernandez03', 'María Fernandez', 'F', '1980-07-22', '2002-09-10', 5000.00, 900.00, 'Director', NULL, 'SIST');
INSERT INTO empleados VALUES('Gutierrez04', 'Carlos Gutierrez', 'M', '1975-11-08', '1998-03-15', 4800.00, 850.00, 'Director', NULL, 'REHU');
INSERT INTO empleados VALUES('Marcos09', 'Ana Marcos', 'F', '1982-04-30', '2005-01-20', 5200.00, 950.00, 'Director', NULL, 'INGE');
INSERT INTO empleados VALUES('Suarez07', 'Pedro Suarez', 'M', '1979-08-12', '2001-06-25', 4600.00, 820.00, 'Director', NULL, 'CONT');
INSERT INTO empleados VALUES('Y5575632D', 'Adela López', 'F', '1990-05-15', '2010-03-20', 1800.00, 300.00, 'Analista', 'Fernandez03', 'SIST');
INSERT INTO empleados VALUES('R6970642B', 'Adolfo Martín', 'M', '1988-11-30', '2012-07-10', 2000.00, 350.00, 'Programador', 'Fernandez03', 'SIST');
INSERT INTO empleados VALUES('77705545E', 'Adrián Pérez', 'M', '1992-02-14', '2015-09-01', 1600.00, 250.00, 'Asistente', 'Gutierrez04', 'REHU');
INSERT INTO empleados VALUES('17087203C', 'Marcos Sánchez', 'M', '1987-06-28', '2008-11-15', 2200.00, 400.00, 'Ingeniero', 'Marcos09', 'INGE');
INSERT INTO empleados VALUES('38382980M', 'María Torres', 'F', '1991-09-03', '2013-04-22', 1900.00, 320.00, 'Contador', 'Suarez07', 'CONT');
INSERT INTO empleados VALUES('80576669X', 'Pilar Jiménez', 'F', '1989-12-17', '2011-08-30', 1750.00, 280.00, 'Analista', 'Suarez07', 'CONT');
INSERT INTO empleados VALUES('71651431Z', 'Pepe Ruiz', 'M', '1986-04-05', '2009-02-14', 2100.00, 380.00, 'Técnico', 'Marcos09', 'INGE');
INSERT INTO empleados VALUES('56399183D', 'Juan Gómez', 'M', '1993-01-20', '2016-06-10', 1500.00, 220.00, 'Auxiliar', 'Gutierrez04', 'REHU');
INSERT INTO empleados VALUES('46384486H', 'Diego Flores', 'M', '1990-08-08', '2014-01-15', 1950.00, 340.00, 'Programador', 'Fernandez03', 'SIST');
INSERT INTO empleados VALUES('67389283A', 'Marta Herrera', 'F', '1988-03-25', '2010-10-05', 2050.00, 370.00, 'Analista', 'Rodriguez01', 'MARK');
INSERT INTO empleados VALUES('41234836R', 'Irene Salas', 'F', '1991-07-12', '2015-05-20', 1650.00, 260.00, 'Asistente', 'Rodriguez01', 'MARK');
INSERT INTO empleados VALUES('82635162B', 'Juan Antonio Sáez', 'M', '1985-10-30', '2007-12-01', 2300.00, 420.00, 'Ingeniero', 'Marcos09', 'INGE');

-- Consultas de verificación
select * from departamentos;
select * from empleados;
show tables;
