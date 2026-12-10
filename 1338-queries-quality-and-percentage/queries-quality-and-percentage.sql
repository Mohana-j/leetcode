select query_name,round(sum(rating/position)/count(*),2) as quality,
round((sum(rating <3)/count(*))*100.0,2) as poor_query_percentage
from Queries
group by query_name;


