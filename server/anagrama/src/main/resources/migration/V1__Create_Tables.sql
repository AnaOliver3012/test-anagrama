CREATE TABLE Anagram (
    id SERIAL PRIMARY KEY,
    original_word VARCHAR(255) NOT NULL
);

CREATE TABLE Anagram_List (
    id SERIAL PRIMARY KEY,
    anagram_id INT NOT NULL,
    anagram_word VARCHAR(255) NOT NULL,
    FOREIGN KEY (anagram_id) REFERENCES Anagram(id) ON DELETE CASCADE
);