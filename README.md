# Smart Armoury System

A Java console application for managing an armoury: registering weapons and personnel, assigning weapons, processing returns, and keeping a full assignment history. Designed and developed by **Muhammad Hassan**.

## Features

- **Add weapons** with an ID, name, and type
- **Register personnel** who can be issued weapons
- **Assign weapons** to personnel, with checks so an already-assigned weapon cannot be issued twice
- **Return weapons** and update availability
- **View all weapons** and their current status
- **See who has which weapon** at any time
- **Assignment history** of issues and returns
- **File persistence** — data is saved to text files (`weapons.txt`, `log.txt`) and loaded again on startup

## Tech Stack

- **Java** with object-oriented design (classes for weapons, advanced weapons, personnel, and items)
- **Maven** for build management
- **Text-file storage** for persistence and activity logging

## Project Structure

```
SmartArmorySystem new/SmartArmorySystem/
├── pom.xml
├── weapons.txt / log.txt
└── src/main/java/
    ├── Testing.java        # Entry point and console menu
    ├── Weapon.java         # Weapon model
    ├── Advancedweapon.java # Extended weapon type
    ├── Personnel.java      # Personnel model
    └── Item.java           # Base item class
```

## Getting Started

### Prerequisites

- JDK 23 or later
- Maven

### Run

```bash
git clone https://github.com/hassanmeer191-star/Smart-Armoury-System.git
cd "Smart-Armoury-System/SmartArmorySystem new/SmartArmorySystem"
mvn compile exec:java
```

Then follow the on-screen menu:

```
Select 1 to Add Weapons
Select 2 to Register Personnel
Select 3 to Assign Weapon
Select 4 to Return Weapon
Select 5 to Show All Weapons
Select 6 to Show Who Has Which Weapon
Select 7 to View History
Select 8 to Save into file and Exit
```

## Author

**Muhammad Hassan** — Software Engineering undergraduate at Foundation University of Science and Technology, Rawalpindi, Pakistan.
