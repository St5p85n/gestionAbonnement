import Execptions.AgeException;

public class Etudiant {
    private int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age < 0){
            throw new AgeException("L'age ne peut pas etre < 0");
        }
        this.age = age;
    }
}
