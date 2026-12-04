public class Pizza {
    String name;
    int slices;
    public static final int LARGESIZE = 8;
    Pizza(String name, int slices){
        this.name = name;
        this.slices = slices;
    }
    Pizza(String name ){
        this(name, LARGESIZE);
    }
    
    void show(){
        System.out.println(name + " " + slices + "조각");
    }
}
