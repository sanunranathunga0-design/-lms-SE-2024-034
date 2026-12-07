package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();


        library.addItem(new Book("B001", "Madolduwa", "Mr.Martin Wiccramasinghe"));
        library.addItem(new Book("B002", "Harry Potter", "Mr J.K. Rowling"));
        library.addItem(new DVD("D001", "Introduction to Algorithms", 145));


        library.addMember(new Student("M001", "Sunil"));
        library.addMember(new Staff("M002", "kasun"));


        library.listItems();
        library.listMembers();
        library.printAllLateFees(3);

        try {
            new Book("B003", "", "Unknown");
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid book : " + e.getMessage());
        }
    }
}