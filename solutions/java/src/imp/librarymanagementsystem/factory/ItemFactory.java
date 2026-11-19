package imp.librarymanagementsystem.factory;

import imp.librarymanagementsystem.enums.ItemType;
import imp.librarymanagementsystem.models.Book;
import imp.librarymanagementsystem.models.LibraryItem;
import imp.librarymanagementsystem.models.Magazine;

public class ItemFactory {
    public static LibraryItem createItem(ItemType type, String id, String title, String author) {
        switch (type) {
            case BOOK: return new Book(id, title, author);
            case MAGAZINE: return new Magazine(id, title, author); // Author might be publisher here
            default: throw new IllegalArgumentException("Unknown item type.");
        }
    }
}
