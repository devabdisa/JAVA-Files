package BlockAndStstic;

class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child constructor");  // Runs after all instance blocks
    }
    {
        System.out.println("Instance block 1");  // Runs first
    }

    {
        System.out.println("Instance block 2");  // Runs second
    }

    
}

public class Super {
    public static void main(String[] args) {
        new Parent();
        //new Child();
    }
}
