import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Scanner;


public class Line {
    private String line;

    public Line(String Line) {

        this.line = Line;

        if(lineIsNull()){
            return;
        };
    }

    public Line(Line copyLine){
        if(lineIsNull()){
            return;
        };

        this.line = copyLine.line;
    }

    public Line(){
        this.line = "";
    }

    public void setLine(String line){
        this.line = line;
    }


    private boolean lineIsNull(){
        if (line.isEmpty()) {
            System.out.println("Строка не инициализирована");
            return true;
        }
        return false;
    }


    private String printLine() {
            System.out.println("Строка: " + line);
            return "";
    }
    public void resprintLine(){
        if (lineIsNull()) {
            return;
        }
        printLine();
    }


    private List<String> addList(){
        List<String> list = new ArrayList<>();

        String[] words = line.split("[ <>(),/!.?=+-]+");

        for (int i = 0; i < words.length; i++) {
            list.add(words[i]);
        }
        return list;
    }

    public void printAddList(){
        if(lineIsNull()){
            return;
        }
        else if(addList().isEmpty()){
            System.out.println("В списке нет слов");
        }
        else {
            System.out.println("Все слова: " + addList());
        }
    }



    private String result4(){
        List<String> list = addList();
        List<String> finalList = new ArrayList<>();

        for (String result : list) {
            if (result.length() > 1) {
                char firstLetter = Character.toLowerCase(result.charAt(0));
                char lastLetter = Character.toLowerCase(result.charAt(result.length() - 1));

                if (firstLetter == lastLetter) {
                    finalList.add(result);
                }
            }
        }
        if (finalList.isEmpty()) {
            return ("Таких слов не найдено");
        }
        else {
            return "Слова в которых начальная и последняя буквы совпадают: " + finalList;
        }
    }
    public void printResult4(){
        if(lineIsNull()){
            return;
        }
        System.out.println(result4());
    }
}
