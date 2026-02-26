package LibraryManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        BookManager bookManager = new BookManager();

        CategoryManager categoryManager = new CategoryManager();

        int choice;
        do {

            System.out.println("===== MENU CHÍNH =====");
            System.out.println("1. Quản lý Danh mục");
            System.out.println("2. Quản lý Sách");
            System.out.println("3. Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 : {
                    int subChoice;
                    do {

                        System.out.println("===== MENU QUẢN LÝ DANH MỤC =====");
                        System.out.println("1. Thêm danh mục");
                        System.out.println("2. Xóa danh mục");
                        System.out.println("3. Cập nhật danh mục");
                        System.out.println("4. Hiển thị danh mục");
                        System.out.println("5. Quay lại Menu chính");
                        System.out.print("Nhập lựa chọn: ");
                        subChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (subChoice) {
                            case 1 : {
                                int id;
                                String title, decription;
                                System.out.printf("Mời nhập id danh mục : ");
                                id = Integer.parseInt(scanner.nextLine());
                                System.out.printf("Mời nhập loại danh mục : ");
                                title = scanner.nextLine();
                                System.out.printf("Mời nhập mô tả danh mục : ");
                                decription = scanner.nextLine();

                                Category category = new Category(id,title,decription);
                                categoryManager.add(category);
                                System.out.printf("Thêm danh mục thành công");
                            }
                            break;
                            case 2 :
                            {
                                int id;
                                System.out.printf("Mời nhập id danh mục cần xóa : ");
                                id = Integer.parseInt(scanner.nextLine());
                                categoryManager.delete(id);
                            }
                            break;
                            case 3 : {
                                int id;
                                System.out.printf("Mời nhập id danh mục cần cập nhật: ");
                                id = Integer.parseInt(scanner.nextLine());

                                Category foundCategory = null;
                                for (int i = 0; i < categoryManager.categorys.size(); i++) {
                                    if (categoryManager.categorys.get(i).getId() == id) {
                                        foundCategory = categoryManager.categorys.get(i);
                                        break;
                                    }
                                }

                                if (foundCategory != null) {
                                    String newTitle, newDescription;

                                    System.out.printf("Nhập tên danh mục mới: ");
                                    newTitle = scanner.nextLine();
                                    System.out.printf("Nhập mô tả mới: ");
                                    newDescription = scanner.nextLine();

                                    foundCategory.setTitle(newTitle);
                                    foundCategory.setDescription(newDescription);

                                    System.out.println("Cập nhật danh mục thành công!");
                                } else {
                                    System.out.println("Không tìm thấy danh mục!");
                                }
                                break;
                            }
                            case 4 :
                                categoryManager.displayAll();
                                break;
                            case 5 :
                                System.out.println("Quay lại Menu chính...");
                                break;
                            default :
                                System.out.println("Lựa chọn không hợp lệ!");
                        }
                    } while (subChoice != 5);
                }
                break;
                case 2 : {
                    int subChoice;
                    do {

                        System.out.println("===== MENU QUẢN LÝ SÁCH =====");
                        System.out.println("1. Thêm sách");
                        System.out.println("2. Xóa sách");
                        System.out.println("3. Cập nhật sách");
                        System.out.println("4. Hiển thị sách");
                        System.out.println("5. Quay lại Menu chính");
                        System.out.print("Nhập lựa chọn: ");
                        subChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (subChoice) {
                            case 1 :{
                                int id,categoryId = -1;
                                String title, author;
                                System.out.printf("Mời nhập id danh mục  : ");
                                categoryId = Integer.parseInt(scanner.nextLine());
                                System.out.printf("Mời nhập id sách : ");
                                id = Integer.parseInt(scanner.nextLine());
                                System.out.printf("Mời nhập loại tên sách : ");
                                title = scanner.nextLine();
                                System.out.printf("Mời nhập tác giả  : ");
                                author = scanner.nextLine();
                                boolean found = false;

                                for (int i = 0; i < categoryManager.categorys.size(); i++) {
                                    if (categoryManager.categorys.get(i).getId() == categoryId){
                                        found = true;
                                    }
                                }
                                
                                if (found){
                                    Book book = new Book(id,title,author,categoryId);
                                    bookManager.add(book);
                                    System.out.println("Thêm sách thành công \n");
                                }else{
                                    System.out.println("Không thấy id danh mục \n");
                                }
                            }
                            break;
                            case 2 : {
                                int id;
                                System.out.printf("Mời nhập id sách cần xóa : ");
                                id = Integer.parseInt(scanner.nextLine());
                                bookManager.delete(id);
                            }
                            break;
                            case 3 : {
                                int id;
                                System.out.printf("Mời nhập id sách cần cập nhật: ");
                                id = Integer.parseInt(scanner.nextLine());

                                Book foundBook = null;
                                for (int i = 0; i < bookManager.books.size(); i++) {
                                    if (bookManager.books.get(i).getId() == id) {
                                        foundBook = bookManager.books.get(i);
                                        break;
                                    }
                                }

                                if (foundBook != null) {
                                    String newTitle, newAuthor;
                                    int newCategoryId;

                                    System.out.printf("Nhập tên sách mới: ");
                                    newTitle = scanner.nextLine();
                                    System.out.printf("Nhập tác giả mới: ");
                                    newAuthor = scanner.nextLine();
                                    System.out.printf("Nhập id danh mục mới: ");
                                    newCategoryId = Integer.parseInt(scanner.nextLine());

                                    boolean foundCategory = false;
                                    for (int i = 0; i < categoryManager.categorys.size(); i++) {
                                        if (categoryManager.categorys.get(i).getId() == newCategoryId) {
                                            foundCategory = true;
                                            break;
                                        }
                                    }

                                    if (foundCategory) {
                                        foundBook.setTitle(newTitle);
                                        foundBook.setAuthor(newAuthor);
                                        foundBook.setCategoryId(newCategoryId);
                                        System.out.println("Cập nhật sách thành công! \n");
                                    } else {
                                        System.out.println("Không tìm thấy id danh mục! \n");
                                    }
                                } else {
                                    System.out.println("Không tìm thấy sách!\n");
                                }
                                break;
                            }
                            case 4 :
                                bookManager.displayAll();
                                break;
                            case 5 :
                                System.out.println("Quay lại Menu chính...\n");
                                break;
                            default :
                                System.out.println("Lựa chọn không hợp lệ!\n");
                        }
                    } while (subChoice != 5);
                }
                case 3 :
                    System.out.println("Chương trình kết thúc.\n");
                    break;
                default :
                    System.out.println("Lựa chọn không hợp lệ! \n");
            }
        } while (choice != 3);

        scanner.close();
    }
}