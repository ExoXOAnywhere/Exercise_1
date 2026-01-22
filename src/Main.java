import java.sql.SQLOutput;

class Main {
    static void main(String[] args) {
        System.out.println("Hello World!");

        int age = 17;
        double gpa = 2.0;
        boolean isRaining = false;
        System.out.println("your age: " + age + "gpa: " + gpa + " and is it raining? " + isRaining);

        String city = "Columbus";
        System.out.println(city);

        String zip = "43123";
        System.out.println(zip);

        int[] dailyHighs = {32, 25, 27, 40, 45};
//        for (int j = 0; j < 5; j++) {
//            System.out.println(dailyHighs[j]);
//        }



//        int twoDarray[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//        System.out.println(twoDarray[0][2]);

        int sum = dailyHighs[0] + dailyHighs[1] + dailyHighs[2] + dailyHighs[3] + dailyHighs[4];

        double quotient = sum/5;
        System.out.println(quotient);




    }
}



