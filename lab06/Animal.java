public class Animal{
    private String animalName;
    private String ownerName;
    private int age;

    public Animal(String animalName,String ownerName,int age){
        this.animalName = animalName;
        this.ownerName = ownerName;
        this.age = age;
    }

    public String getAnimalName(){
        return animalName;
    }

    public String getOwnerName(){
        return ownerName;
    }

    public int getAge(){
        return age;
    }

    public void setAnimalName(String animalName){
        this.animalName = animalName;
    }

    public void setOwnerName(String ownerName){
        this.ownerName = ownerName;
    }

    public void setAge(int age){
        if (age<0) {
            throw new IllegalArgumentException("Enter valid number!");
        }
        this.age = age;
    }

    @Override
    public String toString(){
        return "Animal name: " + animalName + " , Owner Name: " + ownerName + ", Age: " + age;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) {
            return true;
        }
        if (o == null || getClass()!= o.getClass()) {
            return false;
        }

        Animal other = (Animal) o;
        return age == other.age && animalName.equals(other.animalName) && ownerName.equals(other.ownerName);
    }

}