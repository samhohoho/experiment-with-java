explain analyse
select e.first_name, e.last_name
from employees e 
where e.employee_id = 123
and e.subsidiary_id = 30

--QUERY PLAN                                                                                                                  |
------------------------------------------------------------------------------------------------------------------------------+
--Index Scan using employees_pk on employees e  (cost=0.29..8.30 rows=1 width=10) (actual time=0.029..0.030 rows=1.00 loops=1)|
--  Index Cond: ((employee_id = '123'::numeric) AND (subsidiary_id = '30'::numeric))                                          |
--  Index Searches: 1                                                                                                         |
--  Buffers: shared hit=3                                                                                                     |
--Planning Time: 0.080 ms                                                                                                     |
--Execution Time: 0.055 ms                                                                                                    |

explain analyse
select e.first_name, e.last_name
from employees e 
where e.employee_id = 123

--QUERY PLAN                                                                                                                  |
------------------------------------------------------------------------------------------------------------------------------+
--Index Scan using employees_pk on employees e  (cost=0.29..8.30 rows=1 width=10) (actual time=0.328..0.331 rows=2.00 loops=1)|
--  Index Cond: (employee_id = '123'::numeric)                                                                                |
--  Index Searches: 1                                                                                                         |
--  Buffers: shared hit=3 read=1                                                                                              |
--Planning Time: 0.105 ms                                                                                                     |
--Execution Time: 0.372 ms                                                                                                    |

--QUERY PLAN                                                                                                       
-------------------------------------------------------------------------------------------------------------------
--Index Scan using employees_pk on employees e  (cost=0.29..8.30 rows=1 width=10) (actual time=0.046..0.049 rows=2.
--  Index Cond: (employee_id = '123'::numeric)                                                                     
--  Index Searches: 1                                                                                              
--  Buffers: shared hit=4                                                                                          
--Planning Time: 0.064 ms                                                                                          
--Execution Time: 0.074 ms                                                                                         

explain analyse
select e.first_name, e.last_name
from employees e 
where e.subsidiary_id = 30

--QUERY PLAN                                                                                                      |
------------------------------------------------------------------------------------------------------------------+
--Seq Scan on employees e  (cost=0.00..1697.00 rows=1000 width=10) (actual time=0.024..2.522 rows=1000.00 loops=1)|
--  Filter: (subsidiary_id = '30'::numeric)                                                                       |
--  Rows Removed by Filter: 9000                                                                                  |
--  Buffers: shared hit=1572                                                                                      |
--Planning Time: 0.077 ms                                                                                         |
--Execution Time: 2.584 ms                                                                                        |

explain analyse
select first_name, last_name, date_of_birth
from employees
where date_of_birth >= TO_DATE('1976-08-01', 'YYYY-MM-DD')
and date_of_birth <= TO_DATE('1976-08-09', 'YYYY-MM-DD')

--QUERY PLAN                                                                                                                                           |
-------------------------------------------------------------------------------------------------------------------------------------------------------+
--Seq Scan on employees  (cost=0.00..1772.00 rows=20 width=14) (actual time=0.278..5.538 rows=17.00 loops=1)                                           |
--  Filter: ((date_of_birth >= to_date('1976-08-01'::text, 'YYYY-MM-DD'::text)) AND (date_of_birth <= to_date('1976-08-09'::text, 'YYYY-MM-DD'::text)))|
--  Rows Removed by Filter: 9983                                                                                                                       |
--  Buffers: shared hit=1572                                                                                                                           |
--Planning Time: 0.114 ms                                                                                                                              |
--Execution Time: 5.555 ms                                                                                                                             |