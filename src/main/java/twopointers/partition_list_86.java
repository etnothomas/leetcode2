package twopointers;

public class partition_list_86 {
        public static ListNode partition(ListNode head, int x) {
            if (head == null || head.next == null){
                return head;
            }
            ListNode before = new ListNode(-1);
            ListNode beforePrime = before;
            ListNode after = new ListNode(-1);
            ListNode afterPrime = after;
            while (head != null){
                if (head.val < x) {
                    before.next = new ListNode(head.val);
                    before = before.next;
                }
                else {
                    after.next = new ListNode(head.val);
                    after = after.next;
                }
                head = head.next;
            }
            before.next = afterPrime.next;
            return beforePrime.next;
        }

    public static void main(String[] args){
        ListNode input = new ListNode(1, new ListNode(4, new ListNode(3, new ListNode(2, new ListNode(5, new ListNode(2))))));
        int x = 3;
        ListNode result = partition(input, x);
        System.out.println(result);
    }

}
