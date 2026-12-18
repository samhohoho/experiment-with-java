explain analyze
select e.subsidiary_id, e.employee_id, s.sale_id
from employees e
left outer join sales s
    on e.subsidiary_id=s.subsidiary_id
    and e.employee_id=s.employee_id
where lower(e.last_name) like 'WIN%';