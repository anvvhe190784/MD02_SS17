create database todo_db;

create table tasks (
                       id serial primary key,
                       task_name varchar(255) not null,
                       status varchar(50) not null
);

create or replace procedure add_task(
    p_task_name varchar,
    p_status varchar
)
    language plpgsql
as $$
begin
    insert into tasks (task_name, status)
    values (p_task_name, p_status);
end;
$$;

create or replace procedure update_task_status(
    p_task_id integer,
    p_status varchar
)
    language plpgsql
as $$
begin
    update tasks
    set status = p_status
    where id = p_task_id;
end;
$$;

create or replace procedure delete_task(p_task_id integer)
    language plpgsql
as $$
begin
    delete from tasks
    where id = p_task_id;
end;
$$;

create or replace function list_tasks()
    returns table(id integer, task_name varchar, status varchar)
    language plpgsql
as $$
begin
    return query
        select t.id, t.task_name, t.status
        from tasks t;
end;
$$;

create or replace function search_task_by_name(p_task_name varchar)
    returns table(id integer, task_name varchar, status varchar)
    language plpgsql
as $$
begin
    return query
        select t.id, t.task_name, t.status
        from tasks t
        where t.task_name ilike '%' || p_task_name || '%';
end;
$$;

create or replace function task_statistics()
    returns table(status varchar, count bigint)
    language plpgsql
as $$
begin
    return query
        select t.status, count(*)
        from tasks t
        group by t.status;
end;
$$;