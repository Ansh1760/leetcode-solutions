class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode temp = dummy;

        while (temp.next != null) {
            if (temp.next.val != val) {
                temp = temp.next;
            } else {
                temp.next = temp.next.next;
            }
        }
        return dummy.next;
    }
}