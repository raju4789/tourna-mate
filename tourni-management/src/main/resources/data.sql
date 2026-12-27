-- Tournament Type
INSERT IGNORE INTO tournament_type(tournament_type_id, tournament_type, record_created_date, record_created_by, is_active, version)
VALUES(1, 'cricket', CURRENT_DATE(), "admin", true, 0);

-- Tournaments
INSERT IGNORE INTO tournament(tournament_id, tournament_type_id, tournament_name, tournament_description, tournament_year, maximum_overs_per_match, record_created_date, record_created_by, is_active, version)
VALUES(101, 1, 'Cricket World Cup 2023', 'Cricket World Cup', 2023, 50, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO tournament(tournament_id, tournament_type_id, tournament_name, tournament_description, tournament_year, maximum_overs_per_match, record_created_date, record_created_by, is_active, version)
VALUES(102, 1, 'IPL 2023', 'Indian Premier League', 2023, 20, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO tournament(tournament_id, tournament_type_id, tournament_name, tournament_description, tournament_year, maximum_overs_per_match, record_created_date, record_created_by, is_active, version)
VALUES(103, 1, 'Cricket World Cup 2024', 'Cricket World Cup', 2024, 50, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO tournament(tournament_id, tournament_type_id, tournament_name, tournament_description, tournament_year, maximum_overs_per_match, record_created_date, record_created_by, is_active, version)
VALUES(104, 1, 'IPL 2024', 'Indian Premier League', 2024, 20, CURRENT_DATE(), "admin", true, 0);


-- Teams

-- Team by franchise
INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1111, 'Chennai Super Kings', 'Chennai Super Kings', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1112, 'Mumbai Indians', 'Mumbai Indians', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1113, 'Royal Challengers Bangalore', 'Royal Challengers Bangalore', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1114, 'Kolkata Knight Riders', 'Kolkata Knight Riders', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1115, 'Sunrisers Hyderabad', 'Sunrisers Hyderabad', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1116, 'Rajasthan Royals', 'Rajasthan Royals', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1117, 'Delhi Capitals', 'Delhi Capitals', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1118, 'Punjab Kings', 'Punjab Kings', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1119, 'Lucknow Super Giants', 'Lucknow Super Giants', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1120, 'Gujarat Titans', 'Gujarat Titans', CURRENT_DATE(), "admin", true, 0);

-- Teams by country
INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1101, 'India', 'Indian Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1102, 'Australia', 'Australian Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1103, 'England', 'England Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1104, 'South Africa', 'South African Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1105, 'New Zealand', 'New Zealand Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1106, 'Pakistan', 'Pakistan Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1107, 'Sri Lanka', 'Sri Lankan Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1108, 'Afghanistan', 'Afghanistan Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1109, 'Bangladesh', 'Bangladesh Cricket Team', CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team(team_id, team_name, team_owner, record_created_date, record_created_by, is_active, version)
VALUES (1110, 'Netherlands', 'Netherlands Cricket Team', CURRENT_DATE(), "admin", true, 0);

-- Team To Tournament Mapping
INSERT IGNORE INTO team_to_tournament_mapping(mapping_id, team_id, tournament_id, record_created_date, record_created_by, is_active, version)
VALUES
  (501, 1111, 102, CURRENT_DATE(), "admin", true, 0),
  (502, 1112, 102, CURRENT_DATE(), "admin", true, 0),
  (503, 1113, 102, CURRENT_DATE(), "admin", true, 0),
  (504, 1114, 102, CURRENT_DATE(), "admin", true, 0),
  (505, 1115, 102, CURRENT_DATE(), "admin", true, 0),
  (506, 1116, 102, CURRENT_DATE(), "admin", true, 0),
  (507, 1117, 102, CURRENT_DATE(), "admin", true, 0),
  (508, 1118, 102, CURRENT_DATE(), "admin", true, 0),
  (509, 1119, 102, CURRENT_DATE(), "admin", true, 0),
  (510, 1120, 102, CURRENT_DATE(), "admin", true, 0),
  (511, 1101, 101, CURRENT_DATE(), "admin", true, 0),
  (512, 1102, 101, CURRENT_DATE(), "admin", true, 0),
  (513, 1103, 101, CURRENT_DATE(), "admin", true, 0),
  (514, 1104, 101, CURRENT_DATE(), "admin", true, 0),
  (515, 1105, 101, CURRENT_DATE(), "admin", true, 0),
  (516, 1106, 101, CURRENT_DATE(), "admin", true, 0),
  (517, 1107, 101, CURRENT_DATE(), "admin", true, 0),
  (518, 1108, 101, CURRENT_DATE(), "admin", true, 0),
  (519, 1109, 101, CURRENT_DATE(), "admin", true, 0),
  (520, 1110, 101, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team_to_tournament_mapping(mapping_id, team_id, tournament_id, record_created_date, record_created_by, is_active, version)
VALUES
  (521, 1111, 104, CURRENT_DATE(), "admin", true, 0),
  (522, 1112, 104, CURRENT_DATE(), "admin", true, 0),
  (523, 1113, 104, CURRENT_DATE(), "admin", true, 0),
  (524, 1114, 104, CURRENT_DATE(), "admin", true, 0),
  (525, 1115, 104, CURRENT_DATE(), "admin", true, 0),
  (526, 1116, 104, CURRENT_DATE(), "admin", true, 0),
  (527, 1117, 104, CURRENT_DATE(), "admin", true, 0),
  (528, 1118, 104, CURRENT_DATE(), "admin", true, 0),
  (529, 1119, 104, CURRENT_DATE(), "admin", true, 0),
  (530, 1120, 104, CURRENT_DATE(), "admin", true, 0),
  (531, 1101, 103, CURRENT_DATE(), "admin", true, 0),
  (532, 1102, 103, CURRENT_DATE(), "admin", true, 0),
  (533, 1103, 103, CURRENT_DATE(), "admin", true, 0),
  (534, 1104, 103, CURRENT_DATE(), "admin", true, 0),
  (535, 1105, 103, CURRENT_DATE(), "admin", true, 0),
  (536, 1106, 103, CURRENT_DATE(), "admin", true, 0),
  (537, 1107, 103, CURRENT_DATE(), "admin", true, 0),
  (538, 1108, 103, CURRENT_DATE(), "admin", true, 0),
  (539, 1109, 103, CURRENT_DATE(), "admin", true, 0),
  (540, 1110, 103, CURRENT_DATE(), "admin", true, 0);


-- Team Stats
INSERT IGNORE INTO team_stats(team_stats_id, team_id, tournament_id, total_runs_scored, total_overs_played, total_runs_conceded, total_overs_bowled, record_created_date, record_created_by, is_active, version)
VALUES
  (301, 1101, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (302, 1102, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (303, 1103, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (304, 1104, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (305, 1105, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (306, 1106, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (307, 1107, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (308, 1108, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (309, 1109, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (310, 1110, 101, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team_stats(team_stats_id, team_id, tournament_id, total_runs_scored, total_overs_played, total_runs_conceded, total_overs_bowled, record_created_date, record_created_by, is_active, version)
VALUES
  (321, 1101, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (322, 1102, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (323, 1103, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (324, 1104, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (325, 1105, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (326, 1106, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (327, 1107, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (328, 1108, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (329, 1109, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (330, 1110, 103, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team_stats(team_stats_id, team_id, tournament_id, total_runs_scored, total_overs_played, total_runs_conceded, total_overs_bowled, record_created_date, record_created_by, is_active, version)
VALUES
  (311, 1111, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (312, 1112, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (313, 1113, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (314, 1114, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (315, 1115, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (316, 1116, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (317, 1117, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (318, 1118, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (319, 1119, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (320, 1120, 102, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0);

INSERT IGNORE INTO team_stats(team_stats_id, team_id, tournament_id, total_runs_scored, total_overs_played, total_runs_conceded, total_overs_bowled, record_created_date, record_created_by, is_active, version)
VALUES
  (331, 1111, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (332, 1112, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (333, 1113, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (334, 1114, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (335, 1115, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (336, 1116, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (337, 1117, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (338, 1118, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (339, 1119, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (340, 1120, 104, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0);

-- PointsTable
INSERT IGNORE INTO points_table(points_table_id, tournament_id, team_id, played, won, lost, tied, no_result, points, net_match_rate, record_created_date, record_created_by, is_active, version)
VALUES
  (401, 101, 1101, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (402, 101, 1102, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (403, 101, 1103, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (404, 101, 1104, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (405, 101, 1105, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (406, 101, 1106, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (407, 101, 1107, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (408, 101, 1108, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (409, 101, 1109, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (410, 101, 1110, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),

  (411, 102, 1111, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (412, 102, 1112, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (413, 102, 1113, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (414, 102, 1114, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (415, 102, 1115, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (416, 102, 1116, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (417, 102, 1117, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (418, 102, 1118, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (419, 102, 1119, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (420, 102, 1120, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0);


INSERT IGNORE INTO points_table(points_table_id, tournament_id, team_id, played, won, lost, tied, no_result, points, net_match_rate, record_created_date, record_created_by, is_active, version)
VALUES
  (421, 103, 1101, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (422, 103, 1102, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (423, 103, 1103, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (424, 103, 1104, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (425, 103, 1105, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (426, 103, 1106, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (427, 103, 1107, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (428, 103, 1108, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (429, 103, 1109, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (430, 103, 1110, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),

  (431, 104, 1111, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (432, 104, 1112, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (433, 104, 1113, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (434, 104, 1114, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (435, 104, 1115, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (436, 104, 1116, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (437, 104, 1117, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (438, 104, 1118, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (439, 104, 1119, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0),
  (440, 104, 1120, 0, 0, 0, 0, 0, 0, 0, CURRENT_DATE(), "admin", true, 0);


