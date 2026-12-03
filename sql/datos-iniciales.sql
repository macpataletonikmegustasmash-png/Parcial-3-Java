-- ReparaTec · datos iniciales para PostgreSQL (Neon)
-- Los mismos registros del script de SQL Server, sin Roles ni Usuarios (esos ya están en Neon).
-- Correr UNA sola vez, con las tablas vacías, para que los ids queden del 1 al 5
-- y coincidan con las llaves foráneas. Si algo sale mal, vacía las tablas con:
-- TRUNCATE Categorias, Tecnicos, Donadores, Beneficiarios, Componentes RESTART IDENTITY CASCADE;

INSERT INTO Categorias (nombreCategoria, descripcionCategoria, estadoCategoria) VALUES
('Laptop', 'Computadoras portátiles donadas para uso escolar o administrativo', 'Activa'),
('Tableta', 'Tabletas donadas para fines educativos', 'Activa'),
('Computadora de escritorio', 'Equipos de escritorio (CPU) para salas de cómputo y consulta', 'Activa'),
('Monitor', 'Pantallas para equipos de escritorio', 'Activa'),
('Smartphone', 'Teléfonos inteligentes para comunicación y uso escolar', 'Activa');

INSERT INTO Tecnicos (especialidadTecnico, disponibilidadTecnico) VALUES
('Hardware de laptops', 'Disponible'),
('Computadoras de escritorio', 'Ocupado'),
('Tabletas y celulares', 'Disponible'),
('Pantallas', 'Disponible'),
('Software y sistemas', 'Disponible');

INSERT INTO Donadores (tipoDonador, calleDonador, numeroDonador, cpDonador) VALUES
('Empresa', 'Blvd. Hermanos Serdán', 2653, 72140),
('Persona', 'Calle 5 de Mayo', 120, 72000),
('Institución', 'Av. 40 Pte.', 3144, 72000),
('Empresa', 'Av. Juárez', 2915, 72160),
('Persona', 'Av. Reforma', 512, 72000);

INSERT INTO Donaciones (ID_donador, fechaDonacion, tipoEntregaDonacion, observacionesDonacion, estadoDonacion) VALUES
(1, '2026-09-15', 'Recolección en domicilio', 'Lote de 30 tabletas Samsung Galaxy Tab A8 con cargador', 'Recibida'),
(4, '2026-09-20', 'Entrega en sitio', 'Lote de 5 laptops Dell Latitude usadas con cargador', 'Recibida'),
(2, '2026-10-01', 'Entrega en sitio', 'Laptop personal Acer con pantalla dañada', 'Recibida'),
(3, '2026-10-05', 'Recolección en domicilio', 'Lote de 10 computadoras de escritorio dadas de baja', 'Recibida'),
(5, '2026-11-15', 'Entrega en sitio', 'Celular usado sin cargador', 'En revisión');

INSERT INTO Equipos (ID_donacion, ID_categoria, codigoInventarioEquipo, marcaEquipo, modeloEquipo, numeroSerieEquipo, procesadorEquipo, memoriaRamEquipo, almacenamientoEquipo, osEquipo, fechaRegistroEquipo, estadoEquipo) VALUES
(2, 1, 1001, 'Dell', 'Latitude 5490', '5CD8241XYZ', 'Intel Core i5-8350U', '8 GB DDR4', '256GB SSD', 'Windows 10 Pro', '2026-09-21', 'Asignado'),
(1, 2, 1002, 'Samsung', 'Galaxy Tab A8', 'R9PT40ABC1X', 'Unisoc T618', '3 GB', '32GB', 'Android 14', '2026-09-16', 'Asignado'),
(3, 1, 1003, 'Acer', 'Aspire 5 A515-51', 'NXGP4AL0047', 'Intel Core i5-7200U', '8 GB DDR4', '1TB HDD', 'Windows 10 Home', '2026-10-02', 'Asignado'),
(4, 3, 1004, 'Dell', 'OptiPlex 7050', '7HGQ2K2', 'Intel Core i5-7500', '8 GB DDR4', '500GB HDD', 'Windows 10 Pro', '2026-10-06', 'En reparación'),
(5, 5, 1005, 'Samsung', 'Galaxy S22', 'R5CT21XYZ8P', 'Snapdragon 8 Gen 1', '8 GB', '128GB', 'Android 14', '2026-11-16', 'Pendiente de diagnóstico');

