select g.name AS Gender, t.name AS Type, count(*) AS Total
from user u
join gender g on u.gender_id = g.id
join account a on u.id = a.user_id
join ac_type t on a.type_id = t.id
group by g.name, t.name
having count(*) >10
order by g.name asc, t.name asc;