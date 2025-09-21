package labExam;
abstract class Annonym{
   abstract void can();
}
public class Annonyms {
    public class inner{
        void display(){
            class local{
                void show(){
                    System.out.println("hello form inside local");
                }
            }
            local lc=new local();
            lc.show();
        }
    }
    public static void main(String[] args){
        Annonym a= new Annonym(){
            @Override
            void can(){
                System.out.println("Helllo from annonymous");
            }
        };
        a.can();
        Annonyms n=new Annonyms();
        Annonyms.inner l=n.new inner();
        l.display();
    }
}
