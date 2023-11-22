/*CREATE TABLE person
(
    id         int          NOT NULL AUTO_INCREMENT,
    username   varchar(20)  NOT NULL,
    password   varchar(100) NOT NULL,
    student_id int NULL,
    PRIMARY KEY (id),
    UNIQUE (username),
    FOREIGN KEY (usename) REFERENCES student (id)
);*/