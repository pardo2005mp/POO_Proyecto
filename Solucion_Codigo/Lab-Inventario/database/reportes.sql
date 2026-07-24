select tipo,
       count(*) as cantidad,
       round(sum(valor_compra), 2) as valor_total
from activos
group by tipo
order by tipo;

select laboratorio,
       count(*) as cantidad,
       round(sum(valor_compra), 2) as valor_inventario
from activos
group by laboratorio
order by 3 desc;

select estado,
       count(*) as cantidad
from activos
group by estado
order by 2 desc;
