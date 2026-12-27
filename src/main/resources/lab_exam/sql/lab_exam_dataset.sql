USE lab_exam;

insert into users(userID, username, password, isAdmin) values
  (1,'athena', '$2a$12$MfrThbMXfkuVoaUKFc0gWO99v7iUGc/KmEhh0nOgbl5CjBu5719by', true),
  (2, 'helo', '$2a$12$a/5xFCTok30DeFrLmBfP.OrqaQuRFMOxfCpM9Afh7tBI75.XTD1Nu', false),
  (3, 'lee', '$2a$12$Z/KqOM412KpQFULhBf4HO.lToA5h.JfEt3XVHDG39TvbdmiLI4lJa', false),
  (4,'kara', '$2a$12$NooVv89JXEJzRCYWQWprG.65qILtXoeEJpTeFckQ8h0XPANTCh7.y', true),
  (5, 'laura', '$2a$12$ehUHP4FWuz6Z8fIxA3fCK.3TWcsaiaacZdJYsy5FU/kkH4lmt49fi', false);

/*Data for the table `products` */
insert  into `products`(`productCode`,`productName`, `productDescription`,`quantityInStock`, `mrsp`) values
    ('S10_1678','1969 Harley Davidson Ultimate Chopper','This replica features working kickstand, front suspension, gear-shift lever, footbrake lever, drive chain, wheels and steering. All parts are particularly delicate due to their precise scale and require special care and attention.',7933,95.7),
    ('S10_1949','1952 Alpine Renault 1300','Turnable front wheels, steering function, detailed interior, detailed engine, opening hood, opening trunk, opening doors, and detailed chassis.',7305,214.3),
    ('S10_2016','1996 Moto Guzzi 1100i','Official Moto Guzzi logos and insignias, saddle bags located on side of motorcycle, detailed engine, working steering, working suspension, two leather seats, luggage rack, dual exhaust pipes, small saddle bag located on handle bars, two-tone paint with chrome accents, superior die-cast detail , rotating wheels , working kick stand, diecast metal with plastic parts and baked enamel finish.',6625,118.94),
    ('S10_4698','2003 Harley-Davidson Eagle Drag Bike','Model features, official Harley Davidson logos and insignias, detachable rear wheelie bar, heavy diecast metal with resin parts, authentic multi-color tampo-printed graphics, separate engine drive belts, free-turning front fork, rotating tires and rear racing slick, certificate of authenticity, detailed engine, display stand\r\n, precision diecast replica, baked enamel finish, 1:10 scale model, removable fender, seat and tank cover piece for displaying the superior detail of the v-twin engine',5582,193.66),
    ('S10_4757','1972 Alfa Romeo GTA','Features include: Turnable front wheels, steering function, detailed interior, detailed engine, opening hood, opening trunk, opening doors, and detailed chassis.',3252,136),
    ('S10_4962','1962 LanciaA Delta 16V','Features include: Turnable front wheels, steering function, detailed interior, detailed engine, opening hood, opening trunk, opening doors, and detailed chassis.',6791,147.74),
    ('S12_1099','1968 Ford Mustang','Hood, doors and trunk all open to reveal highly detailed interior features. Steering wheel actually turns the front wheels. Color dark green.',68,194.57),
    ('S12_1108','2001 Ferrari Enzo','Turnable front wheels, steering function, detailed interior, detailed engine, opening hood, opening trunk, opening doors, and detailed chassis.',3619,207.8),
    ('S12_1666','1958 Setra Bus','Model features 30 windows, skylights & glare resistant glass, working steering system, original logos',1579,136.67),
    ('S12_2823','2002 Suzuki XREO','Official logos and insignias, saddle bags located on side of motorcycle, detailed engine, working steering, working suspension, two leather seats, luggage rack, dual exhaust pipes, small saddle bag located on handle bars, two-tone paint with chrome accents, superior die-cast detail , rotating wheels , working kick stand, diecast metal with plastic parts and baked enamel finish.',9997,150.62),
    ('S12_3148','1969 Corvair Monza','1:18 scale die-cast about 10\" long doors open, hood opens, trunk opens and wheels roll',6906,151.08),
    ('S12_3380','1968 Dodge Charger','1:12 scale model of a 1968 Dodge Charger. Hood, doors and trunk all open to reveal highly detailed interior features. Steering wheel actually turns the front wheels. Color black',9123,117.44),
    ('S12_3891','1969 Ford Falcon','Turnable front wheels, steering function, detailed interior, detailed engine, opening hood, opening trunk, opening doors, and detailed chassis.',1049,173.02),
    ('S12_3990','1970 Plymouth Hemi Cuda','Very detailed 1970 Plymouth Cuda model in 1:12 scale. The Cuda is generally accepted as one of the fastest original muscle cars from the 1970s. This model is a reproduction of one of the orginal 652 cars built in 1970. Red color.',5663,79.8),
    ('S12_4473','1957 Chevy Pickup','1:12 scale die-cast about 20\" long Hood opens, Rubber wheels',6125,118.5),
    ('S12_4675','1969 Dodge Charger','Detailed model of the 1969 Dodge Charger. This model includes finely detailed interior and exterior features. Painted in red and white.',7323,115.16),
    ('S18_1097','1940 Ford Pickup Truck','This model features soft rubber tires, working steering, rubber mud guards, authentic Ford logos, detailed undercarriage, opening doors and hood,  removable split rear gate, full size spare mounted in bed, detailed interior with opening glove box',2613,116.67),
    ('S18_1129','1993 Mazda RX-7','This model features, opening hood, opening doors, detailed engine, rear spoiler, opening trunk, working steering, tinted windows, baked enamel finish. Color red.',3975,141.54),
    ('S18_1342','1937 Lincoln Berline','Features opening engine cover, doors, trunk, and fuel filler cap. Color black',8693,102.74),
    ('S18_1367','1936 Mercedes-Benz 500K Special Roadster','This 1:18 scale replica is constructed of heavy die-cast metal and has all the features of the original: working doors and rumble seat, independent spring suspension, detailed interior, working steering system, and a bifold hood that reveals an engine so accurate that it even includes the wiring. All this is topped off with a baked enamel finish. Color white.',8635,53.91),
    ('S18_1589','1965 Aston Martin DB5','Die-cast model of the silver 1965 Aston Martin DB5 in silver. This model includes full wire wheels and doors that open with fully detailed passenger compartment. In 1:18 scale, this model measures approximately 10 inches/20 cm long.',9042,124.44),
    ('S18_1662','1980s Black Hawk Helicopter','1:18 scale replica of actual Army UH-60L BLACK HAWK Helicopter. 100% hand-assembled. Features rotating rotor blades, propeller blades and rubber wheels.',5330,157.69),
    ('S18_1749','1917 Grand Touring Sedan','This 1:18 scale replica of the 1917 Grand Touring car has all the features you would expect from museum quality reproductions: all four doors and bi-fold hood opening, detailed engine and instrument panel, chrome-look trim, and tufted upholstery, all topped off with a factory baked-enamel finish.',2724,170),
    ('S18_1889','1948 Porsche 356-A Roadster','This precision die-cast replica features opening doors, superb detail and craftsmanship, working steering system, opening forward compartment, opening rear trunk with removable spare, 4 wheel independent spring suspension as well as factory baked enamel finish.',8826,77),
    ('S18_1984','1995 Honda Civic','This model features, opening hood, opening doors, detailed engine, rear spoiler, opening trunk, working steering, tinted windows, baked enamel finish. Color yellow.',9772,142.25),
    ('S18_2238','1998 Chrysler Plymouth Prowler','Turnable front wheels, steering function, detailed interior, detailed engine, opening hood, opening trunk, opening doors, and detailed chassis.',4724,163.73),
    ('S18_2248','1911 Ford Town Car','Features opening hood, opening doors, opening trunk, wide white wall tires, front door arm rests, working steering system.',540,60.54),
    ('S18_2319','1964 Mercedes Tour Bus','Exact replica. 100+ parts. working steering system, original logos',8258,122.73),
    ('S18_2325','1932 Model A Ford J-Coupe','This model features grille-mounted chrome horn, lift-up louvered hood, fold-down rumble seat, working steering system, chrome-covered spare, opening doors, detailed and wired engine',9354,127.13),
    ('S18_2432','1926 Ford Fire Engine','Gleaming red handsome appearance. Everything is here the fire hoses, ladder, axes, bells, lanterns, ready to fight any inferno.',2018,60.77),
    ('S18_2581','P-51-D Mustang','Has retractable wheels and comes with a stand',992,84.48),
    ('S18_2625','1936 Harley Davidson El Knucklehead','Intricately detailed with chrome accents and trim, official die-struck logos and baked enamel finish.',4357,60.57),
    ('S18_2795','1928 Mercedes-Benz SSK','This 1:18 replica features grille-mounted chrome horn, lift-up louvered hood, fold-down rumble seat, working steering system, chrome-covered spare, opening doors, detailed and wired engine. Color black.',548,168.75);

