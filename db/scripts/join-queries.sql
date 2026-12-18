explain analyze
select e.subsidiary_id, e.employee_id, s.sale_id
from employees e
left outer join sales s
    on e.subsidiary_id=s.subsidiary_id
    and e.employee_id=s.employee_id
where upper(e.last_name) like 'WIN%'
--where lower(e.last_name) like 'WIN%'
;

--Gather  (cost=2660.67..44159.68 rows=5020 width=15) (actual time=10.281..13.600 rows=0.00 loops=1)
--  Workers Planned: 2
--  Workers Launched: 2
--  Buffers: shared hit=1572
--  ->  Parallel Hash Right Join  (cost=1660.67..42657.68 rows=2092 width=15) (actual time=1.646..1.649 rows=0.00 loops=3)
--        Hash Cond: ((s.subsidiary_id = e.subsidiary_id) AND (s.employee_id = e.employee_id))
--        Buffers: shared hit=1572
--        ->  Parallel Seq Scan on sales s  (cost=0.00..38800.94 rows=418294 width=15) (never executed)
--        ->  Parallel Hash  (cost=1660.24..1660.24 rows=29 width=9) (actual time=1.358..1.359 rows=0.00 loops=3)
--              Buckets: 1024  Batches: 1  Memory Usage: 0kB
--              Buffers: shared hit=1572
--              ->  Parallel Seq Scan on employees e  (cost=0.00..1660.24 rows=29 width=9) (actual time=3.997..3.997 rows=0.00 loops=1)
--                    Filter: (lower((last_name)::text) ~~ 'WIN%'::text)
--                    Rows Removed by Filter: 10000
--                    Buffers: shared hit=1572
--Planning:
--  Buffers: shared hit=6
--Planning Time: 0.511 ms
--Execution Time: 13.694 ms

--Gather  (cost=2660.67..44159.68 rows=5020 width=15) (actual time=17.048..121.515 rows=20.00 loops=1)
--  Workers Planned: 2
--  Workers Launched: 2
--  Buffers: shared hit=16003 read=20187
--  ->  Parallel Hash Right Join  (cost=1660.67..42657.68 rows=2092 width=15) (actual time=11.633..105.853 rows=6.67 loops=3)
--        Hash Cond: ((s.subsidiary_id = e.subsidiary_id) AND (s.employee_id = e.employee_id))
--        Buffers: shared hit=16003 read=20187
--        ->  Parallel Seq Scan on sales s  (cost=0.00..38800.94 rows=418294 width=15) (actual time=0.365..52.163 rows=334635.67 loops=3)
--              Buffers: shared hit=14431 read=20187
--        ->  Parallel Hash  (cost=1660.24..1660.24 rows=29 width=9) (actual time=1.524..1.525 rows=0.33 loops=3)
--              Buckets: 1024  Batches: 1  Memory Usage: 40kB
--              Buffers: shared hit=1572
--              ->  Parallel Seq Scan on employees e  (cost=0.00..1660.24 rows=29 width=9) (actual time=0.617..4.452 rows=1.00 loops=1)
--                    Filter: (upper((last_name)::text) ~~ 'WIN%'::text)
--                    Rows Removed by Filter: 9999
--                    Buffers: shared hit=1572
--Planning:
--  Buffers: shared hit=6
--Planning Time: 0.619 ms
--Execution Time: 121.632 ms

--Gather  (cost=1000.42..6384.88 rows=5020 width=15) (actual time=1.023..11.655 rows=20.00 loops=1)
--  Workers Planned: 1
--  Workers Launched: 1
--  Buffers: shared hit=1595
--  ->  Nested Loop Left Join  (cost=0.42..4882.88 rows=2953 width=15) (actual time=0.306..1.877 rows=10.00 loops=2)
--        Buffers: shared hit=1595
--        ->  Parallel Seq Scan on employees e  (cost=0.00..1660.24 rows=29 width=9) (actual time=0.274..1.832 rows=0.50 loops=2)
--              Filter: (upper((last_name)::text) ~~ 'WIN%'::text)
--              Rows Removed by Filter: 5000
--              Buffers: shared hit=1572
--        ->  Index Scan using idx_sales_emp on sales s  (cost=0.42..110.86 rows=27 width=15) (actual time=0.058..0.080 rows=20.00 loops=1)
--              Index Cond: ((subsidiary_id = e.subsidiary_id) AND (employee_id = e.employee_id))
--              Index Searches: 1
--              Buffers: shared hit=23
--Planning:
--  Buffers: shared hit=6
--Planning Time: 0.501 ms
--Execution Time: 11.737 ms