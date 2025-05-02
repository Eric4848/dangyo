SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

CREATE TABLE `dexcom` (
	`dexcom_id`	INT	NOT NULL,
	`user_id`	INT	NOT NULL,
	`is_connected`	VARCHAR(20)	NULL,
	`max_glucose`	INT	NOT NULL,
	`min_glucose`	INT	NULL,
	`last_egv_time`	TIMESTAMP	NULL
);

CREATE TABLE `glucose` (
	`glucose_value_id`	INT	NOT NULL,
	`dexcom_id`	INT	NOT NULL,
	`value`	FLOAT	NOT NULL,
	`device_source`	VARCHAR(100)	NULL,
	`trend`	VARCHAR(20)	NULL,
	`recorded_at`	TIMESTAMP	NOT NULL
);

CREATE TABLE `dexcom_auth` (
	`dexcom_id`	INT	NOT NULL,
	`access_token`	TEXT	NULL,
	`refresh_token`	TEXT	NULL,
	`updated_at`	TIMESTAMP	NULL,
	`expires_in`	TIMESTAMP	NULL
);

CREATE TABLE `glucose_spike` (
	`glucose_spike_id`	INT	NOT NULL,
	`gender`	BOOLEAN	NULL,
	`age`	ENUM	NULL	COMMENT '20, 30, 40, 50, 60, 70, 80, 90+',
	`user_id`	INT	NOT NULL,
	`meal_id`	INT	NOT NULL,
	`food_id`	INT	NOT NULL
);

CREATE TABLE `default_glucose_spike` (
	`glucose_spike_id`	INT	NOT NULL,
	`gender`	BOOLEAN	NULL,
	`age`	ENUM	NULL	COMMENT '20, 30, 40, 50, 60, 70, 80, 90+',
	`food_id`	INT	NOT NULL
);