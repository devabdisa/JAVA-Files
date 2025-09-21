public class string {
    public static void main(String[] arg){
        String th="FFFFF";
        th="jjjjjjj";
        System.out.println(th);
        String he="Hello";
        String x="my name is ddgdgdg";
        System.out.println(he+" "+x);
        System.out.println(he.concat(x));
        System.out.println(he.length());
        System.out.println(he.charAt(0));
        System.out.println(he.substring(2, 4));
        System.out.println(he.substring(3));
        
        System.out.println(he.indexOf("l"));
        System.out.println(he.indexOf("l", 3)); // 3 is the starting index
        System.out.println(he.indexOf("l", 4)); // -1 means not found               
        System.out.println(he.toLowerCase());
        System.out.println(he.toUpperCase());
        String sentence = "Hello, World!";
        String[] words = sentence.split(" "); // words = ["Hello", "World!"]
        System.out.println(words[0]);
        System.out.println(words[1]);
        String numStr = String.valueOf(123); // numStr = "123"String numStr = String.valueOf(123); // numStr = "123"
        System.out.println(numStr);
        System.out.println(x.length());
        System.out.println(x.substring(0,1));
    }
}
