select e.date_of_birth, count(*) as count
from employees e
group by e.date_of_birth
order by count desc;

explain analyze
SELECT first_name, last_name, date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-09-01', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1976-09-17', 'YYYY-MM-DD');

--QUERY PLAN                                                                                                                                           |
-------------------------------------------------------------------------------------------------------------------------------------------------------+
--Seq Scan on employees  (cost=0.00..1772.00 rows=47 width=14) (actual time=0.122..5.652 rows=45.00 loops=1)                                           |
--  Filter: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))|
--  Rows Removed by Filter: 9955                                                                                                                       |
--  Buffers: shared hit=1572                                                                                                                           |
--Planning Time: 0.078 ms                                                                                                                              |
--Execution Time: 5.667 ms                                                                                                                             |

--QUERY PLAN                                                                                                                                                     |
-----------------------------------------------------------------------------------------------------------------------------------------------------------------+
--Bitmap Heap Scan on employees  (cost=4.77..169.33 rows=47 width=14) (actual time=0.036..0.080 rows=45.00 loops=1)                                              |
--  Recheck Cond: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))    |
--  Heap Blocks: exact=45                                                                                                                                        |
--  Buffers: shared hit=47                                                                                                                                       |
--  ->  Bitmap Index Scan on idx_employees_date_of_birth  (cost=0.00..4.76 rows=47 width=0) (actual time=0.023..0.023 rows=45.00 loops=1)                        |
--        Index Cond: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))|
--        Index Searches: 1                                                                                                                                      |
--        Buffers: shared hit=2                                                                                                                                  |
--Planning:                                                                                                                                                      |
--  Buffers: shared hit=17 read=3                                                                                                                                |
--Planning Time: 0.409 ms                                                                                                                                        |
--Execution Time: 0.128 ms                                                                                                                                       |

explain analyze
SELECT first_name, last_name, date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-09-01', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1976-09-17', 'YYYY-MM-DD')
	and last_name = 'Vm';

--QUERY PLAN                                                                                                                                                     |
-----------------------------------------------------------------------------------------------------------------------------------------------------------------+
--Bitmap Heap Scan on employees  (cost=4.76..169.44 rows=1 width=14) (actual time=0.099..0.121 rows=1.00 loops=1)                                                |
--  Recheck Cond: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))    |
--  Filter: ((last_name)::text = 'Vm'::text)                                                                                                                     |
--  Rows Removed by Filter: 44                                                                                                                                   |
--  Heap Blocks: exact=45                                                                                                                                        |
--  Buffers: shared hit=47                                                                                                                                       |
--  ->  Bitmap Index Scan on idx_employees_date_of_birth  (cost=0.00..4.76 rows=47 width=0) (actual time=0.041..0.041 rows=45.00 loops=1)                        |
--        Index Cond: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))|
--        Index Searches: 1                                                                                                                                      |
--        Buffers: shared hit=2                                                                                                                                  |
--Planning:                                                                                                                                                      |
--  Buffers: shared hit=3                                                                                                                                        |
--Planning Time: 0.223 ms                                                                                                                                        |
--Execution Time: 0.188 ms                                                                                                                                       |

explain analyze SELECT date_of_birth
FROM employees
WHERE date_of_birth >= TO_DATE('1976-09-01', 'YYYY-MM-DD')
    AND date_of_birth <= TO_DATE('1976-09-17', 'YYYY-MM-DD');

--QUERY PLAN                                                                                                                                               |
-----------------------------------------------------------------------------------------------------------------------------------------------------------+
--Index Only Scan using idx_employees_date_of_birth on employees  (cost=0.29..5.23 rows=47 width=4) (actual time=0.022..0.027 rows=45.00 loops=1)          |
--  Index Cond: ((date_of_birth >= to_date('1976-09-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-09-17'::text, 'YYYY-MM-DD'::text)))|
--  Heap Fetches: 0                                                                                                                                        |
--  Index Searches: 1                                                                                                                                      |
--  Buffers: shared hit=3                                                                                                                                  |
--Planning:                                                                                                                                                |
--  Buffers: shared hit=3                                                                                                                                  |
--Planning Time: 0.152 ms                                                                                                                                  |
--Execution Time: 0.051 ms                                                                                                                                 |