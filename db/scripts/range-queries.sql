explain analyze
SELECT first_name, last_name, date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-12-29', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1977-02-01', 'YYYY-MM-DD');

--QUERY PLAN                                                                                                                                           |
-------------------------------------------------------------------------------------------------------------------------------------------------------+
--Seq Scan on employees  (cost=0.00..1772.00 rows=47 width=14) (actual time=0.122..5.652 rows=45.00 loops=1)                                           |
--  Filter: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))|
--  Rows Removed by Filter: 9955                                                                                                                       |
--  Buffers: shared hit=1572                                                                                                                           |
--Planning Time: 0.078 ms                                                                                                                              |
--Execution Time: 5.667 ms                                                                                                                             |

--Bitmap Heap Scan on employees  (cost=5.29..320.08 rows=98 width=14) (actual time=0.117..0.529 rows=96.00 loops=1)
--  Recheck Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--  Heap Blocks: exact=92
--  Buffers: shared hit=94
--  ->  Bitmap Index Scan on idx_employees_date_of_birth  (cost=0.00..5.27 rows=98 width=0) (actual time=0.074..0.074 rows=96.00 loops=1)
--        Index Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--        Index Searches: 1
--        Buffers: shared hit=2
--Planning:
--  Buffers: shared hit=6
--Planning Time: 0.378 ms
--Execution Time: 0.652 ms

explain analyze
SELECT first_name, last_name, date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-12-29', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1977-02-01', 'YYYY-MM-DD')
order by last_name;

--Sort  (cost=323.32..323.57 rows=98 width=14) (actual time=0.613..0.617 rows=96.00 loops=1)
--  Sort Key: last_name
--  Sort Method: quicksort  Memory: 28kB
--  Buffers: shared hit=97
--  ->  Bitmap Heap Scan on employees  (cost=5.29..320.08 rows=98 width=14) (actual time=0.068..0.378 rows=96.00 loops=1)
--        Recheck Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--        Heap Blocks: exact=92
--        Buffers: shared hit=94
--        ->  Bitmap Index Scan on idx_employees_date_of_birth  (cost=0.00..5.27 rows=98 width=0) (actual time=0.032..0.032 rows=96.00 loops=1)
--              Index Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--              Index Searches: 1
--              Buffers: shared hit=2
--Planning:
--  Buffers: shared hit=11
--Planning Time: 0.470 ms
--Execution Time: 0.695 ms

explain analyze
SELECT date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-12-29', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1977-02-01', 'YYYY-MM-DD');

--Index Only Scan using idx_employees_date_of_birth on employees  (cost=0.29..6.25 rows=98 width=4) (actual time=0.021..0.026 rows=96.00 loops=1)
--  Index Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--  Heap Fetches: 0
--  Index Searches: 1
--  Buffers: shared hit=3
--Planning:
--  Buffers: shared hit=6
--Planning Time: 0.183 ms
--Execution Time: 0.079 ms


explain analyze
SELECT first_name, last_name, date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-12-29', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1977-02-01', 'YYYY-MM-DD')
	and last_name = 'Tim';

--Bitmap Heap Scan on employees  (cost=5.27..320.30 rows=1 width=14) (actual time=0.164..0.164 rows=0.00 loops=1)
--  Recheck Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--  Filter: ((last_name)::text = 'Tim'::text)
--  Rows Removed by Filter: 96
--  Heap Blocks: exact=92
--  Buffers: shared hit=94
--  ->  Bitmap Index Scan on idx_employees_date_of_birth  (cost=0.00..5.27 rows=98 width=0) (actual time=0.033..0.034 rows=96.00 loops=1)
--        Index Cond: ((date_of_birth >= to_date('1976-12-29'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1977-02-01'::text, 'YYYY-MM-DD'::text)))
--        Index Searches: 1
--        Buffers: shared hit=2
--Planning:
--  Buffers: shared hit=6
--Planning Time: 0.303 ms
--Execution Time: 0.234 ms                                                                                                               |