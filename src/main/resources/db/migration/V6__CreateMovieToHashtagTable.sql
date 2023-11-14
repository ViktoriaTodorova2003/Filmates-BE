CREATE TABLE movie_hashtag
(
    movie_id  int NOT NULL,
    hashtag_id int NOT NULL,
    PRIMARY KEY (movie_id, hashtag_id),
    FOREIGN KEY (movie_id) REFERENCES movie (id),
    FOREIGN KEY (hashtag_id) REFERENCES hashtag (id)
);