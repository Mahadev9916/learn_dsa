package org.example.corejava.javaversion;

public class ShallowCopy {
    public static void main(String[] args) throws CloneNotSupportedException {
        Person p1 = new Person("Mahadev", new Address("Bangalore"));
        Person p2 = p1.clone();

        p2.name = "Ravi";              // p1.name is still "Mahadev"
        p2.address.city = "Pune";      // p1.address.city is now "Pune" too!

        System.out.println(p1.address == p2.address);   // true, same object
    }

    public static class Person  implements Cloneable{
        private String name;
        private Address address;
        Person(String name,Address address){
            this.name = name;
            this.address = address;
        }

        protected Person clone() throws CloneNotSupportedException{
            Person copy = (Person) super.clone();       // shallow copy first
            copy.address = new Address(this.address.city);  // then deep-copy mutable fields
            return copy;
        }
    }

    public static class Address{
        private String city;
        Address(String city) { this.city = city; }
    }

}
