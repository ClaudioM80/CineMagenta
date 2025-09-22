CREATE DATABASE IF NOT EXISTS  mini_crud;

use mini_crud;

CREATE TABLE IF NOT EXISTS persona(
id int auto_increment primary key,
nombre varchar(50) not null,
correo varchar(100) not null);


INSERT INTO persona(nombre, correo) values
('Claudio, claudio_m@gmail.com' );



