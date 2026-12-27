public class Advancedweapon extends Weapon {
private String feature;
public Advancedweapon(String id, String name, String type, String feature) {
super(id, name, type);
this.feature = feature;
}
@Override
public void display() {
super.display();
System.out.println("  [Advanced Feature: " + feature + "]");
}
}
