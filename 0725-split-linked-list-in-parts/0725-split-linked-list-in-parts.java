/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int length(ListNode head) {
        int len = 0;
        ListNode t = head;
        while(t != null) {
            len++;
            t = t.next;
        }
        return len;
    }
    public ListNode[] splitListToParts(ListNode head, int k) {
        int l = length(head);
        ListNode t = head;

        ListNode[] list = new ListNode[k];
        int i = 0;

        if(l <= k) {
            while(t != null) {
                list[i++] = new ListNode(t.val);
                t = t.next;
            }
        } else {
            int extra = l % k;
            int ne = l / k;

            while(i != extra) {
                int j = 0;
                ListNode h = new ListNode(-1);
                ListNode temp = h;
                while(j != ne+1) {
                    temp.next = new ListNode(t.val);
                    temp = temp.next;
                    t = t.next;
                    j++;
                }
                list[i++] = h.next;
            }

            while(t != null) {
                ListNode h = new ListNode(-1);
                ListNode temp = h;
                int j = 0;
                while(j != ne) {
                    temp.next = new ListNode(t.val);
                    temp = temp.next;
                    t = t.next;
                    j++;
                }
                list[i++] = h.next;
            }
        }

        return list;
    }
}