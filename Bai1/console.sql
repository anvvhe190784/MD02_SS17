create database quan_ly_phim;
create table movies (
                        id serial primary key,
                        title varchar(255) not null,
                        director varchar(255),
                        year integer
);

create or replace procedure add_movie(
    p_title varchar,
    p_director varchar,
    p_year integer
)
    language plpgsql
as $$
begin
    insert into movies (title, director, year)
    values (p_title, p_director, p_year);
end;
$$;

create or replace procedure update_movie(
    p_id integer,
    p_title varchar,
    p_director varchar,
    p_year integer
)
    language plpgsql
as $$
begin
    update movies
    set title = p_title,
        director = p_director,
        year = p_year
    where id = p_id;
end;
$$;

create or replace procedure delete_movie(p_id integer)
    language plpgsql
as $$
begin
    delete from movies
    where id = p_id;
end;
$$;

create or replace function list_movies()
    returns table(id integer, title varchar, director varchar, year integer)
    language plpgsql
as $$
begin
    return query
        select m.id, m.title, m.director, m.year
        from movies m;
end;
$$;