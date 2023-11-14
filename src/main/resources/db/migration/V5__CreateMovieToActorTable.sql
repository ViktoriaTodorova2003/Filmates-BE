CREATE TABLE movie_actor
(
    movie_id  int NOT NULL,
    actor_id int NOT NULL,
    PRIMARY KEY (movie_id, actor_id),
    FOREIGN KEY (movie_id) REFERENCES movie (id),
    FOREIGN KEY (actor_id) REFERENCES actor (id)
);