public class Personnel {
public String name;
public String rank;
Personnel(String name, String rank) {
this.name = name;
this.rank = rank;
}
@Override
public String toString() {
return (name + "   " + rank);
}
}
