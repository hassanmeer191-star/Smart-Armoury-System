import java.io.*;
public class Testing {
static Weapon[] weapons = new Weapon[10];
static Personnel[] personnel = new Personnel[10];
static int weaponCount = 0;
static int personnelCount = 0;

public static void main(String[] args) throws IOException {
BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
loadFromFile();
loadLogHistory();

while (true) {
System.out.println("\nSMART ARMORY SYSTEM PROJ");
System.out.println("Select 1 to Add Weapons");
System.out.println("Select 2 to Register Personnel");
System.out.println("Select 3 to Assign Weapon");
System.out.println("Select 4 to Return Weapon");
System.out.println("Select 5 to Show All Weapons");
System.out.println("Select 6 to Show Who Has Which Weapon");
System.out.println("Select 7 to View History");
System.out.println("Select 8 to Save into file and Exit");
System.out.print("Enter your choice: ");
int a = Integer.parseInt(input.readLine());

try {
    if (a == 1) {
        if (weaponCount < weapons.length) {
            System.out.print("Enter weapon ID: ");
            String id = input.readLine();
            System.out.print("Enter weapon name: ");
            String name = input.readLine();
            System.out.print("Enter weapon type: ");
            String type = input.readLine();
            weapons[weaponCount++] = new Advancedweapon(id, name, type, "Night Vision");
            System.out.println("Weapon added.");
        } else {
            System.out.println("Weapon list full.");
        }
    } else if (a == 2) {
        if (personnelCount < personnel.length) {
            System.out.print("Enter personnel name: ");
            String name = input.readLine();
            System.out.print("Enter rank: ");
            String rank = input.readLine();
            personnel[personnelCount++] = new Personnel(name, rank);
            System.out.println("Personnel registered.");
        } else {
            System.out.println("Personnel list full.");
        }
    } else if (a == 3) {
        System.out.println("Available Weapons:");
        for (int i = 0; i < weaponCount; i++) {
            if (!weapons[i].getStatus()) {
                System.out.println("ID: " + weapons[i].id + " - " + weapons[i].name);
            }
        }
        System.out.print("Enter weapon ID to assign: ");
        String selectedId = input.readLine();
        System.out.println("Personnel List:");
        for (int i = 0; i < personnelCount; i++) {
            System.out.println((i + 1) + ". " + personnel[i].name);
        }
    System.out.print("Choose personnel number: ");
    int p = Integer.parseInt(input.readLine()) - 1;
    boolean found = false;
    for (int i = 0; i < weaponCount; i++) {
        if (weapons[i].id.equals(selectedId) && !weapons[i].getStatus()) {
            weapons[i].assign(personnel[p]); // association + overloading
            logAction("Assigned " + weapons[i].name + " (ID: " + weapons[i].id + ") to " + personnel[p].name);
            System.out.println("Weapon assigned to " + personnel[p].name);
            found = true;
            break;
        }
    }
    if (!found) {
        System.out.println("Weapon ID not found or already assigned.");
    }
} else if (a == 4) {
    System.out.println("Assigned Weapons:");
    for (int i = 0; i < weaponCount; i++) {
        if (weapons[i].getStatus()) {
            System.out.println("ID: " + weapons[i].id + " - " + weapons[i].name);
        }
    }
    System.out.print("Enter weapon ID to return: ");
    String returnId = input.readLine();
    boolean returned = false;
    for (int i = 0; i < weaponCount; i++) {
        if (weapons[i].id.equals(returnId) && weapons[i].getStatus()) {
            logAction("Returned " + weapons[i].name + " (ID: " + weapons[i].id + ") by " + weapons[i].getAssignedTo());
            weapons[i].release();
            System.out.println("Weapon returned.");
            returned = true;
            break;
        }
    }
if (!returned) {
System.out.println("Invalid ID or weapon not assigned.");
}
} else if (a == 5) {
System.out.println("\nWeapon List");
for (int i = 0; i < weaponCount; i++) {
weapons[i].display();
}
} else if (a == 6) {
System.out.println("\nWho Has Which Weapon");
for (int i = 0; i < weaponCount; i++) {
if (weapons[i].getStatus()) {
System.out.println(weapons[i].name + " (ID: " + weapons[i].id + ") is with " + weapons[i].getAssignedTo());
}
}
} else if (a == 7) {
showLogHistory();
} else if (a == 8) {
saveToFile();
System.out.println("Data saved. Bye");
break;
} else {
System.out.println("Invalid choice.");
}
} catch (Exception e) {
System.out.println("Something went wrong. Try again.");
}
}
}

static void saveToFile() {
try {
BufferedWriter bw = new BufferedWriter(new FileWriter("weapons.txt"));
for (int i = 0; i < weaponCount; i++) {
bw.write(weapons[i].id + "," + weapons[i].name + "," + weapons[i].type + "," + weapons[i].getStatus() + "," + weapons[i].getAssignedTo());
bw.newLine();
}
bw.close();
} catch (Exception e) {
System.out.println("Error saving file.");
}
}

static void loadFromFile() {
try {
File file = new File("weapons.txt");
if (!file.exists()) return;
BufferedReader br = new BufferedReader(new FileReader(file));
String line;
while ((line = br.readLine()) != null) {
String[] data = line.split(",");
Weapon w = new Advancedweapon(data[0], data[1], data[2], "Night Vision");
if (data[3].equals("true")) w.assign(data[4]);
weapons[weaponCount++] = w;
}
br.close();
} catch (Exception e) {
System.out.println("Error loading file.");
}
}

static void logAction(String action) {
try {
BufferedWriter bw = new BufferedWriter(new FileWriter("log.txt", true));
bw.write(action);
bw.newLine();
bw.close();
} catch (IOException e) {
System.out.println("Error writing to log file.");
}
}

static void showLogHistory() {
try {
File file = new File("log.txt");
if (!file.exists()) {
System.out.println("No history found.");
return;
}
BufferedReader br = new BufferedReader(new FileReader(file));
String line;
System.out.println("\nAssignment History");
while ((line = br.readLine()) != null) {
System.out.println(line);
}
br.close();
} catch (IOException e) {
System.out.println("Error reading log file." + e);
}
}

static void loadLogHistory() {
File log = new File("log.txt");
if (!log.exists()) {
try {
log.createNewFile();
} catch (IOException e) {
System.out.println("Error creating log file.");
}
}
}
}
