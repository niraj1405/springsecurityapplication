-- 1. Pehle puraani gandagi saaf karein (Optional par safe)
DELETE FROM user_roles;

DELETE FROM users;

DELETE FROM roles;

-- 2. Roles create karein
INSERT INTO roles (id, name) VALUES (1, 'ROLE_ADMIN');

INSERT INTO roles (id, name) VALUES (2, 'ROLE_USER');

-- 3. Users create karein (Ab seedha valid hash ke saath INSERT kijiye)
-- admin_niraj | password: admin123
INSERT INTO
    users (
        id,
        username,
        password,
        enabled
    )
VALUES (
        1,
        'admin_niraj',
        '$2a$10$86qM5X8WfJOn/6fI7Ea5OOl0/mB.hD5.TqWv9C3H6Y8eZ/D6oW5mG',
        true
    );

-- normal_student | password: user123
INSERT INTO
    users (
        id,
        username,
        password,
        enabled
    )
VALUES (
        2,
        'normal_student',
        '$2a$10$H6M6mC6v7yLpX2N.Y/G8ReW4kZ7A6D8Yv3.X3Y8mZ/Y6G5mD4pX7m',
        true
    );

-- 4. Mapping (User ko Role dena)
INSERT INTO user_roles (user_id, role_id) VALUES (1, 1);

INSERT INTO user_roles (user_id, role_id) VALUES (2, 2);