
import java.util.ArrayList;
import java.util.List;

public class ArrayListInteger {
    List<Integer> list;

    public ArrayListInteger() {
        this.list = new ArrayList<>();
    }

    public List<Integer> getList() {
        return list;
    }

    public void setList(List<Integer> list) {
        this.list = list;
    }

    public ArrayListInteger add(Integer num) {
        list.add(num);
        return this;
    }

    public ArrayListInteger remove(int index) {
        list.remove(index);
        return this;
    }

    public int size() {
        return list.size();
    }
}
