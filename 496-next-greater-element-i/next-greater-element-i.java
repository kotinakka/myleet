class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = -1; // Default if no greater element is found
            int j = 0;

            // 1. Find nums1[i] in nums2
            while (j < nums2.length && nums2[j] != nums1[i]) {
                j++;
            }

            // 2. Scan to the right for the first greater element
            for (int k = j + 1; k < nums2.length; k++) {
                if (nums2[k] > nums1[i]) {
                    ans[i] = nums2[k];
                    break;
                }
            }
        }

        return ans;
    }
}