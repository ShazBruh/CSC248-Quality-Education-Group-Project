public class User {
  private String name;
  private int LOGIC;
  private int CREATIVITY;
  private int PEOPLE;
  private int PRACTICAL;
  private int ORGANIZING;

  public User ( String name, int logic, int creativity, 
               int people, int practical, int organizing ) {
    this.name = name;
    this.LOGIC = logic;
    this.CREATIVITY = creativity;
    this.PEOPLE = people;
    this.PRACTICAL = practical;
    this.ORGANIZING = organizing;
  }
// Setter
  public void setName ( String name ) {
    this.name = name;
  }
// Adders
  public void addLOGIC ( int value ) {
    this.LOGIC += value;
  }
  public void addCREATIVITY ( int value ) {
    this.CREATIVITY += value;
  }
  public void addPEOPLE ( int value ) {
    this.PEOPLE += value;
  }
  public void addPRACTICAL ( int value ) {
    this.PRACTICAL += value;
  }
  public void addORGANIZING ( int value ) {
    this.ORGANIZING += value;
  }

// Getters
public String getName() {
  return name;
}
public int getLOGIC() {
  return LOGIC;
}
public int getCREATIVITY() {
  return CREATIVITY;
}
public int getPEOPLE() {
  return PEOPLE;
}
public int getPRACTICAL() {
  return PRACTICAL;
}
public int getORGANIZING() {
  return ORGANIZING;
}

  public int[] getAll () {
    return new int[] { LOGIC, CREATIVITY, PEOPLE, PRACTICAL, ORGANIZING };
  }

// ToString
@Override
public String toString() {
    return "Name: " + name +
           "\nLOGIC: " + LOGIC +
           "\nCREATIVITY: " + CREATIVITY +
           "\nPEOPLE: " + PEOPLE +
           "\nPRACTICAL: " + PRACTICAL +
           "\nORGANIZING: " + ORGANIZING;
}
