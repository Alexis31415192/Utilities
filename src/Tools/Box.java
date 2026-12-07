package Tools;

public class Box<T> {//Simple generic uses

    private T item;

    public T getItem(){

        return this.item;
    }

    public void setItem(T item){

        this.item = item;
    }
}
