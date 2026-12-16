create index idx_employees_date_of_birth on employees(date_of_birth);
drop index idx_employees_date_of_birth;

--list all indexes
SELECT
    schemaname,
    tablename,
    indexname,
    indexdef
FROM pg_indexes
WHERE schemaname NOT IN ('pg_catalog', 'information_schema')
ORDER BY schemaname, tablename, indexname;