--employees

select e.date_of_birth, count(*) as count
from employees e
group by e.date_of_birth
order by e.date_of_birth;

select e.last_name, count(*)
from employees e
where date_of_birth >= TO_DATE('1976-12-29', 'YYYY-MM-DD')
    and date_of_birth <= TO_DATE('1977-02-01', 'YYYY-MM-DD')
group by e.last_name;

select  relpages, reltuples from pg_class where relname = 'employees';