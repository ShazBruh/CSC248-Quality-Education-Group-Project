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
// Adder
  public void addLOGIC
