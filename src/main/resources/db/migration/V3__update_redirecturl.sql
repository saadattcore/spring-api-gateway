delete from gateway_routes where route_id > 2;

update gateway_routes set redirect_url = 'http://localhost:3331' where route_id = 1;
update gateway_routes set redirect_url = 'http://localhost:3332' where route_id = 2;
