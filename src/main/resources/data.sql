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
SELECT 'h','01037220979',1, 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'selabdev', id
FROM `UserGroup`
WHERE Name = 'ADMIN'
;