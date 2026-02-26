package demo_knowlege;

public class Manager<T> {
    private  T item;

    public T getItem(){
        return  this.item;
    }

    public void setItem(T item) {
        this.item = item;
    }
}