INSERT INTO Historiales (ID_equipo, fechaMovimiento, tipoMovimiento, descripcionMovimiento, ubicacionAnterior, ubicacionNueva) VALUES
(1, '2026-09-21', 'Ingreso', 'El equipo llega de la donación y se registra en el inventario', 'Recepción', 'Taller'),
(1, '2026-09-24', 'Reparación terminada', 'Se amplió la memoria RAM y el equipo queda listo para asignarse', 'Taller', 'Almacén'),
(2, '2026-10-20', 'Asignación', 'La tableta se entrega a la Primaria Benito Juárez', 'Almacén', 'Primaria Benito Juárez'),
(3, '2026-11-08', 'Asignación', 'La laptop reparada se entrega al estudiante beneficiario', 'Almacén', 'Domicilio del beneficiario'),
(5, '2026-11-16', 'Ingreso', 'El celular llega de la donación y espera diagnóstico', 'Recepción', 'Taller');

INSERT INTO Beneficiarios (tipoBeneficiario, institucionBeneficiario, necesidadBeneficiario) VALUES
('Escuela', 'Primaria Benito Juárez', 'Tabletas para clases digitales en el salón'),
('Escuela', 'Secundaria Técnica 67', 'Laptops para el taller de informática'),
('Organización', 'Fundación Pablo Armando', 'Laptops para capacitación comunitaria'),
('Persona', 'Estudiante de preparatoria', 'Laptop para hacer tareas escolares'),
('Institución', 'Biblioteca Municipal', 'Computadoras de escritorio para consulta pública');

INSERT INTO Componentes (nombreComponente, marcaComponente, modeloComponente, descripcionComponente, precioComponente, existenciaComponente) VALUES
('Memoria RAM', 'Kingston', 'KVR26S19S8/8', 'Módulo SO-DIMM DDR4 de 8 GB a 2666 MHz para laptop', 450, 'Disponible'),
('Disco SSD', 'Kingston', 'A400 480GB', 'Unidad de estado sólido SATA de 480 GB', 520, 'Disponible'),
('Batería para laptop', 'Acer', 'AL15A32', 'Batería de ion de litio de 4 celdas para Aspire', 780, 'Pocas piezas'),
('Pantalla LCD', 'LG', 'LP156WH', 'Display para laptop de 15.6 pulgadas', 1150, 'Disponible'),
('Teclado', 'Dell', 'KB216', 'Teclado USB en español para equipo de escritorio', 350, 'Agotado');

INSERT INTO Solicitudes (ID_beneficiario, fechaSolicitud, motivoSolicitud, usoDestinadoSolicitud, prioridadSolicitud, estadoSolicitud, observacionesSolicitud) VALUES
(1, '2026-09-25', 'Los alumnos no cuentan con dispositivos para clases digitales', 'Clases en el salón', 'Alta', 'Aprobada', 'Requieren 30 tabletas para un grupo completo'),
(2, '2026-09-28', 'Los equipos del taller son obsoletos', 'Taller de informática', 'Alta', 'Aprobada', 'Requieren 3 laptops'),
(3, '2026-09-30', 'No cuentan con equipos para sus cursos', 'Capacitación comunitaria', 'Media', 'Aprobada', 'Requieren 2 laptops'),
(4, '2026-10-10', 'No tiene computadora en casa', 'Tareas escolares', 'Media', 'Aprobada', 'Ninguna'),
(5, '2026-10-12', 'Los equipos de consulta están dañados', 'Consulta pública', 'Baja', 'Aprobada', 'Esperan computadoras de escritorio reparadas');

INSERT INTO Asignaciones (ID_solicitud, fechaAsignacion, fechaEntregaAsignacion, condicionesEntregaAsignacion, estadoAsignacion) VALUES
(1, '2026-10-15', '2026-10-20', 'Entregar con cargadores y fundas', 'Entregada'),
(2, '2026-10-28', '2026-11-03', 'Entregar con cargador y Windows activado', 'Entregada'),
(3, '2026-10-28', '2026-11-05', 'Entregar con cargador y firma de recibido', 'Entregada'),
(4, '2026-10-20', '2026-11-08', 'Entregar con cargador y mochila', 'Entregada'),
(5, '2026-11-10', '2026-11-30', 'Entregar con teclado, mouse y cables', 'Pendiente');

