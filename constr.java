public class constr {
    int modelYear;
    String modelName;
   
    public constr(int year, String name) {
        modelYear = year;
        modelName = name;

    }
    public static void main(String[] args) {
        constr myCar = new constr(1969, "Mustang");
    System.out.println(myCar.modelYear + " " + myCar.modelName);
    }

}
