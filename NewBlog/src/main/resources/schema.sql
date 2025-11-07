create table posts(
id integer AUTO_INCREMENT,
title varchar(100) not null,
description varchar(255) not null
);


create table comments(
id int AUTO_INCREMENT,
author varchar(100) not null,
text varchar(255) not null,
post_id int, foreign key (post_id) references posts (id)
)