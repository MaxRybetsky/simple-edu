create table courses
(
id uuid primary key,
name varchar(20) not null,
description varchar(50) not null,
duration int not null
);

insert into courses values
('fd4108c8-37a2-4317-829f-3fa1cfee6a5e', 'Java', 'Java all in one', '100'),
('fd4108c8-37a2-4317-829f-3fa1cfee6a6e', 'AI', 'AI all in one', '200'),
('fd4108c8-37a2-4317-829f-3fa1cfee6a7e', 'Python', 'Python all in one', '50');