import java.io.*;
import java.util.Scanner;

class Program implements Serializable {
    double x;
    double y;

    public Program(double x) {
        this.x = x;
        this.y = 0;
    }

    public double comp(double x) {
        y = x - Math.sin(x);
        System.out.println("Y = " + y);
        return y;
    }

    void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.txt"))) {
            oos.writeObject(this);
            System.out.println("Сохранено!");
        } catch (IOException ex) {
            System.out.println("Ошибка " + ex.getMessage());
        }
    }

    void upload() {
        try(ObjectInputStream ios = new ObjectInputStream(new FileInputStream("data.txt"))) {
            Program p = (Program)ios.readObject();
            this.x = p.x;
            this.y = p.y;
            System.out.println("Загружено: х = " + x + ", y = " + y);
        } catch (Exception ex) {
            System.out.println("Ошибка " + ex.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите х ");
        double x1 = scan.nextDouble();
        Program prog = new Program(x1);
        prog.comp(x1);

        System.out.print("save/upload: ");
        String s = scan.next();
        if (s.equals("save")) {
            prog.save();
        } else if (s.equals("upload")) {
            prog.upload();
        }

        scan.close();
    }
}