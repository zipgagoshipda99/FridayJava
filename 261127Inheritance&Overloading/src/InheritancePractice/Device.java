package InheritancePractice;

public class Device {
    protected int batteryLife;
    private String serialNumberString;
    //#region Overloading 생성자
    Device(int batteryLife, String serialNumberString){
        this.batteryLife = batteryLife; 
        this.serialNumberString = serialNumberString;
    }
    Device(int batteryLife){
        this(batteryLife, "ADHD1234");
    }

    protected  boolean checkIfRecentMade(){
        return serialNumberString.contains("A");
    }
    //#endregion
}
