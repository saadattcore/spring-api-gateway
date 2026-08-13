create table gateway_routes(
                               route_id int not null auto_increment,
                               route_name varchar(200) not null,
                               route_path varchar(1000) not null,
                               redirect_url varchar(5000) not null,
                               active bit not null,
                               primary key (route_id)
)