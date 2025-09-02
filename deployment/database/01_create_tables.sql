CREATE TABLE "estados" (
	"id" SMALLSERIAL UNIQUE,
	"nombre" VARCHAR(64) NOT NULL UNIQUE,
	"descripcion" VARCHAR(255),
	PRIMARY KEY("id")
);

CREATE TABLE "tipos_prestamo" (
	"id" SMALLSERIAL UNIQUE,
	"nombre" VARCHAR(255) NOT NULL UNIQUE,
	"monto_minimo" NUMERIC(12,2) NOT NULL,
	"monto_maximo" NUMERIC(12,2) NOT NULL,
	"tasa_interes" DECIMAL(5,2) NOT NULL,
	"validacion_automatica" BOOLEAN DEFAULT true,
	PRIMARY KEY("id")
);

CREATE TABLE "solicitudes" (
	"id" SERIAL UNIQUE,
	"monto" NUMERIC(10,2) NOT NULL,
	"plazo" SMALLINT NOT NULL,
	"email" VARCHAR(255) NOT NULL CHECK (email ~ '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,63}$'),
	"id_estado" SMALLINT NOT NULL,
	"id_tipo_prestamo" SMALLINT NOT NULL,
	PRIMARY KEY("id")
);

ALTER TABLE "solicitudes"
ADD FOREIGN KEY("id_tipo_prestamo") REFERENCES "tipos_prestamo"("id");

ALTER TABLE "solicitudes"
ADD FOREIGN KEY("id_estado") REFERENCES "estados"("id");