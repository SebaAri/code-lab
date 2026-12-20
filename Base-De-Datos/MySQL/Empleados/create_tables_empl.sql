create database empleados;
use empleados;

create table departamentos (
    codDepto varchar(4) primary key,
    nombreDpto varchar(20),
    ciudad varchar(15),
    codDirector varchar(12) not null
);

create table empleados (
    nDIEmp varchar(12) primary key,
    nomEmp varchar(30),
    sexEmp varchar(1),
    fecNac date,
    fecIncorporacion date,
    salEmp float,
    comisionE float,
    cargoE varchar(15),
    jefeID varchar(12),
    codDepto1 varchar(4) not null
);
