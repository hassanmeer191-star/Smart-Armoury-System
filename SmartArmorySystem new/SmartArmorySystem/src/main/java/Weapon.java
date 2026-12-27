public class Weapon implements Item{
public String id;
public String name;
public String type;
private boolean isAssigned;
public Personnel assignedTo;
 Weapon(String id, String name, String type) {
this.id = id;
this.name = name;
this.type = type;
isAssigned = false;
 assignedTo = null;
}
public void assign(String personnelName) {
isAssigned = true;
assignedTo = new Personnel(personnelName, "Unknown");
}
public void assign(Personnel p) {
isAssigned = true;
assignedTo = p;
}
public void release() {
isAssigned = false;
assignedTo = null;
}
public boolean getStatus() {
return isAssigned;
}
public String getAssignedTo() {
return (assignedTo!= null ? assignedTo.name:"");
}
@Override
public void display() {
String status = isAssigned ? "Assigned to " + assignedTo : "Available";
System.out.println("ID: " + id + ", " + name + " (" + type + ") - " + status);
}
@Override
public String toString() {
return ("ID: " + id + ", " + name + " (" + type + ") - " + (isAssigned ? "Assigned to " + assignedTo.name : "Available"));
}
}