package exercitiu2;

public class Main {
    public static void main(String[] args) {
        //Dog d1 = new Dog();
// d1.sound(); //compilatorul se uita la metoda noastra, dar se va uita in clasa copil ca sa verifice daca exista o suprascriere a functiei

        Animal a;
        a = new Dog();
        a.sound();

        a = new Cat();
        a.sound();
    }
}
