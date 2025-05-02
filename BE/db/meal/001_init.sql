SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

CREATE TABLE `user` (
    `id`	BIGINT	NOT NULL,
    `email`	VARCHAR(255)	NOT NULL,
--     `password`	VARCHAR(255)	NOT NULL,
    `name`	VARCHAR(100)	NULL,
    `profile`	VARCHAR(255)	NULL,
    `gender`	BOOLEAN	NULL,
    `birthday`	TIMESTAMP	NULL,
    `height`	FLOAT	NULL,
    `weight`	FLOAT	NULL,
    `created_at`	TIMESTAMP	NULL
);