package twopointers;

import java.util.List;

public class remove_nth_node_from_end_of_list_19 {
    public static ListNode removeNthFromEnd(ListNode head, int n) {
            ListNode start = new ListNode();
            start.next = head;
            ListNode startHead = start;
            ListNode endHead = start;
            for (int i = 1; i <= n; i++){
                endHead = endHead.next;
            }
            while (endHead.next != null){
                endHead = endHead.next;
                startHead = startHead.next;

            }
            startHead.next = startHead.next.next;
            return start.next;
        }


    public static void main(String[] args){
        ListNode input = new ListNode(1);
        int n = 1;
        ListNode result = removeNthFromEnd(input, n);
        System.out.println(result);
    }
}
