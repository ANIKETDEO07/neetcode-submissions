-- Write your query below
select o.customer_id, c.customer_name
from customers c inner join orders o 
on c.customer_id=o.customer_id
group by o.customer_id,c.customer_name
Having count(distinct(product_name))=3;