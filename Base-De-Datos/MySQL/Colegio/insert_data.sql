-- la insercion de datos de la tabla alumno es realizada con el siguiente procedimiento almacenado:                               
call Pa_Insertardatos('Patricia Carro', '1991-05-25',4113327);
call MostrarTalumno;   
-- la insercion de datos de la tabla profesor es realizada con el siguiente procedimiento almacenado:
call Pa_InsertarProfes('Teresa Miner', 'Religion', 4779080);                                 
call Pa_MostrarProfes;
-- la insercion de datos de la tabla asignatura es realizada con el siguiente procedimiento almacenado:
call InsertarAsignatu ('Biologia');
call MostrarNomAsig;
select * from alumno_vs_asignatura;
select count( * ) as registros from alumno;
-- la insercion de datos de la tabla alumno_vs_asignatura es realizada con el siguiente procedimiento almacenado:
call MostrarAlumVsAsig;
call InsertarAlumVsAsig(1,2);

select alu.Nombre as Alumno, asig.Nombre as Asignatura, prof.Nombre as Profesor from alumno as alu inner join alumno_vs_asignatura as aluasig
on alu.N_matricula = aluasig.N_Matricula1
inner join asignatura as asig on aluasig.Codigo_asignatura1 = asig.Codigo_asignatura
inner join profesor as prof on asig.id_P1 = prof.id_P;
