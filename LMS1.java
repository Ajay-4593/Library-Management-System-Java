import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class LMS1 {
    static Map<String,String> readData (File file){
        Map<String, String> readData = new HashMap<>();
        if(file.exists()){
            try(BufferedReader reader = new BufferedReader(new FileReader(file))){
                String line;
                while((line=reader.readLine())!=null)  {
                    String[] parts = line.split(":",2);
                    if(parts.length == 2){
                        readData.put(parts[0].trim(),parts[1].trim());
                    }
                }
            }catch(IOException e){System.out.println("something error occurred");}

        }
        return readData;
    }

    public static void main(String args[]) {
        System.out.println("---Library Management System---");
        Scanner sc = new Scanner(System.in);
        File file = new File("lms1.txt");
        File files = new File("borrow.txt");
        Map<String, String> userPath;
        Map<String,String> borrowerNames = new HashMap<>();
        userPath = readData(file);
        while (true) {
            System.out.println("Choose The Option\n1.View books:\n2.Add books:\n" +
                    "3.Update book:\n4.Search Book:\n5.View Borrower's Name:\n6.Remove book \n7.Exit:");
            int op = 0;
            try {
                op = sc.nextInt();
                sc.nextLine();
            } catch (InputMismatchException e) {
                System.out.println(e + "Enter Integers Only");
                sc.nextLine();
            }
            if (op == 1) {

                if (userPath.isEmpty()) System.out.println("Previously stored Books: You Haven't sav" +
                        "ed any records Enter option 2 to add Data\nNo Data");
                System.out.println("Previously stored Books:");
                userPath.forEach((key, values) -> System.out.println(key + ":" + values));
            } else if (op == 2) {
                System.out.println("Enter the Book name followed by Author");
                String bName = null;
                String status = "AVAILABLE";

                try {
                    bName = sc.nextLine().toUpperCase();
                    if(userPath.containsKey(bName)) System.out.println("Book already exists");
                    else userPath.put(bName, status);
                } catch (InputMismatchException e) {
                    System.out.println(e + "Something went wrong");
                }
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("lms1.txt", true))) {
                    writer.write(bName + ":" + status);
                    writer.newLine();

                } catch (FileNotFoundException e) {
                    System.out.println(e + "File Not Found");
                } catch (IOException e) {
                    System.out.println(e + "Something error occurred");
                }

            } else if (op == 3) {
                System.out.println("Choose the option\n1.Borrow A Book\n2.Return A Book ");
                int op1 = 0;
                try {
                    op1 = sc.nextInt();
                    sc.nextLine();
                } catch (InputMismatchException e) {System.out.println(e + ":Enter Integers Only");}
                if (op1 == 1) {
                    LocalDate borrowDate = LocalDate.now();
                    System.out.println("Enter your name:");
                    String name = null;
                    String bookName = null;
                    int ops=0;
                    try {
                        name = sc.nextLine().toUpperCase();
                        System.out.println("Available Books:");

                        for(String keys: userPath.keySet()){
                            System.out.println(keys);
                        }

                        System.out.println("Enter the Book name and Author name");
                        bookName = sc.nextLine().toUpperCase();


                        if (userPath.containsKey(bookName)) {
                            userPath.put(bookName,"BORROWED");
                            String update=bookName;
                            String status= " Borrowed by "+name+" on "+borrowDate + " due on " + borrowDate.plusDays(30);
                            borrowerNames.put(bookName,status);
                            System.out.println("Issued");
                            System.out.println("Issued to " + name.toUpperCase() + " on " + borrowDate);
                            System.out.println("Due on : " + borrowDate.plusDays(30));
                        } else System.out.println("Bookname not exixts ");
                    } catch (InputMismatchException e) {System.out.println(e + ":Something went wrong");}
                } else {
                    LocalDate returnDate = LocalDate.now();
                    System.out.println("Enter your name:");
                    String bookName = null;
                    String name = null;
                    try {
                        name = sc.nextLine().toUpperCase();
                        System.out.println("Enter the Book name and Author name");

                        bookName = sc.nextLine().toUpperCase();
                        if(borrowerNames.containsKey(bookName)) {
                            borrowerNames.remove(bookName,borrowerNames.get(bookName));
                            userPath.replace(bookName,"AVAILABLE");
                            System.out.println("Returned by " + name.toUpperCase() + " on " + returnDate);
                            try(BufferedWriter writer = new BufferedWriter(new FileWriter("borrow.txt"))){
                                for(Map.Entry<String,String> entry:borrowerNames.entrySet()){
                                    writer.write(entry.getKey()+":"+entry.getValue());
                                    writer.newLine();
                                }
                            }catch(IOException e){System.out.println("Exception caught:"+e);}
                        }
                        else System.out.println("Book name or Name does not exists");
                    } catch (InputMismatchException e) {System.out.println(e + ":Something went wrong");}
                }
            } else if (op == 4) {
                String searchBook = null;
                System.out.println("Enter a Book name and Author name");
                try {
                    searchBook = sc.nextLine().toUpperCase();

                    if (userPath.containsKey(searchBook)) System.out.println("Available");
                    else System.out.println("Not Available");
                } catch (InputMismatchException e) {
                    System.out.println(e + "Something Error Occurred");
                }

            } else if (op == 5) {
                if (files.exists()) {
                    try (BufferedReader readName = new BufferedReader(new FileReader("borrow.txt"))) {
                        String lines;
                        while ((lines = readName.readLine()) != null) {
                            String[] parts = lines.split(":",2);
                            if(parts.length==2)
                                borrowerNames.put(parts[0].trim(),parts[1].trim());
                        }
                    } catch (IOException e) {
                        System.out.println("Something error occurred");
                    }
                }
                System.out.println("List of borrowers");
               if(borrowerNames.isEmpty()) System.out.println("No records found");
               else borrowerNames.forEach((key,val) -> System.out.println(key+":"+val));
               try (BufferedWriter writers = new BufferedWriter(new FileWriter("borrow.txt"))) {
                    for (String namess : borrowerNames.keySet()) {
                        writers.write(namess +":"+borrowerNames.get(namess));
                        writers.newLine();
                    }
                } catch (IOException e) {
                    System.out.println("Something error occurred");
                }
            }else if(op==6)   {
                System.out.println("Available Books:");
                userPath.forEach((key,value)-> System.out.println(key+":"+value));
                System.out.println("Enter book name followed by Author:");
                String removeBook=sc.nextLine().toUpperCase();
                if(userPath.containsKey(removeBook)) {
                    userPath.remove(removeBook);
                    try(BufferedWriter writer = new BufferedWriter(new FileWriter("lms1.txt"))){
                        for(Map.Entry<String,String> entry: userPath.entrySet()){
                            writer.write(entry.getKey()+":"+entry.getValue());
                            writer.newLine();
                        }
                    }catch(IOException e){System.out.println("Exception caught:"+e);}
                    System.out.println("Book removed successfully");
                }
                else System.out.println("Book name doesn't exists");

            } else if(op==7) break;
            else System.out.println("Invalid Option\nChoose the correct option");
        }

    }
}
