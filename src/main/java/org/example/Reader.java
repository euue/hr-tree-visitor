package org.example;

import java.io.*;
import java.time.LocalDateTime;

public class Reader {

    public static BufferedReader getReader()  {
        FileReader fileReader = null;
        try {
            fileReader = new FileReader("inputTreeVisitor.txt");
            return new BufferedReader(fileReader);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static BufferedReader getStdInReader()  {
        return new BufferedReader(new InputStreamReader(System.in));
    }
}
