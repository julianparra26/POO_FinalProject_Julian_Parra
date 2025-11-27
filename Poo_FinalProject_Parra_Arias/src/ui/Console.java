package ui;

import java.util.Scanner;

// Esta funcion nos ayudara a manejar la entrada y salida de datos por consola
public class Console {
    private static final Scanner SCANNER = new Scanner(System.in);

    private Console(){
    }

    public static void writeLine(Object message) {
        System.out.println(message);
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }
}
