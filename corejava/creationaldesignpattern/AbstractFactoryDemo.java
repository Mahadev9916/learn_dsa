package org.example.corejava.creationaldesignpattern;


/*Abstract Factory creates a family of related objects that must be used together, without naming their concrete classes.
Example: a UI toolkit, where a Windows button should never be mixed with a Mac checkbox.*/
public class AbstractFactoryDemo {

    // 1. Product interfaces
    interface Button   { void render(); }
    interface Checkbox { void render(); }

    // 2. Windows family
    static class WindowsButton implements Button {
        public void render() { System.out.println("Windows button"); }
    }
    static class WindowsCheckbox implements Checkbox {
        public void render() { System.out.println("Windows checkbox"); }
    }

    // 3. Mac family
    static class MacButton implements Button {
        public void render() { System.out.println("Mac button"); }
    }
    static class MacCheckbox implements Checkbox {
        public void render() { System.out.println("Mac checkbox"); }
    }

    // 4. Abstract factory
    interface UIFactory {
        Button createButton();
        Checkbox createCheckbox();
    }

    // 5. Concrete factories
    static class WindowsFactory implements UIFactory {
        public Button createButton()     { return new WindowsButton(); }
        public Checkbox createCheckbox() { return new WindowsCheckbox(); }
    }
    static class MacFactory implements UIFactory {
        public Button createButton()     { return new MacButton(); }
        public Checkbox createCheckbox() { return new MacCheckbox(); }
    }

    // 6. Client: knows only the interfaces
    static void renderScreen(UIFactory factory) {
        factory.createButton().render();
        factory.createCheckbox().render();
    }

    public static void main(String[] args) {
        String os = System.getProperty("os.name").toLowerCase();
        UIFactory factory = os.contains("mac") ? new MacFactory() : new WindowsFactory();
        renderScreen(factory);
    }
}