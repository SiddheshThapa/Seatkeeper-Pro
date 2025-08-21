package com.seatkeeper.service.algo;


import java.util.*;


public class SeatAllocator {
    /**
     * Suggest best contiguous block near center. Inputs are simple to keep interview-ready.
     * @param rows total rows
     * @param cols total cols
     * @param unavailable set of seat keys that are BOOKED or HELD
     * @param count size of block
     * @return list of seat keys or empty
     */
    public static List<String> suggest(int rows, int cols, Set<String> unavailable, int count) {
        int centerRow = (rows + 1) / 2, centerCol = (cols + 1) / 2;
        List<int[]> candidates = new ArrayList<>();
        for (int r = 1; r <= rows; r++) {
            for (int start = 1; start + count - 1 <= cols; start++) {
                boolean ok = true; List<String> block = new ArrayList<>();
                for (int c = start; c < start + count; c++) {
                    String key = "R" + r + "-C" + c;
                    if (unavailable.contains(key)) { ok = false; break; }
                    block.add(key);
                }
                if (ok) {
                    int midC = start + (count - 1) / 2;
                    int dist = Math.abs(r - centerRow) + Math.abs(midC - centerCol);
                    candidates.add(new int[]{dist, r, start});
                }
            }
        }
        candidates.sort(Comparator.comparingInt(a -> a[0]));
        if (candidates.isEmpty()) return Collections.emptyList();
        int r = candidates.get(0)[1], s = candidates.get(0)[2];
        List<String> res = new ArrayList<>();
        for (int c = s; c < s + count; c++) res.add("R" + r + "-C" + c);
        return res;
    }
}