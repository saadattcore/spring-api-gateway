
insert into gateway_routes (route_name, route_path, redirect_url, active)
values ('users', '/users', 'http:localhost:3331', 1);

insert into gateway_routes (route_name, route_path, redirect_url, active)
values ('roles', '/roles', 'http:localhost:3332', 1);