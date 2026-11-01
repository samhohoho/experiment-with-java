create index idx_employees_date_of_birth on employees(date_of_birth);
drop index idx_employees_date_of_birth;

select  relpages, reltuples from pg_class where relname = 'employees';