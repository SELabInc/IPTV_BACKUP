use IptvDB;
INSERT INTO IptvDB.UserGroup
(Name, Description, RegisterDate, Temp1, Temp2, Temp3)
VALUES('NONE', '관리자 승인이 필요함', current_timestamp(), NULL, NULL, NULL);

INSERT INTO IptvDB.UserGroup
(Name, Description, RegisterDate, Temp1, Temp2, Temp3)
VALUES('ADMIN', '관리자', current_timestamp(), NULL, NULL, NULL);

INSERT INTO `UserGroupAuth` (UserGroupId, Auth)
SELECT id, 'NONE'
FROM `UserGroup`
WHERE Name = 'NONE'
;

INSERT INTO `UserGroupAuth` (UserGroupId, Auth)
SELECT id, 'ADMIN'
FROM `UserGroup`
WHERE Name = 'ADMIN'
;

INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'selabdev','010',1, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'selabdev', id
FROM `UserGroup`
WHERE Name = 'ADMIN'
;

INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test1','010',1, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test1@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test2','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test2@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test3','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test3@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;

INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test4','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test4@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test5','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test5@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test6','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test6@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test7','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test7@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test8','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test8@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test9','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test9@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test10','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test10@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;
INSERT INTO `User` (Name,Contact,Approval,AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 'test11','010',0, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'test11@selab.com', id
FROM `UserGroup`
WHERE Name = 'NONE'
;

INSERT INTO IptvDB.Tv (Name, Brand, ModelName, PowerOffData, PowerOnData, PowerReData, ChannelData, ChannelReData, InputData, InputReData, VolumeData, VolumeReData, RegisterDate, `Level`, Temp2, Temp3) VALUES('default value', 'LG', 'default value', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, now(), '0.5V', NULL, NULL);

INSERT INTO IptvDB.TelevisionControlUnitGroup (Name, Description, RegisterDate, Temp1, Temp2, Temp3) VALUES('그룹없음', '그룹없음', now(), NULL, NULL, NULL);



INSERT INTO IptvDB.UserGroup(Name, Description, RegisterDate, Temp1, Temp2, Temp3)VALUES('testgroup1', NULL, current_timestamp(), NULL, NULL, NULL);
INSERT INTO IptvDB.TelevisionControlUnitGroup(Name, Description, RegisterDate, Temp1, Temp2, Temp3)VALUES('test tcup group', NULL, now(), NULL, NULL, NULL);


INSERT INTO IptvDB.UserGroupAuth(Auth, UserGroupId)VALUES('ADMIN', 3);



INSERT INTO IptvDB.TelevisionControlUnit
(Name, Description, Ip, Gateway, SubNetMask, GroupId, TvId, RegisterDate, Temp1, Temp2, Temp3)
VALUES('test tcu', NULL, NULL, NULL, NULL, NULL, NULL, now(), NULL, NULL, NULL);



INSERT INTO IptvDB.`Type`(Description, Name)VALUES(NULL, '전체화면');
INSERT INTO IptvDB.`Type`(Description, Name)VALUES(NULL, '가로2분할');
INSERT INTO IptvDB.`Type`(Description, Name)VALUES(NULL, '세로2분할');
INSERT INTO IptvDB.`Type`(Description, Name)VALUES(NULL, '3분할');

INSERT INTO IptvDB.TerminalGroup (Name, Description, RegisterDate, Temp1, Temp2, Temp3) VALUES('그룹없음', '그룹없음', now(), NULL, NULL, NULL);

INSERT INTO IptvDB.AudioControlUnit (Name, Description, PortName, BaudRate, DataBit, ParityBit, StopBit, RegisterDate, Temp1, Temp2, Temp3) VALUES('default value', 'default value', 'COM1', 1200, NULL, NULL, NULL, now(), NULL, NULL, NULL);

INSERT INTO IptvDB.Monitor (TerminalId, ScheduleName, TVStatus, LED1, LED2, Cpu, Tcpu, Tram, Uram, Tstorage, Ustorage, Status, UpdateDate) VALUES (1, "client-01", null,null,null,100, 0, 80,20,50,50,1,now());
INSERT INTO IptvDB.Monitor (TerminalId, ScheduleName, TVStatus, LED1, LED2, Cpu, Tcpu, Tram, Uram, Tstorage, Ustorage, Status, UpdateDate) VALUES (2, "schedule-021", null,null,null,100, 0, 20,80,90,10,0,now());
INSERT INTO IptvDB.Content (Title , Description,Type,Text ,FileName ,SavedPath ,Sec, Size , RegisterDate) values ("Text", "1", "text", "ttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttttt",null,null,null,null,now());