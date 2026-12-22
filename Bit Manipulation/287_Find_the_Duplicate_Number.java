class Solution {
    public int findDuplicate(int[] arr) {
        int n = arr.length;         
    int result = 0;
    for (int i = 0; i < 32; i++) {
        int arrayCount = 0;
        int expectedCount = 0;

        for (int num : arr) {
            if ((num & (1 << i)) != 0) arrayCount++;
        }
        for (int num = 1; num <= n - 1; num++) {
            if ((num & (1 << i)) != 0) expectedCount++;
        }

        if (arrayCount > expectedCount) {
            result |= (1 << i);
        }
    }
    return result;
    }
}
