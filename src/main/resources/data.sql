INSERT INTO `UserGroup` (Name)
VALUES ('None')
;

INSERT INTO `UserGroup` (Name)
VALUES ('Member')
;

INSERT INTO `UserGroup` (Name)
VALUES ('Admin')
;

INSERT INTO `UserGroupAuth` (UserGroupId, Auth)
SELECT id, 'MEMBER'
FROM `UserGroup`
WHERE Name = 'Admin'
;

INSERT INTO `UserGroupAuth` (UserGroupId, Auth)
SELECT id, 'ADMIN'
FROM `UserGroup`
WHERE Name = 'Admin'
;

INSERT INTO `UserGroupAuth` (UserGroupId, Auth)
SELECT id, 'MEMBER'
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'selabdev', id
FROM `UserGroup`
WHERE Name = 'Admin'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$MU6ellnCeazYTwBmWkkMxOy2oVWZ6E9QJZLgJGFRS/pjsr7EULEry', now(), 'selebadmin', id
FROM `UserGroup`
WHERE Name = 'Admin'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testadmin1', id
FROM `UserGroup`
WHERE Name = 'Admin'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser1', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser2', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser3', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser4', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser5', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser6', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser7', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser8', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$hbSXbyN6bfOomVfKYRF5zOMmyiumUi4kGr9umYdMJ.4VOgVlUa9BS', now(), 'testuser9', id
FROM `UserGroup`
WHERE Name = 'Member'
;

INSERT INTO `User` (AccountNonExpired, AccountNonLocked, CredentialsNonExpired, Enabled, Password, RegisterDate, Username, UserGroupId)
SELECT 1, 1, 1, 1, '$2a$12$/kwx9QzXMuR0WU.H88uq5OM0d91GMhnimG7WDPXfHFz9Yt7kUgSym', now(), 'selebregister', id
FROM `UserGroup`
WHERE Name = 'None'
;