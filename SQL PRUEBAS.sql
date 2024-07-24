use studiumproyecto;
CALL generar_horarios();

SET SQL_SAFE_UPDATES = 0;
SELECT * FROM studiumproyecto.horario;
SELECT * FROM studiumproyecto.pensum;
SELECT * FROM studiumproyecto.usuario;
SELECT * FROM studiumproyecto.estudiante;

Select * from studiumproyecto.cursos_completados;
select * from studiumproyecto.cursos_matriculados;
select * from studiumproyecto.cursos_pendientes;

Delete from cursos_matriculados;
DELETE FROM horario where 1=1;
ALTER TABLE horario AUTO_INCREMENT = 1;









