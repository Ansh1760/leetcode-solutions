class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode temp = dummy;

        while (temp.next != null && temp.next.next != null) {
            if (temp.next.val != temp.next.next.val) {
                temp = temp.next;
            } else {
                temp.next = temp.next.next;
            }
        }
        return dummy.next;
    }
}