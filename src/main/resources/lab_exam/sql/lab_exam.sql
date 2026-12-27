DROP DATABASE IF EXISTS lab_exam;
CREATE DATABASE IF NOT EXISTS lab_exam;

USE lab_exam;

/*Table structure for table users */
DROP TABLE IF EXISTS users;

CREATE TABLE users (
  userID int(11) AUTO_INCREMENT NOT NULL,
  username varchar(20) UNIQUE NOT NULL,
  password varchar(60) NOT NULL,
  isAdmin boolean default FALSE,
  PRIMARY KEY  (userID)
);

/*Table structure for table products */
DROP TABLE IF EXISTS products;

CREATE TABLE products (
  productCode varchar(15) NOT NULL,
  productName varchar(70) NOT NULL,
  productDescription text NOT NULL,
  quantityInStock smallint(6) NOT NULL,
  mrsp double NOT NULL,
  PRIMARY KEY  (productCode)
);

/*Table structure for table orders */
DROP TABLE IF EXISTS orders;

CREATE TABLE orders (
  orderNumber int(11) NOT NULL,
  orderDate datetime NOT NULL,
  userID int(11) NOT NULL,
  PRIMARY KEY  (orderNumber),
  FOREIGN KEY (userID) REFERENCES users(userID)
);

/*Table structure for table orderlines */
DROP TABLE IF EXISTS orderlines;

CREATE TABLE orderlines (
  orderNumber int(11) NOT NULL,
  productCode varchar(15) NOT NULL,
  quantityOrdered int(11) NOT NULL,
  priceEach double NOT NULL,
  orderLineNumber smallint(6) NOT NULL,
  PRIMARY KEY  (orderNumber,productCode),
  FOREIGN KEY (orderNumber) REFERENCES orders(orderNumber),
  FOREIGN KEY (productCode) REFERENCES products(productCode)
);