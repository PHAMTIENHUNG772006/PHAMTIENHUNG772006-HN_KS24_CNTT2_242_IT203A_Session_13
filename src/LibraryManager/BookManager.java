package LibraryManager;

import java.util.ArrayList;

public class BookManager implements IManager<Book> {
    ArrayList<Book> books = new ArrayList<>();

    @Override
    public void add(Book item) {
        books.add(item);
    }

    @Override
    public void update(Book item) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == item.getId()) {
                books.set(i, item);
                System.out.println("Cập nhật thành công! \n");
                return;
            }
        }
        System.out.println("Không tìm thấy danh mục! \n");
    }

    @Override
    public void delete(int id) {
        boolean found = false;

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                found = true;
                System.out.println("Xóa phần tử thành công \n");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy phần tử cần xóa \n");
        }
    }

    @Override
    public void displayAll() {
        System.out.println("Danh sách Sách : ");
        for (Book book : books) {
            System.out.println(book.displayData());;
        }
    }
}
