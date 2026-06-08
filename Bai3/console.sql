create database library_db;

create table books (
                       id serial primary key,
                       title varchar(255) not null,
                       author varchar(255) not null,
                       published_year integer not null,
                       price decimal(10,2) not null
);