CREATE DATABASE `IptvDB` /*!40100 DEFAULT CHARACTER SET utf8 COLLATE utf8_unicode_ci */;

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema IptvDB
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `IptvDB` DEFAULT CHARACTER SET utf8 COLLATE utf8_unicode_ci ;
USE `IptvDB` ;

-- -----------------------------------------------------
-- Table `IptvDB`.`AudioControlUnit`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`AudioControlUnit` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'acu 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'acu 설명',
    `PortName` VARCHAR(10) NULL DEFAULT NULL COMMENT 'Port Name (COM1, COM2…)',
    `BaudRate` INT(11) NULL DEFAULT NULL COMMENT 'Serial Port 속도',
    `DataBit` INT(11) NULL DEFAULT NULL COMMENT '	Data Bit',
    `ParityBit` INT(11) NULL DEFAULT NULL COMMENT 'Parity Bit	',
    `StopBit` INT(11) NULL DEFAULT NULL COMMENT 'Stop Bit',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`BroadcastServer`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`BroadcastServer` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '방송서버 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Ip` VARCHAR(15) NULL DEFAULT NULL COMMENT 'IP',
    `Gateway` VARCHAR(15) NULL DEFAULT NULL COMMENT ' gateway address',
    `SubNetMask` VARCHAR(15) NULL DEFAULT NULL COMMENT ' subnet mask',
    `ManagementServerPort` VARCHAR(15) NULL DEFAULT NULL COMMENT '관리서버 port',
    `CommandPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'comment Port',
    `DataPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'Data Port',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Content`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Content` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Title` VARCHAR(45) NOT NULL COMMENT 'Content 이름 (중복 불허)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'Content 설명',
    `Type`  VARCHAR(6) NULL DEFAULT NULL,
    `TtsSubtitle` VARCHAR(500) NULL DEFAULT NULL,
    `FileName` VARCHAR(500) NULL DEFAULT NULL,
    `SavedPath` VARCHAR(500) NULL DEFAULT NULL,
    `ThumbnailPath` VARCHAR(500) NULL DEFAULT NULL,
    `Sec` INT(11) NULL DEFAULT NULL COMMENT '재생시간(초)',
    `Size` INT(11) NULL DEFAULT NULL COMMENT 'MB',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `TitleUNIQUE` (`Title` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;

-- -----------------------------------------------------
-- Table `IptvDB`.`ContentGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`ContentGroup` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `TemplatePartId` BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `ContentId` BIGINT(20) NULL DEFAULT NULL COMMENT 'contents id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`),
    INDEX `ContentGroup_FK` (`ContentId` ASC) ,
    CONSTRAINT `ContentGroup_FK`
    FOREIGN KEY (`ContentId`)
    REFERENCES `IptvDB`.`Content` (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;

-- -----------------------------------------------------
-- Table `IptvDB`.`ContentsList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`ContentsList` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NULL DEFAULT NULL COMMENT 'Content list 이름(중복 불가)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    `TemplateId` BIGINT(20) NULL DEFAULT NULL,
    `ContentGroupId` BIGINT(20) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`FileServer`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`FileServer` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '파일서버 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Ip` VARCHAR(15) NULL DEFAULT NULL COMMENT 'IP',
    `Gateway` VARCHAR(15) NULL DEFAULT NULL COMMENT ' gateway address',
    `SubNetMask` VARCHAR(15) NULL DEFAULT NULL COMMENT ' subnet mask',
    `CommandPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'comment Port',
    `DataPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'Data Port',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`LiveSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`LiveSchedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `StreamingId` BIGINT(20) NULL DEFAULT NULL COMMENT 'Streaming  id',
    `StartDate` DATETIME NOT NULL COMMENT '시작시간',
    `EndDate` DATETIME NOT NULL COMMENT '종료시간',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'schedule 설명',
    `Name` VARCHAR(45) NOT NULL COMMENT 'schedule 이름',
    `IsSucceed` VARCHAR(10) NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate` DATETIME NOT NULL COMMENT '스케줄 등록 일시',
    `Color` VARCHAR(10) NULL DEFAULT NULL,
    `DaysOfWeek` VARCHAR(14) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`LiveTerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`LiveTerminalGroupList` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForLiveScheduleGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroupForLiveSchedule 테이블의 groupId',
    `LiveScheduleId` BIGINT(20) NOT NULL COMMENT 'tts schedule id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`MP3Schedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`MP3Schedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Mp3Id` BIGINT(20) NULL DEFAULT NULL COMMENT 'mp3 id',
    `StartDate` DATETIME NOT NULL COMMENT '시작시간',
    `EndDate` DATETIME NOT NULL COMMENT '종료시간',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'schedule 설명',
    `Name` VARCHAR(45) NOT NULL COMMENT 'schedule 이름',
    `IsSucceed` VARCHAR(10) NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate` DATETIME NOT NULL COMMENT '스케줄 등록 일시',
    `Color` VARCHAR(10) NULL DEFAULT NULL,
    `DaysOfWeek` VARCHAR(14) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Monitor`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Monitor` (
    `Index` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `TerminalId` BIGINT(20) NULL DEFAULT NULL,
    `ScheduleName` VARCHAR(100) NULL DEFAULT NULL,
    `TVStatus` INT(11) NULL DEFAULT NULL COMMENT '0 이면 Off, 1이면 On',
    `LED1` INT(11) NULL DEFAULT NULL COMMENT '0 이면 Off, 1이면 On',
    `LED2` INT(11) NULL DEFAULT NULL COMMENT '0 이면 Off, 1이면 On',
    `Cpu` INT(11) NULL DEFAULT NULL  COMMENT '전체 용량 중 사용하는 Cpu량 도넛차트에 색상용 값',
    `Tcpu` INT(11) NULL DEFAULT NULL COMMENT '전체 용량 중 사용 안 하는 Cpu량 도넛차트에 회색 값',
    `Tram` INT(11) NULL DEFAULT NULL COMMENT '전체 용량 중 사용하는 Ram량 도넛차트에 색상용 값',
    `Uram` INT(11) NULL DEFAULT NULL COMMENT '전체 용량 중 사용 안 하는 Ram량 도넛차트에 회색 값',
    `Tstorage` INT(11) NULL DEFAULT NULL COMMENT '전체 용량 중 사용하는 Storage량 도넛차트에 색상용 값',
    `Ustorage` INT(11) NULL DEFAULT NULL COMMENT '전체 용량 중 사용 안 하는 Storage량 도넛차트에 회색 값',
    `Status` BIT(1) NULL DEFAULT NULL COMMENT '0 정상, 1 비정상',
    `UpdateDate` DATETIME NULL DEFAULT NULL,
    PRIMARY KEY (`Index`))
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Mp3TerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Mp3TerminalGroupList` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForMp3ScheduleGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroupForTTSSchedule 테이블의 groupId',
    `MP3ScheduleId` BIGINT(20) NOT NULL COMMENT 'tts schedule id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`RelayServer`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`RelayServer` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '릴레이서버 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Ip` VARCHAR(15) NULL DEFAULT NULL COMMENT 'IP',
    `Gateway` VARCHAR(15) NULL DEFAULT NULL COMMENT ' gateway address',
    `SubNetMask` VARCHAR(15) NULL DEFAULT NULL COMMENT ' subnet mask',
    `CommandPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'comment Port',
    `DataPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'Data Port',
    `MulticastIP` VARCHAR(15) NULL DEFAULT NULL COMMENT 'Multicast IP',
    `MulticastPort` VARCHAR(15) NULL DEFAULT NULL COMMENT 'MulticastPort',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    `MulticastAudioIP` VARCHAR(15) NULL DEFAULT NULL,
    `MulticastAudioPort` VARCHAR(15) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Schedules`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Schedules` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `TemplateId` BIGINT(20) NULL DEFAULT NULL COMMENT 'template id',
    `StartDate` DATETIME NOT NULL COMMENT '시작시간',
    `EndDate` DATETIME NOT NULL COMMENT '종료시간',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'schedule 설명',
    `Name` VARCHAR(45) NOT NULL COMMENT 'schedule 이름',
    `IsSucceed` VARCHAR(10) NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate` DATETIME NOT NULL COMMENT '스케줄 등록 일시',
    `Color` VARCHAR(10) NULL DEFAULT NULL,
    `DaysOfWeek` VARCHAR(14) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Streaming`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Streaming` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL,
    `Description` VARCHAR(300) NULL DEFAULT NULL,
    `RegisterDate` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP(),
    `Protocol` VARCHAR(50) NULL DEFAULT NULL,
    `Ip` VARCHAR(50) NULL DEFAULT NULL,
    `Port` INT(11) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Subtitle`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Subtitle` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL,
    `Description` VARCHAR(300) NULL DEFAULT NULL,
    `RegisterDate` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP(),
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TTS`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTS` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '이름(중복 불가)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `RegisterDate` DATETIME NOT NULL COMMENT '등록일',
    `Contents` VARCHAR(300) NULL DEFAULT NULL COMMENT '내용',
    `Speed` INT(11) NULL DEFAULT 2 COMMENT '1=느리게, 2= 보통, 3= 빠르게',
    `Conversion` VARCHAR(5) NULL DEFAULT 'F',
    `Voice` INT(11) NULL DEFAULT NULL COMMENT '1=영희 2= 철수',
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TTSSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTSSchedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `TTSId` BIGINT(20) NULL DEFAULT NULL COMMENT 'tts id',
    `StartDate` DATETIME NOT NULL COMMENT '시작시간',
    `EndDate` DATETIME NOT NULL COMMENT '종료시간',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'schedule 설명',
    `Name` VARCHAR(45) NOT NULL COMMENT 'schedule 이름',
    `IsSucceed` VARCHAR(10) NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate` DATETIME NOT NULL COMMENT '스케줄 등록 일시',
    `Color` VARCHAR(10) NULL DEFAULT NULL,
    `DaysOfWeek` VARCHAR(14) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TTSSchedule_terminalGroupSet`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTSSchedule_terminalGroupSet` (
    `TTSSchedule_Id` BIGINT(20) NOT NULL,
    `TerminalGroupSet` BIGINT(20) NULL DEFAULT NULL)
    ENGINE = InnoDB
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TTSTerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTSTerminalGroupList` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForScheduleGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroupForTTSSchedule 테이블의 groupId',
    `TTSScheduleId` BIGINT(20) NOT NULL COMMENT 'tts schedule id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TelevisionControlUnitGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TelevisionControlUnitGroup` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'tcu group 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'tcu group 설명',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Tv`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Tv` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'TV 이름 (중복 불허)',
    `Brand` VARCHAR(50) NULL DEFAULT NULL COMMENT 'TV 브랜드(Samsung, LG 두 브랜드만 지원)',
    `ModelName` VARCHAR(50) NULL DEFAULT NULL COMMENT 'TV 모델명',
    `PowerOffData` INT(11) NULL DEFAULT NULL COMMENT '전원 끄기 데이터 값',
    `PowerOnData` INT(11) NULL DEFAULT NULL COMMENT '전원 켜기 데이터 값',
    `PowerReData` INT(11) NULL DEFAULT NULL COMMENT '전원 초기 데이터 값',
    `ChannelData` INT(11) NULL DEFAULT NULL COMMENT '채널 데이터 값',
    `ChannelReData` INT(11) NULL DEFAULT NULL COMMENT '채널 초기 데이터 값',
    `InputData` INT(11) NULL DEFAULT NULL COMMENT '입력 데이터 값',
    `InputReData` INT(11) NULL DEFAULT NULL COMMENT '입력 초기 데이터 값',
    `VolumeData` INT(11) NULL DEFAULT NULL COMMENT '볼륨 데이터 값',
    `VolumeReData` INT(11) NULL DEFAULT NULL COMMENT '볼륨 초기 데이터 값',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Level` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TelevisionControlUnit`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TelevisionControlUnit` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT 'tcu 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT 'tcu 설명',
    `Ip` VARCHAR(15) NULL DEFAULT NULL COMMENT 'TCU에 할당된 IP',
    `GateWay` VARCHAR(15) NULL DEFAULT NULL COMMENT 'TCU의 gateway address',
    `SubNetMask` VARCHAR(15) NULL DEFAULT NULL COMMENT 'TCU의 subnet mask',
    `GroupId` BIGINT(20) NULL DEFAULT 1 COMMENT 'TCU Group ID',
    `TvId` BIGINT(20) NULL DEFAULT 1 COMMENT 'TV ID',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) ,
    INDEX `TelevisionControlUnit_FK_1` (`TvId` ASC) ,
    INDEX `TelevisionControlUnit_FK` (`GroupId` ASC) ,
    CONSTRAINT `TelevisionControlUnit_FK`
    FOREIGN KEY (`GroupId`)
    REFERENCES `IptvDB`.`TelevisionControlUnitGroup` (`Id`),
    CONSTRAINT `TelevisionControlUnit_FK_1`
    FOREIGN KEY (`TvId`)
    REFERENCES `IptvDB`.`Tv` (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Type`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Type` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Name` VARCHAR(45) NOT NULL COMMENT 'type 설명',
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Template`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Template` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TypeId` BIGINT(20) NOT NULL COMMENT 'type id',
    `Part1` BIGINT(20) NULL DEFAULT NULL COMMENT 'part id',
    `RegisterDate` DATETIME NOT NULL COMMENT '등록일',
    `Part2` BIGINT(20) NULL DEFAULT NULL,
    `Part3` BIGINT(20) NULL DEFAULT NULL,
    `Name` VARCHAR(100) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    INDEX `Template_FK_1` (`TypeId` ASC) ,
    CONSTRAINT `Template_FK_1`
    FOREIGN KEY (`TypeId`)
    REFERENCES `IptvDB`.`Type` (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroup` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '단말기 group 이름',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '단말기 group 설명',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`Terminal`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Terminal` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL COMMENT '단말기 이름',
    `Ip` VARCHAR(15) NULL DEFAULT NULL COMMENT '단말기에 할당된 IP',
    `Gateway` VARCHAR(15) NULL DEFAULT NULL COMMENT '단말기의 gateway address',
    `SubNetMask` VARCHAR(15) NULL DEFAULT NULL COMMENT '단말기의 subnet mask',
    `Mac` VARCHAR(12) NULL DEFAULT NULL COMMENT '단말기의 mac address',
    `MainServerId` BIGINT(20) NULL DEFAULT NULL COMMENT '방송서버 ID',
    `DestServerId` BIGINT(20) NULL DEFAULT NULL COMMENT '배포서버 ID',
    `RelayServerId` BIGINT(20) NULL DEFAULT NULL COMMENT '중계서버 ID',
    `TcuId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TCU Group ID',
    `AcuId` BIGINT(20) NULL DEFAULT NULL COMMENT 'ACU ID',
    `RegisterDate` DATETIME NOT NULL COMMENT '단말기 등록일',
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    `Status` BIGINT(20) NULL DEFAULT NULL,
    `Description` VARCHAR(300) NULL DEFAULT NULL,
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) ,
    INDEX `Terminal_FK` (`AcuId` ASC) ,
    INDEX `Terminal_FK_1` (`TerminalGroupId` ASC) ,
    CONSTRAINT `Terminal_FK`
    FOREIGN KEY (`AcuId`)
    REFERENCES `IptvDB`.`AudioControlUnit` (`Id`),
    CONSTRAINT `Terminal_FK_1`
    FOREIGN KEY (`TerminalGroupId`)
    REFERENCES `IptvDB`.`TerminalGroup` (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForLiveSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForLiveSchedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId` BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForMp3Schedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForMp3Schedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId` BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForSchedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId` BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForTTSSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForTTSSchedule` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId` BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupList` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description` VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForScheduleGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'terminalGroupForSchedule 테이블의 groupId',
    `ScheduleId` BIGINT(20) NOT NULL COMMENT 'template 구성',
    `RegisterDate` DATETIME NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`))
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`UserGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`UserGroup` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Name` VARCHAR(45) NOT NULL,
    `Description` VARCHAR(50) NULL DEFAULT NULL,
    `RegisterDate` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP(),
    `Temp1` VARCHAR(50) NULL DEFAULT NULL,
    `Temp2` VARCHAR(50) NULL DEFAULT NULL,
    `Temp3` VARCHAR(50) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC) )
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`User`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`User` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Username` VARCHAR(50) NOT NULL COMMENT '사용자 ID, e-Mail Type',
    `Password` VARCHAR(73) NOT NULL,
    `Name` VARCHAR(20) NOT NULL COMMENT '사용자 이름',
    `Contact` VARCHAR(20) NOT NULL COMMENT '사용자 연락처 (전화번호)',
    `Approval` BIGINT(20) NOT NULL DEFAULT 0 COMMENT '사용자 사용 허가 ( 0 : 사용불가, 1 : 사용가능)',
    `UserGroupId` BIGINT(20) NOT NULL DEFAULT 1 COMMENT '사용자가 그룹에 속한 경우 그룹 ID',
    `RegisterDate` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP(),
    `Temp1` VARCHAR(50) NULL DEFAULT NULL COMMENT '예비1',
    `Temp2` VARCHAR(50) NULL DEFAULT NULL COMMENT '예비2',
    `Temp3` VARCHAR(50) NULL DEFAULT NULL COMMENT '예비3',
    `Enabled` BIT(1) NOT NULL DEFAULT b'1',
    `AccountNonExpired` BIT(1) NOT NULL DEFAULT b'1',
    `AccountNonLocked` BIT(1) NOT NULL DEFAULT b'1',
    `CredentialsNonExpired` BIT(1) NOT NULL DEFAULT b'1',
    `Description` VARCHAR(300) NULL DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Username_UNIQUE` (`Username` ASC) ,
    INDEX `fk_User_UserGroup1` (`UserGroupId` ASC) ,
    CONSTRAINT `fk_User_UserGroup1`
    FOREIGN KEY (`UserGroupId`)
    REFERENCES `IptvDB`.`UserGroup` (`Id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`UserGroupAuth`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`UserGroupAuth` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `Auth` VARCHAR(45) NOT NULL,
    `UserGroupId` BIGINT(20) NOT NULL,
    PRIMARY KEY (`Id`),
    INDEX `fk_UserGroupAuth_UserGroup_idx` (`UserGroupId` ASC) ,
    CONSTRAINT `fk_UserGroupAuth_UserGroup`
    FOREIGN KEY (`UserGroupId`)
    REFERENCES `IptvDB`.`UserGroup` (`Id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;

-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForPointOfContact`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForPointOfContact` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `TerminalGroupId` BIGINT(20) NOT NULL,
    `RegisterDate` DATETIME(6) NOT NULL,
    PRIMARY KEY (`Id`),
    INDEX `fk_TerminalGroupForPointOfContact_TerminalGroup1_idx` (`TerminalGroupId` ASC) ,
    CONSTRAINT `fk_TerminalGroupForPointOfContact_TerminalGroup1`
    FOREIGN KEY (`TerminalGroupId`)
    REFERENCES `IptvDB`.`TerminalGroup` (`Id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
    ENGINE = InnoDB;


-- -----------------------------------------------------
-- Table `IptvDB`.`PointOfContact`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`PointOfContact` (
    `Id` BIGINT(20) NOT NULL AUTO_INCREMENT,
    `TemplateId` BIGINT(20) NULL DEFAULT NULL,
    `TtsId` BIGINT(20) NULL DEFAULT NULL,
    `Mp3Id` BIGINT(20) NULL DEFAULT NULL,
    `StreamingId` BIGINT(20) NULL DEFAULT NULL,
    `RegisterDate` DATETIME NOT NULL,
    `PointOfContactName` VARCHAR(40) NULL DEFAULT NULL,
    `SerialPort` VARCHAR(20) NULL DEFAULT NULL,
    `TerminalGroupForPointOfContactId` BIGINT(20) NOT NULL,
    PRIMARY KEY (`Id`, `TerminalGroupForPointOfContactId`),
    INDEX `fk_PointOfContact_TerminalGroupForPointOfContact1_idx` (`TerminalGroupForPointOfContactId` ASC) ,
    CONSTRAINT `fk_PointOfContact_TerminalGroupForPointOfContact1`
    FOREIGN KEY (`TerminalGroupForPointOfContactId`)
    REFERENCES `IptvDB`.`TerminalGroupForPointOfContact` (`Id`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
    ENGINE = InnoDB;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
