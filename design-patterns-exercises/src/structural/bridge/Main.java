package structural.bridge;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose document type: 1) Report  2) Invoice  (or 'exit')");
            String docChoice = sc.nextLine().trim();
            if (docChoice.equalsIgnoreCase("exit")) break;

            System.out.println("Choose format: 1) PDF  2) HTML  3) Word");
            String fmtChoice = sc.nextLine().trim();

            System.out.println("Enter title:");
            String title = sc.nextLine();

            System.out.println("Enter content:");
            String body = sc.nextLine();

            Document doc = null;
            Format fmt = null;

            // pick document type
            switch (docChoice) {
                case "1": doc = new Report(null); break;
                case "2": doc = new Invoice(null); break;
                default: 
                    System.out.println("⚠ Invalid document type");
                    continue;
            }

            // pick format type
            switch (fmtChoice) {
                case "1": fmt = new PDFFormat(); break;
                case "2": fmt = new HTMLFormat(); break;
                case "3": fmt = new WordFormat(); break;
                default:
                    System.out.println("⚠ Invalid format");
                    continue;
            }

            // inject format into document
            doc.setFormat(fmt);

            System.out.println("\nGenerated Output:");
            System.out.println(doc.generate(title, body));
        }

        sc.close();
    }
}
