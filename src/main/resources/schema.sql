-- -----------------------------------------------------
-- Schema springboot-blueprints
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `springboot-blueprints`
-- DEFAULT CHARACTER SET utf8                        -- H2 db error
;

USE `springboot-blueprints`;

-- -----------------------------------------------------
-- Table `springboot-blueprints`.`UserGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `springboot-blueprints`.`UserGroup`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `springboot-blueprints`.`User`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `springboot-blueprints`.`User`
(
    `Id`                    BIGINT      NOT NULL AUTO_INCREMENT,
    `UserGroupId`           BIGINT      NOT NULL,
    `Username`              VARCHAR(15) NOT NULL,
    `Password`              VARCHAR(73) NOT NULL,
    `Enabled`               BIT         NOT NULL,
    `AccountNonExpired`     BIT         NOT NULL,
    `AccountNonLocked`      BIT         NOT NULL,
    `CredentialsNonExpired` BIT         NOT NULL,
    `RegisterDate`          DATETIME    NOT NULL DEFAULT now(),
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Username_UNIQUE` (`Username` ASC),
    INDEX `fk_User_UserGroup1_idx` (`UserGroupId` ASC),
    INDEX `Enabled` (`Enabled` ASC, `RegisterDate` ASC),
    INDEX `RegisterDate` (`RegisterDate` ASC),
    CONSTRAINT `fk_User_UserGroup1`
        FOREIGN KEY (`UserGroupId`)
            REFERENCES `springboot-blueprints`.`UserGroup` (`Id`)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION
)
    ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `springboot-blueprints`.`UserGroupAuth`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `springboot-blueprints`.`UserGroupAuth`
(
    `Id`          BIGINT      NOT NULL AUTO_INCREMENT,
    `Auth`        VARCHAR(45) NOT NULL,
    `UserGroupId` BIGINT      NOT NULL,
    PRIMARY KEY (`Id`),
    INDEX `fk_UserGroupAuth_UserGroup_idx` (`UserGroupId` ASC),
    CONSTRAINT `fk_UserGroupAuth_UserGroup`
        FOREIGN KEY (`UserGroupId`)
            REFERENCES `springboot-blueprints`.`UserGroup` (`Id`)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION
)
    ENGINE = InnoDB;