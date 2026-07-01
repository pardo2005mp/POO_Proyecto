create table if not exists activos (
    id integer primary key autoincrement,
    tipo text not null,
    codigo text not null unique,
    nombre text not null,
    marca text not null,
    modelo text not null,
    laboratorio text not null,
    estado text not null,
    fecha_adquisicion text not null,
    valor_compra real not null,
    detalle1 text not null,
    detalle2 text not null
);
