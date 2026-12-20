import java.util.PriorityQueue;
import java.util.Scanner;
class EmptyQueueException extends Exception {
    public EmptyQueueException(String m) { super(m); }
}

class Task implements Comparable<Task>{
    private String name ;
    private int priority ;
    private int order ;
    private static int c = 0;

    public Task(String name, int pri) {
        this.name = name ;
        this.priority = pri ;
        this.order=c++ ;
    }
    public int compareTo(Task other) {
        int comp = Integer.compare(this.priority, other.priority);
        if (comp == 0) {
            return Integer.compare(this.order, other.order);
        }
        return comp;
    }
    public String toString() {
        return "Task [" + name + "] " + priority;
    }
}
class Student implements Comparable<Student> {
    private String name ;
    private double gpa ;
    private int order ;
    private static int c = 0;

    public Student(String name, double gpa) {
        this.name = name ;
        this.gpa = gpa ;
        this.order=c++ ;
    }
    public int compareTo(Student other) {
        int comp = Double.compare(other.gpa, this.gpa);
        if (comp == 0) {
            return Long.compare(this.order, other.order);
        }
        return comp;
    }
    public String toString() {
            return String.format("Student [%s] %.1f", name, gpa);
    }
}

class GenericPriorityQueue<T extends Comparable<T>> {
    PriorityQueue<T> queue ;

    public GenericPriorityQueue() {
        this.queue = new PriorityQueue<>() ;
    }
    public void add(T x) {
        queue.add(x) ;
    }
    public T poll() throws EmptyQueueException {
        if (isEmpty()) {
            throw new EmptyQueueException("Hàng đợi rỗng");
        }
        return queue.poll();
    }
    public boolean isEmpty() {
        return queue.isEmpty() ;
    }
}

public class GENERIC004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GenericPriorityQueue<Task> tQ = new GenericPriorityQueue<>();
        GenericPriorityQueue<Student> sQ = new GenericPriorityQueue<>();
        while (sc.hasNextLine()) {
            String l = sc.nextLine();
            if (l.equals("exit")) break;
            int fS = l.indexOf(" ");
            int lB = l.indexOf("[");
            int rD = l.indexOf(".");
            String s = l.substring(0, fS);
            String n = l.substring(lB + 1, rD);
            String p = l.substring(rD + 3);
            if (s.equals("Task")) { 
                tQ.add(new Task(n, Integer.parseInt(p)));
            }
            else if (s.equals("Student")) {
                sQ.add(new Student(n, Double.parseDouble(p))); 
            }
        }
        System.out.println("[Task Queue]");
        if (tQ.isEmpty()) {
            System.out.println("Không có nhiệm vụ trong hàng đợi.");
        }
        else { 
            try { 
                while (!tQ.isEmpty()) System.out.println(tQ.poll().toString()); 
            } 
            catch (EmptyQueueException e) {} }
        System.out.println("\n[Student Queue]"); 
        if (sQ.isEmpty()) {
            System.out.println("Không có sinh viên trong hàng đợi.");
        }
        else {
            try { 
                while (true) { // Không kiểm tra isEmpty() nữa
                   System.out.println(sQ.poll().toString()); // Khi hết phần tử, dòng này ném lỗi -> Nhảy vào catch
    } 
            } 
            catch (EmptyQueueException e) {} }
    }
}
