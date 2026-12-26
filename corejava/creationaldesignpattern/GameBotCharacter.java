package org.example.corejava.creationaldesignpattern;
import java.util.ArrayList;
import java.util.List;

public class GameBotCharacter implements Clonable<GameBotCharacter> {
    private String name;
    private int health;
    private final List<String> animations;  // immutable, safe to share
    private final List<String> inventory;   // mutable, must be copied

    public GameBotCharacter(String name, int health) {
        System.out.println("Loading assets from DB...");
        this.name = name;
        this.health = health;
        this.animations = List.of("walk", "attack");
        this.inventory = new ArrayList<>(List.of("sword"));
    }

    private GameBotCharacter(GameBotCharacter source) {
        this.name = source.name;
        this.health = source.health;
        this.animations = source.animations;
        this.inventory = new ArrayList<>(source.inventory);
    }

    @Override
    public GameBotCharacter createCustomClone() {
        return new GameBotCharacter(this);
    }

    public void setName(String name) { this.name = name; }

    public void addItem(String item) { inventory.add(item); }

    @Override
    public String toString() {
        return name + " health=" + health + " inventory=" + inventory;
    }
}