/*Data for the table `orders` */
insert  into `orders`(`orderNumber`,`orderDate`,`userID`) values
  (10100,'2023-01-06 03:27:08',1),
  (10101,'2023-01-09 08:10:00',1),
  (10102,'2023-01-10 11:34:50',2),
  (10103,'2024-01-29 13:02:30',3),
  (10104,'2024-01-31 16:37:41',1),
  (10105,'2024-02-11 19:21:17',4);

/*Data for the table `orderlines` */
insert  into `orderlines`(`orderNumber`,`productCode`,`quantityOrdered`,`priceEach`,`orderLineNumber`) values
(10100,'S18_1749',30,136,2),
(10100,'S18_2248',50,55.09,1),
(10101,'S18_2325',25,108.06,3),
(10101,'S18_2795',26,167.06,1),
(10101,'S18_2238',46,44.35,2),
(10102,'S18_1342',39,95.55,2),
(10102,'S18_1367',41,43.13,1),
(10103,'S10_4962',42,119.67,4),
(10103,'S12_1666',27,121.64,1),
(10103,'S18_2432',22,58.34,2),
(10103,'S10_2016',36,98.07,3),
(10104,'S12_3148',34,131.44,1),
(10104,'S10_4962',26,106.45,2),
(10104,'S12_3891',35,52.02,3),
(10104,'S10_1949',33,114.59,4),
(10104,'S18_2238',24,135.9,5),
(10104,'S12_4473',41,111.39,6),
(10104,'S10_1678',44,30.41,7),
(10104,'S10_4698',35,51.95,8),
(10104,'S18_2319',29,122.73,9),
(10105,'S10_4757',50,127.84,1),
(10105,'S12_3891',29,141.88,2),
(10105,'S12_1108',41,205.72,3);


