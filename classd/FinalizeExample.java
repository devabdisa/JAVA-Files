package classd;

class ResourceHandler {
    @Override
    protected void finalize()  {
        System.out.println("Cleanup before garbage collection.");
    }
}

public class FinalizeExample {
    public static void main(String[] args) {
        ResourceHandler obj = new ResourceHandler();
        obj = null; // Making the object eligible for garbage collection
        System.gc(); // Requesting garbage collection (not guaranteed to run immediately)
    }
 
    
    
}
