class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode r = head;
        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Find middle
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 2: Reverse second half
        ListNode prev = null;
        while(slow != null){
            ListNode next = slow.next;
            slow.next = prev;
            prev = slow;
            slow = next;
        }

        // Step 3: Compare both halves
        while(prev != null){
            if(r.val != prev.val){
                return false;
            }

            r = r.next;
            prev = prev.next;
        }

        return true;
    }
}