class Solution {
    public void sortColors(int[] nums) {

        int countzero = 0;
        int countone = 0;
        int counttwo = 0;

        int i = 0;

        while (i < nums.length) {

            if (nums[i] == 0) {
                countzero++;
            }

            if (nums[i] == 1) {
                countone++;
            }

            if (nums[i] == 2) {
                counttwo++;
            }

            i++;
        }

        int j = 0;

        while (countzero > 0) {
            nums[j] = 0;
            j++;
            countzero--;
        }

        while (countone > 0) {
            nums[j] = 1;
            j++;
            countone--;
        }

        while (counttwo > 0) {
            nums[j] = 2;
            j++;
            counttwo--;
        }
    }
}