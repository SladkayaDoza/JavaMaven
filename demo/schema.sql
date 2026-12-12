CREATE TABLE phones (
    id           INTEGER PRIMARY KEY AUTOINCREMENT,
    type         TEXT    NOT NULL,
    brand        TEXT    NOT NULL,
    model        TEXT    NOT NULL,
    memory       INTEGER NOT NULL,
    price        REAL    NOT NULL,
    color        TEXT    NOT NULL,
    year         INTEGER NOT NULL,
    os           TEXT,
    ppi          INTEGER,
    buttons      INTEGER,
    folded       INTEGER,
    refresh_rate INTEGER,
    game_mode    INTEGER
);
