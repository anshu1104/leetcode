// class WordFilter {

//     String[] words;

//     public WordFilter(String[] words) {
//         this.words = words;
//     }

//     public int f(String pref, String suff) {

//         int ans = -1;

//         for (int i = 0; i < words.length; i++) {
//             if (words[i].startsWith(pref) && words[i].endsWith(suff)) {
//                 ans = i;
//             }
//         }

//         return ans;
//     }
// }
class WordFilter {

    HashMap<String, Integer> map = new HashMap<>();

    public WordFilter(String[] words) {
        for (int i = 0; i< words.length; i++) {

            String word = words[i];
            int n = word.length();

            for (int t = 0; t <= n; t++) {

                String prefix = word.substring(0, t);

                for (int j = 0; j <= n; j++) {

                    String suffix = word.substring(j);

                    map.put(prefix + "#" + suffix, i);
                }
            }
        }
    }

    public int f(String pref, String suff) {

        return map.getOrDefault(pref + "#" + suff, -1);

    }
}