create index idx_employees_date_of_birth on employees(date_of_birth);
drop index idx_employees_date_of_birth;

CREATE INDEX idx_emp_up_name ON employees (UPPER(last_name));

CREATE INDEX idx_sales_emp ON sales (subsidiary_id, employee_id);
drop index idx_sales_emp;

--list all indexes
SELECT
    schemaname,
    tablename,
    indexname,
    indexdef
FROM pg_indexes
WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
ORDER BY schemaname, tablename, indexname;