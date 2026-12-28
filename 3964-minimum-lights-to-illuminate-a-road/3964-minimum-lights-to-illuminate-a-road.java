class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        List<int[]> iv = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) iv.add(new int[]{Math.max(0, i - v), Math.min(n - 1, i + v)});
        }
        iv.sort((a, b) -> Integer.compare(a[0], b[0]));
        int k = 0, reach = -1, count = 0;
        for (int p = 0; p < n; p++) {
            while (k < iv.size() && iv.get(k)[0] <= p) {
                reach = Math.max(reach, iv.get(k)[1]);
                k++;
            }
            if (reach < p) {
                count++;
                reach = p + 2;
            }
        }
        return count;
    }
}