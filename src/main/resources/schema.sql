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
-- Table `IptvDB`.`TelevisionControlUnit`
-- -----------------------------------------------------
CREATE TABLE `TelevisionControlUnit` (
     `Id` bigint(20) NOT NULL AUTO_INCREMENT,
     `Name` varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'tcu 이름',
     `Description` varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'tcu 설명',
     `Ip` varchar(15) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'TCU에 할당된 IP',
     `Gateway` varchar(15) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'TCU의 gateway address',
     `SubNetMask` varchar(15) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'TCU의 subnet mask',
     `GroupId` bigint(20) DEFAULT 1 COMMENT 'TCU Group ID',
     `TvId` bigint(20) DEFAULT 1 COMMENT 'TV ID',
     `RegisterDate` datetime NOT NULL COMMENT '단말기 등록일',
     `Temp1` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
     `Temp2` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
     `Temp3` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
     PRIMARY KEY (`Id`),
     UNIQUE KEY `Name_UNIQUE` (`Name`),
     KEY `fk_televisionControlUnit_tvId` (`TvId`),
     KEY `fk_televisionControlUnit_groupId` (`GroupId`),
     CONSTRAINT `TelevisionControlUnit_GroupId_FK` FOREIGN KEY (`GroupId`) REFERENCES `TelevisionControlUnitGroup` (`Id`),
     CONSTRAINT `TelevisionControlUnit_TvId_FK` FOREIGN KEY (`TvId`) REFERENCES `Tv` (`Id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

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

-- -----------------------------------------------------
-- Table `IptvDB`.`Tv`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Tv`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'TV 이름 (중복 불허)',
    `Brand` VARCHAR(50) COMMENT 'TV 브랜드(Samsung, LG 두 브랜드만 지원)',
    `ModelName` VARCHAR(50) COMMENT 'TV 모델명',
    `PowerOffData` Int COMMENT '전원 끄기 데이터 값',
    `PowerOnData` Int COMMENT '전원 켜기 데이터 값',
    `PowerReData` Int COMMENT '전원 초기 데이터 값',
    `ChannelData` Int COMMENT '채널 데이터 값',
    `ChannelReData` Int COMMENT '채널 초기 데이터 값',
    `InputData` Int COMMENT '입력 데이터 값',
    `InputReData` Int COMMENT '입력 초기 데이터 값',
    `VolumeData` Int COMMENT '볼륨 데이터 값',
    `VolumeReData` Int COMMENT '볼륨 초기 데이터 값',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`Contents`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Contents`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'Content 이름 (중복 불허)',
    `Description` VARCHAR(300) COMMENT 'Content 설명',
    `ContentType` Int COMMENT '1:동영상, 2:image, 3:url',
    `FilePath` VARCHAR(300) COMMENT 'content type이 url 일 경우 비활성화',
    `ThumbFilePath` VARCHAR(300) COMMENT 'image 일 경우 자동 생성',
    `Url` VARCHAR(500) COMMENT 'web url',
    `Sec` Int COMMENT '재생시간(초)',
    `size` Int COMMENT 'MB',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`ContentsList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`ContentsList`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'Content list 이름(중복 불가)',
    `Description` VARCHAR(300) COMMENT 'Content list 설명',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    PRIMARY KEY (`Id`) ,
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    ENGINE = InnoDB;

-- -----------------------------------------------------
-- Table `IptvDB`.`ContentsListItem`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`ContentsListItem`
(
    `Id`   BIGINT      NOT NULL AUTO_INCREMENT,
    `ContentListId` BIGINT NOT NULL COMMENT 'Content list id',
    `ContentId` BIGINT NOT NULL COMMENT 'Content list에 포함될 content id',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50),
    `Temp2` VARCHAR(50),
    `Temp3` VARCHAR(50),
    KEY `fk_ContentsList_Id` (`ContentListId`),
    CONSTRAINT `fk_ContentsList_Id` FOREIGN KEY (`ContentListId`) REFERENCES `ContentsList` (`Id`) ON DELETE NO ACTION ON UPDATE NO ACTION,
    KEY `fk_Contents_Id` (`ContentId`),
    CONSTRAINT `fk_Contents_Id` FOREIGN KEY (`ContentId`) REFERENCES `Contents` (`Id`) ON DELETE NO ACTION ON UPDATE NO ACTION,
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB;