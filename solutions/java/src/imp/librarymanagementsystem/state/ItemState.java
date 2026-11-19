package imp.librarymanagementsystem.state;

import imp.librarymanagementsystem.models.BookCopy;
import imp.librarymanagementsystem.models.Member;

public interface ItemState {
    void checkout(BookCopy copy, Member member);
    void returnItem(BookCopy copy);
    void placeHold(BookCopy copy, Member member);
}
