CREATE TABLE IF NOT EXISTS users (
                                     usersid SERIAL PRIMARY KEY,
                                     username VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS tasks (
                                     tasksid SERIAL PRIMARY KEY,
                                     title VARCHAR(255),
    description TEXT,
    status VARCHAR(255),
    user_id INTEGER NOT NULL REFERENCES users(usersid) ON DELETE CASCADE
    );