import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> list;

    public SortedList(){
        this.list = new ArrayList<>();
    }

    public void addString(String item){
        int index = binarySearch(item);
        if (index < 0){
            index = -(index + 1);
        }
        list.add(index, item);
    }

    int binarySearch(String key){
        int low = 0;
        int high = list.size() - 1;

        while(low <= high){
            int mid = (low + high) / 2;
            int compare = list.get(mid).compareTo(key);
            if (compare < 0){
                low = mid + 1;
            } else if (compare > 0){
                high = mid - 1;
            } else{
                return mid;
            }
        }
        return -(low + 1);
    }

    public String getList(){
        return list.toString();
    }

    public void clearList(){
        list.clear();
    }
}
