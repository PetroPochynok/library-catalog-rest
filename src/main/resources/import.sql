-- Authors
INSERT INTO author (id, name, bio) VALUES (1, 'George Orwell', 'English novelist and essayist.');
INSERT INTO author (id, name, bio) VALUES (2, 'J.K. Rowling', 'British author, known for the Harry Potter series.');
INSERT INTO author (id, name, bio) VALUES (3, 'J.R.R. Tolkien', 'English writer, poet, and academic.');
INSERT INTO author (id, name, bio) VALUES (4, 'Jane Austen', 'English novelist known for romantic fiction.');
INSERT INTO author (id, name, bio) VALUES (5, 'Mark Twain', 'American writer and humorist.');

-- Categories
INSERT INTO category (id, name) VALUES (1, 'Dystopian');
INSERT INTO category (id, name) VALUES (2, 'Fantasy');
INSERT INTO category (id, name) VALUES (3, 'Adventure');
INSERT INTO category (id, name) VALUES (4, 'Romance');
INSERT INTO category (id, name) VALUES (5, 'Classic');

-- Books
INSERT INTO book (id, title, author_id, category_id, published_date, available_copies) VALUES (1, '1984', 1, 1, '1949-06-08', 5);
INSERT INTO book (id, title, author_id, category_id, published_date, available_copies) VALUES (2, 'Animal Farm', 1, 1, '1945-08-17', 3);
INSERT INTO book (id, title, author_id, category_id, published_date, available_copies) VALUES (3, 'Harry Potter and the Sorcerer''s Stone', 2, 2, '1997-06-26', 10);
INSERT INTO book (id, title, author_id, category_id, published_date, available_copies) VALUES (4, 'The Hobbit', 3, 3, '1937-09-21', 7);
INSERT INTO book (id, title, author_id, category_id, published_date, available_copies) VALUES (5, 'Pride and Prejudice', 4, 4, '1813-01-28', 2);
