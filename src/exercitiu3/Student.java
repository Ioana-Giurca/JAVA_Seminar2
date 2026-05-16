package exercitiu3;

public class Student extends Person implements StudentBehaviour{
    void verificare(){
        System.out.println("Acesta este un student");
    }
    public void credite(){
        System.out.println("Studentul are credite");
    }
}
