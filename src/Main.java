import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Main {

    public static void main(String[] args) {
        demoAdd();
        demoGetAndSet();
        demoRemove();
        demoSearchAndInfo();
        demoBulkOperations();
        demoSubList();
        demoIteration();
        demoClear();
        demoArrayListSpecificMethods();
    }

    private static void printList(String label, List<Integer> list) {
        System.out.println(label + " " + list);
    }

    private static void demoAdd() {
        ArrayList<Integer> list = new ArrayList<>();

        printList("add(E) - before:", list);
        list.add(10);
        list.add(20);
        list.add(30);
        printList("add(E) - after:", list);

        printList("add(int, E) - before:", list);
        list.add(1, 15);
        printList("add(int, E) - after:", list);

        ArrayList<Integer> other = new ArrayList<>();
        other.add(40);
        other.add(50);
        printList("addAll(Collection) - before:", list);
        list.addAll(other);
        printList("addAll(Collection) - after:", list);
    }

    private static void demoGetAndSet() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        printList("get/set - start:", list);

        int valueAt2 = list.get(2);
        System.out.println("get(2) returned: " + valueAt2);
        printList("after get(2):", list);

        System.out.println("set(1, 99) - before value: " + list.get(1));
        list.set(1, 99);
        printList("after set(1, 99):", list);
    }

    private static void demoRemove() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 2, 4));
        printList("remove - start:", list);

        Integer removedByIndex = list.remove(2); // removes element at index 2
        System.out.println("remove(2) removed: " + removedByIndex);
        printList("after remove(2):", list);

        boolean removedByValue = list.remove(Integer.valueOf(2));
        System.out.println("remove(Integer.valueOf(2)) returned: " + removedByValue);
        printList("after remove(value):", list);
    }

    private static void demoSearchAndInfo() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 2, 3));
        printList("search/info - start:", list);

        System.out.println("contains(2): " + list.contains(2));
        System.out.println("indexOf(2): " + list.indexOf(2));
        System.out.println("lastIndexOf(2): " + list.lastIndexOf(2));
        System.out.println("size(): " + list.size());
        System.out.println("isEmpty(): " + list.isEmpty());
    }

    private static void demoBulkOperations() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6));
        printList("bulk - start:", list);

        System.out.println("removeIf(x % 2 == 0) - before:");
        printList("before removeIf:", list);
        list.removeIf(x -> x % 2 == 0);
        printList("after removeIf (removed even numbers):", list);

        ArrayList<Integer> a = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<Integer> b = new ArrayList<>(Arrays.asList(4, 5, 6, 7));
        printList("retainAll - a before:", a);
        printList("retainAll - b:", b);
        a.retainAll(b);
        printList("retainAll - a after (intersection):", a);

        ArrayList<Integer> c = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<Integer> d = new ArrayList<>(Arrays.asList(4, 5, 6, 7));
        printList("removeAll - c before:", c);
        printList("removeAll - d:", d);
        c.removeAll(d);
        printList("removeAll - c after (removed all items from d):", c);

        ArrayList<Integer> toSort = new ArrayList<>(Arrays.asList(5, 3, 4, 1, 2));
        printList("sort - before:", toSort);
        Collections.sort(toSort);
        printList("sort (ascending) - after:", toSort);
        toSort.sort(Collections.reverseOrder());
        printList("sort (descending) - after:", toSort);
    }

    private static void demoSubList() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        printList("subList - start:", list);

        List<Integer> sub = list.subList(1, 4); // elements at index 1,2,3
        System.out.println("subList(1, 4): " + sub);

        sub.set(0, 99); // modifies both subList and original list
        System.out.println("after sub.set(0, 99) subList: " + sub);
        printList("after sub.set(0, 99) original list:", list);
    }

    private static void demoIteration() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
        printList("iteration - start:", list);

        System.out.println("Iterating with for-each loop:");
        for (Integer value : list) {
            System.out.println(value);
        }

        System.out.println("Iterating with iterator():");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            Integer value = it.next();
            System.out.println(value);
        }

        System.out.println("Iterating with forEach(lambda):");
        list.forEach(v -> System.out.println(v));
    }

    private static void demoClear() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
        printList("clear() - before:", list);
        list.clear();
        printList("clear() - after:", list);
        System.out.println("isEmpty() after clear(): " + list.isEmpty());
    }

    private static void demoArrayListSpecificMethods() {
        System.out.println("\n--- ArrayList-specific methods demo ---");

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3));
        printList("start list:", list);

        // addAll at a specific index
        ArrayList<Integer> extra = new ArrayList<>(Arrays.asList(100, 200));
        printList("addAll(int, Collection) - before:", list);
        list.addAll(1, extra);
        printList("addAll(int, Collection) - after:", list);

        // containsAll
        ArrayList<Integer> toCheck = new ArrayList<>(Arrays.asList(100, 200));
        System.out.println("containsAll([100, 200]): " + list.containsAll(toCheck));

        // toArray()
        Object[] array1 = list.toArray();
        System.out.println("toArray() result: " + Arrays.toString(array1));

        // toArray(T[])
        Integer[] array2 = list.toArray(new Integer[0]);
        System.out.println("toArray(new Integer[0]) result: " + Arrays.toString(array2));

        // ensureCapacity and trimToSize (affect internal capacity, not contents)
        ArrayList<Integer> capacityList = new ArrayList<>();
        printList("ensureCapacity/trimToSize - start:", capacityList);
        capacityList.ensureCapacity(20);
        System.out.println("called ensureCapacity(20)");
        capacityList.add(1);
        capacityList.add(2);
        capacityList.add(3);
        printList("after adding some elements:", capacityList);
        capacityList.trimToSize();
        System.out.println("called trimToSize() (contents unchanged)");
        printList("after trimToSize():", capacityList);

        // clone()
        ArrayList<Integer> original = new ArrayList<>(Arrays.asList(10, 20, 30));
        @SuppressWarnings("unchecked")
        ArrayList<Integer> cloned = (ArrayList<Integer>) original.clone();
        printList("clone - original before change:", original);
        printList("clone - cloned before change:", cloned);
        original.set(0, 999);
        printList("clone - original after change:", original);
        printList("clone - cloned after change (unchanged):", cloned);

        // listIterator()
        ArrayList<Integer> iterList = new ArrayList<>(Arrays.asList(1, 2, 3));
        System.out.println("listIterator() forward and backward:");
        ListIterator<Integer> listIt = iterList.listIterator();
        System.out.println("Forward:");
        while (listIt.hasNext()) {
            int idx = listIt.nextIndex();
            Integer val = listIt.next();
            System.out.println("index " + idx + " -> " + val);
        }
        System.out.println("Backward:");
        while (listIt.hasPrevious()) {
            int idx = listIt.previousIndex();
            Integer val = listIt.previous();
            System.out.println("index " + idx + " -> " + val);
        }
    }
}