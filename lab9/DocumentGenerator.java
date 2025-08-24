import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Reader {
    Scanner scanner = new Scanner(System.in);
}

abstract class Document implements Reader{ 
    protected List<String> content = new ArrayList<>();

    public final void generateDocument() {
        createHeader();
        createBody();
        createFooter();
        printDocument();
    }

    private void createHeader() {
        System.out.print("Enter company name: ");
        String companyName = scanner.nextLine();

        if (companyName.isEmpty()) {
            throw new IllegalArgumentException("Error: Company name cannot be empty.");
        }

        System.out.print("Enter date (DD/MM/YYYY): ");
        String date = scanner.nextLine();

        if (date.isEmpty()) {
            throw new IllegalArgumentException("Date is empty.");
        }

        content.add("Company: "+ companyName);
        content.add("Date: " + date);
    }

    protected abstract void createBody();

    protected abstract void createFooter();

    private void printDocument() {
        System.out.println("\n=== Printing Document ===");
        for (String line : content) {
            System.out.println(line);
        }
    }
}

class Invoice extends Document {

    @Override
    protected void createBody() {
        System.out.print("Enter total amount: ");
        Double amountDue;
        try {
            amountDue = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Error: Total amount must be numeric.");
        }

        if (amountDue <= 0) {
            throw new IllegalArgumentException("Error: Total amount must be positive.");
        }
        content.add(0, "=== INVOICE ===");
        content.add("Total Due: €" + amountDue);
    }

    @Override
    protected void createFooter() {
        content.add("Prepared by: AutoDoc System");
        content.add("Document Type: INVOICE");
        content.add("=========================");
    }
}

class Report extends Document {
    @Override
    protected void createBody() {
        System.out.print("Enter report summary: ");
        String reportSummary = scanner.nextLine();

        if (reportSummary.isEmpty()) {
            System.out.println("Warning: Summary is empty.");
        }
        content.add(0, "=== REPORT ===");
        content.add("Report Summary: " + reportSummary);
    }

    protected void createFooter() {
        content.add("Reviewed by: Management Department");
        content.add("=========================");
    }
}

class Receipt extends Document {
    @Override
    protected void createBody() {
        System.out.print("Enter amount paid: ");
        double amountPaid;
        try {
            amountPaid = Double.parseDouble(scanner.nextLine());
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException("Error: Amount paid must be numeric.");
        }

        if (amountPaid <= 0) {
            throw new IllegalArgumentException("Error: Amount paid must be positive.");
        }

        System.out.print("Enter number of items: ");
        int itemsPurchased;
        try {
            itemsPurchased = Integer.parseInt(scanner.nextLine());
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException("Error: Items count must be numeric.");
        }

        if (itemsPurchased <= 0) {
            throw new IllegalArgumentException("Error: Items count must be positive.");
        }

        content.add(0, "=== RECEIPT ===");
        content.add("Total Paid: €" + amountPaid);
        content.add("Items Purchased: " + itemsPurchased);
        content.add("Price per Item: €" + (amountPaid / itemsPurchased));
    }

    @Override
    protected void createFooter() {
        content.add("Prepared by: AutoDoc System");
        content.add("Document Type: RECEIPT");
        content.add("=========================");
    }
}

public class DocumentGenerator implements Reader{
    public static void main(String[] args) {
        try {
            System.out.println("Choose document type: (INV) Invoice, (REP) Report, (REC) Receipt");
            String choice = scanner.nextLine();
            Document document;
            switch (choice) {
                case "INV":
                    document = new Invoice();
                    break;
                case "REP":
                    document = new Report();
                    break;
                case "REC":
                    document = new Receipt();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid choice. Exiting.");
            }

            document.generateDocument();

        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

