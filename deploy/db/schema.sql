CREATE DATABASE `IptvDB` /*!40100 DEFAULT CHARACTER SET utf8 COLLATE utf8_unicode_ci */;

-- -----------------------------------------------------
-- Table `IptvDB`.`BroadcastServer`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`BroadcastServer`
(
    `Id`                   BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`                 VARCHAR(45)  NOT NULL COMMENT '방송서버 이름',
    `Description`          VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Ip`                   VARCHAR(15)  NULL DEFAULT NULL COMMENT 'IP',
    `Gateway`              VARCHAR(15)  NULL DEFAULT NULL COMMENT ' gateway address',
    `SubNetMask`           VARCHAR(15)  NULL DEFAULT NULL COMMENT ' subnet mask',
    `ManagementServerPort` VARCHAR(15)  NULL DEFAULT NULL COMMENT '관리서버 port',
    `CommandPort`          VARCHAR(15)  NULL DEFAULT NULL COMMENT 'comment Port',
    `DataPort`             VARCHAR(15)  NULL DEFAULT NULL COMMENT 'Data Port',
    `RegisterDate`         DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;



-- -----------------------------------------------------
-- Table `IptvDB`.`FileServer`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`FileServer`
(
    `Id`           BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`         VARCHAR(45)  NOT NULL COMMENT '파일서버 이름',
    `Description`  VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Ip`           VARCHAR(15)  NULL DEFAULT NULL COMMENT 'IP',
    `Gateway`      VARCHAR(15)  NULL DEFAULT NULL COMMENT ' gateway address',
    `SubNetMask`   VARCHAR(15)  NULL DEFAULT NULL COMMENT ' subnet mask',
    `CommandPort`  VARCHAR(15)  NULL DEFAULT NULL COMMENT 'comment Port',
    `DataPort`     VARCHAR(15)  NULL DEFAULT NULL COMMENT 'Data Port',
    `RegisterDate` DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;



-- -----------------------------------------------------
-- Table `IptvDB`.`LiveTerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`LiveTerminalGroupList`
(
    `Id`                                  BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`                                VARCHAR(45)  NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description`                         VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForLiveScheduleGroupId` BIGINT(20)   NULL DEFAULT NULL COMMENT 'TerminalGroupForLiveSchedule 테이블의 groupId',
    `LiveScheduleId`                      BIGINT(20)   NOT NULL COMMENT 'tts schedule id',
    `RegisterDate`                        DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;



-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForLiveSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForLiveSchedule`
(
    `Id`              BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId`         BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate`    DATETIME   NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`RelayServer`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`RelayServer`
(
    `Id`            BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`          VARCHAR(45)  NOT NULL COMMENT '릴레이서버 이름',
    `Description`   VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `Ip`            VARCHAR(15)  NULL DEFAULT NULL COMMENT 'IP',
    `Gateway`       VARCHAR(15)  NULL DEFAULT NULL COMMENT ' gateway address',
    `SubNetMask`    VARCHAR(15)  NULL DEFAULT NULL COMMENT ' subnet mask',
    `CommandPort`   VARCHAR(15)  NULL DEFAULT NULL COMMENT 'comment Port',
    `DataPort`      VARCHAR(15)  NULL DEFAULT NULL COMMENT 'Data Port',
    `MulticastIP`   VARCHAR(15)  NULL DEFAULT NULL COMMENT 'Multicast IP',
    `MulticastPort` VARCHAR(15)  NULL DEFAULT NULL COMMENT 'MulticastPort',
    `MulticastAudioIP` varchar(15) NULL DEFAULT NULL COMMENT 'MulticastAudio IP',
    `MulticastAudioPort` varchar(15) NULL DEFAULT NULL COMMENT 'MulticastAudio Port ',
    `RegisterDate`  DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;



-- -----------------------------------------------------
-- Table `IptvDB`.`Mp3TerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`Mp3TerminalGroupList`
(
    `Id`                                 BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`                               VARCHAR(45)  NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description`                        VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForMp3ScheduleGroupId` BIGINT(20)   NULL DEFAULT NULL COMMENT 'TerminalGroupForTTSSchedule 테이블의 groupId',
    `MP3ScheduleId`                      BIGINT(20)   NOT NULL COMMENT 'tts schedule id',
    `RegisterDate`                       DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForMp3Schedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForMp3Schedule`
(
    `Id`              BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId`         BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate`    DATETIME   NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TTSTerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTSTerminalGroupList`
(
    `Id`                              BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`                            VARCHAR(45)  NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description`                     VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForScheduleGroupId` BIGINT(20)   NULL DEFAULT NULL COMMENT 'TerminalGroupForTTSSchedule 테이블의 groupId',
    `TTSScheduleId`                   BIGINT(20)   NOT NULL COMMENT 'tts schedule id',
    `RegisterDate`                    DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForTTSSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForTTSSchedule`
(
    `Id`              BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId`         BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate`    DATETIME   NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupForSchedule`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupForSchedule`
(
    `Id`              BIGINT(20) NOT NULL AUTO_INCREMENT,
    `GroupId`         BIGINT(20) NULL DEFAULT NULL COMMENT '그룹',
    `TerminalGroupId` BIGINT(20) NULL DEFAULT NULL COMMENT 'TerminalGroup id',
    `RegisterDate`    DATETIME   NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;


-- -----------------------------------------------------
-- Table `IptvDB`.`TerminalGroupList`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroupList`
(
    `Id`                              BIGINT(20)   NOT NULL AUTO_INCREMENT,
    `Name`                            VARCHAR(45)  NULL DEFAULT NULL COMMENT ' list 이름(중복 불가)',
    `Description`                     VARCHAR(300) NULL DEFAULT NULL COMMENT '설명',
    `TerminalGroupForScheduleGroupId` BIGINT(20)   NULL DEFAULT NULL COMMENT 'terminalGroupForSchedule 테이블의 groupId',
    `ScheduleId`                      BIGINT(20)   NOT NULL COMMENT 'template 구성',
    `RegisterDate`                    DATETIME     NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`)
)
    ENGINE = InnoDB
    AUTO_INCREMENT = 1
    DEFAULT CHARACTER SET = utf8
    COLLATE = utf8_unicode_ci;



-- -----------------------------------------------------
-- Table `IptvDB`.`UserGroup`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`UserGroup`
(
    `Id`           BIGINT      NOT NULL AUTO_INCREMENT,
    `Name`         VARCHAR(45) NOT NULL,
    `Description`  VARCHAR(300),
    `RegisterDate` DATETIME    NOT NULL DEFAULT now(),
    `Temp1`        VARCHAR(50),
    `Temp2`        VARCHAR(50),
    `Temp3`        VARCHAR(50),
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Name_UNIQUE` (`Name` ASC)
)
    AUTO_INCREMENT = 1
    ENGINE = InnoDB;



-- -----------------------------------------------------
-- Table `IptvDB`.`User`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `IptvDB`.`User`
(
    `Id`                    BIGINT      NOT NULL AUTO_INCREMENT,
    `Username`              VARCHAR(50) NOT NULL COMMENT '사용자 ID, e-Mail Type',
    `Password`              VARCHAR(73) NOT NULL,
    `Name`                  VARCHAR(20) NOT NULL COMMENT '사용자 이름',
    `Contact`               VARCHAR(20) NOT NULL COMMENT '사용자 연락처 (전화번호)',
    `Approval`              BIGINT      NOT NULL default 0 COMMENT '사용자 사용 허가 ( 0 : 사용불가, 1 : 사용가능)',
    `UserGroupId`           BIGINT      NOT NULL default 1 COMMENT '사용자가 그룹에 속한 경우 그룹 ID',
    `RegisterDate`          DATETIME    NOT NULL DEFAULT now(),
    `Description`           VARCHAR(300) COMMENT '비고',
    `Temp1`                 VARCHAR(50) COMMENT '예비1',
    `Temp2`                 VARCHAR(50) COMMENT '예비2',
    `Temp3`                 VARCHAR(50) COMMENT '예비3',
    `Enabled`               BIT         NOT NULL DEFAULT 1,
    `AccountNonExpired`     BIT         NOT NULL DEFAULT 1,
    `AccountNonLocked`      BIT         NOT NULL DEFAULT 1,
    `CredentialsNonExpired` BIT         NOT NULL DEFAULT 1,
    PRIMARY KEY (`Id`),
    UNIQUE INDEX `Username_UNIQUE` (`Username` ASC),
    CONSTRAINT `fk_User_UserGroup1`
        FOREIGN KEY (`UserGroupId`)
            REFERENCES `IptvDB`.`UserGroup` (`Id`)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION
)
    AUTO_INCREMENT = 1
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
    AUTO_INCREMENT = 1
    ENGINE = InnoDB;


-- IptvDB.LiveSchedule definition

CREATE TABLE IF NOT EXISTS `IptvDB`.`LiveSchedule`
(
    `Id`              bigint(20)                          NOT NULL AUTO_INCREMENT,
    `StreamingId`     bigint(20)                                   DEFAULT NULL COMMENT 'Streaming  id',
    `TerminalGroupId` bigint(20)                                   DEFAULT NULL COMMENT 'terminal group id',
    `StartDate`       datetime                            NOT NULL COMMENT '시작시간',
    `EndDate`         datetime                            NOT NULL COMMENT '종료시간',
    `Description`     varchar(300) COLLATE utf8_unicode_ci         DEFAULT NULL COMMENT 'schedule 설명',
    `Name`            varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'schedule 이름',
    `IsSucceed`       varchar(10) COLLATE utf8_unicode_ci NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate`    datetime                            NOT NULL COMMENT '스케줄 등록 일시',
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.MP3Schedule definition

CREATE TABLE IF NOT EXISTS `IptvDB`.`MP3Schedule`
(
    `Id`              bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Mp3Id`           bigint(20)                                   DEFAULT NULL COMMENT 'mp3 id',
    `TerminalGroupId` bigint(20)                                   DEFAULT NULL COMMENT 'terminal group id',
    `StartDate`       datetime                            NOT NULL COMMENT '시작시간',
    `EndDate`         datetime                            NOT NULL COMMENT '종료시간',
    `Description`     varchar(300) COLLATE utf8_unicode_ci         DEFAULT NULL COMMENT 'schedule 설명',
    `Name`            varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'schedule 이름',
    `IsSucceed`       varchar(10) COLLATE utf8_unicode_ci NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate`    datetime                            NOT NULL COMMENT '스케줄 등록 일시',
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.Schedule definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Schedule`
(
    `Id`              bigint(20)                          NOT NULL AUTO_INCREMENT,
    `TemplateId`      bigint(20)                                   DEFAULT NULL COMMENT 'template id',
    `TerminalGroupId` bigint(20)                                   DEFAULT NULL COMMENT 'terminal group id',
    `StartDate`       datetime                            NOT NULL COMMENT '시작시간',
    `EndDate`         datetime                            NOT NULL COMMENT '종료시간',
    `Description`     varchar(300) COLLATE utf8_unicode_ci         DEFAULT NULL COMMENT 'schedule 설명',
    `Name`            varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'schedule 이름',
    `IsSucceed`       varchar(10) COLLATE utf8_unicode_ci NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate`    datetime                            NOT NULL COMMENT '스케줄 등록 일시',
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.Streaming definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Streaming`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL,
    `Description`  varchar(300) COLLATE utf8_unicode_ci         DEFAULT NULL,
    `RegisterDate` datetime                            NOT NULL DEFAULT current_timestamp(),
    `Protocol`     varchar(50) COLLATE utf8_unicode_ci          DEFAULT NULL,
    `Ip`           varchar(50) COLLATE utf8_unicode_ci          DEFAULT NULL,
    `Port`         int(11)                                      DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.Subtitle definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Subtitle`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL,
    `Description`  varchar(300) COLLATE utf8_unicode_ci         DEFAULT NULL,
    `RegisterDate` datetime                            NOT NULL DEFAULT current_timestamp(),
    `Temp1`        varchar(50) COLLATE utf8_unicode_ci          DEFAULT NULL,
    `Temp2`        varchar(50) COLLATE utf8_unicode_ci          DEFAULT NULL,
    `Temp3`        varchar(50) COLLATE utf8_unicode_ci          DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.TTS definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTS`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT '이름(중복 불가)',
    `Description`  varchar(10000) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '설명',
    `RegisterDate` datetime                            NOT NULL COMMENT '등록일',
    `Contents`     varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '내용',
    `Speed`        int(11)                              DEFAULT 2 COMMENT '1=느리게, 2= 보통, 3= 빠르게',
    `Conversion`   varchar(5) COLLATE utf8_unicode_ci   DEFAULT 'F',
    `Voice`        int(11)                              DEFAULT NULL COMMENT '1=영희 2= 철수',
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.TTSSchedule definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`TTSSchedule`
(
    `Id`              bigint(20)                          NOT NULL AUTO_INCREMENT,
    `TTSId`           bigint(20)                                   DEFAULT NULL COMMENT 'tts id',
    `TerminalGroupId` bigint(20)                                   DEFAULT NULL COMMENT 'terminal group id',
    `StartDate`       datetime                            NOT NULL COMMENT '시작시간',
    `EndDate`         datetime                            NOT NULL COMMENT '종료시간',
    `Description`     varchar(300) COLLATE utf8_unicode_ci         DEFAULT NULL COMMENT 'schedule 설명',
    `Name`            varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'schedule 이름',
    `IsSucceed`       varchar(10) COLLATE utf8_unicode_ci NOT NULL DEFAULT 'F' COMMENT 'api 성공 여부',
    `RegisterDate`    datetime                            NOT NULL COMMENT '스케줄 등록 일시',
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.TelevisionControlUnitGroup definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`TelevisionControlUnitGroup`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'tcu group 이름',
    `Description`  varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'tcu group 설명',
    `RegisterDate` datetime                            NOT NULL COMMENT '단말기 등록일',
    `Temp1`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp2`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp3`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.Tv definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Tv`
(
    `Id`            bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`          varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'TV 이름 (중복 불허)',
    `Brand`         varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'TV 브랜드(Samsung, LG 두 브랜드만 지원)',
    `ModelName`     varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'TV 모델명',
    `PowerOffData`  int(11)                             DEFAULT NULL COMMENT '전원 끄기 데이터 값',
    `PowerOnData`   int(11)                             DEFAULT NULL COMMENT '전원 켜기 데이터 값',
    `PowerReData`   int(11)                             DEFAULT NULL COMMENT '전원 초기 데이터 값',
    `ChannelData`   int(11)                             DEFAULT NULL COMMENT '채널 데이터 값',
    `ChannelReData` int(11)                             DEFAULT NULL COMMENT '채널 초기 데이터 값',
    `InputData`     int(11)                             DEFAULT NULL COMMENT '입력 데이터 값',
    `InputReData`   int(11)                             DEFAULT NULL COMMENT '입력 초기 데이터 값',
    `VolumeData`    int(11)                             DEFAULT NULL COMMENT '볼륨 데이터 값',
    `VolumeReData`  int(11)                             DEFAULT NULL COMMENT '볼륨 초기 데이터 값',
    `RegisterDate`  datetime                            NOT NULL COMMENT '단말기 등록일',
    `Level`         varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
    `Temp2`         varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
    `Temp3`         varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.TelevisionControlUnit definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`TelevisionControlUnit`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'tcu 이름',
    `Description`  varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'tcu 설명',
    `Ip`           varchar(15) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT 'TCU에 할당된 IP',
    `GateWay`      varchar(15) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT 'TCU의 gateway address',
    `SubNetMask`   varchar(15) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT 'TCU의 subnet mask',
    `GroupId`      bigint(20)                           DEFAULT 1 COMMENT 'TCU Group ID',
    `TvId`         bigint(20)                           DEFAULT 1 COMMENT 'TV ID',
    `RegisterDate` datetime                            NOT NULL COMMENT '단말기 등록일',
    `Temp1`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp2`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp3`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`),
    KEY `TelevisionControlUnit_FK_1` (`TvId`),
    KEY `TelevisionControlUnit_FK` (`GroupId`),
    CONSTRAINT `TelevisionControlUnit_FK` FOREIGN KEY (`GroupId`) REFERENCES `TelevisionControlUnitGroup` (`Id`),
    CONSTRAINT `TelevisionControlUnit_FK_1` FOREIGN KEY (`TvId`) REFERENCES `Tv` (`Id`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.`Type` definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Type`
(
    `Id`          bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Description` varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '설명',
    `Name`        varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'type 설명',
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.Template definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Template`
(
    `Id`           bigint(20) NOT NULL AUTO_INCREMENT,
    `Description`  varchar(300) DEFAULT NULL COMMENT '설명',
    `TypeId`       bigint(20) NOT NULL COMMENT 'type id',
    `Part1`        bigint(20)   DEFAULT NULL COMMENT 'part id',
    `RegisterDate` datetime   NOT NULL COMMENT '등록일',
    `Part2`        bigint(20)   DEFAULT NULL,
    `Part3`        bigint(20)   DEFAULT NULL,
    `Name`         varchar(100) DEFAULT NULL,
    PRIMARY KEY (`Id`),
    KEY `Template_FK` (`Part1`),
    KEY `Template_FK_1` (`TypeId`),
    CONSTRAINT `Template_FK_1` FOREIGN KEY (`TypeId`) REFERENCES `Type` (`Id`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8;


-- IptvDB.TerminalGroup definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`TerminalGroup`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT '단말기 group 이름',
    `Description`  varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '단말기 group 설명',
    `RegisterDate` datetime                            NOT NULL COMMENT '단말기 등록일',
    `Temp1`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp2`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp3`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;

-- IptvDB.Contents definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Contents`
(
    `Id`            bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`          varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'Content 이름 (중복 불허)',
    `Description`   varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'Content 설명',
    `ContentType`   int(11)                              DEFAULT NULL COMMENT '1:video, 2:image, 3:url, 4:text, 5: mp3',
    `FilePath`      varchar(500) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'content type이 url 일 경우 비활성화',
    `ThumbFilePath` varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'image 일 경우 자동 생성',
    `Url`           varchar(500) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'web url',
    `Sec`           int(11)                              DEFAULT NULL COMMENT '재생시간(초)',
    `size`          int(11)                              DEFAULT NULL COMMENT 'MB',
    `RegisterDate`  datetime                            NOT NULL COMMENT '단말기 등록일',
    `Text`          varchar(10000) COLLATE utf8_unicode_ci DEFAULT NULL,
    `FileExtension` varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `FileName`      varchar(500) COLLATE utf8_unicode_ci DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


-- IptvDB.AudioControlUnit definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`AudioControlUnit`
(
    `Id`           bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`         varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT 'acu 이름',
    `Description`  varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT 'acu 설명',
    `PortName`     varchar(10) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT 'Port Name (COM1, COM2…)',
    `BaudRate`     int(11)                              DEFAULT NULL COMMENT 'Serial Port 속도',
    `DataBit`      int(11)                              DEFAULT NULL COMMENT '	Data Bit',
    `ParityBit`    int(11)                              DEFAULT NULL COMMENT 'Parity Bit	',
    `StopBit`      int(11)                              DEFAULT NULL COMMENT 'Stop Bit',
    `RegisterDate` datetime                            NOT NULL COMMENT '단말기 등록일',
    `Temp1`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp2`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp3`        varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;

-- IptvDB.Terminal definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`Terminal`
(
    `Id`              bigint(20)                          NOT NULL AUTO_INCREMENT,
    `Name`            varchar(45) COLLATE utf8_unicode_ci NOT NULL COMMENT '단말기 이름',
    `Ip`              varchar(15) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT '단말기에 할당된 IP',
    `Gateway`         varchar(15) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT '단말기의 gateway address',
    `SubNetMask`      varchar(15) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT '단말기의 subnet mask',
    `Mac`             varchar(12) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT '단말기의 mac address',
    `MainServerId`    bigint(20)                           DEFAULT NULL COMMENT '방송서버 ID',
    `DestServerId`    bigint(20)                           DEFAULT NULL COMMENT '배포서버 ID',
    `RelayServerId`   bigint(20)                           DEFAULT NULL COMMENT '중계서버 ID',
    `TcuId`           bigint(20)                           DEFAULT NULL COMMENT 'TCU Group ID',
    `AcuId`           bigint(20)                           DEFAULT NULL COMMENT 'ACU ID',
    `RegisterDate`    datetime                            NOT NULL COMMENT '단말기 등록일',
    `Temp1`           varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp2`           varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Temp3`           varchar(50) COLLATE utf8_unicode_ci  DEFAULT NULL,
    `Status`          bigint(20)                           DEFAULT NULL,
    `Description`     varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL,
    `TerminalGroupId` bigint(20)                           DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`),
    KEY `Terminal_FK` (`AcuId`),
    KEY `Terminal_FK_1` (`TerminalGroupId`),
    CONSTRAINT `Terminal_FK` FOREIGN KEY (`AcuId`) REFERENCES `AudioControlUnit` (`Id`),
    CONSTRAINT `Terminal_FK_1` FOREIGN KEY (`TerminalGroupId`) REFERENCES `TerminalGroup` (`Id`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;

-- IptvDB.ContentGroup definition
CREATE TABLE IF NOT EXISTS `IptvDB`.`ContentGroup`
(
    `Id`           bigint(20) NOT NULL AUTO_INCREMENT,
    `GroupId`      bigint(20) DEFAULT NULL COMMENT '그룹',
    `ContentId`    bigint(20) DEFAULT NULL COMMENT 'content id',
    `RegisterDate` datetime   NOT NULL COMMENT ' 등록일',
    PRIMARY KEY (`Id`),
    KEY `ContentGroup_FK` (`ContentId`),
    CONSTRAINT `ContentGroup_FK` FOREIGN KEY (`ContentId`) REFERENCES `Contents` (`Id`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;
  
  
  CREATE TABLE IF NOT EXISTS `IptvDB`.`ContentsList`
(
    `Id`             bigint(20) NOT NULL AUTO_INCREMENT,
    `Name`           varchar(45) COLLATE utf8_unicode_ci  DEFAULT NULL COMMENT 'Content list 이름(중복 불가)',
    `Description`    varchar(300) COLLATE utf8_unicode_ci DEFAULT NULL COMMENT '설명',
    `RegisterDate`   datetime   NOT NULL COMMENT ' 등록일',
    `TemplateId`     bigint(20)                           DEFAULT NULL,
    `ContentGroupId` bigint(20)                           DEFAULT NULL,
    PRIMARY KEY (`Id`),
    UNIQUE KEY `Name_UNIQUE` (`Name`),
    KEY `ContentsList_FK` (`ContentGroupId`),
    CONSTRAINT `ContentsList_FK` FOREIGN KEY (`ContentGroupId`) REFERENCES `ContentGroup` (`Id`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8
  COLLATE = utf8_unicode_ci;


