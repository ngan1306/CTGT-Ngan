public class MyLinkedList {

    // Định nghĩa lớp Node (một phần tử trong danh sách liên kết)
    public static class Node {
        int value;    // Giá trị của node
        Node next;    // Con trỏ trỏ tới node kế tiếp

        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    /**
     * Hàm in danh sách liên kết
     */
    public static void printLinkedList(Node head) {
        if (head == null) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value);
            temp = temp.next;
            if (temp != null) System.out.print(" -> "); // In dấu mũi tên giữa các node
        }
        System.out.println();
    }

    /**
     * Thêm node mới vào đầu danh sách
     */
    public static Node addToHead(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head; // Cho newNode trỏ tới head hiện tại
        return newNode; // Trả về new head
    }

    /**
     * Thêm node mới vào cuối danh sách
     */
    public static Node addToTail(Node head, int value) {
        Node newNode = new Node(value);
        if (head == null) {
            return newNode; // Nếu danh sách rỗng, newNode chính là head
        }

        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode; // Gắn newNode vào cuối danh sách
        return head;
    }

    /**
     * Thêm node vào vị trí index (0-based)
     */
    public static Node addToIndex(Node head, int value, int index) {
        if (index == 0) return addToHead(head, value);

        Node newNode = new Node(value);
        Node current = head;
        int count = 0;

        while (current != null) {
            if (count == index - 1) { // Vị trí ngay trước index cần chèn
                newNode.next = current.next;
                current.next = newNode;
                break;
            }
            current = current.next;
            count++;
        }
        return head;
    }

    /**
     * Xóa node ở đầu danh sách
     */
    public static Node removeAtHead(Node head) {
        if (head == null) return null;
        return head.next;
    }

    /**
     * Xóa node ở cuối danh sách
     */
    public static Node removeAtTail(Node head) {
        if (head == null) return null;
        if (head.next == null) return null; // Chỉ còn 1 node thì xóa head luôn

        Node prev = null;
        Node current = head;

        while (current.next != null) {
            prev = current;
            current = current.next;
        }

        if (prev != null) prev.next = null; // Ngắt liên kết node cuối
        return head;
    }

    /**
     * Xóa node theo vị trí index
     */
    public static Node removeAtIndex(Node head, int index) {
        if (head == null || index < 0) return head;
        if (index == 0) return removeAtHead(head);

        Node current = head;
        Node prev = null;
        int count = 0;

        while (current != null) {
            if (count == index) {
                if (prev != null) prev.next = current.next;
                break;
            }
            prev = current;
            current = current.next;
            count++;
        }

        return head;
    }

    /**
     * Hàm main để test các chức năng
     */
    public static void main(String[] args) {
        // Tạo danh sách ban đầu: 1 -> 2 -> 3
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        n1.next = n2;
        n2.next = n3;

        System.out.println("Danh sách ban đầu:");
        printLinkedList(n1);

        // Thêm vào đầu
        n1 = addToHead(n1, 0);
        System.out.println("Sau khi thêm 0 vào đầu:");
        printLinkedList(n1);

        // Thêm vào cuối
        n1 = addToTail(n1, 4);
        System.out.println("Sau khi thêm 4 vào cuối:");
        printLinkedList(n1);

        // Thêm vào vị trí index
        n1 = addToIndex(n1, 99, 2);
        System.out.println("Sau khi thêm 99 vào vị trí index = 2:");
        printLinkedList(n1);

        // Xóa đầu
        n1 = removeAtHead(n1);
        System.out.println("Sau khi xóa node đầu:");
        printLinkedList(n1);

        // Xóa cuối
        n1 = removeAtTail(n1);
        System.out.println("Sau khi xóa node cuối:");
        printLinkedList(n1);

        // Xóa tại index
        n1 = removeAtIndex(n1, 1);
        System.out.println("Sau khi xóa node tại index = 1:");
        printLinkedList(n1);
    }
}