INSERT INTO Evaluaciones (ID_donacion, ID_beneficiario, fechaEvaluacion, estadoFuncionamientoEvaluacion, observacionesEvaluacion, calificacionEvaluacion) VALUES
(1, 1, '2026-10-30', 'Funciona correctamente', 'Las tabletas encienden bien y la batería dura toda la jornada', 10),
(2, 2, '2026-11-13', 'Funciona correctamente', 'Rendimiento adecuado para las prácticas del taller', 9),
(2, 3, '2026-11-15', 'Funciona con fallas menores', 'Una de las laptops hace ruido en el ventilador', 8),
(3, 4, '2026-11-18', 'Funciona correctamente', 'La pantalla y la batería nuevas funcionan bien', 9),
(1, 1, '2026-11-25', 'Funciona con fallas menores', 'Dos tabletas presentan falla en el puerto de carga', 8);

INSERT INTO Diagnosticos (ID_tecnico, ID_equipo, fechaDiagnostico, problemaDiagnostico, estadoDiagnostico, reparacionDiagnostico, observacionesDiagnostico) VALUES
(1, 1, '2026-09-22', 'El equipo es lento y se congela al abrir varios programas', 'Completado', 'Ampliar RAM a 16 GB', 'El disco SSD está en buen estado'),
(4, 3, '2026-10-03', 'La pantalla muestra líneas verticales', 'Completado', 'Cambio de pantalla LCD', 'El cable flex está en buen estado'),
(1, 3, '2026-10-03', 'La batería no carga y el equipo solo enciende conectado', 'Completado', 'Reemplazo de batería', 'La batería original está inflada'),
(2, 4, '2026-10-07', 'El sistema tarda varios minutos en iniciar', 'Completado', 'Cambiar disco duro por SSD', 'Se recomienda reinstalar el sistema'),
(2, 4, '2026-10-07', 'Varias teclas del teclado no responden', 'Completado', 'Reemplazo de teclado', 'El teclado tiene líquido derramado');

INSERT INTO Reparaciones (ID_diagnostico, fechaInicioReparacion, fechaTerminoReparacion, descripcionReparacion, costoEstimadoReparacion, costoFinalReparacion, estadoReparacion) VALUES
(1, '2026-09-23', '2026-09-24', 'Se agregó un módulo de RAM de 8 GB', 500, 450, 'Terminada'),
(2, '2026-10-05', '2026-10-06', 'Se sustituyó la pantalla LCD de 15.6 pulgadas', 1200, 1150, 'Terminada'),
(3, '2026-10-05', '2026-10-05', 'Se cambió la batería por una nueva', 850, 780, 'Terminada'),
(4, '2026-10-08', '2026-10-09', 'Se instaló un SSD y se reinstaló Windows', 600, 520, 'Terminada'),
(5, '2026-11-10', NULL, 'Se reemplaza el teclado del equipo', 400, NULL, 'En proceso');

INSERT INTO DetalleComponentes (ID_componente, ID_reparacion, cantidadUtilizadaDetalle, costoUnitarioDetalle) VALUES
(1, 1, 1, 450),
(4, 2, 1, 1150),
(3, 3, 1, 780),
(2, 4, 1, 520),
(5, 5, 1, 350);

-- Comprobar: cada tabla debe tener 5 registros
SELECT (SELECT COUNT(*) FROM Categorias) AS categorias,
       (SELECT COUNT(*) FROM Tecnicos) AS tecnicos,
       (SELECT COUNT(*) FROM Donadores) AS donadores,
       (SELECT COUNT(*) FROM Donaciones) AS donaciones,
       (SELECT COUNT(*) FROM Equipos) AS equipos,
       (SELECT COUNT(*) FROM Historiales) AS historiales,
       (SELECT COUNT(*) FROM Beneficiarios) AS beneficiarios,
       (SELECT COUNT(*) FROM Componentes) AS componentes,
       (SELECT COUNT(*) FROM Solicitudes) AS solicitudes,
       (SELECT COUNT(*) FROM Asignaciones) AS asignaciones,
       (SELECT COUNT(*) FROM Evaluaciones) AS evaluaciones,
       (SELECT COUNT(*) FROM Diagnosticos) AS diagnosticos,
       (SELECT COUNT(*) FROM Reparaciones) AS reparaciones,
       (SELECT COUNT(*) FROM DetalleComponentes) AS detallecomponentes;
