CREATE TABLE user
(
    id          int         NOT NULL AUTO_INCREMENT,
    name        varchar(50) NOT NULL,
    username        varchar(100) NOT NULL,
    password varchar(100) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE (username)
);