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

-- Dump completed on 2022-04-11 14:00:49
