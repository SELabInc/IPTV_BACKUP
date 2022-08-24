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