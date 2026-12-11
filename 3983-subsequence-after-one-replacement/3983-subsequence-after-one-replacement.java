class Solution {
    public boolean canMakeSubsequence(final String s, final String t) {
        final int len1 = s.length();
        final int len2 = t.length();

        // 1. Subsequence cannot be longer than target string.
        if (len1 > len2) {
            return false;
        }

        int maxPrefLenNoReplace = 0;
        int maxPrefLenWithReplace = 0;

        // 2. Scan target, tracking max matched prefix with 0 or 1 replacement.
        for (int i = 0; i < len2; ++i) {
            final char chr2 = t.charAt(i);

            // 3. Extend 1-replacement prefix via exact match at current target char.
            if (s.charAt(maxPrefLenWithReplace) == chr2) {
                ++maxPrefLenWithReplace;
            }

            // 4. Or spend replacement on this char to extend 0-replacement prefix.
            maxPrefLenWithReplace = Math.max(
                maxPrefLenWithReplace,
                maxPrefLenNoReplace + 1
            );

            // 5. Extend 0-replacement prefix after step 4 reads its prior value.
            if (s.charAt(maxPrefLenNoReplace) == chr2) {
                ++maxPrefLenNoReplace;
            }

            // 6. Entire source string matched within at most one replacement.
            if (maxPrefLenWithReplace == len1) {
                return true;
            }
        }

        // 7. Target exhausted before matching full source string.
        return false;
    }
}