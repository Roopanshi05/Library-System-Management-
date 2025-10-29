#include <iostream>
#include <string>
#include <stack>
using namespace std;

struct Book {
    int id;
    string title;
    string author;
    Book* next;
};

// Head pointer for linked list
Book* head = NULL;

// Stack to store deleted books (for undo feature)
stack<Book> deletedBooks;

// Function to add a new book
void addBook() {
    Book* newBook = new Book;
    cout << "\nEnter Book ID: ";
    cin >> newBook->id;
    cin.ignore();
    cout << "Enter Book Title: ";
    getline(cin, newBook->title);
    cout << "Enter Book Author: ";
    getline(cin, newBook->author);
    newBook->next = NULL;

    if (head == NULL) {
        head = newBook;
    } else {
        Book* temp = head;
        while (temp->next != NULL)
            temp = temp->next;
        temp->next = newBook;
    }

    cout << "\nBook added successfully!\n";
}

// Function to display all books
void displayBooks() {
    if (head == NULL) {
        cout << "\nNo books in the library.\n";
        return;
    }

    cout << "\n--- Library Books ---\n";
    Book* temp = head;
    while (temp != NULL) {
        cout << "Book ID: " << temp->id << endl;
        cout << "Title: " << temp->title << endl;
        cout << "Author: " << temp->author << endl;
        cout << "----------------------\n";
        temp = temp->next;
    }
}

// Function to search for a book by ID
void searchBook() {
    if (head == NULL) {
        cout << "\nLibrary is empty.\n";
        return;
    }

    int id;
    cout << "\nEnter Book ID to search: ";
    cin >> id;

    Book* temp = head;
    while (temp != NULL) {
        if (temp->id == id) {
            cout << "\nBook Found!\n";
            cout << "ID: " << temp->id << endl;
            cout << "Title: " << temp->title << endl;
            cout << "Author: " << temp->author << endl;
            return;
        }
        temp = temp->next;
    }

    cout << "\nBook not found.\n";
}

// Function to delete a book by ID
void deleteBook() {
    if (head == NULL) {
        cout << "\nNo books to delete.\n";
        return;
    }

    int id;
    cout << "\nEnter Book ID to delete: ";
    cin >> id;

    Book* temp = head;
    Book* prev = NULL;

    while (temp != NULL && temp->id != id) {
        prev = temp;
        temp = temp->next;
    }

    if (temp == NULL) {
        cout << "\nBook not found.\n";
        return;
    }

    // Push deleted book to stack for undo
    deletedBooks.push(*temp);

    if (prev == NULL) {
        head = temp->next;
    } else {
        prev->next = temp->next;
    }

    delete temp;
    cout << "\nBook deleted successfully!\n";
}

// Function to undo the last deletion
void undoDelete() {
    if (deletedBooks.empty()) {
        cout << "\nNo deleted books to undo.\n";
        return;
    }

    Book lastDeleted = deletedBooks.top();
    deletedBooks.pop();

    Book* restoredBook = new Book;
    restoredBook->id = lastDeleted.id;
    restoredBook->title = lastDeleted.title;
    restoredBook->author = lastDeleted.author;
    restoredBook->next = head;
    head = restoredBook;

    cout << "\nUndo successful! Last deleted book restored.\n";
}

// Main function
int main() {
    int choice;
    do {
        cout << "\n===== Library Book Management System =====";
        cout << "\n1. Add Book";
        cout << "\n2. Delete Book";
        cout << "\n3. Search Book";
        cout << "\n4. Display All Books";
        cout << "\n5. Undo Last Delete";
        cout << "\n6. Exit";
        cout << "\nEnter your choice: ";
        cin >> choice;

        switch (choice) {
        case 1: addBook(); break;
        case 2: deleteBook(); break;
        case 3: searchBook(); break;
        case 4: displayBooks(); break;
        case 5: undoDelete(); break;
        case 6: cout << "\nExiting Program...\n"; break;
        default: cout << "\nInvalid choice. Try again.\n";
        }
    } while (choice != 6);

    return 0;
}
