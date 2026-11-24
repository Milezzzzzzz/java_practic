package practice21;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class num4 {

    public static void main(String[] args) {
        String dirPath = ".";
        File dir = new File(dirPath);

        List<String> contents = new ArrayList<>();

        if (dir.isDirectory()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File f : files) {
                    if (f.isDirectory()) {
                        contents.add("[DIR]  " + f.getName());
                    } else {
                        contents.add("[FILE] " + f.getName());
                    }
                }
            }
        }


        System.out.println("Первые 5 элементов каталога " + dir.getAbsolutePath() + ":");
        for (int i = 0; i < Math.min(5, contents.size()); i++) {
            System.out.println(contents.get(i));
        }
        System.out.println("Всего элементов: " + contents.size());
    }
}
