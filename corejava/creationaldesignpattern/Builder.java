package org.example.corejava.creationaldesignpattern;

class BuilderPattern {
    private final String name;
    private final int age;

    private BuilderPattern(Builder b) { name = b.name; age = b.age; }

    @Override
    public String toString() {
        return "BuilderPattern{name='" + name + "', age=" + age + "}";
    }

    static class Builder {
        private String name;
        private int age;
        Builder name(String n) { name = n; return this; }
        Builder age(int a)     { age = a; return this; }
        BuilderPattern build()           { return new BuilderPattern(this); }
    }

    public static void main(String[] args) {
        BuilderPattern u = new BuilderPattern.Builder().name("Raj").age(28).build();
        System.out.println(u);
    }
}

