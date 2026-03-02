public class AverageRainfall {
    public static void main(String[] args) {
       
        double totale = 0;
        double rain[] = {130,120,90,70,50,40,30,20,60,80,100,110};

        for (int i = 0; i < 12; i++) {
            totale += rain[i];
        }
        System.out.println("Average rainfall: " + totale/12);
        double average = totale/12;
        System.out.println("Mean rainfall = " + average);
    }
}
