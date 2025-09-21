package Inner;

public class nonstatic {
        int x;
        String name;
        void setinfo(){
            this.x=10;
            this.name="Abdi";
        }
        
        class inner{
            inner(){
                x=40;
                name="Tadesse"; 
            }
            void outterinner(){
                x=30;
                name="Gelan";
            }
            void display(){
                System.out.println(x+"   "+name);
            }
            int y;
            void setinfo(){
                this.y=20;
            }
        }
        void test(){

        }
        public static void main(String[] args){
            nonstatic n=new nonstatic();
            nonstatic.inner in=n.new inner();
            in.display();
            in.outterinner();
            in.display();
        }
}
