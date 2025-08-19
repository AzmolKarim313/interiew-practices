package linkedlistExample;

import org.w3c.dom.Node;

public class AddTwoNumber {

    static class ListNode {
        int data;
        ListNode next;
        ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static String printList(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.data);
            head = head.next;
            if (head != null) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static ListNode addTwoNumber(ListNode node1, ListNode node2){

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while(node1 != null || node2 != null || carry != 0){
            int sum = carry;
            if(node1 != null){
                sum += node1.data;
                node1 = node1.next;
            }
            if(node2 != null){
                sum += node2.data;
                node2 = node2.next;
            }
            System.out.println("Inner Sum: " + sum);
            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            System.out.println("Inner data: " +current.next.data);
            current = current.next;
        }

        return dummy.next;

    }


    public static void main(String[] args) {
        // Creating List1: 2 → 4 → 3
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        // Creating List2: 5 → 6 → 4
        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        System.out.println("List 1: " + printList(l1));
        System.out.println("List 2: " + printList(l2));
        System.out.println("Sum: " + printList(addTwoNumber(l1, l2)));
    }

}
