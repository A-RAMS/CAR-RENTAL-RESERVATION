-- MySQL dump 10.13  Distrib 8.0.28, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: car_rental_database
-- ------------------------------------------------------
-- Server version	8.0.28

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `car`
--

DROP TABLE IF EXISTS `car`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `car` (
  `numb_plate` varchar(7) NOT NULL,
  `Brand` varchar(45) NOT NULL,
  `Model` varchar(45) NOT NULL,
  `Power` varchar(45) NOT NULL,
  `Numb_Seat` int NOT NULL,
  `Km` int NOT NULL,
  `Rental` double NOT NULL,
  `Disponibility` int NOT NULL DEFAULT '1',
  `Color` varchar(45) NOT NULL,
  `Return_date` date DEFAULT NULL,
  `image_path` varchar(150) DEFAULT NULL,
  `number_of_taken` int DEFAULT '0',
  PRIMARY KEY (`numb_plate`),
  UNIQUE KEY `numb_plate_UNIQUE` (`numb_plate`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `car`
--

LOCK TABLES `car` WRITE;
/*!40000 ALTER TABLE `car` DISABLE KEYS */;
INSERT INTO `car` VALUES ('AS812KH','AUDI','Q5','0',10,15000,100,0,'GREEN','2022-04-23','C:\\Users\\Tiger\\Downloads\\carpic\\audi-q5-suv-green-2021.png',6),('AT816OP','BMW','M8','30',5,15,80,0,'GRAY','2022-04-22','C:\\Users\\Tiger\\Downloads\\carpic\\bmw-m8-grand-coupe-4d-grey-2019.png',9),('ER891UI','BMW','M3','18',5,70,150,0,'BLACK','2022-04-22','C:\\Users\\Tiger\\Downloads\\carpic\\bmw-M340i-4d-schwarz-2019.png',NULL),('GH894TY','BMW','TOURER','12',5,56000,50,0,'RED','2022-04-28','C:\\Users\\Tiger\\Downloads\\carpic\\bmw-2er-grand-tourer-rot-2015.png',10),('GJ862DS','FIAT','500','4',5,10000,20,0,'DARK BLUE','2022-04-16','C:\\Users\\Tiger\\OneDrive\\Documents\\NetBeansProjects\\PROJECT\\CAR_RENTAL\\src\\CARPIC\\image\\fiat-500-cabrio-2d-gruen-2020.png',NULL),('RE972PI','BMW','5 4D','12',5,2,70,0,'GRAY','2022-04-24','C:\\Users\\Tiger\\Downloads\\carpic\\bmw-5-4d-grey-2021-hybrid.png',81),('RT812JH','PORSCHE','TAYCAN','28',4,1,250,0,'WHITE','2022-04-22','C:\\Users\\Tiger\\Downloads\\carpic\\porsche-taycan-4S-2d-weiss-2020-elektro.png',NULL),('RT896UI','MINI COOPER','E3','8',4,15,50,0,'WHITE','2022-04-19','C:\\Users\\Tiger\\Downloads\\carpic\\mini-cooper-cabrio-2d-weiss-offen-2018.png',8),('TE812OU','MERCEDES','AMG 2D','28',2,1,280,0,'LIGHT GRAY','2022-04-22','C:\\Users\\Tiger\\Downloads\\carpic\\mb-gt-amg-2d-weiss-2017.png',81),('TR871HU','PORSCHE','PANAMERA','26',4,5,180,0,'GRAY','2022-04-30','C:\\Users\\Tiger\\Downloads\\carpic\\porsche-panamera-4d-schwarz-2014.png',81),('UY854FG','AUDI','X3','18',5,6,200,0,'BLACK','2022-04-27','C:\\Users\\Tiger\\OneDrive\\Documents\\NetBeansProjects\\PROJECT\\CAR_RENTAL\\src\\CARPIC\\image\\bmw-x3-5d-grau-2018.png',4),('YT952FG','MERCEDES-BENZ','S CLASS','19',5,4,800,0,'WHITE','2022-04-27','C:\\Users\\Tiger\\OneDrive\\Documents\\NetBeansProjects\\PROJECT\\CAR_RENTAL\\src\\CARPIC\\image\\mb-s-class-4d-white-2021.png',1);
/*!40000 ALTER TABLE `car` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `name` varchar(45) NOT NULL,
  `firstname` varchar(45) NOT NULL,
  `phone_number` int NOT NULL,
  `Email` varchar(45) NOT NULL,
  `Password` varchar(45) NOT NULL,
  `Employee` tinyint(1) NOT NULL DEFAULT '0',
  `numb_car` int NOT NULL DEFAULT '0',
  `Renting_car` varchar(7) DEFAULT NULL,
  `Discount_lvl` double NOT NULL DEFAULT '100',
  `return_date` date DEFAULT NULL,
  `take_date` date DEFAULT NULL,
  `ID` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`Email`),
  UNIQUE KEY `Email_UNIQUE` (`Email`),
  UNIQUE KEY `phone_number_UNIQUE` (`phone_number`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES ('admin1','admin2',1234567,'a','car1',1,0,NULL,100,NULL,NULL,NULL),('ramanna','ariaratnam',769364984,'ab','null',0,0,NULL,100,NULL,NULL,NULL),('o','ra',9,'aria.ramanna@gmail.com','t',0,0,NULL,100,NULL,NULL,NULL),('ra','ma',8,'f@.c','f\'',0,0,NULL,100,NULL,NULL,NULL),('ra','ma',84565,'p','l',0,0,NULL,100,NULL,NULL,NULL),('ta','ft',63,'p@.','u',1,0,NULL,100,NULL,NULL,NULL),('ra','ma',87,'p@.com','po',0,0,NULL,100,NULL,NULL,NULL),('ta','ft',639,'p@.fr','p',1,0,NULL,100,NULL,NULL,NULL),('pavitra','danadasan',5612,'pavi','6825',0,0,NULL,100,NULL,NULL,NULL),('ra','p',852,'r','ge',0,0,NULL,100,NULL,NULL,NULL),('user1','user1',2555,'ra','ma',0,11,'UY854FG',45,'2022-04-22','2022-04-27',NULL),('ra','ma',8045,'tigerlight99@outlook.fr','r',0,2,'UY854FG',90,'2022-04-16','2022-04-22',NULL);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2022-04-11 14:03:22
