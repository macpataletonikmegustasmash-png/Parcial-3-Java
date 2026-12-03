-- ReparaTec · versión PostgreSQL (Neon)
-- Solo estructura: las 16 tablas del script final de SQL Server, con los mismos nombres de columna.
-- No lleva CREATE DATABASE ni USE: en Neon ya estás conectado a tu base (neondb).

-- 0. Borrar las tablas anteriores (las del login de prueba) para crearlas de nuevo.
--    CASCADE quita también las llaves foráneas que dependan de ellas.
--    OJO: esto borra los datos que haya, incluida la cuenta de administrador.
DROP TABLE IF EXISTS DetalleComponentes, Reparaciones, Diagnosticos, Evaluaciones, Asignaciones,
    Solicitudes, Componentes, Beneficiarios, Historiales, Equipos, Donaciones, Donadores,
    Tecnicos, Categorias, Usuarios, Roles CASCADE;

-- IDENTITY de SQL Server  ->  GENERATED ALWAYS AS IDENTITY en PostgreSQL
-- (igual que en SQL Server, el id lo pone la base de datos y no se escribe en el INSERT)

CREATE TABLE Roles (
    ID_rol INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombreRol VARCHAR(30),
    descripcionRol VARCHAR(200),
    estadoRol VARCHAR(20)
);

CREATE TABLE Usuarios (
    ID_usuario INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_rol INT,
    nombreUsuario VARCHAR(50),
    apUsuario VARCHAR(50),
    amUsuario VARCHAR(50),
    correoUsuario VARCHAR(50) UNIQUE,
    contrasenaUsuario VARCHAR(100),
    telefonoUsuario VARCHAR(15),
    -- DEFAULT: si el INSERT no manda estas columnas (como el registro de la API), se llenan solas
    fechaRegistroUsuario DATE DEFAULT CURRENT_DATE,
    estadoUsuario VARCHAR(20) DEFAULT 'activo',
    FOREIGN KEY (ID_rol) REFERENCES Roles (ID_rol)
);

CREATE TABLE Categorias (
    ID_categoria INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombreCategoria VARCHAR(30),
    descripcionCategoria VARCHAR(200),
    estadoCategoria VARCHAR(20)
);

CREATE TABLE Tecnicos (
    ID_tecnico INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    especialidadTecnico VARCHAR(30),
    disponibilidadTecnico VARCHAR(20)
);

CREATE TABLE Donadores (
    ID_donador INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipoDonador VARCHAR(30),
    calleDonador VARCHAR(50),
    numeroDonador INT,
    cpDonador INT
);

CREATE TABLE Donaciones (
    ID_donacion INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_donador INT,
    fechaDonacion DATE,
    tipoEntregaDonacion VARCHAR(30),
    observacionesDonacion VARCHAR(200),
    estadoDonacion VARCHAR(20),
    FOREIGN KEY (ID_donador) REFERENCES Donadores (ID_donador)
);

CREATE TABLE Equipos (
    ID_equipo INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_donacion INT,
    ID_categoria INT,
    codigoInventarioEquipo INT,
    marcaEquipo VARCHAR(30),
    modeloEquipo VARCHAR(30),
    numeroSerieEquipo VARCHAR(30),
    procesadorEquipo VARCHAR(30),
    memoriaRamEquipo VARCHAR(30),
    almacenamientoEquipo VARCHAR(10),
    osEquipo VARCHAR(30),
    fechaRegistroEquipo DATE,
    estadoEquipo VARCHAR(30),
    FOREIGN KEY (ID_donacion) REFERENCES Donaciones (ID_donacion),
    FOREIGN KEY (ID_categoria) REFERENCES Categorias (ID_categoria)
);

CREATE TABLE Historiales (
    ID_historial INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_equipo INT,
    fechaMovimiento DATE,
    tipoMovimiento VARCHAR(30),
    descripcionMovimiento VARCHAR(200),
    ubicacionAnterior VARCHAR(50),
    ubicacionNueva VARCHAR(50),
    FOREIGN KEY (ID_equipo) REFERENCES Equipos (ID_equipo)
);

CREATE TABLE Beneficiarios (
    ID_beneficiario INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tipoBeneficiario VARCHAR(30),
    institucionBeneficiario VARCHAR(50),
    necesidadBeneficiario VARCHAR(200)
);

CREATE TABLE Componentes (
    ID_componente INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombreComponente VARCHAR(50),
    marcaComponente VARCHAR(30),
    modeloComponente VARCHAR(30),
    descripcionComponente VARCHAR(200),
    precioComponente INT,
    existenciaComponente VARCHAR(20)
);

CREATE TABLE Solicitudes (
    ID_solicitud INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_beneficiario INT,
    fechaSolicitud DATE,
    motivoSolicitud VARCHAR(200),
    usoDestinadoSolicitud VARCHAR(30),
    prioridadSolicitud VARCHAR(20),
    estadoSolicitud VARCHAR(20),
    observacionesSolicitud VARCHAR(200),
    FOREIGN KEY (ID_beneficiario) REFERENCES Beneficiarios (ID_beneficiario)
);

CREATE TABLE Asignaciones (
    ID_asignacion INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_solicitud INT,
    fechaAsignacion DATE,
    fechaEntregaAsignacion DATE,
    condicionesEntregaAsignacion VARCHAR(50),
    estadoAsignacion VARCHAR(20),
    FOREIGN KEY (ID_solicitud) REFERENCES Solicitudes (ID_solicitud)
);

CREATE TABLE Evaluaciones (
    ID_evaluacion INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_donacion INT,
    ID_beneficiario INT,
    fechaEvaluacion DATE,
    estadoFuncionamientoEvaluacion VARCHAR(50),
    observacionesEvaluacion VARCHAR(200),
    calificacionEvaluacion INT,
    FOREIGN KEY (ID_donacion) REFERENCES Donaciones (ID_donacion),
    FOREIGN KEY (ID_beneficiario) REFERENCES Beneficiarios (ID_beneficiario)
);

CREATE TABLE Diagnosticos (
    ID_diagnostico INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_tecnico INT,
    ID_equipo INT,
    fechaDiagnostico DATE,
    problemaDiagnostico VARCHAR(200),
    estadoDiagnostico VARCHAR(20),
    reparacionDiagnostico VARCHAR(100),
    observacionesDiagnostico VARCHAR(200),
    FOREIGN KEY (ID_tecnico) REFERENCES Tecnicos (ID_tecnico),
    FOREIGN KEY (ID_equipo) REFERENCES Equipos (ID_equipo)
);

CREATE TABLE Reparaciones (
    ID_reparacion INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_diagnostico INT,
    fechaInicioReparacion DATE,
    fechaTerminoReparacion DATE,
    descripcionReparacion VARCHAR(200),
    costoEstimadoReparacion INT,
    costoFinalReparacion INT,
    estadoReparacion VARCHAR(20),
    FOREIGN KEY (ID_diagnostico) REFERENCES Diagnosticos (ID_diagnostico)
);

CREATE TABLE DetalleComponentes (
    ID_detalleComponente INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    ID_componente INT,
    ID_reparacion INT,
    cantidadUtilizadaDetalle INT,
    costoUnitarioDetalle INT,
    FOREIGN KEY (ID_componente) REFERENCES Componentes (ID_componente),
    FOREIGN KEY (ID_reparacion) REFERENCES Reparaciones (ID_reparacion)
);

-- Comprobar: deben salir las 16 tablas
SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' ORDER BY table_name;
