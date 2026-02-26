package LibraryManager;

import java.util.ArrayList;

public class CategoryManager implements IManager<Category>{
    ArrayList<Category> categorys = new ArrayList<>();

    @Override
    public void add(Category item) {
        categorys.add(item);
    }

    @Override
    public void update(Category item) {
        for (int i = 0; i < categorys.size(); i++) {
            if (categorys.get(i).getId() == item.getId()) {
                categorys.set(i, item);
                System.out.println("Cập nhật thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy danh mục!");
    }

    @Override
    public void delete(int id) {
        boolean found = false;

        for (int i = 0; i < categorys.size(); i++) {
            if (categorys.get(i).getId() == id) {
                categorys.remove(i);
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
        System.out.printf("Danh sách danh mục : \n");
        for (Category category : categorys) {
            System.out.println(category.displayData());;
        }
    }


}
