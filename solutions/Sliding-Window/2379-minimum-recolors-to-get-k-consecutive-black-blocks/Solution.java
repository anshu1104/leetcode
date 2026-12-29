class Solution {
    public int minimumRecolors(String blocks, int k) {
        char ch[] = blocks.toCharArray();
        int count = 0;

        for (int i = 0; i < k; i++) {
            if (ch[i] == 'B')
                count++;
        }

        int maxCount = count;

        for (int i = k; i < ch.length; i++) {

            if (ch[i - k] == 'B')
                count--;

            if (ch[i] == 'B')
                count++;

            maxCount = Math.max(maxCount, count);
        }

        return k - maxCount;
    }
}