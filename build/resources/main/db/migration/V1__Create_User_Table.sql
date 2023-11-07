CREATE TABLE IF NOT EXISTS 'user'
(
    id   int     NOT NULL AUTO_INCREMENT,
    username varchar(50) NOT NULL,
    password varchar(50) NOT NULL,
    name varchar(50),
    PRIMARY KEY (id),
    UNIQUE (id)

);