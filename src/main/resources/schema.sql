-- -----------------------------------------------------
-- Schema IptvDB
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `IptvDB`
-- DEFAULT CHARACTER SET utf8                        -- H2 db error
;

USE `IptvDB`;

-- -----------------------------------------------------
-- Table `IptvDB`.`UserGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`UserGroup`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL,
    `Description` VARCHAR(300),
    `RegisterDate` DATETIME NOT NULL DEFAULT now(),
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`User`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`User`
(
    `Id`                    BIGINT      NOT NULL AUTO_INCREMENT,
    `Username`              VARCHAR(50) NOT NULL COMMENT '사용자 ID, e-Mail Type',
    `Password`              VARCHAR(73) NOT NULL,
    `Name`              	VARCHAR(20) NOT NULL COMMENT '사용자 이름',
    `Contact`              	VARCHAR(20) NOT NULL COMMENT '사용자 연락처 (전화번호)',
    `Approval`              BIGINT		NOT NULL default 0 COMMENT '사용자 사용 허가 ( 0 : 사용불가, 1 : 사용가능)',
    `UserGroupId`           BIGINT      NOT NULL default 1 COMMENT '사용자가 그룹에 속한 경우 그룹 ID',
    `RegisterDate`          DATETIME    NOT NULL DEFAULT now(),
    `Description`           VARCHAR(300) COMMENT '비고',
    `Temp1`              	VARCHAR(50) COMMENT '예비1',
    `Temp2`              	VARCHAR(50) COMMENT '예비2',
    `Temp3`              	VARCHAR(50) COMMENT '예비3',
    `Enabled`               BIT         NOT NULL DEFAULT 1 ,
    `AccountNonExpired`     BIT         NOT NULL DEFAULT 1 ,
    `AccountNonLocked`      BIT         NOT NULL DEFAULT 1 ,
    `CredentialsNonExpired` BIT         NOT NULL DEFAULT 1 ,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Username_UNIQUE` (`Username` ASC),
    CONSTRAINT `fk_User_UserGroup1`
        FOREIGN KEY (`UserGroupId`)
            REFERENCES `IptvDB`.`UserGroup` (`Id`)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`UserGroupAuth`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`UserGroupAuth`
(
    `Id`          BIGINT      NOT NULL AUTO_INCREMENT,
    `Auth`        VARCHAR(45) NOT NULL,
    `UserGroupId` BIGINT      NOT NULL,
    PRIMARY KEY (`Id`),
    INDEX `fk_UserGroupAuth_UserGroup_idx` (`UserGroupId` ASC),
    CONSTRAINT `fk_UserGroupAuth_UserGroup`
        FOREIGN KEY (`UserGroupId`)
            REFERENCES `IptvDB`.`UserGroup` (`Id`)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`Acu`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`AudioControlUnit`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'acu 이름',
    `Description` VARCHAR(300) COMMENT 'acu 설명',
    `PortName` VARCHAR(10) COMMENT 'Port Name (COM1, COM2…)',
    `BaudRate` INT COMMENT 'Serial Port 속도',
    `DataBit` INT COMMENT '	Data Bit',
    `ParityBit` INT COMMENT 'Parity Bit	',
    `StopBit` INT COMMENT 'Stop Bit',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`TcuGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TelevisionControlUnitGroup`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'TelevisionControlUnit group 이름',
    `Description` VARCHAR(300) COMMENT 'TelevisionControlUnit group 설명',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`Tcu`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TelevisionControlUnit`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'TelevisionControlUnit 이름',
    `Description` VARCHAR(300) COMMENT 'TelevisionControlUnit 설명',
    `Ip` VARCHAR(15) COMMENT 'TelevisionControlUnit에 할당된 IP',
    `Gateway` VARCHAR(15) COMMENT 'TelevisionControlUnit의 gateway address',
    `SubNetMask` VARCHAR(15) COMMENT 'TelevisionControlUnit의 subnet mask',
    `GroupId` INT COMMENT 'TelevisionControlUnit Group ID',
    `TvId` INT COMMENT 'TV ID',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`Terminal`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Terminal`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '단말기 이름',
    `Ip` VARCHAR(15) COMMENT '단말기에 할당된 IP',
    `Gateway` VARCHAR(15) COMMENT '단말기의 gateway address',
    `SubNetMask` VARCHAR(15) COMMENT '단말기의 subnet mask',
    `Mac` VARCHAR(12) COMMENT '단말기의 mac address',
    `Description` VARCHAR(300) COMMENT '단말기 설명',
    `MainServerId` INT COMMENT '방송서버 ID',
    `DestServerId` INT COMMENT '배포서버 ID',
    `RelayServerId` INT COMMENT '중계서버 ID',
    `TcuGroupId` INT COMMENT 'TCU Group ID',
    `AcuId` INT COMMENT 'ACU ID',
    `Status` INT COMMENT 'status ',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroup`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '단말기 group 이름',
    `Description` VARCHAR(300) COMMENT '단말기 group 설명',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;