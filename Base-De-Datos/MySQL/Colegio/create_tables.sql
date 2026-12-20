
create database Colegio;
use Colegio;
create table ALUMNO(
					N_matricula int auto_increment,
                    Nombre varchar (30),
                    FechaNacimiento date,
                    Telefono int,
                    primary key (N_matricula)
                    );
create table PROFESOR(
					  id_P int auto_increment,
					  Nombre varchar (30),
                      Especialidad varchar (60),
                      Telefono int,
					  primary key (id_P)
                       );                    
create table ASIGNATURA(
					    Codigo_asignatura int auto_increment,
                        id_P1 int ,
						Nombre varchar (30),
					    primary key (Codigo_asignatura),
					    foreign key (id_P1) references PROFESOR (id_P)
                        );

create table ALUMNO_VS_ASIGNATURA( 
								 id int auto_increment,
								 N_Matricula1 int,
                                 Codigo_asignatura1 int,
                                 primary key (id),
								 foreign key (N_Matricula1) references ALUMNO(N_Matricula),
								 foreign key (Codigo_asignatura1) references ASIGNATURA(Codigo_asignatura)
                                  );
