
package Other;

/**
 *
 * @author Youans
 */
public class Enums {

    enum salut {

        HELLO, HI
    };
    //Think Enum as :final static salut HELLO=new salut("HELLO","0")
    //Salut is Conisdered Static you can call :Enums.salut
    //Enum is like a class has many values and you can access any of it by institation
    salut say;
static coffeSize s;
    public static void main(String[] args) {
        
        System.out.println("Say: " + Enums.salut.HELLO); //You can call Enums both ways 1
        Enums enums = new Enums();

        System.out.println("Say: " + enums.say.HI);//2

        //System.out.println(   salut.valueOf("HI").name());

        coffeSize coSize = null;
        System.out.println("The larges is " + coffeSize.BIG + " Size is " + coffeSize.BIG.getRang());
        System.out.println("The smallest is " + coffeSize.Small + " Size is " + coffeSize.Small.getRang());
        System.out.println("The smallest is " + coffeSize.Small+ " Size is " + coffeSize.Small.getStr());
        
       coffeSize[] arr=coffeSize.values();
       // System.out.println("Child enum is "+ChildEnum.sd.par);
       
    
    }
}

enum coffeSize {

    BIG(10), Midium(7), Small(5) {

        @Override
        int getRang() {
            return 0;
        }
        @Override
          String getStr(){return "Deprecated! :D";}
    };

    ;

        
    
    private coffeSize(int range) {
        this.range = range;
    }
    public int range;

    int getRang() {
        return this.range;
    }
    String getStr(){return null;}
    
    
    
}
//    enum parentEnum {par1,par2}; //bad
//    enum ChildEnum {
//        SS,hh,sd(parentEnum.par1);
//        parentEnum par;
//        ChildEnum(parentEnum pars)
//        {this.par=pars;}
//    }
// 
    