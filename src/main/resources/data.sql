--INSERT INTO club_card ()
INSERT INTO trainers (trainer_id,first_name, last_name, patronymic, email,
    phone_number, birth_date) VALUES(1, 'Jane', 'Petrova', 'Sergeevna', 'sportdiva@mail.ru',
    '79634799112', '1998.12.06');
INSERT INTO trainers (trainer_id, first_name, last_name, patronymic, email,
    phone_number, birth_date) VALUES(2, 'Aidar', 'Saitgaleev', 'Evgenevich', 'aidar4ik@gmail.com',
    '79621492004', '2000.08.01');

INSERT INTO activity_types (activity_type_id, name, trainer_id)
	VALUES (1, 'Hatha Yoga', 2);
INSERT INTO activity_types (activity_type_id, name, trainer_id)
	VALUES (2, 'Ashtanga Vinyasa Yoga', 2);
INSERT INTO activity_types (activity_type_id, name, trainer_id)
	VALUES (3, 'Step aerobics', 1);
INSERT INTO activity_types (activity_type_id, name, trainer_id)
	VALUES (4, 'Zumba', 1);


INSERT INTO memberships (membership_id, cost, sessions_number, activity_type_id)
	VALUES (1, 10000, 12, 1);
INSERT INTO memberships (membership_id, cost, sessions_number, activity_type_id)
	VALUES (2, 18500, 24, 1);
INSERT INTO memberships (membership_id, cost, sessions_number, activity_type_id)
	VALUES (3, 4000, 4, 4);
INSERT INTO memberships (membership_id, cost, sessions_number, activity_type_id)
	VALUES (4, 3000, 4, 2);
INSERT INTO memberships (membership_id, cost, sessions_number, activity_type_id)
	VALUES (5, 6000, 10, 3);

INSERT INTO club_cards (club_card_id, personal_discount, sessions_left, membership_id)
VALUES(1, 0, 9, 1);
INSERT INTO club_cards (club_card_id, personal_discount, sessions_left, membership_id)
VALUES(2, 0.1, 23, 2);
INSERT INTO club_cards (club_card_id, personal_discount, sessions_left, membership_id)
VALUES(3, 0.05, 1, 3);
INSERT INTO club_cards (club_card_id, personal_discount, sessions_left, membership_id)
VALUES(4, 0.15, 2, 4);

INSERT INTO clients (client_id, first_name, last_name, patronymic, email,
    phone_number, birth_date, club_card_id) VALUES(1, 'Alexander', 'Haidarov', 'Sergeevich', 'alexhi@mail.ru',
    '79874752612', '1998.05.12', 1);
INSERT INTO clients (client_id, first_name, last_name, patronymic, email,
    phone_number, birth_date, club_card_id) VALUES(2, 'Anna', 'Haidarova', 'Petrovna', 'ann123@mail.ru',
    '79874123612', '2000.12.01', 2);
INSERT INTO clients (client_id, first_name, last_name, patronymic, email,
    phone_number, birth_date, club_card_id) VALUES(3, 'Jane', 'Klepikova', 'Fedorovna', 'janeandyoga@gmail.com',
    '79344142372', '1987.04.28', 3);
INSERT INTO clients (client_id, first_name, last_name, patronymic, email,
    phone_number, birth_date, club_card_id) VALUES(5, 'Aleksei', 'Kabitov', 'Urievich', 'postironygame@gmail.com',
    '79134157383', '1989.08.17', 4);

