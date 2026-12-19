//Encapsulation :->Encapsulation, is to make sure that "sensitive" data is hidden from users
//
public class Main2 {
  private String name; // private = restricted access

  // Getter
  public String getName() {
    return name;
  }

  // Setter
  public void setName(String newName) {
    this.name = newName;
  }
}