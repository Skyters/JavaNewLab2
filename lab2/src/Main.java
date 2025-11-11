import java.util.*;

public class Main {
    public static void main(String[] args) {


//       Scanner scannerlengthArray = new Scanner(System.in);
//       System.out.print("Введите длину массива: ");
//       int lengthArray = scannerlengthArray.nextInt();
//       Array array1 = new Array(lengthArray);
//       array1.nPrintArray();
//       array1.printResult1();
//       array1.printResult2();
//       array1.printResult3();

        Array array = new Array(new int[]{1,2, 5, 4});
        array.nPrintArray();

        Array copyArray = new Array(array);
        copyArray.nPrintArray();
        System.out.println("---------------------------------");
        array.setArray(4);
        array.nPrintArray();
        copyArray.nPrintArray();
//        array.printResult1();
//        array.printResult2();
//        array.printResult3();

//       Array copy = new Array(array1);
//       copy.nPrintArray();
//       copy.printResult1();

       System.out.println("-------------------------");

//       String line = "Акула привет. Как дела?";
//       String line1 = "";
//       Scanner scannerLine = new Scanner(System.in);
//       System.out.print("Введите предложение: ");
//       String line = scannerLine.nextLine();

//       Line line12 = new Line(line);
//       line12.resprintLine();
//       line12.printAddList();
//       line12.printResult4();
//
//        System.out.println();
//
//        Line copyLine = new Line(line12);
//        copyLine.resprintLine();



//        Объекты с конструктором без параметров
//        Array array0 = new Array();
//        array0.setArray(2);
//        array0.nPrintArray();
//
//        Line line0 = new Line();
//        line0.setLine("Hello word");
//        line0.resprintLine();
   }
}
