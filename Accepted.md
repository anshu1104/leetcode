## [4153. Maximum Reachable Level](https://leetcode.com/problems/maximum-reachable-level/) · Easy

Simulation

```java
class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        // while (t > 0) {
            while (x < 70 && t >= fastRate) {
                t = t - fastRate;
                x++;

            } while (x >= 70 && t >= slowRate) {
                t = t - slowRate;
                x++;
            }

        //}
        if (x > 100) {
            return 100;
        } else
            return x;
    }
}
```

## [131. Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) · Medium

String · Dynamic Programming · Backtracking

```java
class Solution {
    List<List<String>>ans = new  ArrayList<>();
    List<String> temp = new ArrayList<>();

    public List<List<String>> partition(String s) {
        BT(temp,s,0);
        return ans;
        
    }
    void BT(List<String> temp ,String s,int start){
        if(start == s.length()){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=start;i<s.length();i++){
            String res = s.substring(start,i+1);
            if(palindrome(res)){
                temp.add(res);
                BT(temp, s, i + 1);
                temp.remove(temp.size() - 1);
            }

        }

    }
    boolean palindrome(String a){
        int l=0;
        int r= a.length()-1;
        
        while(l<r){
            if(a.charAt(l)==a.charAt(r)){
                l++;
                r--;
            }else {
                return false;
            }
        }
        return true;
    }
}
```

## [1415. The k-th Lexicographical String of All Happy Strings of Length n](https://leetcode.com/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/) · Medium

String · Backtracking

```java
class Solution {
    List<String> ans = new ArrayList<>();
    List<Character> temp = new ArrayList<>();
    public String getHappyString(int n, int k) {
        String s = "abc";
        BT(s, n);
        if (k > ans.size()) {
            return "";
        }
        return ans.get(k - 1);
    }
    void BT(String s, int n) {
        if (temp.size() == n) {
            StringBuilder sb = new StringBuilder();
            for (char ch : temp) {
                sb.append(ch);
            }
            ans.add(sb.toString());
            return;
        }

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Skip adjacent duplicate
            if (!temp.isEmpty() && temp.get(temp.size() - 1) == ch) {
                continue;
            }
            // Choose
            temp.add(ch);
            // Explore
            BT(s, n);
            // Undo
            temp.remove(temp.size() - 1);
        }
    }
}
```

## [17. Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) · Medium

Hash Table · String · Backtracking

```java
// class Solution {
//     public List<String> letterCombinations(String digits) {
        
//         List<String> result = new ArrayList<>();
//         if(digits.length() == 0) return result;
        
//         String[] map = {
//             "", "", "abc", "def", "ghi",
//             "jkl", "mno", "pqrs", "tuv", "wxyz"
//         };
        
//         result.add(""); // start with empty
        
//         for(char digit : digits.toCharArray()){
            
//             List<String> temp = new ArrayList<>();
//             String letters = map[digit - '0'];
            
//             for(String prev : result){
//                 for(char ch : letters.toCharArray()){
//                     temp.add(prev + ch);
//                 }
//             }
            
//             result = temp;
//         }
        
//         return result;
//     }
// }

class Solution {
    List<String> ans = new ArrayList<>();
    StringBuilder temp = new StringBuilder();

    String[] arr = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return ans;

        BT(digits, 0);
        return ans;
    }

    void BT(String digits, int start) {

        // Base case
        if (start == digits.length()) {
            ans.add(temp.toString());
            return;
        }

        int num = digits.charAt(start) - '0';
        String letters = arr[num];

        for (int i = 0; i < letters.length(); i++) {

            // Pick
            temp.append(letters.charAt(i));

            // Recursion
            BT(digits, start + 1);

            // Backtrack
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}
```

## [1991. Find the Middle Index in Array](https://leetcode.com/problems/find-the-middle-index-in-array/) · Easy

Array · Prefix Sum

```java
class Solution {
    public int findMiddleIndex(int[] nums) {
         int totalsum = 0;
        for (int num : nums) {
            totalsum = totalsum + num;
        }
        int leftsum = 0;
        int rightsum = 0;
        for (int i = 0; i < nums.length; i++) {
            rightsum = totalsum - leftsum - nums[i];
            if (leftsum == rightsum)
                return i;
            leftsum = leftsum + nums[i];
        }
        return -1;
        
    }
}
```

## [917. Reverse Only Letters](https://leetcode.com/problems/reverse-only-letters/) · Easy

Two Pointers · String

```java
class Solution {
    public String reverseOnlyLetters(String s) {
        char ch []= s.toCharArray();
        StringBuilder sb = new StringBuilder();
        char arr[]= new char[s.length()];
        int l=0;
        int r=s.length()-1;
        while(l<r){
            if(Character.isLetter(ch[l]) && Character.isLetter(ch[r])){
                swap(ch,l,r);
                 l++;
                 r--;
            }else if (!Character.isLetter(ch[l])) {
                l++;
            } else {
                r--;
            }
           
        }
        return new String(ch);

        
    }
    void swap(char[] ch, int l, int r) {
        char temp = ch[l];
        ch[l] = ch[r];
        ch[r] = temp;
    }
}
```

## [319. Bulb Switcher](https://leetcode.com/problems/bulb-switcher/) · Medium

Math · Brainteaser

```java
class Solution {
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
}
```

## [784. Letter Case Permutation](https://leetcode.com/problems/letter-case-permutation/) · Medium

String · Backtracking · Bit Manipulation

```java
class Solution {
        List<String> ans = new ArrayList<>();
        
    public List<String> letterCasePermutation(String s) {
    
        permutation("",s,0);
        return ans;
        
    }
    void permutation(String temp,String s,int n){
            if (n == s.length()) 
            {
                ans.add(temp);
                return;
            }
       char ch = s.charAt(n);

        if (Character.isLetter(ch)) {
            permutation(temp + Character.toLowerCase(ch), s, n + 1);
            permutation(temp + Character.toUpperCase(ch), s, n + 1);
        } else {
            permutation(temp + ch, s, n + 1);
        }
    }
}
```

## [342. Power of Four](https://leetcode.com/problems/power-of-four/) · Easy

Math · Bit Manipulation · Recursion

```java
class Solution {
    boolean found=false;
    public boolean isPowerOfFour(int n) {
        rec(n);
        return found;
        
    }
    void rec(int n){
        if(n==1){
            found = true;
            return;
        }
        if(n<=0||n%4!=0){
            return;
        }
        rec(n/4);
    }
}
```

## [326. Power of Three](https://leetcode.com/problems/power-of-three/) · Easy

Math · Recursion

```java
// class Solution {
//     public boolean isPowerOfThree(int n) {
//         if(n!=3) {
//             return false;
//         }
//         if(n%3==0) return true;
//         return true;
//     }
// }
class Solution {
    boolean found = false;

    public boolean isPowerOfThree(int n) {
        found = false;
        REC(n);
        return found;
    }

    void REC(int n) {
        if (n == 1) {
            found = true;
            return;
        }

        if (n <= 0 || n % 3 != 0) {
            return;
        }

        REC(n / 3);
    }
}
```

## [40. Combination Sum II](https://leetcode.com/problems/combination-sum-ii/) · Medium

Array · Backtracking

```java
class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        BT(temp, candidates, target, 0);
        return ans;
    }

    void BT(List<Integer> temp, int[] candidates, int target, int start) {

        int sum = 0;

        for (int a : temp) {
            sum = sum + a;
        }

        if (sum == target) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (sum > target) {
            return;
        }

        for (int i = start; i < candidates.length; i++) {

            // Skip duplicates
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            temp.add(candidates[i]);

            BT(temp, candidates, target, i + 1);

            temp.remove(temp.size() - 1);
        }
    }
}

```

## [78. Subsets](https://leetcode.com/problems/subsets/) · Medium

Array · Backtracking · Bit Manipulation

```java
class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> subsets(int[] nums) {
        BT(temp, nums, 0);
        return ans;

    }

    void BT(List<Integer> temp, int[] nums, int start) {
        if (nums.length == start) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        temp.add(nums[start]);
        BT(temp, nums, start + 1);
        temp.remove(temp.size() - 1);
        BT(temp, nums, start + 1);

    }
}
```

## [557. Reverse Words in a String III](https://leetcode.com/problems/reverse-words-in-a-string-iii/) · Easy

Two Pointers · String

```java
class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new  StringBuilder();
        String[] arr = s.split(" ");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = new StringBuilder(arr[i]).reverse().toString();
        }
        String ans = String.join(" ", arr);
        return ans;
    }
}
```

## [3545. Minimum Deletions for At Most K Distinct Characters](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/) · Easy

Hash Table · String · Greedy · Sorting · Counting

```java
class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        if (freq.size() <= k) {
            return 0;
        }
        int arr[] = new int[freq.size()];
        int i = 0;
        for (int a : freq.values()) {
            arr[i] = a;
            i++;
        }

        Arrays.sort(arr);
        int ans = 0;

        for (int j = 0; j < freq.size() - k; j++) {
            ans += arr[j];
        }

        return ans;

    }
}
```

## [216. Combination Sum III](https://leetcode.com/problems/combination-sum-iii/) · Medium

Array · Backtracking

```java
class Solution {
    List<List<Integer>>ans = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        BT(temp,k,n,1);
        return ans;
    }
    void BT(List<Integer> temp,int k,int n,int start){
        if(temp.size()==k){
            int sum=0;
            for(int a : temp){
                sum = a+sum;
            }
            if(sum==n){
                ans.add(new ArrayList<>(temp));
            }
            return;
        }
        for(int i=start;i<=9;i++){
            temp.add(i);
            BT(temp,k,n,i+1);
            temp.remove(temp.size()-1);

        }
    }
}
```

## [77. Combinations](https://leetcode.com/problems/combinations/) · Medium

Backtracking

```java
class Solution {
    List<List<Integer>> ans = new ArrayList<>();

    List<Integer> temp = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {

        
        BT(temp,n, k,1);
        return ans;
    }
    void BT(List<Integer> temp,int n ,int k,int start){
        if(temp.size()==k){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for (int i = start; i <= n; i++) {

            temp.add(i);          // Choose

            BT(temp, n, k, i + 1); // Explore

            temp.remove(temp.size() - 1); // Undo
        }
    
    }
    
}
```

## [39. Combination Sum](https://leetcode.com/problems/combination-sum/) · Medium

Array · Backtracking

```java
class Solution {

    List<List<Integer>> result = new ArrayList<>();
    List<Integer> temp = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        backtrack(candidates, target, 0);

        return result;
    }

    void backtrack(int[] arr, int remaining, int index) {

        // Base case
        if (remaining == 0) {
            result.add(new ArrayList<>(temp));
            return;
        }

        if (remaining < 0) {
            return;
        }

        // Loop
        for (int i = index; i < arr.length; i++) {

            // Choose
            temp.add(arr[i]);

            // Explore (same i because reuse is allowed)
            backtrack(arr, remaining - arr[i], i);

            // Undo
            temp.remove(temp.size() - 1);
        }
    }
}

```

## [976. Largest Perimeter Triangle](https://leetcode.com/problems/largest-perimeter-triangle/) · Easy

Array · Math · Greedy · Sorting · Quicksort · Polygons

```java
class Solution {
    public int largestPerimeter(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        for (int i = n - 1; i >= 2; i--) {
        int a = nums[i - 2];
        int b = nums[i - 1];
        int c = nums[i];
         if (a + b > c) {
            return a + b + c;
            }
        }
        return 0;
    }
}
```

## [2104. Sum of Subarray Ranges](https://leetcode.com/problems/sum-of-subarray-ranges/) · Medium

Array · Stack · Monotonic Stack

```java
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum=0;
        for(int i = 0; i < n; i++) {
            int max = nums[i];
            int min = nums[i];

            for(int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                sum += max - min;
            }
        }
        return sum;
    }
}
```

## [4148. Total Character Score](https://leetcode.com/problems/total-character-score/) · Easy

String

```java
class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans=0;
        for(int i=0;i<word.length();i++){
            for(int j=0;j<chars.length();j++){
                if(word.charAt(i)==chars.charAt(j) && limits[j]>0){
                    ans++;
                    limits[j]--;
                    break;
                }
            }
        }
        return ans;
    }
}
```

## [1961. Check If String Is a Prefix of Array](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/) · Easy

Array · Two Pointers · String

```java
class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            sb.append(words[i]);

            if (sb.toString().equals(s)) {
                return true;
            }

            if (sb.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}
```

## [4144. Sum of Subarray Extremum Ratios I](https://leetcode.com/problems/sum-of-subarray-extremum-ratios-i/) · Easy

Enumeration

```java
class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double total = 0;
        for(int i=0;i<n;i++){
            int min = nums[i];
            int max= nums[i];
            for(int j=i;j<n;j++){
                if(nums[j]<min) min = nums[j];
                if(nums[j]>max) max = nums[j];
                total+=(double) max/min;
            }
        }
        return total;
    }
}
```

## [47. Permutations II](https://leetcode.com/problems/permutations-ii/) · Medium

Array · Backtracking · Sorting

```java
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        BT(nums,0,ans);
        return ans;
    }
    private void BT(int nums[],int start,List<List<Integer>>ans){
        if(start == nums.length){
            List<Integer> temp = new ArrayList<>();
            for(int num:nums) temp.add(num);
            ans.add(temp);
            return;
        }
       
        Set<Integer> seen = new HashSet<>();

        for (int i = start; i < nums.length; i++) {

            if (seen.contains(nums[i])) {
                continue;
            }
            seen.add(nums[i]);
            swap(nums, start, i);
            BT(nums, start + 1, ans);
            swap(nums, start, i);
        }
    }
    private void swap(int []nums,int i,int j){
        int temp = nums[i];
        nums[i]= nums[j];
        nums[j]= temp;
    }
}
```

## [46. Permutations](https://leetcode.com/problems/permutations/) · Medium

Array · Backtracking

```java
class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        boolean[] used = new boolean[nums.length];

        solve(nums, used, temp, ans);

        return ans;
    }

    public void solve(int[] nums, boolean[] used,List<Integer> temp,List<List<Integer>> ans) {

        // Base case
        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        // Try every number
        for (int i = 0; i < nums.length; i++) {

            if (used[i]) {
                continue;
            }

            // Choose
            temp.add(nums[i]);
            used[i] = true;

            // Explore
            solve(nums, used, temp, ans);

            // Backtrack
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}

```

## [88. Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) · Easy

Array · Two Pointers · Sorting

```java
 class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int i = m - 1;         
        int j = n - 1;         
        int k = m + n - 1;     
        
        
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
        
         
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }
}
```

## [1844. Replace All Digits with Characters](https://leetcode.com/problems/replace-all-digits-with-characters/) · Easy

String

```java
class Solution {
    public String replaceDigits(String s) {
        char arr[]= s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i=i+2){
            sb.append(arr[i]);
            if(i+1 < s.length()){
            int n = arr[i + 1] - '0';
            char a = shift(arr[i],n);
            sb.append(a);
            }
        }
        return sb.toString();
    }
    public static  char shift(char ch,int n){
        char ans = (char)(ch + n);
        return ans;

    }
}
```

## [4140. Count Pairs With Equal Digit Sum and Index Gap](https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/) · Medium

Counting

```java
class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        // long arr[]= new long[n];
        // for(int i=0;i<n;i++){
        //     arr[i]= equalsum(nums[i]);
        // }
        // long count=0;
        // for(int i=0;i<n;i++){
        //     for(int j=i+1;j<n;j++){
        //         if((j-i)>= d && arr[i]==arr[j]){
        //             count++;
        //         }
        //     }
        // }
        // return count;
        long []freq = new long[100];
        long count=0;
        for(int j=d;j<n;j++){
            int leftsum = equalsum(nums[j-d]);
            freq[leftsum]++;
            int rightsum = equalsum(nums[j]);
            count = count + freq[rightsum];
        }

        
    return count;
        
    }
    public int equalsum(int a){
        int  sum=0;
        while(a>0){
             int dig = a %10;
             sum= dig+sum;
             a=a/10;
        }
        return sum;
    }
}
```

## [4139. Longest Subsequence With Prime Differences I](https://leetcode.com/problems/longest-subsequence-with-prime-differences-i/) · Easy

Math

```java
class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
       
        int a =(int)Math.ceil((double)n/2);
        return a;
        
        
    }
}
```

## [1486. XOR Operation in an Array](https://leetcode.com/problems/xor-operation-in-an-array/) · Easy

Math · Bit Manipulation

```java
class Solution {
    public int xorOperation(int n, int start) {
        int xor=0;
        for(int i=0;i<n;i++){
            xor= xor ^ (start +2*i);
        }
        return xor;
        
    }
}
```

## [231. Power of Two](https://leetcode.com/problems/power-of-two/) · Easy

Math · Bit Manipulation · Recursion

```java
class Solution {
    public boolean isPowerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;


    }
}
```

## [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) · Easy

Divide and Conquer · Bit Manipulation

```java
class Solution {
    public int hammingWeight(int n) {
        int s = no(n).length();
        String str =no(n);
        int count=0;
        for(int i=0;i<s;i++){
            if(str.charAt(i)=='1'){
                count++;
            }
        }
        return count;
        
    }
    public static String no(int n){
        StringBuilder sb= new StringBuilder();
        while(n>0){
            int rem = n%2;
            sb.append(rem);
            n=n/2;
        }
        return sb.reverse().toString();
    }
}
```

## [151. Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) · Medium

Two Pointers · String

```java
class Solution {
    public String reverseWords(String s) {
       String[] arr = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = arr.length - 1; i >= 0; i--) {
            sb.append(arr[i]);
            if (i > 0) {
                sb.append(" ");
            }
        }

        return sb.toString();


    }
}
```

## [1201. Ugly Number III](https://leetcode.com/problems/ugly-number-iii/) · Medium

Math · Binary Search · Combinatorics · Number Theory · Least Common Multiple · Euclidean Algorithm · Greatest Common Divisor · Inclusion-Exclusion Principle

```java
// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {
//        HashSet<Integer> set = new HashSet<>();
//        for(int i=1;i<=n;i++){
//         set.add(a*i);
//         set.add(b*i);
//         set.add(c*i);
//        }
//       ArrayList<Integer> sortedList = new ArrayList<>(set);
//         Collections.sort(sortedList);
//        return sortedList.get(n-1);
//     }
// }
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = 2_000_000_000L; 
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while (left < right) {
            long mid = left + (right - left) / 2;

            long count = (mid/a)+(mid/b)+(mid/c)-(mid/ab)-(mid/bc)-(mid/ac)+(mid/abc);

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return (int) left;
    }
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y; // Pehle divide taaki multiply mein overflow na ho
    }
}
```

## [1160. Find Words That Can Be Formed by Characters](https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/) · Easy

Array · Hash Table · String · Counting

```java
class Solution {
    public int countCharacters(String[] words, String chars) {

        int ans = 0;

        for (String word : words) {

            StringBuilder sb = new StringBuilder(chars);
            boolean flag = true;

            for (int i = 0; i < word.length(); i++) {

                char ch = word.charAt(i);

                int index = sb.indexOf(String.valueOf(ch));

                if (index != -1) {
                    sb.deleteCharAt(index);
                } 
                else {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                ans += word.length();
            }
        }

        return ans;
    }
}
```

## [1323. Maximum 69 Number](https://leetcode.com/problems/maximum-69-number/) · Easy

Math · Greedy

```java
class Solution {
    public int maximum69Number (int num) {
        StringBuilder sb = new StringBuilder(String.valueOf(num));
        for(int i=0;i<sb.length();i++){
            if(sb.charAt(i)=='6'){
                sb.setCharAt(i,'9');
                break;
            }
        }
        return Integer.parseInt(sb.toString());
    }
}
```

## [860. Lemonade Change](https://leetcode.com/problems/lemonade-change/) · Easy

Array · Greedy

```java
class Solution {
    public boolean lemonadeChange(int[] bills) {
      int a = 0, b = 0;

        for (int i = 0; i < bills.length; i++) {
            if (bills[i] == 5) {
                a++;
            } else if (bills[i] == 10) {
                if (a == 0) return false;
                a--;
                b++;
            } else {  
                if (b > 0 && a > 0) {
                    b--;
                    a--;
                } else if (a >= 3) {
                    a -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
```

## [1663. Smallest String With A Given Numeric Value](https://leetcode.com/problems/smallest-string-with-a-given-numeric-value/) · Medium

String · Greedy

```java
class Solution {
    public String getSmallestString(int n, int k) {
        char arr[] = new char[n];
        for (int i = 0; i < n; i++) {
            arr[i] = 'a';
        }
        int g = k - n;
        for (int i = n - 1; i >= 0; i--) {

            int value = Math.min(g, 25);

            int num = value + 1;

            char ch = (char)('a' + num - 1);

            arr[i] = ch;

            g = g - value;
        }
        return new String(arr);
    }
}
```

## [1662. Check If Two String Arrays are Equivalent](https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/) · Easy

Array · String

```java
class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder sb = new StringBuilder();
            for (String w : word1) {
                sb.append(w);
            }
             String sentence1 = sb.toString();
        StringBuilder sb2 = new StringBuilder();
            for (String a : word2) {
                sb2.append(a);
            }
            String sentence2 = sb2.toString();
        if(sentence1.equals(sentence2)) return true;
        
        else{
            return false;
        }
    }
}
```

## [1624. Largest Substring Between Two Equal Characters](https://leetcode.com/problems/largest-substring-between-two-equal-characters/) · Easy

Hash Table · String

```java
class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int a = s.length();
        int maxLen =-1;
        for(int i=0;i<a;i++){
            for(int j=a-1;j>=0;j--){
                if(s.charAt(i)==s.charAt(j)){
                    maxLen = Math.max(maxLen, j - i - 1);
                    break;

                }
            }
        }
      return maxLen;
    }
}
```

## [1005. Maximize Sum Of Array After K Negations](https://leetcode.com/problems/maximize-sum-of-array-after-k-negations/) · Easy

Array · Greedy · Sorting

```java
class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length && k > 0; i++) {
            if (nums[i] < 0) {
                nums[i] = -nums[i];
                k--;
            }
        }
        int sum = 0;
        int min = nums[0];
        for (int num : nums) {
            sum += num;
            if (num < min) {
                min = num;
            }
        }
        if (k % 2 == 1) {
            sum -= 2 * min;
        }

        return sum;

        
    }
}
```

## [3946. Maximum Number of Items From Sale I](https://leetcode.com/problems/maximum-number-of-items-from-sale-i/) · Medium

Array · Dynamic Programming · Greedy

```java
// once again copy code
class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int minPrice = Integer.MAX_VALUE;
        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // bonus[i]
        int[] bonus = new int[n];

        for (int i = 0; i < n; i++) { 
            int factorI = items[i][0];

            for (int j = 0; j < n; j++) {
                if (i != j && items[j][0] % factorI == 0) {
                    bonus[i]++;
                }
            }
        }

        // dp[c] = maximum reward obtained
        int[] dp = new int[budget + 1];

        for (int i = 0; i < n; i++) {

            int cost = items[i][1];
            int value = 1 + bonus[i];

            for (int b = budget; b >= cost; b--) {
                dp[b] = Math.max(
                    dp[b],
                    dp[b - cost] + value
                );
            }
        }

        int ans = 0;

        for (int spent = 0; spent <= budget; spent++) {

            int reward = dp[spent];

            int remaining = budget - spent;

            int extraCopies = remaining / minPrice;

            ans = Math.max(ans,reward + extraCopies);
        }

        return ans;
    }
}
```

## [22. Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) · Medium

String · Dynamic Programming · Backtracking · Bracket Sequences

```java
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();

        solve(ans, "", 0, 0, n);

        return ans;
    }

    public void solve(List<String> ans, String curr,int open, int close, int n) {

        // Valid string banegi
        if (curr.length() == 2 * n) {
            ans.add(curr);
            return;
        }
        if (open < n) solve(ans, curr + "(", open + 1, close, n);

        if (close < open) solve(ans, curr + ")", open, close + 1, n);
        
    }
}
```

## [4062. Transform Array Using Pair Operations](https://leetcode.com/problems/transform-array-using-pair-operations/) · Medium

Array · Brainteaser

```java
class Solution {
    public boolean canTransform(int[] source, int[] target) {
        if(source.length != target.length){
            return false;
        }
       int n = source.length;
    if(n==1) return source[0]==target[0];
        long sumSource =0;
        long sumTarget = 0;
        for(int i=0;i<n;i++){
            sumSource += source[i];
            sumTarget += target[i];
        }
        return sumSource == sumTarget;
    }
}
```

## [4061. Minimum Queen Moves to Reach Target](https://leetcode.com/problems/minimum-queen-moves-to-reach-target/) · Easy

Array · Math

```java
class Solution {
    public int minQueenMoves(int[] source, int[] target) {
        int sr = source[0], sc = source[1];
        int tr = target [0] ,tc = target[1];
        if (sr==tr && sc ==tc){
            return 0;
        }
        if(sr==tr || sc==tc || Math.abs(sr-tr)==Math.abs(sc-tc)){
            return 1;
        }
        return 2;
    }
}
```

## [3498. Reverse Degree of a String](https://leetcode.com/problems/reverse-degree-of-a-string/) · Easy

String · Simulation

```java
class Solution {
    public int reverseDegree(String s) {
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            int value = 26 - (s.charAt(i) - 'a');
            sum += value * (i + 1);
        }

        return sum;
    }
}
```

## [4056. Number of Intersecting Interval Pairs I](https://leetcode.com/problems/number-of-intersecting-interval-pairs-i/) · Easy

Array · Binary Search · Sorting · Enumeration

```java
class Solution {
    public int countIntersectingIntervals(int[][] intervals) {
        int n = intervals.length;
        int count =0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(Math.max(intervals[i][0],intervals[j][0])<= Math.min(intervals[i][1],intervals[j][1])){
                    count++;
                }
            }
        }
        return count;
    }
}
```

## [3483. Unique 3-Digit Even Numbers](https://leetcode.com/problems/unique-3-digit-even-numbers/) · Easy

Array · Hash Table · Recursion · Enumeration

```java
class Solution {
    public int totalNumbers(int[] digits) {
        Set<Integer> uniqueNumbers = new HashSet<>();

        for (int i = 0; i < digits.length; i++) {
            for (int j = 0; j < digits.length; j++) {
                for (int k = 0; k < digits.length; k++) {

                    // Same digit copy cannot be used twice
                    if (i == j || j == k || i == k)
                        continue;

                    // No leading zero
                    if (digits[i] == 0)
                        continue;

                    // Last digit must be even
                    if (digits[k] % 2 != 0)
                        continue;

                    int num = digits[i] * 100 + digits[j] * 10 + digits[k];

                    uniqueNumbers.add(num);
                }
            }
        }

        return uniqueNumbers.size();
    }
}

```

## [2265. Count Nodes Equal to Average of Subtree](https://leetcode.com/problems/count-nodes-equal-to-average-of-subtree/) · Medium

Tree · Depth-First Search · Binary Tree

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
public class Solution {
    private int result;
    
    private int sum(TreeNode root, int[] count) {
        if (root == null) {
            return 0;
        }
        
        count[0]++;
        
        int leftSum = sum(root.left, count);
        int rightSum = sum(root.right, count);
        
        return leftSum + rightSum + root.val;
    }
    
    private void solve(TreeNode root) {
        if (root == null) {
            return;
        }
        
        int[] count = {0};
        int totalSum = sum(root, count);
        
        if (totalSum / count[0] == root.val) {
            result++;
        }
        
        solve(root.left);
        solve(root.right);
    }
    
    public int averageOfSubtree(TreeNode root) {
        result = 0;
        
        solve(root);
        
        return result;
    }
}
```

## [3871. Count Commas in Range II](https://leetcode.com/problems/count-commas-in-range-ii/) · Medium

Math

```java
class Solution {
    public long countCommas(long n) {
        long result = 0;
        long start = 1000;
        while (start <= n) {
            result += (n - start + 1);
            start *= 1000;
        }
        return result;
    }
}
```

## [3870. Count Commas in Range](https://leetcode.com/problems/count-commas-in-range/) · Easy

Math

```java
class Solution {
    public int countCommas(int n) {
        if(n>999) return n-999;
        return 0;
        
    }
}
```

## [940. Distinct Subsequences II](https://leetcode.com/problems/distinct-subsequences-ii/) · Hard

String · Dynamic Programming

```java
class Solution {
    public int distinctSubseqII(String s) {
        int n = s.length();
        int MOD = 1_000_000_007;

        long[] prev = new long[26];
        long[] curr = new long[26];

        for (int i = 0; i < n; i++) {
            curr = prev.clone();

            int ch = s.charAt(i) - 'a';

            long total = 1;

            for (int j = 0; j < 26; j++) {
                total = (total + prev[j]) % MOD;
            }

            curr[ch] = total;

            prev = curr;
        }

        long ans = 0;

        for (int i = 0; i < 26; i++) {
            ans = (ans + prev[i]) % MOD;
        }

        return (int) ans;
    }
}
```

## [115. Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) · Hard

String · Dynamic Programming

```java
class Solution {
    int[][] dp = new int[1001][1001];
    int solve(String s, String t, int m, int n) {
        if(n == 0)
            return dp[m][n] = 1;
        if(m == 0)
            return dp[m][n] = 0;
        
        if(dp[m][n] != -1)
            return dp[m][n];
        
        if(s.charAt(m-1) == t.charAt(n-1))
            return dp[m][n] = solve(s, t, m-1, n) + solve(s, t, m-1, n-1);
        else
            return dp[m][n] = solve(s, t, m-1, n);
    }
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();
        if(m < n)
            return 0;
        for(int[] row : dp)
            Arrays.fill(row, -1);
        return solve(s, t, m, n);
    }
}

```

## [4043. Count Rotations With Exactly K Equal Adjacent Pairs](https://leetcode.com/problems/count-rotations-with-exactly-k-equal-adjacent-pairs/) · Easy

String · Sliding Window · Enumeration

```java
class Solution {
    public int countRotations(String s, int k) {
        int n = s.length();
        int ans=0;
        String doubled = s + s;
        for(int i =0;i<n;i++){
            int scop=0;
            for(int j=i;j<i+n-1;j++){
                if(doubled.charAt(j)==doubled.charAt(j+1)) scop++;
            }
            if (scop==k) ans++;
        }
        return ans;
    }
}
```

## [3904. Smallest Stable Index II](https://leetcode.com/problems/smallest-stable-index-ii/) · Medium

Array · Prefix Sum

```java
class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        
        int[] prefixMax = new int[n];
        int[] suffixMin = new int[n];
        
        // prefix max
        prefixMax[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixMax[i] = Math.max(prefixMax[i - 1], nums[i]);
        }
        
        // suffix min
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixMin[i] = Math.min(suffixMin[i + 1], nums[i]);
        }
        
        // find smallest stable index
        for (int i = 0; i < n; i++) {
            if (prefixMax[i] - suffixMin[i] <= k) {
                return i;
            }
        }
        
        return -1;
    }
}
```

## [3903. Smallest Stable Index I](https://leetcode.com/problems/smallest-stable-index-i/) · Easy

Array · Prefix Sum

```java
class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        
        int[] prefixMax = new int[n];
        int[] suffixMin = new int[n];
        
        // prefix max
        prefixMax[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixMax[i] = Math.max(prefixMax[i - 1], nums[i]);
        }
        
        // suffix min
        suffixMin[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffixMin[i] = Math.min(suffixMin[i + 1], nums[i]);
        }
        
        // find smallest stable index
        for (int i = 0; i < n; i++) {
            if (prefixMax[i] - suffixMin[i] <= k) {
                return i;
            }
        }
        
        return -1;
    }
}
```

## [3876. Construct Uniform Parity Array II](https://leetcode.com/problems/construct-uniform-parity-array-ii/) · Medium

Array · Math

```java
class Solution {
    public boolean uniformArray(int[] nums1) {
        int smallestOdd = Integer.MAX_VALUE;
        boolean hasOdd = false;
        boolean hasEven = false;

        // Find the smallest odd number
        for (int num : nums1) {
            if ((num & 1) == 0) {
                hasEven = true;
            } else {
                hasOdd = true;
                smallestOdd = Math.min(smallestOdd, num);
            }
        }

        // All elements have the same parity
        if (!hasOdd || !hasEven) {
            return true;
        }

        // Mixed parity:
        // Every even number must have a smaller odd number.
        for (int num : nums1) {
            if ((num & 1) == 0 && num <= smallestOdd) {
                return false;
            }
        }

        return true;
    }
}
```

## [3875. Construct Uniform Parity Array I](https://leetcode.com/problems/construct-uniform-parity-array-i/) · Easy

Array · Math

```java
class Solution {
    public boolean uniformArray(int[] nums1) {
        if (nums1 == null || nums1.length <= 1) {
            return true;
        }

        int countOdd = 0;
        int countEven = 0;

        for (int x : nums1) {
            if ((x & 1) != 0) {
                countOdd++;
            } else {
                countEven++;
            }
        }

        // If all elements already have the same parity:
        if (countOdd == 0 || countEven == 0) {
            return true;
        }

        // If at least one odd number exists, we can always alter parities:
        return countOdd > 0;
    }
}
```

## [3568. Minimum Moves to Clean the Classroom](https://leetcode.com/problems/minimum-moves-to-clean-the-classroom/) · Medium

Array · Hash Table · Bit Manipulation · Breadth-First Search · Matrix

```java
class Solution {
    int[][] directions = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};

    static class State {
        int row;
        int col;
        int energyLeft;
        int collectedMask;

        State(int row, int col, int energyLeft, int collectedMask) {
            this.row = row;
            this.col = col;
            this.energyLeft = energyLeft;
            this.collectedMask = collectedMask;
        }
    }

    public int minMoves(String[] classroom, int energy) {
        int m = classroom.length;
        int n = classroom[0].length();
        int maxEnergy = energy;

        int[][] litterBit = new int[20][20]; // which bit position does this litter represent
        int litterCount = 0;
        int startRow = 0;
        int startCol = 0;
        for (int r = 0; r < m; ++r) {
            for (int c = 0; c < n; ++c) {
                litterBit[r][c] = -1;
                if (classroom[r].charAt(c) == 'S') {
                    startRow = r;
                    startCol = c;
                } else if (classroom[r].charAt(c) == 'L') {
                    litterBit[r][c] = litterCount;
                    litterCount++;
                }
            }
        }

        int allCollected = (1 << litterCount) - 1;
        if (litterCount == 0)
            return 0;

        boolean[][][][] seen = new boolean[m][n][maxEnergy + 1][1 << litterCount];

        Queue<State> que = new LinkedList<>();
        que.add(new State(startRow, startCol, maxEnergy, 0));
        seen[startRow][startCol][maxEnergy][0] = true;

        int moves = 0;

        while (!que.isEmpty()) {
            int currSize = que.size();

            while (currSize-- > 0) {
                State current = que.poll();

                if (current.collectedMask == allCollected)
                    return moves;
                if (current.energyLeft == 0)
                    continue;

                for (int[] dir : directions) {
                    int nextRow = current.row + dir[0];
                    int nextCol = current.col + dir[1];

                    if (nextRow < 0 || nextRow >= m || nextCol < 0 || nextCol >= n)
                        continue;

                    char cell = classroom[nextRow].charAt(nextCol);
                    if (cell == 'X')
                        continue;

                    int nextEnergy = current.energyLeft - 1;
                    int nextMask = current.collectedMask;

                    if (cell == 'R') {
                        nextEnergy = maxEnergy;
                    } else if (cell == 'L') {
                        nextMask |= (1 << litterBit[nextRow][nextCol]);
                    }

                    if (!seen[nextRow][nextCol][nextEnergy][nextMask]) {
                        seen[nextRow][nextCol][nextEnergy][nextMask] = true;
                        que.add(new State(nextRow, nextCol, nextEnergy, nextMask));
                    }
                }
            }
            moves++;
        }

        return -1;
    }
}
```

## [2058. Find the Minimum and Maximum Number of Nodes Between Critical Points](https://leetcode.com/problems/find-the-minimum-and-maximum-number-of-nodes-between-critical-points/) · Medium

Linked List

```java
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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int firstCriticalIndex    = 0;
        int previousCriticalIndex = 0;

        int prevValue = 0;
        int currValue = 0;
        int nextValue = 0;

        int minDistance = Integer.MAX_VALUE;
        int index = 0;
        int[] result = {-1, -1};

        while (head != null) {
            prevValue = currValue;
            currValue = nextValue;
            nextValue = head.val;

            if (prevValue != 0 && currValue != 0 && nextValue != 0 && 
                ((prevValue > currValue && currValue < nextValue) ||
                (prevValue < currValue && currValue > nextValue))) {
                
                if (firstCriticalIndex == 0) {
                    firstCriticalIndex = index;
                } else {
                    minDistance = Math.min(minDistance, index - previousCriticalIndex);
                    result[0] = minDistance;
                    result[1] = index - firstCriticalIndex;
                }
                previousCriticalIndex = index;
            }

            index++;
            head = head.next;
        }

        return result;
    }
}
```

## [2091. Removing Minimum and Maximum From Array](https://leetcode.com/problems/removing-minimum-and-maximum-from-array/) · Medium

Array · Greedy

```java
class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;

        int minElIdx = 0, maxElIdx = 0;
        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[minElIdx]) minElIdx = i;
            if (nums[i] > nums[maxElIdx]) maxElIdx = i;
        }

        int left  = Math.min(minElIdx, maxElIdx);
        int right = Math.max(minElIdx, maxElIdx);

        return Math.min(left + 1 + n - right, Math.min(right + 1, n - left));
    }
}
```

## [2948. Make Lexicographically Smallest Array by Swapping Elements](https://leetcode.com/problems/make-lexicographically-smallest-array-by-swapping-elements/) · Medium

Array · Union-Find · Sorting

```java
class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int n = nums.length;

        // Store {value, original index}
        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = nums[i];
            arr[i][1] = i;
        }

        // Sort by value
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int[] ans = new int[n];

        int start = 0;

        while (start < n) {
            int end = start;

            // Find one connected group
            while (end + 1 < n &&
                   arr[end + 1][0] - arr[end][0] <= limit) {
                end++;
            }

            // Collect original indices and values
            List<Integer> indices = new ArrayList<>();
            List<Integer> values = new ArrayList<>();

            for (int i = start; i <= end; i++) {
                values.add(arr[i][0]);
                indices.add(arr[i][1]);
            }

            // Smallest values should go to smallest indices
            Collections.sort(indices);

            for (int i = 0; i < values.size(); i++) {
                ans[indices.get(i)] = values.get(i);
            }

            start = end + 1;
        }

        return ans;
    }
}
```

## [3734. Lexicographically Smallest Palindromic Permutation Greater Than Target](https://leetcode.com/problems/lexicographically-smallest-palindromic-permutation-greater-than-target/) · Hard

Two Pointers · String · Enumeration

```java
class Solution {

    String result = "";
    char midChar = '$';
    int half = 0;

    boolean solve(StringBuilder curr, int[] count, String target, int i, boolean greater) {
        if (i == half) {

            String leftHalf = curr.toString();                       // left half
            String rightHalf = new StringBuilder(leftHalf)
                                   .reverse().toString();            // right half

            String candidate = leftHalf;
            if (midChar != '$')
                candidate += midChar;                                // mid character
            candidate += rightHalf;

            if (candidate.compareTo(target) > 0) {                   // strictly greater
                result = candidate;
                return true;
            }

            return false;
        }

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (count[ch - 'a'] == 0)
                continue;

            if (!greater && ch < target.charAt(i))
                continue;

            curr.append(ch);
            count[ch - 'a']--;

            boolean isGreater = greater || ch > target.charAt(i);

            if (solve(curr, count, target, i + 1, isGreater))
                return true;

            curr.deleteCharAt(curr.length() - 1);
            count[ch - 'a']++;
        }

        return false;
    }

    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();
        int[] count = new int[26];

        for (char ch : s.toCharArray())
            count[ch - 'a']++;

        int oddCount = 0;
        for (int c = 0; c < 26; c++) {
            if (count[c] % 2 == 1) {
                oddCount++;
                midChar = (char) (c + 'a');
            }
        }
        if (oddCount > 1)
            return "";

        // Left-half counts + middle char (only when n is odd).
        int[] halfCount = new int[26];
        for (int c = 0; c < 26; c++) {
            halfCount[c] = count[c] / 2;
        }

        half = n / 2;

        StringBuilder curr = new StringBuilder();
        solve(curr, halfCount, target, 0, false);
        return result;
    }
}
```

## [3720. Lexicographically Smallest Permutation Greater Than Target](https://leetcode.com/problems/lexicographically-smallest-permutation-greater-than-target/) · Medium

Hash Table · String · Greedy · Counting · Enumeration

```java
class Solution {
    String result = "";

    boolean solve(StringBuilder curr, int[] count, String target, int i, boolean greater) {
        if (i == target.length()) {
            if (greater) {
                result = curr.toString();
                return true;
            }
            return false;
        }

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (count[ch - 'a'] == 0)
                continue;

            if (greater == false && ch < target.charAt(i))
                continue;

            curr.append(ch);
            count[ch - 'a']--;

            boolean isGreater = greater || ch > target.charAt(i);

            if (solve(curr, count, target, i + 1, isGreater)) {
                return true;
            }

            curr.deleteCharAt(curr.length() - 1);
            count[ch - 'a']++;
        }

        return false;
    }

    public String lexGreaterPermutation(String s, String target) {
        int[] count = new int[26];

        for (char ch : s.toCharArray())
            count[ch - 'a']++;

        StringBuilder curr = new StringBuilder();

        solve(curr, count, target, 0, false);

        return result;
    }
}
```

## [1929. Concatenation of Array](https://leetcode.com/problems/concatenation-of-array/) · Easy

Array · Simulation

```java
class Solution {
    public int[] getConcatenation(int[] nums) {
        int a = nums.length;
        int ans[] = new int[a*2];
        for(int i=0;i<a;i++){
            ans[i]=nums[i];
            ans[i+a]=nums[i];
            
        }
       
        return ans;
    }
}
```

## [2904. Shortest and Lexicographically Smallest Beautiful String](https://leetcode.com/problems/shortest-and-lexicographically-smallest-beautiful-string/) · Medium

String · Sliding Window

```java
class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();
        int i = 0;
        int ones = 0;
        String result = "";

        for (int j = 0; j < n; j++) {
            if (s.charAt(j) == '1') {
                ones++;
            }

            // Shrink window if ones > k OR trim leading zeros when ones == k
            while (ones > k || (i < j && s.charAt(i) == '0')) {
                if (s.charAt(i) == '1') {
                    ones--;
                }
                i++;
            }

            if (ones == k) {
                String temp = s.substring(i, j + 1);
                if (result.isEmpty()
                    || temp.length() < result.length()
                    || (temp.length() == result.length() && temp.compareTo(result) < 0)) {
                    result = temp;
                }
            }
        }
        return result;
    }
}
```

## [3718. Smallest Missing Multiple of K](https://leetcode.com/problems/smallest-missing-multiple-of-k/) · Easy

Array · Hash Table

```java
class Solution {
    public int missingMultiple(int[] nums, int k) {
        int n =nums.length;
        HashSet<Integer> ans = new HashSet<>();
        for(int i =0;i<n;i++){
            if(nums[i]%k==0){
                ans.add(nums[i]);
            }
        }
       int max = ans.isEmpty() ? k : Collections.max(ans);
    //    if (!ans.contains(k)) return k;
    //    else {
    //      return max +k;
    //    }
    int x=k;

        while (ans.contains(x)) {
            x += k;
        }
        return x;
    }
}
```

## [1872. Stone Game VIII](https://leetcode.com/problems/stone-game-viii/) · Hard

Array · Math · Dynamic Programming · Minimax · Prefix Sum · Game Theory · Zero-Sum Game

```java
class Solution {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;

        int[] prefixSum = new int[n];
        prefixSum[0] = stones[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + stones[i];
        }

        int[] t = new int[n];
        t[n - 1] = prefixSum[n - 1]; // base case: solve(n - 1)

        for (int i = n - 2; i >= 1; i--) {
            int take = prefixSum[i] - t[i + 1];
            int skip = t[i + 1];

            t[i] = Math.max(take, skip);
        }

        return t[1]; // == solve(1)
    }
}
```

## [1927. Sum Game](https://leetcode.com/problems/sum-game/) · Medium

Math · String · Greedy · Game Theory

```java
class Solution {
    public boolean sumGame(String num) {
        int n = num.length();
        int leftKnownSum = 0;
        int rightKnownSum = 0;

        int leftQnMarkCount = 0;
        int rightQnMarkCount = 0;

        for (int i = 0; i < n; i++) {
            char c = num.charAt(i);
            if (c == '?') {
                if (i < n / 2) {
                    leftQnMarkCount++;
                } else {
                    rightQnMarkCount++;
                }
            } else {
                if (i < n / 2) {
                    leftKnownSum += c - '0';
                } else {
                    rightKnownSum += c - '0';
                }
            }
        }

        int totalQnMarks = leftQnMarkCount + rightQnMarkCount;
        if (totalQnMarks % 2 == 1) { // Odd - Alice always wins
            return true;
        }

        int LEFT = 2 * leftKnownSum + 9 * leftQnMarkCount;
        int RIGHT = 2 * rightKnownSum + 9 * rightQnMarkCount;

        if (LEFT == RIGHT) { // Bob wins
            return false;
        }

        return true;
    }
}
```

## [4030. Check ASCII Palindromic](https://leetcode.com/problems/check-ascii-palindromic/) · Easy

Two Pointers · String · Bit Manipulation

```java
class Solution {
    public boolean isPalindromic(String s) {
        StringBuilder a = new StringBuilder();
        for(char c : s.toCharArray()){
            String b = Integer.toBinaryString(c);
            while(b.length()<8){
                b ="0"+b;
            }
            a.append(b);
        }
        String res = a.toString();
        int left =0;
        int right=res.length()-1;
        while(left<right){
            if(res.charAt(left)!=res.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
        
    }
}
```

## [3622. Check Divisibility by Digit Sum and Product](https://leetcode.com/problems/check-divisibility-by-digit-sum-and-product/) · Easy

Math

```java
class Solution {
    public boolean checkDivisibility(int n) {
        int sum=0;
        int prod=1;
        int curr=n;
        
        while(curr>0){
            int digit= curr%10;
            prod= prod *digit;
            sum = sum+digit;
            curr=curr/10;
        }
        int result=sum+prod;
        if(n%result==0) 
        return true;
        else {
            return false;
        }
        
        
    }
}
```

## [3116. Kth Smallest Amount With Single Denomination Combination](https://leetcode.com/problems/kth-smallest-amount-with-single-denomination-combination/) · Hard

Array · Math · Binary Search · Bit Manipulation · Combinatorics · Number Theory

```java
class Solution {

    private long countSmaller(long mid, int[] coins) {
        long correctedCount = 0;
        int n = coins.length;

        // 2^n * n * log(maxCoin)
        for (int expressions = 1; expressions <= (1 << n) - 1; expressions++) { // 2^n-1 expressions
            long lcm = 0;
            long order = 0; // even or odd order of expressions

            for (int i = 0; i < n; i++) {
                if ((expressions & (1 << i)) != 0) {
                    order++; // we have taken ith coin

                    if (lcm == 0) {
                        lcm = coins[i];
                    } else {
                        lcm = lcm * coins[i] / gcd(lcm, coins[i]);
                    }
                }
            }

            if (order % 2 == 0) { // even then subtract
                correctedCount -= mid / lcm;
            } else {
                correctedCount += mid / lcm;
            }
        }

        return correctedCount;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public long findKthSmallest(int[] coins, int k) {
        long result = -1;

        int maxCoin = 0;
        for (int c : coins) maxCoin = Math.max(maxCoin, c);

        long l = 1;
        long r = (long) maxCoin * k;

        // log(maxCoin * k) * 2^n * n * log(maxCoin)
        while (l <= r) {
            long mid = l + (r - l) / 2;

            if (countSmaller(mid, coins) >= k) { // left side me we can find kth smallest element
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return result;
    }
}
```

## [3069. Distribute Elements Into Two Arrays I](https://leetcode.com/problems/distribute-elements-into-two-arrays-i/) · Easy

Array · Two Pointers · Simulation

```java
class Solution {
    public int[] resultArray(int[] nums) {
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();

        arr1.add(nums[0]);
        arr2.add(nums[1]);

        for (int i = 2; i < nums.length; i++) {
            if (arr1.get(arr1.size() - 1) > arr2.get(arr2.size() - 1)) {
                arr1.add(nums[i]);
            } else {
                arr2.add(nums[i]);
            }
        }
        arr1.addAll(arr2);
        int[] result = new int[arr1.size()];
        for (int i = 0; i < arr1.size(); i++) {
            result[i] = arr1.get(i);
        }

        return result;
    }
}
```

## [1386. Cinema Seat Allocation](https://leetcode.com/problems/cinema-seat-allocation/) · Medium

Array · Hash Table · Greedy · Bit Manipulation

```java
class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Set<Integer>> mp = new HashMap<>(); //row -> seats booked in each row

        for(int[] reservedSeat : reservedSeats) {
            int row  = reservedSeat[0];
            int seat = reservedSeat[1];
            mp.computeIfAbsent(row, k -> new HashSet<>()).add(seat);
        }

        int result = (n - mp.size()) * 2;

        for(Map.Entry<Integer, Set<Integer>> entry : mp.entrySet()) {
            Set<Integer> bookedSeats = entry.getValue();

            boolean groupA = !bookedSeats.contains(2) && !bookedSeats.contains(3) && !bookedSeats.contains(4) && !bookedSeats.contains(5);
            boolean groupB = !bookedSeats.contains(4) && !bookedSeats.contains(5) && !bookedSeats.contains(6) && !bookedSeats.contains(7);
            boolean groupC = !bookedSeats.contains(6) && !bookedSeats.contains(7) && !bookedSeats.contains(8) && !bookedSeats.contains(9);

            if(groupA && groupC) result += 2;
            else if(groupA || groupB || groupC) result += 1;
        }

        return result;
    }
}
```

## [704. Binary Search](https://leetcode.com/problems/binary-search/) · Easy

Array · Binary Search

```java
class Solution {
    public int search(int[] nums, int target) {
        int a = 0;
        int b = nums.length-1;
        while(a<=b){
            int mid=a +(b-a)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target) a = mid+1;
            else b= mid-1;
        }
        return -1;

        
    }
}
```

## [3471. Find the Largest Almost Missing Integer](https://leetcode.com/problems/find-the-largest-almost-missing-integer/) · Easy

Array · Hash Table

```java
class Solution {
    public int largestInteger(int[] nums, int k) {

        int a = nums.length;

        HashMap<Integer, Integer> ans = new HashMap<>();

        for (int i = 0; i <= a - k; i++) {

            HashSet<Integer> set = new HashSet<>();

            for (int j = i; j < i + k; j++) {
                set.add(nums[j]);
            }

            for (int num : set) {
                ans.put(num, ans.getOrDefault(num, 0) + 1);
            }
        }

        int max = -1;

        for (Map.Entry<Integer, Integer> entry : ans.entrySet()) {
            if (entry.getValue() == 1) {
                max = Math.max(max, entry.getKey());
            }
        }

        return max;
    }
}
```

## [1563. Stone Game V](https://leetcode.com/problems/stone-game-v/) · Hard

Array · Math · Dynamic Programming · Game Theory

```java
class Solution {
    int[][] t = new int[501][501];

    public int solve(int l, int r, int[] cumSum) {
        if(l >= r) {
            return 0; //Zero score. No further division possible
        }
        if(t[l][r] != -1) {
            return t[l][r];
        }
        int score = 0;
        for(int mid = l; mid <= r-1; mid++) {
            int leftSum  = cumSum[mid] - (l-1 >= 0 ? cumSum[l-1] : 0); //[l..mid]
            int rightSum = cumSum[r] - cumSum[mid]; //mid+1, r
            if(leftSum < rightSum) {
                score = Math.max(score, leftSum + solve(l, mid, cumSum));
            } else if(leftSum > rightSum) {
                score = Math.max(score, rightSum + solve(mid+1, r, cumSum));
            } else {
                score = Math.max(score, Math.max(leftSum + solve(l, mid, cumSum), rightSum + solve(mid+1, r, cumSum)));
            }
        }
        return t[l][r] = score;
    }

    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        int[] cumSum = new int[n];
        cumSum[0] = stoneValue[0];
        for(int i = 1; i < n; i++) {
            cumSum[i] = cumSum[i-1] + stoneValue[i];
        }
        for(int[] row : t) {
            Arrays.fill(row, -1);
        }
        return solve(0, n-1, cumSum);
    }
}
```

## [561. Array Partition](https://leetcode.com/problems/array-partition/) · Easy

Array · Greedy · Sorting · Counting Sort

```java
class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int a = nums.length;
        int b =0;
        for(int i=0;i<a;i+=2){
            b = b + nums[i];
        }
        return b;
    }
}
```

## [2029. Stone Game IX](https://leetcode.com/problems/stone-game-ix/) · Medium

Array · Math · Greedy · Minimax · Counting · Game Theory · Nim Game · Zero-Sum Game

```java
class Solution {
    public boolean stoneGameIX(int[] stones) {
        int c0 = 0;
        int c1 = 0;
        int c2 = 0;

        for (int stone : stones) {
            int remainder = stone % 3;

            if (remainder == 0)
                c0++;
            else if (remainder == 1)
                c1++;
            else
                c2++;
        }

        if (c1 == 0 || c2 == 0) {
            return Math.max(c1, c2) > 2 && c0 % 2 == 1;
        } else {
            return c0 % 2 == 0 || Math.abs(c1 - c2) > 2;
        }
    }
}
```

## [4021. Minimum Operations to Make a Rotated Palindrome I](https://leetcode.com/problems/minimum-operations-to-make-a-rotated-palindrome-i/) · Medium

Math · String · Enumeration

```java
class Solution {
    public int minOperations(String s) {
        int n = s.length();
        int min_total=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            int curr=i;
            for(int j=0;j<n/2;j++){
                char c1 = s.charAt((j+i) % n);
                char c2 = s.charAt((n-1-j+i)%n);
                int diff1 = (c2-c1 +26)%26;
                int diff2= (c1-c2 +26)%26;
                curr = curr +Math.min(diff1,diff2);
            }
            min_total= Math.min(min_total,curr);
        }
        return min_total;
    }
}
```

## [4020. Elevator Requests I](https://leetcode.com/problems/elevator-requests-i/) · Easy

Array · Simulation

```java
class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int a =0;
        int b =0;
        for(int floor : requests){
            a = a+ Math.abs(floor-b);
            b=floor;
        }
        return a;
    }
}
```

## [3702. Longest Subsequence With Non-Zero Bitwise XOR](https://leetcode.com/problems/longest-subsequence-with-non-zero-bitwise-xor/) · Medium

Array · Bit Manipulation

```java
class Solution {
    public int longestSubsequence(int[] nums) {
        int b = nums.length;
        boolean allZero = true;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                allZero = false;
                break;
            }
        }
        if (allZero) return 0;
        
        if (check(nums))
            return b - 1;
        else {
            return b;
        }
        

    }

    private boolean check(int[] nums) {
        boolean checks = false;
        int a = nums.length;
        int temp = 0;
        temp = nums[0];
        for (int i = 1; i < a; i++) {
            temp = temp ^ nums[i];
        }
        if (temp == 0) {
            checks = true;
        }
        return checks;
    }

}
```

## [3090. Maximum Length Substring With Two Occurrences](https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/) · Easy

Hash Table · String · Sliding Window

```java
class Solution {
    public int maximumLengthSubstring(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int ans = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.get(ch) > 2) {
                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);

                left++;
            }

            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}
```

## [485. Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) · Easy

Array

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxcount =0;
        for (int i =0;i<nums.length;i++){
            if (nums[i]==1){
                count++;
                maxcount=Math.max(count, maxcount);
            }
            else{
                count=0;
            }
            
        }
        return maxcount;
    }
}
```

## [2213. Longest Substring of One Repeating Character](https://leetcode.com/problems/longest-substring-of-one-repeating-character/) · Hard

Array · String · Segment Tree · Ordered Set

```java
class Solution {
    static class Node {
        int pre = 0; 
        int suf = 0;
        int maxLen = 0;
        char leftChar = 0;
        char rightChar = 0;

        Node() {}
        Node(int pre, int suf, int maxLen, char leftChar, char rightChar) {
            this.pre = pre;
            this.suf = suf;
            this.maxLen = maxLen;
            this.leftChar = leftChar;
            this.rightChar = rightChar;
        }
    }

    int n;
    Node[] segTree; // segment tree size 4*n

    Node merge(Node L, Node R, int leftLen, int rightLen) {
        Node res = new Node();

        res.leftChar  = L.leftChar;
        res.rightChar = R.rightChar;

        res.pre = L.pre;
        if (L.pre == leftLen && L.rightChar == R.leftChar) {
            res.pre = L.pre + R.pre;
        }

        res.suf = R.suf;
        if (R.suf == rightLen && L.rightChar == R.leftChar) {
            res.suf = R.suf + L.suf;
        }

        res.maxLen = Math.max(L.maxLen, R.maxLen);
        if (L.rightChar == R.leftChar) {
            res.maxLen = Math.max(res.maxLen, L.suf + R.pre);
        }

        return res;
    }

    void buildSegmentTree(int i, int l, int r, String s) {
        if (l == r) {
            segTree[i] = new Node(1, 1, 1, s.charAt(l), s.charAt(l));
            return;
        }
        int mid = l + (r - l) / 2;
        buildSegmentTree(2 * i + 1, l, mid, s);
        buildSegmentTree(2 * i + 2, mid + 1, r, s);
        segTree[i] = merge(segTree[2 * i + 1], segTree[2 * i + 2], mid - l + 1, r - mid);
    }

    void update(int i, int l, int r, int pos, char ch) {
        if (l == r) { // l == r == pos
            segTree[i] = new Node(1, 1, 1, ch, ch);
            return;
        }
        int mid = l + (r - l) / 2;
        if (pos <= mid) {
            update(2 * i + 1, l, mid, pos, ch);
        } else {
            update(2 * i + 2, mid + 1, r, pos, ch);
        }
        segTree[i] = merge(segTree[2 * i + 1], segTree[2 * i + 2], mid - l + 1, r - mid);
    }

    public int[] longestRepeating(String s, String queryCharacters, int[] queryIndices) {
        n = s.length();
        segTree = new Node[4 * n]; // segment tree size 4*n

        buildSegmentTree(0, 0, n - 1, s);

        int k = queryIndices.length;

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            int pos = queryIndices[i];
            char ch = queryCharacters.charAt(i);
            update(0, 0, n - 1, pos, ch);

            result[i] = segTree[0].maxLen; // root node covers entire string
        }

        return result;
    }
}
```

## [2958. Length of Longest Subarray With at Most K Frequency](https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/) · Medium

Array · Hash Table · Sliding Window

```java
public class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        
        Map<Integer, Integer> map = new HashMap<>();
        
        int i = 0;
        int j = 0;
        int result = 0;
        
        while(j < n) {
            map.put(nums[j], map.getOrDefault(nums[j], 0) + 1);
            
            while(i < j && map.getOrDefault(nums[j], 0) > k) {
                map.put(nums[i], map.get(nums[i]) - 1);
                if(map.get(nums[i]) == 0)
                    map.remove(nums[i]);
                i++;
            }
            
            result = Math.max(result, j - i + 1);
            j++;
        }
        
        return result;
    }
}
```

## [2996. Smallest Missing Integer Greater Than Sequential Prefix Sum](https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/) · Easy

Array · Hash Table · Sorting

```java
class Solution {
    public int missingInteger(int[] nums) {
        int a = nums.length;
        int[] arr = new int[a];
        arr[0] = nums[0];
        int b = nums[0];
        if (a <= 1)
            return b + 1;
        for (int i = 1; i < a; i++) {
            if (nums[i] == nums[i - 1] + 1) {
                arr[i] = nums[i] + arr[i - 1];
                b = arr[i];

            } else {
                break;

            }
        }
        while (presents(nums, b)) {
            b++;
        }
        return b;
    }

    private boolean presents(int[] nums, int b) {
        boolean present = false;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == b)
                present = true;
        }
        return present;
    }

}
```

## [1510. Stone Game IV](https://leetcode.com/problems/stone-game-iv/) · Hard

Math · Dynamic Programming · Minimax · Game Theory · Nim Game · Sprague–Grundy Theorem · Zero-Sum Game

```java
class Solution {
    int[] t; //S.C : O(n)

    private boolean solve(int n) {
        if(n == 0) {
            return false;
        }
        if(t[n] != -1) {
            return t[n] == 1 ? true : false;
        }
        for(int k = 1; k*k <= n; k++) { //O(sqrt(n))
            
            if(solve(n - (k*k)) == false) { //Call for Bob //False - Bob lost it
                //Alice won the game
                t[n] = 1;
                return true;
            }
        }
        t[n] = 0; //Alice could never win. Lost it.
        return false;
    }

    public boolean winnerSquareGame(int n) {
        t = new int[n+1];
        Arrays.fill(t, -1);
        return solve(n); //Alice k lie call hai ye. If it's true, Alice wins, else Alice looses
    }
}

```

## [1140. Stone Game II](https://leetcode.com/problems/stone-game-ii/) · Medium

Array · Math · Dynamic Programming · Minimax · Prefix Sum · Game Theory · Zero-Sum Game

```java
class Solution {
    int dp[][][]=new int[2][101][101];
    int solve(int person,int i,int M ,int piles[],int n)
    {
        if(i>=n)
        return 0;
        if(dp[person][i][M]!=-1)
        return dp[person][i][M];
        int stones=0;
        int result=person==0?-1:Integer.MAX_VALUE;
        for(int x=1;x<=Math.min(n-i,2*M);x++)
        {
            stones+=piles[i+x-1];
            if(person==0)
            result=Math.max(result,stones+solve(1,i+x,Math.max(M,x),piles,n));
            else
            result=Math.min(result,solve(0,i+x,Math.max(M,x),piles,n));
        }
        return dp[person][i][M]=result;
    }
    public int stoneGameII(int[] piles) {
        int n=piles.length;
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<101;j++)
            {
                
                    Arrays.fill(dp[i][j],-1);
                }
        }
        int ans=solve(0,0,1,piles,n);
        return ans;


    }
}
```

## [4014. Minimum Total Price After Applying Discounts](https://leetcode.com/problems/minimum-total-price-after-applying-discounts/) · Medium

Array · Two Pointers · Greedy · Sorting

```java
class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        int n = prices.length;
        int m = discounts.length;
        Integer []priceidx = new Integer[n];
        for(int i=0;i<n;i++){
            priceidx[i]=i;
        }
            Arrays.sort(priceidx,(a,b)->prices[b]- prices[a]);
        
        Integer[] discidx = new Integer[m];
        for(int j=0;j<m;j++){
            discidx[j]=j;
        }
        
            Arrays.sort(discidx,(a,b)->discounts[b]- discounts[a]);
        
        double total =0;
        int k= Math.min(n,m);
        for(int i =0;i<k;i++){
            int p = prices[priceidx[i]];
            int q = discounts[discidx[i]];
            total = total + (p*(100.0-q))/100.0;
        }
        for(int i = k;i<n;i++){
            total = total + prices[priceidx[i]];
        }
        return total;
            
        
        
    }
}
```

## [3302. Find the Lexicographically Smallest Valid Sequence](https://leetcode.com/problems/find-the-lexicographically-smallest-valid-sequence/) · Medium

Two Pointers · String · Dynamic Programming · Greedy

```java
class Solution {
    public int[] validSequence(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[] rightHandSideMatchLength = new int[n];
        int rightMatched = 0;
        int i = n-1;
        int j = m-1;
        while(i >= 0) {
            if(j >= 0 && word1.charAt(i) == word2.charAt(j)) {
                rightMatched++;
                j--;
            }
            rightHandSideMatchLength[i] = rightMatched;
            i--;
        }
        int[] seq = new int[m];
        int idx = 0;              //fill pointer for seq
        boolean changePower = true; //can change only one character
        i = 0;
        j = 0;
        while(i < n && j < m) {
            if(word1.charAt(i) == word2.charAt(j)) {
                seq[idx++] = i;
                j++;
            } else if(changePower == true && i+1 < n && rightHandSideMatchLength[i+1] >= m-j-1) {
                seq[idx++] = i;
                j++;
                changePower = false;
            }
            i++;
        }
        return j == m ? seq : new int[0];
    }
}
```

## [3348. Smallest Divisible Digit Product II](https://leetcode.com/problems/smallest-divisible-digit-product-ii/) · Hard

Math · String · Backtracking · Greedy · Number Theory

```java
class Solution {
    // smallest zero-free number of length at least "length" divisible by "required"
    private String freeSlotsFiller(long required, int length) {
        StringBuilder str = new StringBuilder();
        for (int digit = 9; digit >= 2; digit--) {
            while (required % digit == 0) {
                str.append((char) (digit + '0'));
                required /= digit;
            }
        }
        while (str.length() < length) {   // pad with 1s
            str.append('1');
        }

        str.reverse();
        return str.toString();
    }

    public String smallestNumber(String num, long t) {
        int n = num.length();

        // Check primes 2,3,5,7
        long temp = t;
        for (int primeFact : new int[]{2, 3, 5, 7}) {
            while (temp % primeFact == 0) {
                temp /= primeFact;
            }
        }

        if (temp != 1) {   // it means there are other primes apart from 2, 3, 5, 7
            return "-1";
        }

        // Precompute remainingFactor[i] = if we take i digits of num in my result, what factor remaining for t
        long[] remainingFactor = new long[n + 1];
        remainingFactor[0] = t;
        // "123045"
        for (int i = 0; i < n; i++) {
            int digit = num.charAt(i) - '0';

            if (digit == 0) {
                break;
            }

            remainingFactor[i + 1] = remainingFactor[i] / gcd(remainingFactor[i], digit);
        }

        if (remainingFactor[n] == 1) {   // the input itself is sufficient for t
            return num;
        }

        int zeroPos = num.indexOf('0');
        int zeroIdx = n - 1;
        if (zeroPos != -1) {
            zeroIdx = zeroPos;
        }

        for (int i = zeroIdx; i >= 0; i--) {
            long required = remainingFactor[i];
            int freeSlots = n - 1 - i;   // free slots to the right of i

            for (int digit = (num.charAt(i) - '0') + 1; digit <= 9; digit++) {
                long furtherRequired = required / gcd(required, digit);
                String requiredNumber = freeSlotsFiller(furtherRequired, freeSlots);

                if (requiredNumber.length() == freeSlots) {
                    return num.substring(0, i) + (char) (digit + '0') + requiredNumber;
                }
            }
        }

        return freeSlotsFiller(t, n + 1);   // num = "11", t = 2^15
    }

    // greatest common divisor
    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
```

## [3345. Smallest Divisible Digit Product I](https://leetcode.com/problems/smallest-divisible-digit-product-i/) · Easy

Math · Enumeration

```java
class Solution {
    public int smallestNumber(int n, int t) {

        int current = n;

        while (true) {
            int product = 1;
            int temp = current;
            while (temp > 0) {
                int digit = temp % 10;
                product *= digit;
                temp /= 10;
            }
            if (product % t == 0) {
                return current;
            }

            current++;
        }
    }
}
```

## [1002. Find Common Characters](https://leetcode.com/problems/find-common-characters/) · Easy

Array · Hash Table · String

```java
class Solution {
    public void fillCountArray(String word, int[] count) {
        for (char ch : word.toCharArray()) {
            count[ch - 'a']++;
        }
    }

    public List<String> commonChars(String[] words) {
        List<String> result = new ArrayList<>();

        int n = words.length;
        
        // Initialize the count array for the first word
        int[] count = new int[26];
        fillCountArray(words[0], count);

        // Iterate through the rest of the words and update the count array
        for (int i = 1; i < n; i++) {
            int[] temp = new int[26];
            fillCountArray(words[i], temp);

            for (int j = 0; j < 26; j++) {
                count[j] = Math.min(count[j], temp[j]);
            }
        }

        // Collect the common characters based on the count array
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                for (int j = 0; j < count[i]; j++) {
                    result.add(String.valueOf((char) (i + 'a')));
                }
            }
        }

        return result;
    }
}
```

## [3310. Remove Methods From Project](https://leetcode.com/problems/remove-methods-from-project/) · Medium

Depth-First Search · Breadth-First Search · Graph Theory

```java
class Solution {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        //O(V+E), V = nodes , E = edges
        //graph - adjacency list
        List<List<Integer>> adj = new ArrayList<>(); //u -> {ngbr1, ngbr2} //O(V+E)
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        int[] inDegree = new int[n];        //O(V)
        boolean[] suspicious = new boolean[n]; //O(V)

        for(int[] edge : invocations) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            inDegree[v]++;
        }

        //BFS
        Queue<Integer> que = new LinkedList<>();
        que.offer(k);
        suspicious[k] = true;

        while(!que.isEmpty()) {
            int curr = que.poll();

            for(int ngbr : adj.get(curr)) {
                inDegree[ngbr]--;
                if(!suspicious[ngbr]) {
                    que.offer(ngbr);
                    suspicious[ngbr] = true;
                }
            }
        }

        List<Integer> result = new ArrayList<>();
        boolean cannotRemove = false;

        for(int i = 0; i < n; i++) {
            if(suspicious[i] && inDegree[i] > 0) {
                cannotRemove = true;
                break;
            }

            if(!suspicious[i]) {
                result.add(i);
            }
        }

        if(cannotRemove) {
            List<Integer> vec = new ArrayList<>(); //0, 1, 2,... n-1
            for(int i = 0; i < n; i++) {
                vec.add(i);
            }
            return vec;
        }

        return result;
    }
}

```

## [3731. Find Missing Elements](https://leetcode.com/problems/find-missing-elements/) · Easy

Array · Hash Table · Sorting

```java
class Solution {
    public List<Integer> findMissingElements(int[] nums) {
      
        int n = nums.length;
        Arrays.sort(nums);
        int a = nums[0];
        int b = nums[n-1];
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = a; i <= b; i++) {
            boolean found = false;

            for (int num : nums) {
                if (num == i) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                ans.add(i);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}
```

## [1406. Stone Game III](https://leetcode.com/problems/stone-game-iii/) · Hard

Array · Math · Dynamic Programming · Minimax · Game Theory · Zero-Sum Game

```java
class Solution {

    int[] dp;

    public String stoneGameIII(int[] stoneValue) {

        dp = new int[stoneValue.length];
        Arrays.fill(dp, -1);

        int a = Solve(stoneValue, 0);

        if (a > 0) return "Alice";
        else if (a < 0) return "Bob";
        return "Tie";
    }

    public int Solve(int[] stoneValue, int i) {
        int n = stoneValue.length;

        if (i >= n) return 0;

        if (dp[i] != -1)
            return dp[i];

        int result = stoneValue[i] - Solve(stoneValue, i + 1);

        if (i + 1 < n)
            result = Math.max(result,
                    stoneValue[i] + stoneValue[i + 1] - Solve(stoneValue, i + 2));

        if (i + 2 < n)
            result = Math.max(result,
                    stoneValue[i] + stoneValue[i + 1] + stoneValue[i + 2] - Solve(stoneValue, i + 3));

        dp[i] = result;

        return dp[i];
    }
}
```

## [877. Stone Game](https://leetcode.com/problems/stone-game/) · Medium

Array · Math · Dynamic Programming · Minimax · Game Theory · Zero-Sum Game

```java
class Solution {
    public boolean stoneGame(int[] piles) {
        int n = piles.length;
        int[][] dp = new int[n][n];

        // Base case
        for (int i = 0; i < n; i++) {
            dp[i][i] = piles[i];
        }

        // Fill DP table
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;

                dp[i][j] = Math.max(
                    piles[i] - dp[i + 1][j],
                    piles[j] - dp[i][j - 1]
                );
            }
        }

        return dp[0][n - 1] > 0;
    }
}
```

## [486. Predict the Winner](https://leetcode.com/problems/predict-the-winner/) · Medium

Array · Math · Dynamic Programming · Recursion · Minimax · Game Theory · Zero-Sum Game

```java
class Solution {
    int[][] dp;

    public int maxDiff(int[] nums, int left, int right) {
        if (left == right) {
            return nums[left];
        }

        if (dp[left][right] != -1) {
            return dp[left][right];
        }

        int takeLeft = nums[left] - maxDiff(nums, left + 1, right);
        int takeRight = nums[right] - maxDiff(nums, left, right - 1);

        return dp[left][right] = Math.max(takeLeft, takeRight);
    }

    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        dp = new int[n][n];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return maxDiff(nums, 0, n - 1) >= 0;
    }
}
```

## [1143. Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) · Medium

String · Dynamic Programming · Longest Common Subsequence

```java
// class Solution {
//     public int longestCommonSubsequence(String text1, String text2) {
       
//        return lcs(text1,text2, 0,0);
       
//     }

//     public int lcs(String text1, String text2,int i , int j){
//         if(i==text1.length()|| j==text2.length()) return 0;
//         if (text1.charAt(i) == text2.charAt(j))
//         return 1 + lcs(text1, text2, i + 1, j + 1);
//         else{
//             int skipText1 = lcs(text1, text2, i + 1, j);
//             int skipText2 = lcs(text1, text2, i, j + 1);
//             return Math.max(skipText1, skipText2);
//         }
//     }
// }



class Solution {

    public int longestCommonSubsequence(String text1, String text2) {

        int[][] dp = new int[text1.length()][text2.length()];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return lcs(text1, text2, 0, 0, dp);
    }

    private int lcs(String text1, String text2, int i, int j, int[][] dp) {

        // Base Case
        if (i == text1.length() || j == text2.length()) {
            return 0;
        }

        // Already computed
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Characters match
        if (text1.charAt(i) == text2.charAt(j)) {
            dp[i][j] = 1 + lcs(text1, text2, i + 1, j + 1, dp);
        } else {
            int skipText1 = lcs(text1, text2, i + 1, j, dp);
            int skipText2 = lcs(text1, text2, i, j + 1, dp);

            dp[i][j] = Math.max(skipText1, skipText2);
        }

        return dp[i][j];
    }
}

```

## [3016. Minimum Number of Pushes to Type Word II](https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-ii/) · Medium

Hash Table · String · Greedy · Sorting · Counting

```java
import java.util.*;

class Solution {
    public int minimumPushes(String word) {
        HashMap<Character, Integer> freq = new HashMap<>();

        // Count frequency of each character
        for (char ch : word.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // Store frequencies and sort in descending order
        List<Integer> list = new ArrayList<>(freq.values());
        Collections.sort(list, Collections.reverseOrder());

        int pushes = 0;

        // Assign costs: first 8 -> 1 push, next 8 -> 2 pushes, ...
        for (int i = 0; i < list.size(); i++) {
            int cost = (i / 8) + 1;
            pushes += list.get(i) * cost;
        }

        return pushes;
    }
}
```

## [3014. Minimum Number of Pushes to Type Word I](https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-i/) · Easy

Math · String · Greedy

```java
public class Solution {
    public int minimumPushes(String word) {
        if (word.length() <= 8) {
            return word.length();
        }

        int count = 0;
        HashMap<Integer, Integer> ans = new HashMap<>();

        int assign = 2;
        for (char ch : word.toCharArray()) {
            if (assign > 9) {
                assign = 2;
            }

            ans.put(assign, ans.getOrDefault(assign, 0) + 1);
            count += ans.get(assign);
            assign++;
        }

        return count;
    }
}

// class Solution {
//     public int minimumPushes(String word) {
//         int n = word.length();
//         int ans = 0;

//         for (int i = 0; i < n; i++) {
//             ans += (i / 8) + 1;
//         }

//         return ans;
//     }
// }
```

## [3518. Smallest Palindromic Rearrangement II](https://leetcode.com/problems/smallest-palindromic-rearrangement-ii/) · Hard

Hash Table · Math · String · Combinatorics · Counting

```java
class Solution {

    long nCr(int n, int r, int k) {
        //nCr == nC(n-r)
        //5C3 == 5C2
        //5C2 == 5C(5-2) = 5C3
        r = Math.min(r, n - r); //nCr == nC(n-r)

        long result = 1;

        for (int i = 1; i <= r; i++) { //O(log2(k))
            result = result * (n - r + i) / i; //result is becoming twice

            if (result >= k)
                return k;
        }

        return result;
    }

    public String smallestPalindrome(String s, int k) {
        int n = s.length();

        char mid = ' ';
        if (n % 2 == 1) { //odd length
            mid = s.charAt(n / 2);
        }

        int[] count = new int[26];
        for (int i = 0; i < n; i++) {
            if (n % 2 == 1 && i == n / 2) continue; //mid character reserved for middle one
            count[s.charAt(i) - 'a']++;
        }

        //half frequency will be used to build halfResult
        for (int i = 0; i < 26; i++) {
            count[i] /= 2;
        }

        StringBuilder halfResult = new StringBuilder();
        int half = n / 2;

        for (int i = 0; i < half; i++) { //O(n/2)
            //I am trying to fill ith position
            //What if I could never fill a character in ith position
            boolean placedCharacter = false; //in ith position
            for (int j = 0; j < 26; j++) { //which character to put
                if (count[j] > 0) {
                    count[j] -= 1;

                    //count number of ways
                    long ways = 1;
                    int letters = 0;
                    for (int c = 0; c < 26; c++) {
                        letters += count[c];
                    }

                    for (int c = 0; c < 26; c++) {
                        if (count[c] > 0) {
                            ways *= nCr(letters, count[c], k); //log2(k)
                            letters -= count[c];
                        }

                        if (ways >= k) {
                            break;
                        }
                    }

                    if (ways >= k) { //this block contains my kth one
                        halfResult.append((char) (j + 'a')); //fixed this character at ith position
                        placedCharacter = true;
                        break;
                    }

                    k -= ways; //when k >= ways
                    count[j] += 1;
                }
            }

            if (placedCharacter == false)
                return "";
        }

        //halfResult + mid + (reverse of halfResult)
        StringBuilder rev = new StringBuilder(halfResult);
        rev.reverse(); //O(n/2)

        if (mid != ' ') {
            halfResult.append(mid);
        }

        return halfResult.toString() + rev.toString();
    }
}
```

## [3517. Smallest Palindromic Rearrangement I](https://leetcode.com/problems/smallest-palindromic-rearrangement-i/) · Medium

String · Sorting · Counting Sort

```java
class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        int mid = n / 2;
        char[] chars = s.toCharArray();
        Arrays.sort(chars, 0, mid); // note: mid is not included i.e. [0, mid)
        for (int i = 0; i < mid; i++) {
            chars[n - 1 - i] = chars[i];
        }
        return new String(chars);
    }
}
```

## [1464. Maximum Product of Two Elements in an Array](https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/) · Easy

Array · Sorting · Heap (Priority Queue)

```java
class Solution {
    public int maxProduct(int[] nums) {
        Arrays.sort(nums);
        int a = nums.length;
        int b = (nums[a-1] - 1) * (nums[a-2]-1);
        return b;
        
    }
}
```

## [3536. Maximum Product of Two Digits](https://leetcode.com/problems/maximum-product-of-two-digits/) · Easy

Math · Sorting

```java
// class Solution {
//     public int maxProduct(int n) {
//         int result=1;
//         while(n>0){
//             int last_digit = n%10;
//             result= last*result;
//             n=n/10;
//         }
//         return result;
//     }
// }
class Solution {
    public int maxProduct(int n) {
        int a = -1;
        int b = -1;

        while (n > 0) {
            int digit = n % 10; //5 //0

            if (digit >= a) { //5>=-1 0>5  6>5 5>=6
                b = a; /// -1 =-1 b=5 a=5
                a = digit; // a=5  a=6
            } else if (digit > b) {     // 5>-1  6>5 digit =6 
                b = digit; // b=5  b= 5
            }

            n /= 10; //
        }

        return a * b;
    }
}
```

## [628. Maximum Product of Three Numbers](https://leetcode.com/problems/maximum-product-of-three-numbers/) · Easy

Array · Math · Sorting

```java
class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int a = nums[n-1]*nums[n-2]*nums[n-3];
        int b = nums[0]*nums[1]*nums[n-1];
        return Math.max(a,b);

    }
}
```

## [3514. Number of Unique XOR Triplets II](https://leetcode.com/problems/number-of-unique-xor-triplets-ii/) · Medium

Array · Math · Bit Manipulation · Enumeration

```java
// class Solution {
//     public int uniqueXorTriplets(int[] nums) {
//         int n = nums.length;
//         //Store all Pair Xors
//         Set<Integer> s1 = new HashSet<>();
//         for(int i = 0; i < n; i++) {
//             for(int j = i; j < n; j++) {
//                 s1.add(nums[i] ^ nums[j]);
//             }
//         }
//         //Find triplet xors
//         Set<Integer> s2 = new HashSet<>();
//         for(int pairXor : s1) {
//             for(int num : nums) {
//                 s2.add(pairXor ^ num);
//             }
//         }
//         return s2.size();
//     }
// }

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
        int maxEl = 0;
        for(int num : nums) {
            maxEl = Math.max(maxEl, num);
        }
        int T = 1;
        while(T <= maxEl) {
            T <<= 1; //T = T*2
        }
        boolean[] s1 = new boolean[T]; //XOR pair values set to true
        boolean[] s2 = new boolean[T]; //XOR triplet values set to true
        for(int i = 0; i < n; i++) {
            for(int j = i; j < n; j++) {
                s1[nums[i] ^ nums[j]] = true;
            }
        }
        for(int i = 0; i < T; i++) {
            if(s1[i] == true) {
                for(int num : nums) {
                    s2[i ^ num] = true;
                }
            }
        }
        int count = 0; //unique xor count
        for(int i = 0; i < T; i++) {
            if(s2[i] == true)
                count++;
        }
        return count;
    }
}
```

## [3513. Number of Unique XOR Triplets I](https://leetcode.com/problems/number-of-unique-xor-triplets-i/) · Medium

Array · Math · Bit Manipulation

```java
// class Solution {
//     public int uniqueXorTriplets(int[] nums) {
//         int n = nums.length;
//         HashSet<Integer> ans = new HashSet<>();
//         for(int i =0;i<n;i++){
//             for(int j=0;j<n;j++){
//                 for(int k=0;k<n;k++){
//                     ans.add(nums[i]^nums[j]^nums[k]);

//                 }
//             }
//         }
//       int a = ans.size();
//       return a;

//     }
// }

class Solution {
    public int uniqueXorTriplets(int[] nums) {
        int n = nums.length;
         if (n < 3) return n;

        int ans = 1;
        while (ans <= n) {
           // ans <<= 1;
            ans = ans * 2;
        }
        return ans;
    }
}
```

## [3501. Maximize Active Section with Trade II](https://leetcode.com/problems/maximize-active-section-with-trade-ii/) · Hard

Array · String · Binary Search · Segment Tree

```java
class Solution {
    static void buildSegmentTree(int i, int l, int r, int[] segmentTree, int[] arr) {
        if (l == r) {
            segmentTree[i] = arr[l];
            return;
        }

        int mid = l + (r - l) / 2;
        buildSegmentTree(2 * i + 1, l, mid, segmentTree, arr);
        buildSegmentTree(2 * i + 2, mid + 1, r, segmentTree, arr);
        segmentTree[i] = Math.max(segmentTree[2 * i + 1], segmentTree[2 * i + 2]);
    }

    static int[] constructST(int[] arr, int n) {
        int[] segmentTree = new int[4 * n];
        buildSegmentTree(0, 0, n - 1, segmentTree, arr);
        return segmentTree;
    }

    static int querySegmentTree(int start, int end, int i, int l, int r, int[] segmentTree) {
        if (l > end || r < start) {
            return Integer.MIN_VALUE;
        }

        if (l >= start && r <= end) {
            return segmentTree[i];
        }

        int mid = l + (r - l) / 2;
        return Math.max(querySegmentTree(start, end, 2 * i + 1, l, mid, segmentTree),
                querySegmentTree(start, end, 2 * i + 2, mid + 1, r, segmentTree));
    }

    static int RMQ(int[] st, int n, int a, int b) {
        return querySegmentTree(a, b, 0, 0, n - 1, st);
    }

    // first index k with arr[k] >= key   (C++ lower_bound)
    static int lowerBound(int[] arr, int len, int key) {
        int lo = 0, hi = len;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] < key)
                lo = mid + 1;
            else
                hi = mid;
        }
        return lo;
    }

    // first index k with arr[k] > key    (C++ upper_bound)
    static int upperBound(int[] arr, int len, int key) {
        int lo = 0, hi = len;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (arr[mid] <= key)
                lo = mid + 1;
            else
                hi = mid;
        }
        return lo;
    }

    public List<Integer> maxActiveSectionsAfterTrade(String s, int[][] queries) {
        int n = s.length();

        int activeCount = 0;
        for (int idx = 0; idx < n; idx++) {
            if (s.charAt(idx) == '1')
                activeCount++;
        }

        // scan zero-blocks, recording where each one sits
        int[] blockStart = new int[n];
        int[] blockEnd = new int[n];
        int m = 0;
        int i = 0;
        while (i < n) {
            if (s.charAt(i) == '0') {
                int start = i;
                while (i < n && s.charAt(i) == '0')
                    i++;
                blockStart[m] = start;
                blockEnd[m] = i - 1;
                m++;
            } else {
                i++;
            }
        }

        //If there is only one block of zeros
        //example : s = "11000011" , answer = simply count of 1s "activeCount"
        if (m < 2) {
            List<Integer> res = new ArrayList<>();
            for (int k = 0; k < queries.length; k++)
                res.add(activeCount);
            return res;
        }

        int[] blockSize = new int[m];
        for (int k = 0; k < m; k++) {
            blockSize[k] = blockEnd[k] - blockStart[k] + 1;
        }

        // pairSum[k] = blockSize[k] + blockSize[k+1], gain from activating adjacent blocks
        int N = m - 1; //This many pair sum will be there in pairSum
        int[] pairSum = new int[N];
        for (int k = 0; k < N; k++) {
            pairSum[k] = blockSize[k] + blockSize[k + 1];
        }

        int[] st = constructST(pairSum, N);

        List<Integer> result = new ArrayList<>();
        for (int[] q : queries) { // O(q * log n)
            int l = q[0];
            int r = q[1];
            // first block reaching into the window from the left
            int low = lowerBound(blockEnd, m, l); // log
            // last block reaching into the window from the right
            int high = upperBound(blockStart, m, r) - 1; // log

            int maxPairSum = 0;
            if (low < high) { // need at least two blocks in the window
                int firstLen = blockEnd[low] - Math.max(blockStart[low], l) + 1;
                int lastLen = Math.min(blockEnd[high], r) - blockStart[high] + 1;

                if (high - low == 1) { // exactly two blocks only
                    maxPairSum = firstLen + lastLen;
                } else {
                    int pair1 = firstLen + blockSize[low + 1];
                    int pair2 = blockSize[high - 1] + lastLen;
                    int rmqMaxPairSum = (low + 1 <= high - 2) ? RMQ(st, N, low + 1, high - 2) : 0;
                    maxPairSum = Math.max(pair1, Math.max(pair2, rmqMaxPairSum));
                }
            }
            result.add(maxPairSum + activeCount);
        }

        return result;
    }
}
```

## [3499. Maximize Active Section with Trade I](https://leetcode.com/problems/maximize-active-section-with-trade-i/) · Medium

String · Enumeration

```java
class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int n = s.length();
        // existing count of 1s
        int activeCount = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') activeCount++;
        }
        List<Integer> inactiveBlocks = new ArrayList<>();
        int i = 0;
        while (i < n) {
            if (s.charAt(i) == '0') {
                int start = i;
                while (i < n && s.charAt(i) == '0')
                    i++;
                inactiveBlocks.add(i - start);
            } else {
                i++;
            }
        }

        int maxPairSum = 0;
        // max(inactiveBlocks[i] + inactiveBlocks[i-1])
        for (int j = 1; j < inactiveBlocks.size(); j++) {
            maxPairSum = Math.max(maxPairSum, inactiveBlocks.get(j) + inactiveBlocks.get(j - 1));
        }

        return maxPairSum + activeCount;
    }
}
```

## [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) · Medium

Linked List · Two Pointers

```java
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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count = 0;
        ListNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        if (count == n) return head.next;
        int move = count - n - 1;
        temp = head;
        for (int i = 0; i < move; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;

    }
}
```

## [876. Middle of the Linked List](https://leetcode.com/problems/middle-of-the-linked-list/) · Easy

Linked List · Two Pointers

```java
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
    public ListNode middleNode(ListNode head) {

        int count = 0;
        ListNode temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        int a = count / 2;

        temp = head;

        for (int i = 0; i < a; i++) {
            temp = temp.next;
        }

        return temp;
    }
}
```

## [206. Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) · Easy

Linked List · Recursion

```java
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
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
```

## [1669. Merge In Between Linked Lists](https://leetcode.com/problems/merge-in-between-linked-lists/) · Medium

Linked List

```java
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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode prev = list1;
        for (int i = 0; i < a - 1; i++) {
            prev = prev.next;
        }

        ListNode next = prev;
        for (int i = 0; i < b - a + 2; i++) {
            next = next.next;
        }
        prev.next = list2;
        while (list2.next != null) {
            list2 = list2.next;
        }
        list2.next = next;
        return list1;
    }
}
```

## [24. Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/) · Medium

Linked List · Recursion

```java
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
    public ListNode swapPairs(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode nextNode = head.next;
        head.next = swapPairs(head.next.next);
        nextNode.next = head;

        return nextNode;
    }
}
```

## [1260. Shift 2D Grid](https://leetcode.com/problems/shift-2d-grid/) · Easy

Array · Matrix · Simulation

```java
// class Solution {
//     public List<List<Integer>> shiftGrid(int[][] grid, int k) {
//         int a = grid.length;
//         int b = grid[0].length;
//         int c = a * b;
//         k = k % c;
//         List<List<Integer>> ans = new ArrayList<>();
//         int[][] newGrid = new int[a][b];

//         for (int i = 0; i < a; i++) {
//             for (int j = 0; j < b; j++) {
//                 int idx = (i * b + j + k) % (a * b);
//                 int row = idx / b;
//                 int col = idx % b;
//                 newGrid[row][col] = grid[i][j];
//             }
//         }
//         for (int i = 0; i < a; i++) {
//             List<Integer> row = new ArrayList<>();
//             for (int j = 0; j < b; j++) {
//                 row.add(newGrid[i][j]);
//             }
//             ans.add(row);
//         }

//         return ans;
//     }
// }
class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int row = grid.length;
        int col = grid[0].length;
        int n = row * col;

        k = k % n;

        if (k != 0) {
            reverse(grid, col, 0, n - 1);
            reverse(grid, col, 0, k - 1);
            reverse(grid, col, k, n - 1);
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int[] r : grid) {
            List<Integer> rowList = new ArrayList<>();
            for (int val : r) {
                rowList.add(val);
            }
            result.add(rowList);
        }
        return result;
    }

    private void reverse(int[][] grid, int col, int i, int j) {
        while (i < j) {
            int temp = grid[i / col][i % col];
            grid[i / col][i % col] = grid[j / col][j % col];
            grid[j / col][j % col] = temp;
            i++;
            j--;
        }
    }
}
```

## [316. Remove Duplicate Letters](https://leetcode.com/problems/remove-duplicate-letters/) · Medium

String · Stack · Greedy · Monotonic Stack

```java
class Solution {
    public String removeDuplicateLetters(String s) {
         int[] last = new int[26];

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        boolean[] visited = new boolean[26];
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (visited[ch - 'a']) {
                continue;
            }

            while (!st.isEmpty() &&
                   st.peek() > ch &&
                   last[st.peek() - 'a'] > i) {

                visited[st.pop() - 'a'] = false;
            }

            st.push(ch);
            visited[ch - 'a'] = true;
        }

        StringBuilder ans = new StringBuilder();
         for (char ch : st) {
            ans.append(ch);
        }

        return ans.toString();

    }
}
```

## [1081. Smallest Subsequence of Distinct Characters](https://leetcode.com/problems/smallest-subsequence-of-distinct-characters/) · Medium

String · Stack · Greedy · Monotonic Stack

```java
// class Solution {
//     public String smallestSubsequence(String s) {

//         char[] arr = s.toCharArray();
//         Arrays.sort(arr);
//         HashSet<Character> set = new HashSet<>();
//         for (char ch : arr) {
//             set.add(ch);
//         }
//         StringBuilder ans = new StringBuilder();
//         for (char ch : set) {
//             ans.append(ch);
//         }
//         return ans.toString();
//     }
// }
class Solution {
    public String smallestSubsequence(String s) {

        int[] last = new int[26];

        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }

        boolean[] visited = new boolean[26];
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (visited[ch - 'a']) {
                continue;
            }
            while (!st.isEmpty() &&
                   st.peek() > ch &&
                   last[st.peek() - 'a'] > i) {

                visited[st.pop() - 'a'] = false;
            }
            st.push(ch);
            visited[ch - 'a'] = true;
        }
        StringBuilder ans = new StringBuilder();
        for (char ch : st) {
            ans.append(ch);
        }
        return ans.toString();
    }
}
```

## [3866. First Unique Even Element](https://leetcode.com/problems/first-unique-even-element/) · Easy

Array · Hash Table · Counting

```java
class Solution {
    public int firstUniqueEven(int[] nums) {
        HashMap<Integer, Integer> ans = new HashMap<>();
        for (int num : nums) {
            ans.put(num, ans.getOrDefault(num, 0) + 1);
        }
        for (int num : nums) {
            if (num % 2 == 0 && ans.get(num) == 1) {
                return num;
            }
        }

        return -1;
    }
}
```

## [1979. Find Greatest Common Divisor of Array](https://leetcode.com/problems/find-greatest-common-divisor-of-array/) · Easy

Array · Math · Number Theory · Euclidean Algorithm · Greatest Common Divisor

```java
class Solution {
    public int findGCD(int[] nums) {
        Arrays.sort(nums);
        int a = nums[0];
        int b = nums[nums.length-1];
        return gcd(a,b);
    }

        static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
        
    
}
```

## [3312. Sorted GCD Pair Queries](https://leetcode.com/problems/sorted-gcd-pair-queries/) · Hard

Array · Hash Table · Math · Binary Search · Combinatorics · Counting · Number Theory · Prefix Sum · Euclidean Algorithm · Greatest Common Divisor

```java
class Solution {
    public int[] gcdValues(int[] nums, long[] queries) {
        int n = nums.length;
        int maxVal = 0;
        for (int num : nums) {
            maxVal = Math.max(maxVal, num);
        }

        int[] divisorFreq = new int[maxVal + 1];
        for (int i = 0; i < n; i++) { // N*sqrt(maxVal)
            int num = nums[i]; // 36
            for (int j = 1; (long) j * j <= num; j++) {
                if (num % j == 0) {
                    divisorFreq[j]++;
                    if (num / j != j) {
                        divisorFreq[num / j]++;
                    }
                }
            }
        }

        long[] pairsWithGcd = new long[maxVal + 1];
        for (int g = maxVal; g >= 1; g--) {
            long count = divisorFreq[g];
            // nC2
            pairsWithGcd[g] = count * (count - 1) / 2;

            // Correction time
            for (int mult = 2 * g; mult <= maxVal; mult += g) {
                pairsWithGcd[g] -= pairsWithGcd[mult];
            }
        }

        long[] prefixCountGcd = new long[maxVal + 1];
        for (int g = 1; g <= maxVal; g++) {
            prefixCountGcd[g] = prefixCountGcd[g - 1] + pairsWithGcd[g];
        }

        int[] result = new int[queries.length];
        for (int q = 0; q < queries.length; q++) { // O(Q * log(maxVal))
            long idx = queries[q];
            int l = 1;
            int r = maxVal;
            int temp = 1;
            while (l <= r) {
                int mid_gcd = l + (r - l) / 2;

                if (prefixCountGcd[mid_gcd] > idx) {
                    temp = mid_gcd;
                    r = mid_gcd - 1;
                } else {
                    l = mid_gcd + 1;
                }
            }

            result[q] = temp;
        }
        return result;
    }
}
```

## [3867. Sum of GCD of Formed Pairs](https://leetcode.com/problems/sum-of-gcd-of-formed-pairs/) · Medium

Array · Math · Two Pointers · Sorting · Simulation · Number Theory

```java
class Solution {
    public long gcdSum(int[] nums) {
        int n = nums.length;
        int[] prefixGcd = new int[n];

        int mx = 0;
        for (int i = 0; i < n; i++) {
            mx = Math.max(mx, nums[i]);
            prefixGcd[i] = gcd(nums[i], mx);
        }

        Arrays.sort(prefixGcd);

        long sum = 0;
        int l = 0, r = n - 1;

        while (l < r) {
            sum += gcd(prefixGcd[l], prefixGcd[r]);
            l++;
            r--;
        }

        return sum;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
```

## [3658. GCD of Odd and Even Sums](https://leetcode.com/problems/gcd-of-odd-and-even-sums/) · Easy

Math · Number Theory

```java
import java.util.*;

class Solution {
    public int gcdOfOddEvenSums(int n) {
        int sumodd = 0;
        int sumeven = 0;

        ArrayList<Integer> ans1 = new ArrayList<>();
        ArrayList<Integer> ans2 = new ArrayList<>();

        
        for (int i = 1; i <= n; i++) {
            ans1.add(2 * i);       
            ans2.add(2 * i - 1);   
        }
        for (int a : ans1) {
            sumeven += a;
        }
        for (int b : ans2) {
            sumodd += b;
        }

        return gcd(sumeven, sumodd);
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
```

## [3336. Find the Number of Subsequences With Equal GCD](https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/) · Hard

Array · Math · Dynamic Programming · Number Theory · Euclidean Algorithm · Greatest Common Divisor

```java
class Solution {
    int MOD = 1_000_000_007;

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int subsequencePairCount(int[] nums) {
        int n = nums.length;

        int maxEl = -1;
        for (int x : nums)
            maxEl = Math.max(maxEl, x);

        // prev = layer i+1, curr = layer i   (2D instead of 3D)
        int[][] prev = new int[maxEl + 1][maxEl + 1];

        // Base case
        for (int first = maxEl; first >= 0; first--) {
            for (int second = maxEl; second >= 0; second--) {
                boolean bothNonEmpty = (first != 0 && second != 0);
                boolean gcdsMatch    = (first == second);
                prev[first][second] = (bothNonEmpty && gcdsMatch) ? 1 : 0;
            }
        }

        for (int i = n - 1; i >= 0; i--) {
            int[][] curr = new int[maxEl + 1][maxEl + 1];
            for (int first = maxEl; first >= 0; first--) {
                for (int second = maxEl; second >= 0; second--) {

                    // Skip this index entirely
                    int skip  = prev[first][second];

                    // Include this index in seq1
                    int take1 = prev[gcd(first, nums[i])][second];

                    // Include this index in seq2
                    int take2 = prev[first][gcd(second, nums[i])];

                    curr[first][second] = (int)((0L + skip + take1 + take2) % MOD);
                }
            }
            prev = curr;
        }

        return prev[0][0];
    }
}
```

## [844. Backspace String Compare](https://leetcode.com/problems/backspace-string-compare/) · Easy

Two Pointers · String · Stack · Simulation

```java
class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character>st = new Stack<>();
        Stack<Character>at = new Stack<>();
        for(char ch : s.toCharArray()){
            if (ch == '#') {
                if (!st.isEmpty()) {
                    st.pop();
                }
            } else {
                st.push(ch);
            }
        
        }
         for(char c : t.toCharArray()){
            if (c == '#') {
                if (!at.isEmpty()) {
                    at.pop();
                }
            } else {
                at.push(c);
            }
        }
        return st.equals(at);
        
        
    }
}
```

## [1047. Remove All Adjacent Duplicates In String](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/) · Easy

String · Stack

```java
class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (!st.isEmpty() && st.peek() == ch) {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}
```

## [1291. Sequential Digits](https://leetcode.com/problems/sequential-digits/) · Medium

Enumeration

```java
public class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= 8; i++) {
            queue.offer(i);
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int temp = queue.poll();

            if (temp >= low && temp <= high) {
                result.add(temp);
            }

            int lastDigit = temp % 10;
            if (lastDigit + 1 <= 9) {
                queue.offer(temp * 10 + (lastDigit + 1));
            }
        }

        return result;
    }
}

```

## [1331. Rank Transform of an Array](https://leetcode.com/problems/rank-transform-of-an-array/) · Easy

Array · Hash Table · Sorting

```java
class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] temp = arr.clone();
        Arrays.sort(temp);

        HashMap<Integer,Integer> map = new HashMap<>();
        int rank = 1;

        for(int num : temp){
            if(!map.containsKey(num)){
                map.put(num, rank++);
            }
        }

        for(int i=0;i<arr.length;i++){
            arr[i] = map.get(arr[i]);
        }

        return arr;
    }
}
// tle brute force
// class Solution {
//     public int[] arrayRankTransform(int[] arr) {

//         int n = arr.length;
//         int[] rank = new int[n];
//         boolean[] used = new boolean[n];

//         int lowRank = 1;

//         while (true) {

//             Integer minVal = null;

//             // unused elements me minimum value dhoondo
//             for (int i = 0; i < n; i++) {
//                 if (!used[i]) {
//                     if (minVal == null || arr[i] < minVal) {
//                         minVal = arr[i];
//                     }
//                 }
//             }

//             if (minVal == null) break; // sab process ho gaye

//             // minimum value wale sab elements ko same rank do
//             for (int i = 0; i < n; i++) {
//                 if (!used[i] && arr[i] == minVal) {
//                     rank[i] = lowRank;
//                     used[i] = true;
//                 }
//             }

//             lowRank++;
//         }

//         return rank;
//     }
// }
```

## [2685. Count the Number of Complete Components](https://leetcode.com/problems/count-the-number-of-complete-components/) · Medium

Depth-First Search · Breadth-First Search · Union-Find · Graph Theory

```java
class Solution {
    private void dfs(int i, Map<Integer, List<Integer>> adj, boolean[] visited, int[] info) {
        visited[i] = true;
        info[0]++;
        info[1] += adj.getOrDefault(i, new ArrayList<>()).size();
        
        for (int ngbr : adj.getOrDefault(i, new ArrayList<>())) {
            if (!visited[ngbr]) {
                dfs(ngbr, adj, visited, info);
            }
        }
    }
    
    public int countCompleteComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        int result = 0;
        
        for (int[] edge : edges) {
            adj.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }
        
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            
            int[] info = new int[2];
            dfs(i, adj, visited, info);
            
            if (info[0] * (info[0] - 1) == info[1]) {
                result++;
            }
        }
        
        return result;
    }
}
```

## [3534. Path Existence Queries in a Graph II](https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/) · Hard

Array · Two Pointers · Binary Search · Dynamic Programming · Greedy · Bit Manipulation · Graph Theory · Sorting

```java
class Solution {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {

        // Pair each value with its original index so we can recover positions after sorting
        int sorted[][] = new int[n][2];

        for(int i=0; i<n; i++) {
            sorted[i][0] = nums[i];
            sorted[i][1] = i;
        }

        Arrays.sort(sorted, (a,b)->Integer.compare(a[0], b[0]));

        // Map each original index to its rank in the sorted order
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++) {
            map.put(sorted[i][1], i);
        }

        // LOG = number of binary-lifting levels needed to cover n nodes
        int LOG = 1;
        while ((1 << LOG) < n) LOG++;
        int up[][] = new int[n][LOG];

        // up[i][0] = farthest sorted index reachable in one hop from i
        int r = 0;
        for (int l = 0; l < n; l++) {
            if (r < l) r = l;                        // window can't start behind l
            while (r + 1 < n && sorted[r + 1][0] - sorted[l][0] <= maxDiff) r++;
            up[l][0] = r;                            // r is now as far right as l can reach
        }

        // Binary lifting table: up[ind][j] = node reached after 2^j hops from ind
        for (int j = 1; j < LOG; j++) {
            for (int ind = 0; ind < n; ind++) {
                up[ind][j] = up[up[ind][j - 1]][j - 1];
            }
        }


        int ans[] = new int[queries.length];
        for(int ind=0; ind<queries.length; ind++) {
            int src = map.get(queries[ind][0]);
            int dest = map.get(queries[ind][1]);

            if(src > dest) {
                int temp = src;
                src = dest;
                dest = temp; // we want to travel from left to right
            }

            if(src==dest) {
                ans[ind] = 0; // same node - no hops needed
                continue;
            }

            int curr = src;
            int hops = 0;
            // Greedily take the largest jump that still lands strictly before `dest`
            for (int j = LOG - 1; j >= 0; j--) {
                if (up[curr][j] < dest) {
                    curr = up[curr][j];
                    hops += (1<<j);
                }
            }

            // One more hop from curr should cover `dest`; otherwise it's unreachable
            if (up[curr][0] >= dest) {
                ans[ind] = hops + 1;
            } else {
                ans[ind] = -1; // `dest` is unreachable from `src`
            }
        }

        return ans;

    }
}
```

## [3532. Path Existence Queries in a Graph I](https://leetcode.com/problems/path-existence-queries-in-a-graph-i/) · Medium

Array · Hash Table · Binary Search · Union-Find · Graph Theory

```java
// class Solution {
//     public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {

//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
//         for(int i = 0; i < n; i++){
//             adj.add(new ArrayList<>());
//         }
//         for(int i = 0; i < n; i++){
//             for(int j = i + 1; j < n; j++){
//                 if(Math.abs(nums[i] - nums[j]) <= maxDiff){
//                     adj.get(i).add(j);
//                     adj.get(j).add(i);
//                 }
//             }
//         }
//         boolean ans[] = new boolean[queries.length];
//         for(int i = 0; i <queries.length ; i++){
//             int start = queries[i][0];
//             int end = queries[i][1];
//             boolean visited[] = new boolean[n];
//             dfs(start, adj, visited);
//             ans[i] = visited[end];
//         }
//         return ans;
//     }
//     void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean visited[]){
//         visited[node] = true;
//         for(int neighbour : adj.get(node)){

//             if(!visited[neighbour]){

//                 dfs(neighbour, adj, visited);

//             }
//         }
//     }
// }

class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[] component = new int[n];
        int compId = 0;
        component[0] = compId;
        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] > maxDiff) {
                compId++;
            }
            component[i] = compId;
        }

        boolean[] result = new boolean[queries.length];
        for (int j = 0; j < queries.length; j++) {
            result[j] = (component[queries[j][0]] == component[queries[j][1]]);
        }
        return result;
    }
}
```

## [3756. Concatenate Non-Zero Digits and Multiply by Sum II](https://leetcode.com/problems/concatenate-non-zero-digits-and-multiply-by-sum-ii/) · Medium

Math · String · Prefix Sum

```java
// class Solution {
//     public int[] sumAndMultiply(String s, int[][] queries) {
//         int MOD = 1000000007;
//         int[] result = new int[queries.length];
//         for(int i = 0; i < queries.length; i++) {
//             int left = queries[i][0];
//             int right = queries[i][1];
//             long sum = 0;
//             long x = 0;
//             for(int j = left; j <= right; j++) {
//                 int digit = s.charAt(j) - '0';
//                 if(digit != 0) {
//                     sum += digit;
//                     x = (x * 10 + digit) % MOD;
//                 }
//             }
//             result[i] = (int)((sum * x) % MOD);
//         }
//         return result;
//     }
// }

class Solution {
    int mod = 1_000_000_007;

    public int[] sumAndMultiply(String s, int[][] queries) {
        int n = s.length();

        // Time: O(n + q), Space: O(n + q)
        long[] presum = new long[n + 1]; // presum[i]  = prefix digit sum up to index i (exclusive)
        long[] conval = new long[n + 1]; // conval[i]  = concatenated numeric value of non-zero digits up to i
        int[]  count  = new int[n + 1];  // count[i]   = number of non-zero digits up to index i
        long[] pow10  = new long[n + 1]; // pow10[i]   = 10^i % mod

        for (int i = 1; i <= n; i++) {
            int num = s.charAt(i - 1) - '0';

            presum[i] = (presum[i - 1] + num) % mod;

            if (num == 0) {
                // Zero digits don't contribute to the concatenated value
                conval[i] = conval[i - 1];
                count[i]  = count[i - 1];
            } else {
                conval[i] = (conval[i - 1] * 10 + num) % mod;
                count[i]  = count[i - 1] + 1;
            }
        }

        pow10[0] = 1;
        for (int i = 1; i <= n; i++) {
            pow10[i] = (pow10[i - 1] * 10) % mod;
        }

        int[] ans = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int left = queries[i][0], right = queries[i][1];

            // Sum of digits in [left, right]
            long sum = (presum[right + 1] - presum[left] + mod) % mod;

            // Extract concatenated value of non-zero digits in [left, right]
            // by stripping the left prefix from the right prefix:
            // range = conval[right+1] - conval[left] * 10^(non-zero digit count in range)
            long leftpart = conval[left];
            long rightpart = conval[right + 1];
            int  diff      = count[right + 1] - count[left]; // non-zero digit count in range
            long power     = pow10[diff];
            long range     = (rightpart - (leftpart * power) % mod + mod) % mod;

            ans[i] = (int) (range * sum % mod);
        }

        return ans;
    }
}
```

## [26. Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) · Easy

Array · Two Pointers

```java
// class Solution {
//     public int removeDuplicates(int[] nums) {
//         if (nums.length == 0) return 0;
        
//         int i = 0;
//         for (int j = 1; j < nums.length; j++) {
//             if (nums[j] != nums[i]) {
//                 i++;
//                 nums[i] = nums[j];
//             }
//         }
//         return i + 1;
//     }
// }
class Solution{
    public int removeDuplicates(int[] nums){
        HashMap<Integer,Integer> ans =new HashMap<>();
        int a =0;
        for(int i= 0;i<nums.length;i++){
            if(!ans.containsKey(nums[i])){
                ans.put(nums[i],1);
                nums[a]=nums[i];
                a++;
            }
        }
        return a;
    }
}
```

## [3754. Concatenate Non-Zero Digits and Multiply by Sum I](https://leetcode.com/problems/concatenate-non-zero-digits-and-multiply-by-sum-i/) · Easy

Math

```java
class Solution {
    public long sumAndMultiply(int n) {

        long sum = 0;
        long ans = 0;
        long place = 1;

        while (n > 0) {
            long digit = n % 10;

            if (digit != 0) {
                ans = digit * place + ans;
                place *= 10;
            }

            n /= 10;
        }

        long temp = ans;  

        while (temp != 0) {
            long digit = temp % 10;
            sum += digit;
            temp /= 10;
        }

        return ans * sum;
    }
}
```

## [1288. Remove Covered Intervals](https://leetcode.com/problems/remove-covered-intervals/) · Medium

Array · Sorting

```java
class Solution {
    public int removeCoveredIntervals(int[][] intervals) {

        Arrays.sort(intervals, (a,b) -> { if(a[0] == b[0]) { 
            return b[1] - a[1];
            }
            return a[0] - b[0];
        });

        int count = 0;
        int maxEnd = 0;

        for(int[] interval : intervals) {

            int end = interval[1];

            if(end > maxEnd) {
                count++;
                maxEnd = end;
            }
        }

        return count;
    }
}
```

## [1301. Number of Paths with Max Score](https://leetcode.com/problems/number-of-paths-with-max-score/) · Hard

Array · Dynamic Programming · Matrix

```java
class Solution {
    int n;
    int MOD = 1_000_000_007;

    private int getIntFromChar(char ch) {
        return ch != 'S' ? ch - '0' : 0;
    }

    private boolean isValid(int i, int j, List<String> board) {
        return i >= 0 && i < n && j >= 0 && j < n && board.get(i).charAt(j) != 'X';
    }

    public int[] pathsWithMaxScore(List<String> board) {
        n = board.size();

        int[][] tScore = new int[n][n];
        int[][] tPaths = new int[n][n];

        tScore[0][0] = 0;
        tPaths[0][0] = 1;

        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < n; ++j) {
                char ch = board.get(i).charAt(j);

                if (ch == 'E') continue;
                if (ch == 'X') continue;

                int upScore = 0,   upPaths = 0;
                int leftScore = 0, leftPaths = 0;
                int diagScore = 0, diagPaths = 0;

                if (isValid(i - 1, j, board)) {              // move up
                    upScore = tScore[i - 1][j];
                    upPaths = tPaths[i - 1][j];
                    if (upPaths > 0)
                        upScore += getIntFromChar(ch);
                }
                if (isValid(i, j - 1, board)) {              // move left
                    leftScore = tScore[i][j - 1];
                    leftPaths = tPaths[i][j - 1];
                    if (leftPaths > 0)
                        leftScore += getIntFromChar(ch);
                }
                if (isValid(i - 1, j - 1, board)) {          // move up-left
                    diagScore = tScore[i - 1][j - 1];
                    diagPaths = tPaths[i - 1][j - 1];
                    if (diagPaths > 0)
                        diagScore += getIntFromChar(ch);
                }

                int bestScore, bestPaths;
                if (upScore == leftScore && leftScore == diagScore) {
                    bestScore = upScore;
                    bestPaths = upPaths + leftPaths + diagPaths;
                } else if (upScore == leftScore) {
                    bestScore = upScore;
                    bestPaths = upPaths + leftPaths;
                    if (diagScore > bestScore || (diagScore == bestScore && diagPaths > bestPaths)) {
                        bestScore = diagScore; bestPaths = diagPaths;
                    }
                } else if (leftScore == diagScore) {
                    bestScore = leftScore;
                    bestPaths = leftPaths + diagPaths;
                    if (upScore > bestScore || (upScore == bestScore && upPaths > bestPaths)) {
                        bestScore = upScore; bestPaths = upPaths;
                    }
                } else {
                    bestScore = upScore; bestPaths = upPaths;
                    if (leftScore > bestScore || (leftScore == bestScore && leftPaths > bestPaths)) {
                        bestScore = leftScore; bestPaths = leftPaths;
                    }
                    if (diagScore > bestScore || (diagScore == bestScore && diagPaths > bestPaths)) {
                        bestScore = diagScore; bestPaths = diagPaths;
                    }
                }

                tScore[i][j] = bestScore;
                tPaths[i][j] = (int)(((long) bestPaths) % MOD);
            }
        }

        return new int[]{tScore[n - 1][n - 1], tPaths[n - 1][n - 1]};
    }
}
```

## [3985. Palindromic Subarray Sum](https://leetcode.com/problems/palindromic-subarray-sum/) · Hard

Array · Binary Search · Hash Function · Prefix Sum

```java
class Solution {
    public long getSum(int[] nums) {

        int[] nalviretho = nums.clone();

        int n = nums.length;

        long[] prefix = new long[n + 1];
        long ans = 0;
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
            ans = Math.max(ans, nums[i]);
        }

        // d1[i] = radius of odd palindrome
        int[] d1 = new int[n];
        int l = 0, r = -1;
        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 1 : Math.min(d1[l + r - i], r - i + 1);
            while (i - k >= 0 && i + k < n && nums[i - k] == nums[i + k]) {
                k++;
            }
            d1[i] = k;
            if (i + k - 1 > r) {
                l = i - k + 1;
                r = i + k - 1;
            }
        }

        // d2[i] = radius of even palindrome
        int[] d2 = new int[n];
        l = 0;
        r = -1;
        for (int i = 0; i < n; i++) {
            int k = (i > r) ? 0 : Math.min(d2[l + r - i + 1], r - i + 1);
            while (i - k - 1 >= 0 && i + k < n && nums[i - k - 1] == nums[i + k]) {
                k++;
            }
            d2[i] = k;
            if (i + k - 1 > r) {
                l = i - k;
                r = i + k - 1;
            }
        }

        // Check all maximal odd palindromes
        for (int i = 0; i < n; i++) {
            int rad = d1[i];
            int left = i - rad + 1;
            int right = i + rad - 1;
            ans = Math.max(ans, prefix[right + 1] - prefix[left]);
        }

        // Check all maximal even palindromes
        for (int i = 0; i < n; i++) {
            int rad = d2[i];
            if (rad == 0) continue;
            int left = i - rad;
            int right = i + rad - 1;
            ans = Math.max(ans, prefix[right + 1] - prefix[left]);
        }

        return ans;
        
    }
}
```

## [3984. Divisible Game](https://leetcode.com/problems/divisible-game/) · Medium

Array · Math · Dynamic Programming · Enumeration · Number Theory

```java
class Solution {
    static final int MOD = 1_000_000_007;
    public int divisibleGame(int[] nums) {
         int[] ravontelix = nums.clone();

        HashSet<Integer> candidates = new HashSet<>();
        candidates.add(2);

        // Collect all possible divisors (>1)
        for (int x : nums) {
            for (int d = 2; d * d <= x; d++) {
                if (x % d == 0) {
                    candidates.add(d);
                    candidates.add(x / d);
                }
            }
            if (x > 1) candidates.add(x);
        }

        long bestDiff = Long.MIN_VALUE;
        int bestK = Integer.MAX_VALUE;

        for (int k : candidates) {
            long cur = 0;
            long best = Long.MIN_VALUE;

            // Kadane's algorithm
            for (int x : nums) {
                long val = (x % k == 0) ? x : -1L * x;
                if (cur < 0) cur = val;
                else cur += val;
                best = Math.max(best, cur);
            }

            if (best > bestDiff || (best == bestDiff && k < bestK)) {
                bestDiff = best;
                bestK = k;
            }
        }

        long ans = (bestDiff % MOD) * bestK % MOD;
        ans = (ans + MOD) % MOD;
        return (int) ans;
        
    }
}
```

## [3983. Subsequence After One Replacement](https://leetcode.com/problems/subsequence-after-one-replacement/) · Medium

Two Pointers · String

```java

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();

        // Required by the problem statement
        String[] melvoritha = {s, t};

        int[] left = new int[n];
        int[] right = new int[n];

        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) j++;
            left[i] = (j == m) ? -1 : j++;
        }

        if (left[n - 1] != -1) return true;

        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) j--;
            right[i] = j;
            if (j >= 0) j--;
        }

        for (int i = 0; i < n; i++) {
            int L = (i == 0) ? -1 : left[i - 1];
            int R = (i == n - 1) ? m : right[i + 1];

            if ((i == 0 || L != -1) && (i == n - 1 || R != -1) && L + 1 < R) {
                return true;
            }
        }

        return false;
    }
}
```

## [3982. Sum of Integers with Maximum Digit Range](https://leetcode.com/problems/sum-of-integers-with-maximum-digit-range/) · Easy

Array · Math

```java
class Solution {
    public int maxDigitRange(int[] nums) {
        int maxrange =0;
        int sum=0;
        for(int n: nums){
            int range = findrange(n);
            maxrange = Math.max(maxrange,range);
        }
        for(int n : nums){
            if(findrange(n)==maxrange){
                sum=sum+n;
            }
        }
        return sum;
    }
    public int findrange(int n){
        int max = 0;
        int min = 9;
        while(n>0){
            int digit = n%10;
            max = Math.max(max,digit);
            min = Math.min(min,digit);
            n = n/10;
        }
        return max - min ;
    }
}
```

## [3978. Unique Middle Element](https://leetcode.com/problems/unique-middle-element/) · Easy

Array · Counting

```java
class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int n = nums.length;
        int mid = n/2;
        int count =0;
        for(int i =0;i<n;i++){
            if(nums[mid]==nums[i]){
                count++;

            }
        }
        if(count==1) return true;
        return false;
    }
}
```

## [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) · Medium

Array · Binary Search

```java
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            if(nums[left] == target && nums[right] == target){
                return new int[]{left, right};
            }
            if(nums[left] != target) left++;
            if(nums[right] != target) right--;
        }
        return new int[]{-1,-1};
    }
}
```

## [2492. Minimum Score of a Path Between Two Cities](https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/) · Medium

Depth-First Search · Breadth-First Search · Union-Find · Graph Theory

```java
// class Solution {
//     public int minScore(int n, int[][] roads) {
//         int min = Integer.MAX_VALUE;

//         for(int i = 0; i < roads.length; i++){
//             min = Math.min(min, roads[i][2]);
//         }
//         return min;

        
//     }
// }

class Solution {
    public int minScore(int n, int[][] roads) {
        int min = Integer.MAX_VALUE;
        ArrayList<int[]>[] graph = new ArrayList[n + 1];
        for(int i = 0; i <= n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int i = 0; i < roads.length; i++){
            graph[roads[i][0]].add(new int[]{roads[i][1], roads[i][2]});
            graph[roads[i][1]].add(new int[]{roads[i][0], roads[i][2]});
        }
        boolean[] visited = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        visited[1] = true;
        while(!q.isEmpty()){
            int city = q.poll();
            for(int[] arr : graph[city]){
                min = Math.min(min, arr[1]);
                if(!visited[arr[0]]){
                    visited[arr[0]] = true;
                    q.add(arr[0]);
                }
            }
        }

        return min;
    }
}
```

## [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) · Medium

Array · Math · Divide and Conquer · Geometry · Sorting · Heap (Priority Queue) · Quickselect · K-D Tree

```java
class Solution {
    public int[][] kClosest(int[][] points, int k) {

        ArrayList<double[]> result = new ArrayList<>();
        for (int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];
            double distance = Math.sqrt(x * x + y * y);
            result.add(new double[]{distance, i});
        }
        Collections.sort(result, (a, b) -> Double.compare(a[0], b[0]));
        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            int index = (int) result.get(i)[1];
            ans[i] = points[index];
        }

        return ans;
    }
}
```

## [3620. Network Recovery Pathways](https://leetcode.com/problems/network-recovery-pathways/) · Hard

Array · Binary Search · Dynamic Programming · Graph Theory · Topological Sort · Heap (Priority Queue) · Shortest Path

```java
class Solution {

    private boolean check(int mid, int n, long k, Map<Integer, List<int[]>> adj) {
        long[] result = new long[n];
        Arrays.fill(result, Long.MAX_VALUE);

        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

        result[0] = 0;
        pq.offer(new long[] {0, 0});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d     = top[0];
            int  node  = (int) top[1];

            if (d > k)
                return false;

            if (node == n - 1)
                return true;

            if (d > result[node])
                continue;

            for (int[] vec : adj.getOrDefault(node, Collections.emptyList())) {
                int adjNode = vec[0];
                int edgeCost    = vec[1];

                if (edgeCost < mid) //because I want the score to be mid
                    continue;

                if (d + edgeCost < result[adjNode]) {
                    result[adjNode] = d + edgeCost;
                    pq.offer(new long[] {d + edgeCost, adjNode});
                }
            }
        }
        return false;
    }

    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        Map<Integer, List<int[]>> adj = new HashMap<>();

        int l = Integer.MAX_VALUE, r = 0;

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            if (!online[u] || !online[v])
                continue;  

            adj.computeIfAbsent(u, x -> new ArrayList<>()).add(new int[] {v, w});
            l = Math.min(l, w);
            r = Math.max(r, w);
        }

        int answer = -1;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (check(mid, n, k, adj)) {
                answer = mid;
                l = mid + 1; 
            } else {
                r = mid - 1;
            }
        }

        return answer;
    }
}
```

## [904. Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/) · Medium

Array · Hash Table · Sliding Window

```java
class Solution {
    public int totalFruit(int[] fruits) {

        HashMap<Integer, Integer> ans = new HashMap<>();

        int left = 0;
        int max = 0;

        for (int i = 0; i < fruits.length; i++) {

            ans.put(fruits[i], ans.getOrDefault(fruits[i], 0) + 1);

            while (ans.size() > 2) {

                ans.put(fruits[left], ans.get(fruits[left]) - 1);

                if (ans.get(fruits[left]) == 0) {
                    ans.remove(fruits[left]);
                }
                left++;
            }

            max = Math.max(max, i - left + 1);
        }

        return max;
    }
}
```

## [3286. Find a Safe Walk Through a Grid](https://leetcode.com/problems/find-a-safe-walk-through-a-grid/) · Medium

Array · Breadth-First Search · Graph Theory · Heap (Priority Queue) · Matrix · Shortest Path

```java
class Solution {
    int[][] directions = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size(), n = grid.get(0).size();

        int[][] result = new int[m][n];
        for (int[] row : result) Arrays.fill(row, Integer.MAX_VALUE);

        Deque<int[]> dq = new ArrayDeque<>();
        result[0][0] = grid.get(0).get(0); //source {0, 0}
        dq.offerFirst(new int[]{0, 0});

        while (!dq.isEmpty()) {
            int[] cell = dq.pollFirst();
            int r = cell[0], c = cell[1];

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if (nr < 0 || nr >= m || nc < 0 || nc >= n) continue;

                if (result[r][c] + grid.get(nr).get(nc) < result[nr][nc]) {
                    result[nr][nc] = result[r][c] + grid.get(nr).get(nc);
                    if (grid.get(nr).get(nc) == 0)
                        dq.offerFirst(new int[]{nr, nc});
                    else
                        dq.offerLast(new int[]{nr, nc});
                }
            }
        }

        return health - result[m-1][n-1] >= 1;
    }
}
```

## [2812. Find the Safest Path in a Grid](https://leetcode.com/problems/find-the-safest-path-in-a-grid/) · Medium

Array · Binary Search · Breadth-First Search · Union-Find · Heap (Priority Queue) · Matrix

```java
class Solution {
    int n;
    int[][] directions = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};

    boolean check(int[][] distNearestThief, int sf) {
        Queue<int[]> que = new LinkedList<>();
        boolean[][] visited = new boolean[n][n];

        que.add(new int[]{0, 0});
        visited[0][0] = true;

        if(distNearestThief[0][0] < sf)
            return false;

        while(!que.isEmpty()) {
            int[] curr = que.poll();
            int curr_i = curr[0];
            int curr_j = curr[1];

            if(curr_i == n-1 && curr_j == n-1) {
                return true;
            }

            for(int[] dir : directions) {
                int new_i = curr_i + dir[0];
                int new_j = curr_j + dir[1];

                if(new_i >= 0 && new_i < n && new_j >= 0 && new_j < n && !visited[new_i][new_j]) {
                    if(distNearestThief[new_i][new_j] < sf) {
                        continue; //reject this cell
                    }
                    que.add(new int[]{new_i, new_j});
                    visited[new_i][new_j] = true;
                }
            }
        }

        return false;
    }

    int maximumSafenessFactor(List<List<Integer>> grid) {
        n = grid.size();

        // Step-1 Precalculation of distNearestThief - for each cell
        int[][] distNearestThief = new int[n][n];
        Queue<int[]> que = new LinkedList<>();
        boolean[][] visited = new boolean[n][n];

        // Push all cells in queue where thieves are present
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(grid.get(i).get(j) == 1) {
                    que.add(new int[]{i, j});
                    visited[i][j] = true;
                }
            }
        }

        int level = 0;
        while(!que.isEmpty()) {
            int size = que.size();
            while(size-- > 0) {
                int[] curr = que.poll();
                int curr_i = curr[0];
                int curr_j = curr[1];

                distNearestThief[curr_i][curr_j] = level;

                for(int[] dir : directions) {
                    int new_i = curr_i + dir[0];
                    int new_j = curr_j + dir[1];

                    if(new_i < 0 || new_i >= n || new_j < 0 || new_j >= n || visited[new_i][new_j]) {
                        continue;
                    }

                    que.add(new int[]{new_i, new_j});
                    visited[new_i][new_j] = true;
                }
            }
            level++;
        }

        // Step-2 Apply binary search on SF
        int l = 0;
        int r = 400;
        int result = 0;

        while(l <= r) {
            int mid_sf = l + (r - l) / 2;

            if(check(distNearestThief, mid_sf)) {
                result = mid_sf;
                l = mid_sf + 1;
            } else {
                r = mid_sf - 1;
            }
        }

        return result;
    }
}
```

## [1358. Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/) · Medium

Hash Table · String · Sliding Window

```java
//tle
// class Solution {
//     public int numberOfSubstrings(String s) {
//         int count = 0;

//         for (int i = 0; i < s.length(); i++) {

//             int a = 0;
//             int b = 0;
//             int c = 0;

//             for (int j = i; j < s.length(); j++) {

//                 if (s.charAt(j) == 'a') {
//                     a++;
//                 } else if (s.charAt(j) == 'b') {
//                     b++;
//                 } else if (s.charAt(j) == 'c') {
//                     c++;
//                 }

//                 if (a != 0 && b != 0 && c != 0) {
//                     count++;
//                 }
//             }
//         }

//         return count;
//     }
// }
class Solution {
    public int numberOfSubstrings(String s) {
        int[] freq = new int[3];
        int left = 0;
        int count = 0;

        for (int right = 0; right < s.length(); right++) {

            freq[s.charAt(right) - 'a']++;

            while (freq[0] > 0 && freq[1] > 0 && freq[2] > 0) {

                count += s.length() - right;

                freq[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return count;
    }
}
```

## [745. Prefix and Suffix Search](https://leetcode.com/problems/prefix-and-suffix-search/) · Hard

Array · Hash Table · String · Design · Trie

```java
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
```

## [1967. Number of Strings That Appear as Substrings in Word](https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/) · Easy

Array · String

```java
class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int count=0;
        
        for(String p : patterns){
            if(word.contains(p))
            count++;
        }
        return count;
    }
}
```

## [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) · Medium

Array · Matrix · Simulation

```java
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        if(matrix.length == 0)
            return new ArrayList<>();
        int m = matrix.length;
        int n = matrix[0].length;
       ArrayList<Integer> ans = new ArrayList<>();
        int top   = 0;
        int down  = m-1;
        int left  = 0;
        int right = n-1;
        int dir = 0;
        /* dir=0
        //0   -> left  to right
        //1   -> top   to down
        //2   -> right to left
        //3   -> down  to top
        */
        while(top <= down && left <= right) {
            //left to right
            if(dir == 0) {
                for(int i = left; i<=right; i++) {
                   ans.add(matrix[top][i]);
                }
                top++;
            }
            
            //top to down
            if(dir == 1) {
                for(int i = top; i<=down; i++) {
                    ans.add(matrix[i][right]);
                }
                right--;
            }
            
            //right to left
            if(dir == 2) {
                for(int i = right; i>=left; i--) {
                   ans.add(matrix[down][i]);
                }
                down--;
            }
            
            //down to top
            if(dir == 3) {
                for(int i = down; i>=top; i--) {
                    ans.add(matrix[i][left]);
                }
                left++;
            }
            
            dir = (dir+1)%4;
        }
        return ans;
    }
}
```

## [1846. Maximum Element After Decreasing and Rearranging](https://leetcode.com/problems/maximum-element-after-decreasing-and-rearranging/) · Medium

Array · Greedy · Sorting

```java
// with new array Time: O(n log n), Space: O(n)
class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int[] newarr = new int[n];
        newarr[0]=1;
       
       for(int i =1;i<n;i++){
        newarr[i]= Math.min(arr[i],newarr[i-1]+1);
       }
        return newarr[n-1];
    }
}

// without  new array Time: O(n log n), Space: O(1)
// class Solution {
//     public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
//         Arrays.sort(arr);
//         int n = arr.length;
//         for(int i =1;i<n;i++){
//             arr[i]= Math.min(arr[i],arr[i-1]+1);
//         }
//         return arr[n-1];
//     }
// }

```

## [2501. Longest Square Streak in an Array](https://leetcode.com/problems/longest-square-streak-in-an-array/) · Medium

Array · Hash Table · Binary Search · Dynamic Programming · Sorting

```java
class Solution {
    public int longestSquareStreak(int[] nums) {

        HashSet<Long> hs = new HashSet<>();
        for (int num : nums) {
            hs.add((long)num);
        }

        int ans = 1;
        for (int num : nums) {

            long curr = num;
            int len = 1;

            while (hs.contains(curr * curr)) {
                curr = curr * curr;
                len++;
            }

            ans = Math.max(ans, len);
        }

        if (ans >= 2) return ans;
        return -1;
    }
}
```

## [3020. Find the Maximum Number of Elements in Subset](https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/) · Medium

Array · Hash Table · Enumeration

```java
import java.util.*;

class Solution {
    public int maximumLength(int[] nums) {

        // Step 1: Store frequency of every number
        HashMap<Integer, Integer> freq = new HashMap<>();
        int ones = 0;

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
            if (num == 1) ones++;
        } 

        // Step 2: Handle 1 separately
        int ans = (ones % 2 == 0) ? ones - 1 : ones;

        // No need to process 1 again
        freq.remove(1);

        // Step 3: Try every number as the starting value
        for (int start : freq.keySet()) {

            int curr = start;
            int len = 0;

            while (freq.containsKey(curr)) {

                // Intermediate elements need at least 2 copies
                if (freq.get(curr) >= 2) {
                    len += 2;
                } else {
                    // Center element
                    len++;
                    break;
                }

                curr = curr * curr;
            }

            // Length should be odd
            if (len % 2 == 0) len--;
            ans = Math.max(ans, len);
        }

        return ans;
    }
}
```

## [3739. Count Subarrays With Majority Element II](https://leetcode.com/problems/count-subarrays-with-majority-element-ii/) · Hard

Array · Hash Table · Divide and Conquer · Segment Tree · Merge Sort · Prefix Sum

```java
class Solution {
    public long countMajoritySubarrays(int[] nums, int target) {
        Map<Integer, Integer> mp = new HashMap<>();   // mp[cumSum] = frequency of how many times cumSum has occurred

        int currSum = 0;

        mp.put(0, 1); //we have seen cumSum = 0 in the beginning once
        long validLeftPoints = 0;
        long result = 0;
        for (int x : nums) {
            if (x == target) {
                validLeftPoints += mp.getOrDefault(currSum, 0);
                currSum++;
            } else {
                currSum--;
                validLeftPoints -= mp.getOrDefault(currSum, 0);
            }
            mp.merge(currSum, 1, Integer::sum);
            result += validLeftPoints;
        }
        return result;
    }
}
```

## [3737. Count Subarrays With Majority Element I](https://leetcode.com/problems/count-subarrays-with-majority-element-i/) · Medium

Array · Hash Table · Divide and Conquer · Segment Tree · Merge Sort · Counting · Prefix Sum

```java
class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
       int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = i; j < n; j++) {

                if (nums[j] == target) {
                    count++;
                }

                int len = j - i + 1;

                if (count > len / 2) {
                    ans++;
                }
            }
        }

        return ans; 
    }
}
```

## [647. Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) · Medium

Two Pointers · String · Dynamic Programming

```java
class Solution {
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count = count + palindromicSubstring(s, i, i);
            count = count + palindromicSubstring(s, i, i + 1);

        }
        return count;

    }

    private int palindromicSubstring(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }

        return count;
    }

}
```

## [1207. Unique Number of Occurrences](https://leetcode.com/problems/unique-number-of-occurrences/) · Easy

Array · Hash Table

```java
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        HashMap<Integer,Integer> ans = new HashMap<>();
        for(int a : arr){
            ans.put(a, ans.getOrDefault(a, 0) + 1);
        }
        HashSet<Integer> set = new HashSet<>();
        for (int freq : ans.values()) {
            if (!set.add(freq)) return false;
        }
        
        return true;
    
        
    }
}
```

## [3700. Number of ZigZag Arrays II](https://leetcode.com/problems/number-of-zigzag-arrays-ii/) · Hard

Math · Dynamic Programming

```java
class Solution {
    int mod = 1_000_000_007;

    public int zigZagArrays(int n, int l, int r) {
        int m = r - l + 1;

        // Transition matrix T where T[i][j] = 1 if value i can follow value j in a zigzag
        // i.e. i > j (going up) — the down direction is handled by symmetry (*2 at the end)
        // Time: O(m^3 * log n), Space: O(m^2)
        long[][] T = new long[m][m];
        for (int j = 0; j < m; j++) {
            for (int i = m - j; i < m; i++) {
                T[i][j] = 1; // value i is strictly greater than value j
            }
        }

        // T^(n-1) encodes all valid zigzag transitions across n elements
        long[][] powT = matPow(T, n - 1, m);

        // Sum all entries: each (i,j) entry = number of zigzag arrays starting at j ending at i
        long total = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                total = (total + powT[i][j]) % mod;
            }
        }

        // Multiply by 2 to account for both up-first and down-first zigzag sequences
        return (int) (total * 2 % mod);
    }

    // Binary exponentiation for matrices
    long[][] matPow(long[][] base, long e, int m) {
        long[][] res = new long[m][m];
        for (int i = 0; i < m; i++) res[i][i] = 1; // Identity matrix

        while (e > 0) {
            if (e % 2 == 1) res = mul(res, base);
            base = mul(base, base);
            e >>= 1;
        }
        return res;
    }

    // Standard matrix multiplication under mod
    long[][] mul(long[][] A, long[][] B) {
        int m = A.length;
        long[][] C = new long[m][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < m; j++) {
                long sum = 0;
                for (int k = 0; k < m; k++) {
                    sum = (sum + A[i][k] * B[k][j]) % mod;
                }
                C[i][j] = sum;
            }
        }
        return C;
    }
}
```

## [1200. Minimum Absolute Difference](https://leetcode.com/problems/minimum-absolute-difference/) · Easy

Array · Sorting

```java
class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        for(int i =1;i<n;i++){
            min=Math.min(min, arr[i] - arr[i - 1]);
        }
         for(int i = 1; i <n; i++) {
            if(arr[i] - arr[i - 1] == min) {
                ans.add(Arrays.asList(arr[i - 1], arr[i]));
            }
        }


       
        return ans;
    }
}
```

## [1984. Minimum Difference Between Highest and Lowest of K Scores](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/) · Easy

Array · Sliding Window · Sorting

```java
class Solution {
    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) {
            min = Math.min(min, nums[i + k - 1] - nums[i]); 
            //First element  = nums[i]; Last element   = nums[i+k-1]
        }
        return min;

    }
}
```

## [3699. Number of ZigZag Arrays I](https://leetcode.com/problems/number-of-zigzag-arrays-i/) · Hard

Dynamic Programming · Prefix Sum

```java
class Solution {
    public int zigZagArrays(int n, int l, int r) {
        final int MOD = 1_000_000_007;
        int m = r - l + 1; // Total distinct values; index j maps to value j + l

        // Base layer: every single element is both an "up" and "down" start
        long[] up   = new long[m]; // up[j]   = ways ending at value j, expecting next to go down
        long[] down = new long[m]; // down[j] = ways ending at value j, expecting next to go up
        Arrays.fill(up, 1);
        Arrays.fill(down, 1);

        for (int i = 2; i <= n; i++) {
            // Prefix sum of down (left to right): used to fill newUp
            long[] preDown = new long[m + 1]; // preDown[j] = down[0] + ... + down[j-1]
            for (int j = 0; j < m; j++)
                preDown[j + 1] = (preDown[j] + down[j]) % MOD;

            // Suffix sum of up (right to left): used to fill newDown
            long[] sufUp = new long[m + 1]; // sufUp[j] = up[j] + ... + up[m-1]
            for (int j = m - 1; j >= 0; j--)
                sufUp[j] = (sufUp[j + 1] + up[j]) % MOD;

            long[] newUp   = new long[m];
            long[] newDown = new long[m];
            for (int j = 0; j < m; j++) {
                // newUp[j]: came from a down-step, so previous value must be < j
                newUp[j]   = preDown[j];
                // newDown[j]: came from an up-step, so previous value must be > j
                newDown[j] = sufUp[j + 1];
            }

            up = newUp;
            down = newDown;
        }

        // Sum all valid zigzag arrays across all ending values and directions
        long ans = 0;
        for (int j = 0; j < m; j++) ans = (ans + up[j] + down[j]) % MOD;
        return (int) ans;
    }
}
```

## [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) · Medium

Array · Prefix Sum

```java
class Solution {
    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;

        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] ans = new int[n];

        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }

        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            ans[i] = prefix[i] * suffix[i];
        }

        return ans;
    }
}
```

## [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) · Easy

Array · Prefix Sum

```java
class Solution {
    public int pivotIndex(int[] nums) {
        int totalsum = 0;
        for (int num : nums) {
            totalsum = totalsum + num;
        }
        int leftsum = 0;
        int rightsum = 0;
        for (int i = 0; i < nums.length; i++) {
            rightsum = totalsum - leftsum - nums[i];
            if (leftsum == rightsum)
                return i;
            leftsum = leftsum + nums[i];
        }
        return -1;
    }
}
```

## [1189. Maximum Number of Balloons](https://leetcode.com/problems/maximum-number-of-balloons/) · Easy

Hash Table · String · Counting

```java
class Solution {
    public int maxNumberOfBalloons(String text) {

        int b = 0, a = 0, l = 0, o = 0, n = 0;

        for (char ch : text.toCharArray()) {
            if (ch == 'b')
                b++;
            else if (ch == 'a')
                a++;
            else if (ch == 'l')
                l++;
            else if (ch == 'o')
                o++;
            else if (ch == 'n')
                n++;
        }

        l = l / 2;
        o = o / 2;

        int min = b;

        min = Math.min(min, a);
        min = Math.min(min, l);
        min = Math.min(min, o);
        min = Math.min(min, n);

        return min;
    }
}
```

## [128. Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) · Medium

Array · Hash Table · Union-Find

```java
class Solution {
    public int longestConsecutive(int[] nums) {
       HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) { // sequence start
                int current = num;
                int length = 1;

                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest; 
    }
}
```

## [1796. Second Largest Digit in a String](https://leetcode.com/problems/second-largest-digit-in-a-string/) · Easy

Hash Table · String

```java
class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }

        if (set.size() < 2) return -1;

        ArrayList<Integer> list = new ArrayList<>(set);
        Collections.sort(list);

        return list.get(list.size() - 2);
    }
}
```

## [1833. Maximum Ice Cream Bars](https://leetcode.com/problems/maximum-ice-cream-bars/) · Medium

Array · Greedy · Sorting · Counting Sort

```java
class Solution {
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int curr = 0;
        int ans = 0;
        for (int i = 0; i < costs.length; i++) {
            curr = curr + costs[i];
            if (curr <= coins)
                ans++;
            else
                break;

        }
        return ans;
    }
}
```

## [1840. Maximum Building Height](https://leetcode.com/problems/maximum-building-height/) · Hard

Array · Math · Sorting

```java
class Solution {
    public int maxBuilding(int n, int[][] restrictions) {

        List<int[]> list = new ArrayList<>();

        // Building 1 always has height 0
        list.add(new int[]{1, 0});

        for (int[] r : restrictions) {
            list.add(r);
        }

        // Sort by building number
        list.sort((a, b) -> a[0] - b[0]);

        // Add building n if not present
        if (list.get(list.size() - 1)[0] != n) {
            list.add(new int[]{n, n - 1});
        }

        int m = list.size();

        // Left to Right
        for (int i = 1; i < m; i++) {
            int dist = list.get(i)[0] - list.get(i - 1)[0];
            list.get(i)[1] = Math.min(
                list.get(i)[1],
                list.get(i - 1)[1] + dist
            );
        }

        // Right to Left
        for (int i = m - 2; i >= 0; i--) {
            int dist = list.get(i + 1)[0] - list.get(i)[0];
            list.get(i)[1] = Math.min(
                list.get(i)[1],
                list.get(i + 1)[1] + dist
            );
        }

        int ans = 0;

        // Find maximum peak
        for (int i = 1; i < m; i++) {
            int pos1 = list.get(i - 1)[0];
            int pos2 = list.get(i)[0];

            int h1 = list.get(i - 1)[1];
            int h2 = list.get(i)[1];

            int dist = pos2 - pos1;

            ans = Math.max( ans,(h1 + h2 + dist) / 2);
        }

        return ans;
    }
}
```

## [1732. Find the Highest Altitude](https://leetcode.com/problems/find-the-highest-altitude/) · Easy

Array · Prefix Sum

```java
class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int curr = 0;
        int max = 0;
        for(int i = 0;i<n;i++){
            curr = curr + gain[i];
            max = Math.max(max,curr);
           
        }
        return max;
    }
}
```

## [1344. Angle Between Hands of a Clock](https://leetcode.com/problems/angle-between-hands-of-a-clock/) · Medium

Math

```java
class Solution {
    public double angleClock(int hour, int minutes) {
        double hrs = (hour % 12) * 30 + minutes * 0.5  ;
        double min = minutes * 6;
        double angle = Math.abs(hrs - min);
        return Math.min(angle, 360 - angle);
    }
}
```

## [3614. Process String with Special Operations II](https://leetcode.com/problems/process-string-with-special-operations-ii/) · Hard

String · Simulation

```java
class Solution {
    public char processStr(String s, long k) {
        int n = s.length();
        long[] lengths = new long[n]; // Step 1 ke liye
        long len = 0;

        // STEP 1: Forward Pass - Sirf length calculate karo
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                len++;
            } else if (ch == '*') {
                if (len > 0) len--; // Backspace
            } else if (ch == '#') {
                len = len * 2;      // Double ho gaya
            }
            // '%' length ko change nahi karta to ise aise hi chor do
            
            lengths[i] = len;
        }

        // Agar k hamari total length se hi bahar hai
        if (k < 0 || k >= lengths[n - 1]) return '.';

        // STEP 2: Backward Pass - Time Travel karke k ka picha karo
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            
            // ch add hone se pehle length kya thi?
            long prevLen = (i > 0) ? lengths[i - 1] : 0; 

            if (ch == '%') {
                // Reverse ka mirror formula
                k = lengths[i] - 1 - k;
                
            } else if (ch == '#') {
                // Agar k dusre half (copied half) mein hai, 
                // toh use first half mein le aao
                if (k >= prevLen) {
                    k = k - prevLen;
                }
                
            } else if (ch == '*') {
                // Backspace se humare k ko koi farq nahi padta
                continue;
                
            } else if (Character.isLetter(ch)) {
                // Agar hum theek ushi position pe khade hain jahan ye letter append hua tha
                if (k == prevLen) {
                    return ch; // Yahi humara answer hai!
                }
            }
        }

        return '.';
    }
}
```

## [3612. Process String with Special Operations I](https://leetcode.com/problems/process-string-with-special-operations-i/) · Medium

String · Simulation

```java
class Solution {
    public String processStr(String s) {
        StringBuilder ans = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(Character.isLetter(ch)) ans.append(ch);
            else if ( ch == '#')  ans.append(ans.toString());
            else if ( ch == '%') ans.reverse();
            else if ( ch == '*'){
                if (ans.length() > 0) {
                    ans.deleteCharAt(ans.length() - 1);
                }
            }
        }
        return ans.toString();
    }
}
```

## [657. Robot Return to Origin](https://leetcode.com/problems/robot-return-to-origin/) · Easy

String · Simulation

```java
// class Solution {
//     public boolean judgeCircle(String moves) {
//        if (moves.length() % 2 != 0) {
//         return false;
//     }
//     for (int i = 0; i < moves.length(); i += 2) {

//         char first = moves.charAt(i);
//         char second = moves.charAt(i + 1);

//         boolean valid =
//                 (first == 'U' && second == 'D') || (first == 'D' && second == 'U') ||
//                 (first == 'R' && second == 'L') || (first == 'L' && second == 'R');

//         if (!valid) {
//             return false;
//         }
//     }

//     return true;
//     }
// }

 class Solution {
    public boolean judgeCircle(String moves) {
        int up = 0;
        int down = 0;
        int left = 0;
        int right = 0;

        for (char move : moves.toCharArray()) {

            if (move == 'U') up++;
            else if (move == 'D') down++;
            else if (move == 'L') left++;
            else if (move == 'R') right++;
        }

        return up == down && left == right;
    }
}            
```

## [394. Decode String](https://leetcode.com/problems/decode-string/) · Medium

String · Stack · Recursion

```java
class Solution {
    public String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String curr = "";
        int num = 0;

        for(char ch : s.toCharArray()) {

            if(Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');
            }

            else if(ch == '[') {
                countStack.push(num);
                stringStack.push(curr);

                num = 0;
                curr = "";
            }

            else if(ch == ']') {

                int repeat = countStack.pop();
                String prev = stringStack.pop();

                StringBuilder temp = new StringBuilder(prev);

                for(int i = 0; i < repeat; i++) {
                    temp.append(curr);
                }

                curr = temp.toString();
            }

            else {
                curr += ch;
            }
        }

        return curr;
    }
}
```

## [680. Valid Palindrome II](https://leetcode.com/problems/valid-palindrome-ii/) · Easy

Two Pointers · String · Greedy

```java
class Solution {

    public boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return isPalindrome(s, left + 1, right) || isPalindrome(s, left, right - 1);
            }
        }

        return true;
    }

    private boolean isPalindrome(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
```

## [2095. Delete the Middle Node of a Linked List](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/) · Medium

Linked List · Two Pointers

```java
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
    public ListNode deleteMiddle(ListNode head) {

        if (head == null || head.next == null) {
            return null;
        }

        int length = 0;
        ListNode currentNode = head;
        while (currentNode != null) {
            length++;
            currentNode = currentNode.next;
        }
        int middleIndex = length / 2;
        ListNode previousNode = null;
        ListNode middleNode = head;
        
        for (int i = 0; i < middleIndex; i++) {
            previousNode = middleNode;
            middleNode = middleNode.next;
        }
        previousNode.next = middleNode.next;

        return head;
    }
}


// class Solution {
//     public ListNode deleteMiddle(ListNode head) {
//         if (head == null || head.next == null) {
//             return null;
//         }
//         ListNode slow = head; // slow take 1 step
//         ListNode fast = head; //fast take 2 step
//         ListNode prev = null;

//         while (fast != null && fast.next != null) {
//             prev = slow;
//             slow = slow.next;
//             fast = fast.next.next;
//         }
//         prev.next = slow.next;
//         return head;
//     }
// }
```

## [3959. Check Good Integer](https://leetcode.com/problems/check-good-integer/) · Easy

Math · Simulation

```java
class Solution {
    public boolean checkGoodInteger(int n) {
       int digitSum = 0;
        int squareSum = 0;

        while (n > 0) {
            int digit = n % 10;

            digitSum += digit;
            squareSum += digit * digit;

            n /= 10;
        }

        return (squareSum - digitSum) >= 50;
    } 
    
}
```

## [880. Decoded String at Index](https://leetcode.com/problems/decoded-string-at-index/) · Medium

String · Stack

```java
class Solution {
    public String decodeAtIndex(String s, int k) {

        int n = s.length();
        long size = 0;
        long K = k;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                size = size * (ch - '0');
            } else {
                size++;
            }
        }

        for (int i = n - 1; i >= 0; i--) {

            char ch = s.charAt(i);
            K = K % size;

            if (K == 0 && Character.isLetter(ch)) {
                return String.valueOf(ch);
            }

            if (Character.isLetter(ch)) {
                size--;
            } else {
                size /= (ch - '0');
            }
        }
        return "";
    }
}
```

## [2130. Maximum Twin Sum of a Linked List](https://leetcode.com/problems/maximum-twin-sum-of-a-linked-list/) · Medium

Linked List · Two Pointers · Stack

```java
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
    public int pairSum(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();

        while (head != null) {
            list.add(head.val);
            head = head.next;
        }

        int n = list.size();
        int max = 0;

        for (int i = 0; i < n / 2; i++) {
            max = Math.max(max,list.get(i) + list.get(n - 1 - i));
        }

        return max;
    }
}
```

## [3838. Weighted Word Mapping](https://leetcode.com/problems/weighted-word-mapping/) · Easy

Array · String · Simulation

```java
class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        String ans = "";

        for (String word : words) {
            int sum = 0;

            for (char ch : word.toCharArray()) {
                sum = sum + weights[ch - 'a'];
            }

            int rem = sum % 26;
            char mapped = (char) ('z' - rem);

            ans = ans + mapped;
        }

        return ans;
    }
}
```

## [1636. Sort Array by Increasing Frequency](https://leetcode.com/problems/sort-array-by-increasing-frequency/) · Easy

Array · Hash Table · Sorting

```java
class Solution {
    public int[] frequencySort(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // int[] -> Integer[]
        Integer[] arr = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i];
        }

        // Sort according to frequency with lambda function
        Arrays.sort(arr, (a, b) -> {
            int freqA = map.get(a);
            int freqB = map.get(b);

            if (freqA == freqB) {
                return b - a; // same frequency => larger number first
            }

            return freqA - freqB; // smaller frequency first
        });

        // Integer[] -> int[]
        for (int i = 0; i < nums.length; i++) {
            nums[i] = arr[i];
        }

        return nums;
    }
}
```

## [18. 4Sum](https://leetcode.com/problems/4sum/) · Medium

Array · Two Pointers · Sorting

```java
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);

        int n = nums.length;

        for (int i = 0; i < n - 3; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {

                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                int left = j + 1;
                int right = n - 1;

                while (left < right) {
                    long sum = (long) nums[i]+ nums[j]+ nums[left]+ nums[right];
                    if (sum == target) {
                        ans.add(Arrays.asList(nums[i],nums[j],nums[left],nums[right]));
                        left++;
                        right--;
                        while (left < right &&
                               nums[left] == nums[left - 1]) {
                            left++;
                        }
                        while (left < right &&
                               nums[right] == nums[right + 1]) {
                            right--;
                        }
                    }   
                    else if (sum < target) left++;
                    else right--;
                    
                }
            }
        }

        return ans;
    }
}
```

## [15. 3Sum](https://leetcode.com/problems/3sum/) · Medium

Array · Two Pointers · Sorting

```java
// triple loops-->TC = O(n³)
// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {

//         List<List<Integer>> ans = new ArrayList<>();

//         Arrays.sort(nums);

//         for (int i = 0; i < nums.length; i++) {
//             for (int j = i + 1; j < nums.length; j++) {
//                 for (int k = j + 1; k < nums.length; k++) {

//                     if (nums[i] + nums[j] + nums[k] == 0) {

//                         List<Integer> temp = new ArrayList<>();
//                         temp.add(nums[i]);
//                         temp.add(nums[j]);
//                         temp.add(nums[k]);

//                         if (!ans.contains(temp)) {
//                             ans.add(temp);
//                         }
//                     }
//                 }
//             }
//         }

//         return ans;
//     }
// }


class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) { // duplicate i skip
                continue;
            }
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    ans.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                    // duplicate left skip
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    // duplicate right skip
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } 
                else if (sum < 0)  left++; 
                else right--;
            }
        }
        return ans;
    }
}
```

## [1. Two Sum](https://leetcode.com/problems/two-sum/) · Easy

Array · Hash Table

```java
class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {  
            int complement = target - nums[i];  
            if (map.containsKey(complement)) return new int[] { map.get(complement), i };
            map.put(nums[i], i);
        }
        return null;
    }
}    


// Ye brute-force solution h
// TC: O(n²)
// SC: O(1)

// class Solution{
//     public int[] twoSum(int[] nums, int target) {
//         for (int i =0;i<nums.length;i++){
//             for (int j = nums.length-1;j>i;j--){
//                 if(nums[i]+nums[j]==target){
//                     return  new int []{ i,j};
//                 }
                
//             }
//         }
//             return null;

//     }

//  }

```

## [744. Find Smallest Letter Greater Than Target](https://leetcode.com/problems/find-smallest-letter-greater-than-target/) · Easy

Array · Binary Search

```java
class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int low = 0;
        int high = letters.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;
            if (letters[mid] <= target) low = mid + 1;
            else high = mid - 1;
        }
        return low == letters.length ? letters[0] : letters[low];
    }
}
```

## [3559. Number of Ways to Assign Edge Weights II](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-ii/) · Hard

Array · Math · Dynamic Programming · Bit Manipulation · Tree · Depth-First Search

```java
class Solution {

    static final long MOD = 1_000_000_007L;

    int LOG;
    int[] depth;
    int[][] up;
    long[] pow2;

    public int[] assignEdgeWeights(int[][] edges, int[][] queries) {

        int n = edges.length + 1;

        LOG = 1;
        while ((1 << LOG) <= n) LOG++;

        List<Integer>[] graph = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            graph[u].add(v);
            graph[v].add(u);
        }

        depth = new int[n + 1];
        up = new int[n + 1][LOG];

        dfs(1, 0, graph);

        for (int j = 1; j < LOG; j++) {
            for (int i = 1; i <= n; i++) {
                up[i][j] = up[up[i][j - 1]][j - 1];
            }
        }

        pow2 = new long[n + 1];
        pow2[0] = 1;

        for (int i = 1; i <= n; i++) {
            pow2[i] = (pow2[i - 1] * 2) % MOD;
        }

        int m = queries.length;
        int[] ans = new int[m];

        for (int i = 0; i < m; i++) {

            int u = queries[i][0];
            int v = queries[i][1];

            int lca = lca(u, v);

            int dist = depth[u] + depth[v] - 2 * depth[lca];

            if (dist == 0) {
                ans[i] = 0;
            } else {
                ans[i] = (int) pow2[dist - 1];
            }
        }

        return ans;
    }

    private void dfs(int node, int parent, List<Integer>[] graph) {

        up[node][0] = parent;

        for (int nei : graph[node]) {

            if (nei == parent) continue;

            depth[nei] = depth[node] + 1;

            dfs(nei, node, graph);
        }
    }

    private int lca(int a, int b) {

        if (depth[a] < depth[b]) {
            int temp = a;
            a = b;
            b = temp;
        }

        int diff = depth[a] - depth[b];

        for (int j = LOG - 1; j >= 0; j--) {
            if ((diff & (1 << j)) != 0) {
                a = up[a][j];
            }
        }

        if (a == b) return a;

        for (int j = LOG - 1; j >= 0; j--) {

            if (up[a][j] != up[b][j]) {
                a = up[a][j];
                b = up[b][j];
            }
        }

        return up[a][0];
    }
}
```

## [322. Coin Change](https://leetcode.com/problems/coin-change/) · Medium

Array · Dynamic Programming · Breadth-First Search · Knapsack Problem · Complete Knapsack

```java
// class Solution {
//     public int coinChange(int[] coins, int amount) {
//         int[] dp = new int[amount + 1];

//         Arrays.fill(dp, amount + 1); // acts like infinity
//         dp[0] = 0;

//         for (int i = 1; i <= amount; i++) {
//             for (int coin : coins) {
//                 if (i >= coin) {
//                     dp[i] = Math.min(dp[i], dp[i - coin] + 1);
//                 }
//             }
//         }

//         return dp[amount] > amount ? -1 : dp[amount];
//     }
// }
class Solution {
    public int coinChange(int [] coins,int amount){
        if (amount == 0) return 0;
        int [][] dp = new int [coins.length][amount+1];
        int ans = helper(0,amount,coins,dp);
        return (ans != Integer.MAX_VALUE) ? ans : -1;
    }
    private int helper(int i,int amount,int[]coins,int[][]dp){
            if(i==coins.length){
                if(amount == 0) return 0;
                else return Integer.MAX_VALUE;
            }
            if(dp[i][amount] != 0) return dp[i][amount];
            int skip = helper(i+1,amount,coins,dp);
            if (amount<coins[i]) return dp[i][amount]=skip;
            int take = helper (i,amount-coins[i],coins,dp);
            int pick = (take == Integer.MAX_VALUE) ? take : take +1;
            return dp[i][amount] = Math.min(skip,pick);
    }

}

```

## [518. Coin Change II](https://leetcode.com/problems/coin-change-ii/) · Medium

Array · Dynamic Programming · Knapsack Problem · Complete Knapsack

```java
class Solution {
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;

        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }

        return dp[amount];
    }
}
```

## [3558. Number of Ways to Assign Edge Weights I](https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/) · Medium

Math · Tree · Depth-First Search

```java
class Solution {
    int mod = 1_000_000_007;

    public int assignEdgeWeights(int[][] edges) {
        int n = edges.length + 1;

        // Build undirected adjacency list
        HashMap<Integer, List<Integer>> hmap = new HashMap<>();
        for (int[] e : edges) {
            int s = e[0], d = e[1];
            hmap.putIfAbsent(s, new ArrayList<>());
            hmap.putIfAbsent(d, new ArrayList<>());
            hmap.get(s).add(d);
            hmap.get(d).add(s);
        }

        // BFS from node 1 to find depth of the tree (level-order traversal)
        // Time: O(n), Space: O(n)
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        q.add(1);
        visited.add(1);
        int depth = -1;

        while (!q.isEmpty()) {
            depth++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int curr = q.remove();
                List<Integer> children = hmap.get(curr);
                if (children == null) continue;
                for (int next : children) {
                    if (visited.contains(next)) continue;
                    visited.add(next);
                    q.add(next);
                }
            }
        }

        // Each edge can be odd or even, only paths where total weight is odd are counted
        // Answer = 2^(depth-1) — computed via fast exponentiation in O(log n)
        return power(2, depth - 1);
    }

    // Fast binary exponentiation under mod
    int power(int base, int exp) {
        long res = 1;
        long b = base % mod;

        while (exp > 0) {
            if ((exp & 1) == 1)             // If current bit is set, multiply result
                res = (res * b % mod) % mod;
                b = b * b % mod;                // Square the base
                exp = exp >> 1;
                                  // Shift to next bit
        }

        return (int) res;
    }
}
```

## [2769. Find the Maximum Achievable Number](https://leetcode.com/problems/find-the-maximum-achievable-number/) · Easy

Math

```java
class Solution {
    public int theMaximumAchievableX(int num, int t) {
        return num + 2 * t;
    }
}
```

## [1674. Minimum Moves to Make Array Complementary](https://leetcode.com/problems/minimum-moves-to-make-array-complementary/) · Medium

Array · Hash Table · Prefix Sum

```java
class Solution {
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;

        int[] diff = new int[2 * limit + 2];

        for (int i = 0; i < n / 2; i++) {
            int a = nums[i];
            int b = nums[n - 1 - i];

            int low = Math.min(a, b) + 1;
            int high = Math.max(a, b) + limit;
            int sum = a + b;

            diff[2] += 2;
            diff[2 * limit + 1] -= 2;

            diff[low] -= 1;
            diff[high + 1] += 1;

            diff[sum] -= 1;
            diff[sum + 1] += 1;
        }

        int ans = Integer.MAX_VALUE;
        int moves = 0;

        for (int s = 2; s <= 2 * limit; s++) {
            moves += diff[s];
            ans = Math.min(ans, moves);
        }

        return ans;
    }
}
```

## [3691. Maximum Total Subarray Value II](https://leetcode.com/problems/maximum-total-subarray-value-ii/) · Hard

Array · Greedy · Segment Tree · Heap (Priority Queue)

```java
class Solution {
    public long maxTotalValue(int[] nums, int k) {
        int n = nums.length;

        // Segment tree supports O(log n) min/max range queries.
        SegmentTree st = new SegmentTree(n);
        for (int i = 0; i < n; i++)
            st.insert(i, nums[i]);

        // [rangeValue, left, right]
        // rangeValue = max(nums[l..r]) - min(nums[l..r])
        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) -> Long.compare(b[0], a[0]));

        int[] ansVal = st.query(0, n - 1);
        pq.offer(new long[]{ansVal[1] - ansVal[0], 0, n - 1});

        // Avoid processing the same subarray more than once.
        Set<String> visited = new HashSet<>();
        visited.add(0 + "#" + (n - 1));

        long ans = 0;

        while (k > 0 && !pq.isEmpty()) {
            long[] curr = pq.poll();

            ans += curr[0];
            k--;

            int l = (int) curr[1];
            int r = (int) curr[2];

            // Generate the two neighboring subarrays:
            // [l + 1, r] and [l, r - 1]
            if (l + 1 <= r && !visited.contains((l + 1) + "#" + r)) {
                int[] val = st.query(l + 1, r);

                visited.add((l + 1) + "#" + r);
                pq.offer(new long[]{val[1] - val[0], l + 1, r});
            }

            if (l <= r - 1 && !visited.contains(l + "#" + (r - 1))) {
                int[] val = st.query(l, r - 1);

                visited.add(l + "#" + (r - 1));
                pq.offer(new long[]{val[1] - val[0], l, r - 1});
            }
        }

        return ans;
    }
}

/*
 * Segment Tree
 * Stores min and max for every range.
 *
 * Build: O(n log n) via point inserts
 * Query: O(log n)
 *
 * Overall:
 * O(n log n + k log k log n)
 */
class SegmentTree {
    int n;
    int[] maxValues, minValues;

    SegmentTree(int n) {
        this.n = n;
        maxValues = new int[4 * n];
        minValues = new int[4 * n];
    }

    void insert(int idx, int val) {
        insert(1, 0, n - 1, idx, val);
    }

    void insert(int node, int lo, int hi, int idx, int val) {
        if (lo == hi) {
            maxValues[node] = val;
            minValues[node] = val;
            return;
        }

        int mid = lo + (hi - lo) / 2;

        if (idx <= mid) {
            insert(2 * node, lo, mid, idx, val);
        } else {
            insert(2 * node + 1, mid + 1, hi, idx, val);
        }

        maxValues[node] = Math.max(maxValues[2 * node], maxValues[2 * node + 1]);

        minValues[node] = Math.min(minValues[2 * node], minValues[2 * node + 1]);
    }
    // Returns [min, max] in range [l, r].
    int[] query(int l, int r) {
        return query(1, 0, n - 1, l, r);
    }
    int[] query(int node, int lo, int hi, int l, int r) {
        // No overlap.
        if (r < lo || l > hi)
            return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE};
        // Complete overlap.
        if (l <= lo && hi <= r) return new int[]{minValues[node], maxValues[node]};

        int mid = lo + (hi - lo) / 2;
        int[] left = query(2 * node, lo, mid, l, r);
        int[] right = query(2 * node + 1, mid + 1, hi, l, r);

        return new int[]{ Math.min(left[0], right[0]), Math.max(left[1], right[1]) };
    }
}
```

## [2540. Minimum Common Value](https://leetcode.com/problems/minimum-common-value/) · Easy

Array · Hash Table · Two Pointers · Binary Search

```java
// class Solution {
//     public int getCommon(int[] nums1, int[] nums2) {

//         int min = Integer.MAX_VALUE;

//         for (int i = 0; i < nums1.length; i++) {
//             for (int j = 0; j < nums2.length; j++) {

//                 if (nums1[i] == nums2[j]) {
//                     min = Math.min(min, nums1[i]);
//                 }
//             }
//         }

//         return min == Integer.MAX_VALUE ? -1 : min;
//     }
// } tle 
class Solution {
    public int getCommon(int[] nums1, int[] nums2) {

        int i = 0, j = 0;

        while (i < nums1.length && j < nums2.length) {

            if (nums1[i] == nums2[j])  return nums1[i];
            

            if (nums1[i] < nums2[j]) i++;
            else j++;
        }

        return -1;
    }
}
```

## [1277. Count Square Submatrices with All Ones](https://leetcode.com/problems/count-square-submatrices-with-all-ones/) · Medium

Array · Dynamic Programming · Matrix

```java
class Solution {
    public int countSquares(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    if (i == 0 || j == 0) {
                        dp[i][j] = 1;
                    } else {
                        dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
                    }
                    ans += dp[i][j];
                }
            }
        }

        return ans;
    }
}
```

## [3689. Maximum Total Subarray Value I](https://leetcode.com/problems/maximum-total-subarray-value-i/) · Medium

Array · Greedy

```java
class Solution {
    public long maxTotalValue(int[] nums, int k) {
        // int a = nums.length;
        // int min = nums[0];
        // int max = nums[0];
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int num : nums){
            // if(num < min){
            //     min = num;
            // }
            // if(num > max){
            //     max = num;
            // }
            min = Math.min(min,num);
            max = Math.max(max,num);
        }
        long value= max-min;
        long ans = value * k;
        return ans;

    }
}
```

## [494. Target Sum](https://leetcode.com/problems/target-sum/) · Medium

Array · Dynamic Programming · Backtracking · Knapsack Problem · 0-1 Knapsack

```java
class Solution {

    public int findTargetSumWays(int[] nums, int target) {
        return solve(nums, 0, 0, target);
    }

    private int solve(int[] nums, int index, int sum, int target) {

        if (index == nums.length) {
            return sum == target ? 1 : 0;
        }

        int add = solve(nums, index + 1, sum + nums[index], target);

        int subtract = solve(nums, index + 1, sum - nums[index], target);

        return add + subtract;
    }
}
```

## [1011. Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) · Medium

Array · Binary Search

```java
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int mincap = 0;
        int maxcap = 0;
        for (int weight : weights) {
            mincap = Math.max(mincap, weight);
            maxcap = maxcap + weight;
        }
        while (mincap < maxcap) {
            int mid = mincap + (maxcap - mincap) / 2;
            int day = 1;
            int sum = 0;
            for (int weight : weights) {
                if (sum + weight > mid) {
                    day++;
                    sum = 0;
                }
                sum += weight;
            }
            if (day > days)
                mincap = mid + 1;
            else
                maxcap = mid;
        }

        return mincap;

    }
}
```

## [448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) · Easy

Array · Hash Table

```java
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        boolean[] seen = new boolean[n + 1];

        for (int num : nums) {
            seen[num] = true;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (!seen[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}

```

## [2161. Partition Array According to Given Pivot](https://leetcode.com/problems/partition-array-according-to-given-pivot/) · Medium

Array · Two Pointers · Simulation

```java
class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        ArrayList<Integer> less = new ArrayList<>();
        ArrayList<Integer> equal = new ArrayList<>();
        ArrayList<Integer> greater = new ArrayList<>();
         for(int num : nums){
            if(num < pivot) less.add(num);
            else if(num == pivot) equal.add(num);
            else greater.add(num);
         }
        int[] ans = new int[nums.length];
        int idx = 0;

        for (int num : less)
            ans[idx++] = num;

        for (int num : equal)
            ans[idx++] = num;

        for (int num : greater)
            ans[idx++] = num;

        return ans;

    }
}
 
```

## [63. Unique Paths II](https://leetcode.com/problems/unique-paths-ii/) · Medium

Array · Dynamic Programming · Matrix

```java
class Solution {

    int[][] dp;

    public int solve(int[][] grid, int i, int j) {

        if (i < 0 || j < 0) return 0;

        if (grid[i][j] == 1) return 0;

        if (i == 0 && j == 0)  return 1;
        
        if (dp[i][j] != -1) return dp[i][j];
        
        return dp[i][j] = solve(grid, i - 1, j) + solve(grid, i, j - 1);
    }

    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(obstacleGrid, m - 1, n - 1);
    }
}
```

## [119. Pascal's Triangle II](https://leetcode.com/problems/pascals-triangle-ii/) · Easy

Array · Dynamic Programming

```java
class Solution {
    public List<Integer> getRow(int rowIndex) {
        int [][] dp = new int[rowIndex+1][rowIndex+1];
        for(int i =0;i<=rowIndex;i++){
            dp[i][0]=1;
            dp[i][i]=1;
            for (int j=1;j<i;j++){
                dp[i][j]= dp [i-1][j-1]+dp[i-1][j];
            }
        }
        List<Integer>ans = new ArrayList<>();
        for(int i =0; i <=rowIndex;i++){
                ans.add(dp[rowIndex][i]);
            }
        
        return ans;
    }
}
```

## [118. Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) · Easy

Array · Dynamic Programming

```java
class Solution {

    int[][] dp;

    private int solve(int row, int col) {

        if (col == 0 || col == row) {
            return 1;
        }

        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        return dp[row][col] =
                solve(row - 1, col - 1) +
                solve(row - 1, col);
    }

    public List<List<Integer>> generate(int numRows) {

        dp = new int[numRows][numRows];

        for (int i = 0; i < numRows; i++) {
            Arrays.fill(dp[i], -1);
        }

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {
                row.add(solve(i, j));
            }

            ans.add(row);
        }

        return ans;
    }
}
```

## [2196. Create Binary Tree From Descriptions](https://leetcode.com/problems/create-binary-tree-from-descriptions/) · Medium

Array · Hash Table · Tree · Binary Tree

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode createBinaryTree(int[][] descriptions) {
        Set<Integer> children = new HashSet<>();
        Map<Integer,TreeNode> map = new HashMap<>();
        for(int node[]: descriptions){
            int parent = node[0];
            int child = node[1];
            int isleft=node[2];

            children.add(child);
            
            TreeNode parentNode = map.computeIfAbsent(parent,TreeNode:: new );
            TreeNode childNode = map.computeIfAbsent(child,TreeNode:: new );
            if(isleft==1) parentNode.left = childNode;
            else parentNode.right = childNode;
        } 
        for(int [] node : descriptions){
            if(!children.contains(node[0]))
            return map.get(node[0]);
        }
        return null;
    }
}
```

## [2574. Left and Right Sum Differences](https://leetcode.com/problems/left-and-right-sum-differences/) · Easy

Array · Prefix Sum

```java
class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] leftSum = new int[n];
        int[] rightSum = new int[n];
        int[] answer = new int[n];
         for (int i = 1; i < n; i++) {
            leftSum[i] = leftSum[i - 1] + nums[i - 1];
        }
        for (int i = n - 2; i >= 0; i--) {
            rightSum[i] = rightSum[i + 1] + nums[i + 1];
        }
        for (int i = 0; i < n; i++) {
            answer[i] = Math.abs(leftSum[i] - rightSum[i]);
        }
        return answer;
    }
}
```

## [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) · Easy

Math · Dynamic Programming · Memoization

```java
class Solution {
    public int climbStairs(int n) {
        
        if (n <= 2) return n;

      int[] dp = new int[n + 1];

        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }
}
 
    
```

## [62. Unique Paths](https://leetcode.com/problems/unique-paths/) · Medium

Math · Dynamic Programming · Combinatorics

```java
// with recursion--tle
// class Solution {
//     public int uniquePaths(int m, int n) {
//        if(m==1 && n==1) return 1;
//        if(m==0 || n==0) return 0;
//        int rightway =  uniquePaths(m,n-1);
//        int downway = uniquePaths(m-1,n);
//        return rightway + downway;
//     }
// }

// with dp
class Solution {
      static int Paths( int m,int n,int [][]dp) {
        if(m==1 && n==1) return 1;
        if(m==0 || n==0) return 0;
        if (dp[m][n]!=-1) return dp[m][n];
        int rightway =  Paths(m,n-1,dp);
        int downway = Paths(m-1,n,dp);
        return dp[m][n] = rightway + downway;
      }

    public int uniquePaths(int m, int n) {
        int [][] dp = new int [m+1][n+1];
        for (int i = 0;i<=m;i++){
            for (int j =0;j<=n;j++){
                dp[i][j]= -1;
            }
        }
        return Paths(m,n,dp);
    }
}  
```

## [746. Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) · Easy

Array · Dynamic Programming

```java
// with recursion-- tle
// class Solution {
//     public int mincost(int []cost,int idx){
//         if (idx>=cost.length) return 0;
//         return cost[idx]+Math.min(mincost(cost,idx+1),mincost(cost,idx+2));
//     }
//     public int minCostClimbingStairs(int[] cost) {
//         return Math.min(mincost(cost,0),mincost(cost,1));
//     }
// }
// with dp
 class Solution{
    static int[]dp;
    public int mincost(int []cost,int idx){
         if (idx>=cost.length) return 0;
         if (dp[idx]!=-1) return dp[idx];
         return dp[idx] = cost[idx]+Math.min(mincost(cost,idx+1),mincost(cost,idx+2));

    }
    public int minCostClimbingStairs(int[] cost){
        dp = new int [cost.length];
        Arrays.fill(dp,-1);
        return Math.min(mincost(cost,0),mincost(cost,1));
    }
 }
```

## [509. Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) · Easy

Math · Dynamic Programming · Recursion · Memoization

```java
class Solution {
    public int fib(int n) {
        if(n<=1) return n;
        return fib(n-1)+ fib(n-2);
    }
}
```

## [3753. Total Waviness of Numbers in Range II](https://leetcode.com/problems/total-waviness-of-numbers-in-range-ii/) · Hard

Math · Dynamic Programming

```java
class Solution {
    Long  dp[][][][][][];
    public long totalWaviness(long num1, long num2) {
        dp=new Long[16][2][2][11][11][16];
        long c1=f(0,1,0,-1,-1,0,Long.toString(num1-1));
        dp=new Long[16][2][2][11][11][16];
    
        long c2=f(0,1,0,-1,-1,0,Long.toString(num2));
        return c2-c1;
    }
    public long f(int index,int tight,int validnum,int last2,int last1,int sc,String s){
        if(index==s.length()){
            if(validnum==1){
                return sc;
            }
            return 0;
        }
        if(dp[index][tight][validnum][last2+1][last1+1][sc]!=null){
            return dp[index][tight][validnum][last2+1][last1+1][sc];
            
        }
        int dig=s.charAt(index)-'0';
        int limit=tight==1?s.charAt(index)-'0':9;
        long ans=0;
        for(int d=0;d<=limit;d++){
            int newtight=(tight==1 && d==dig)?1:0;
            if(validnum==0 && d==0){
                ans+=f(index+1,newtight,0,-1,-1,0,s);
            }else if(validnum==0 && d>0){
                ans+=f(index+1,newtight,1,-1,d,0,s);
            }else if(last2==-1){
                ans+=f(index+1,newtight,1,last1,d,sc,s);
            }else{
                int score=((last1>d && last1>last2) || (last1<d && last1<last2))?1:0;
                ans+=f(index+1,newtight,1,last1,d,sc+score,s);
            }
        }
        
        
        return dp[index][tight][validnum][last2+1][last1+1][sc]=ans;
    }

}
```

## [3751. Total Waviness of Numbers in Range I](https://leetcode.com/problems/total-waviness-of-numbers-in-range-i/) · Medium

Math · Dynamic Programming · Enumeration

```java
class Solution {
    public int totalWaviness(int num1, int num2) {
         
        int total = 0;

        for (int num = num1; num <= num2; num++) {

            String s = String.valueOf(num);
            int waviness = 0;

            for (int i = 1; i < s.length() - 1; i++) {

                int a = s.charAt(i - 1) - '0';
                int b = s.charAt(i) - '0';
                int c = s.charAt(i + 1) - '0';

                if ((b > a && b > c) ||(b < a && b < c)) {
                    waviness++;
                }
            }

            total += waviness;
        }

        return total;
    }
}
```

## [3635. Earliest Finish Time for Land and Water Rides II](https://leetcode.com/problems/earliest-finish-time-for-land-and-water-rides-ii/) · Medium

Array · Two Pointers · Binary Search · Greedy · Sorting

```java
class Solution {

    private int solve(int[] start1, int[] duration1,int[] start2, int[] duration2) {

        int minFinish = Integer.MAX_VALUE;

        // First category ki sabse jaldi finish hone wali ride
        for (int i = 0; i < start1.length; i++) {
            minFinish = Math.min(minFinish,start1[i] + duration1[i]);
        }

        int ans = Integer.MAX_VALUE;

        // Second category ki har ride try karo
        for (int i = 0; i < start2.length; i++) {

            int finishTime =Math.max(minFinish, start2[i]) + duration2[i];

            ans = Math.min(ans, finishTime);
        }

        return ans;
    }

    public int earliestFinishTime(int[] landStartTime,int[] landDuration,int[] waterStartTime,
                                  int[] waterDuration)
    {

        return Math.min(solve(landStartTime, landDuration,waterStartTime, waterDuration),
                         solve(waterStartTime, waterDuration,landStartTime, landDuration) ); 
                    
    }
}
```

## [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) · Medium

Array · Dynamic Programming · Greedy

```java
class Solution {
    public int jump(int[] nums) {

        int jumps = 0;
        int start = 0;
        int end = 0;

        for (int i = 0; i < nums.length - 1; i++) {

            end = Math.max(end, i + nums[i]);

            if (i == start) {
                jumps++;
                start = end;
            }
        }

        return jumps;
    }
}
```

## [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) · Medium

Array · Two Pointers · Greedy

```java
class Solution {
    public int maxArea(int[] height) {
        int a = height.length;
        int max =0;
        int cur=0;
        int left =0;
        int right = a-1;
        while(left<right){
               int width = right - left;
                int h = Math.min(height[left], height[right]);
                cur = width * h;
                max= Math.max(cur,max);
                if(height[left] < height[right]){
                    left++;
                }else{right--;}
        }
        
        return max;
    }
}
 // for(int i = 0;i<a;i++){
        //     for(int j = a-1;j>=0;j--){
        //         int width = j - i;
        //         int h = Math.min(height[i], height[j]);
        //         cur = width * h;
        //         max= Math.max(cur,max);
        //     }
        // }
```

## [3633. Earliest Finish Time for Land and Water Rides I](https://leetcode.com/problems/earliest-finish-time-for-land-and-water-rides-i/) · Easy

Array · Two Pointers · Binary Search · Greedy · Sorting

```java
class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < landStartTime.length; i++) {
            for (int j = 0; j < waterStartTime.length; j++) {

                // Land -> Water
                int landfinish = landStartTime[i] + landDuration[i];

                int waterstart = Math.max(landfinish, waterStartTime[j]);

                int finish1 = waterstart + waterDuration[j];

                // Water -> Land
                int waterfinish = waterStartTime[j] + waterDuration[j];

                int landstart = Math.max(waterfinish, landStartTime[i]);

                int finish2 = landstart + landDuration[i];

                ans = Math.min(ans, Math.min(finish1, finish2));
            }
        }

        return ans;
        
    }
}
```

## [122. Best Time to Buy and Sell Stock II](https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/) · Medium

Array · Dynamic Programming · Greedy

```java
class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] > prices[i - 1]) {
                profit += prices[i] - prices[i - 1];
            }
        }

        return profit;
    }
}
```

## [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) · Easy

Array · Dynamic Programming

```java
class Solution {
    public int maxProfit(int[] prices) {

        int min = prices[0];
        int profit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < min) {
                min = prices[i];
            }
            int currentProfit = prices[i] - min;
            if (currentProfit > profit) {
                profit = currentProfit;
            }
        }

        return profit;
    }
}
```

## [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) · Easy

Two Pointers · String

```java
 class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right &&!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right &&!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
```

## [409. Longest Palindrome](https://leetcode.com/problems/longest-palindrome/) · Easy

Hash Table · String · Greedy

```java
class Solution {
    public int longestPalindrome(String s) {

        HashSet<Character> set = new HashSet<>();
        int length = 0;

        for (char ch : s.toCharArray()) {

            if (set.contains(ch)) {
                length += 2;
                set.remove(ch);
            } else {
                set.add(ch);
            }
        }

        if (!set.isEmpty()) {
            length++;
        }

        return length;
    }
}
```

## [2144. Minimum Cost of Buying Candies With Discount](https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/) · Easy

Array · Greedy · Sorting

```java
class Solution {
    public int minimumCost(int[] cost) {

        Arrays.sort(cost);

        int totalCost = 0;
        int candyCount = 0;

        for (int i = cost.length - 1; i >= 0; i--) {
            candyCount++;
            if (candyCount % 3 == 0) {
                continue;
            }

            totalCost += cost[i];
        }

        return totalCost;
    }
}
```

## [3945. Digit Frequency Score](https://leetcode.com/problems/digit-frequency-score/) · Easy

Hash Table · Math

```java
class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer, Integer> map = new HashMap<>();

        while (n > 0) {
            int digit = n % 10;
            map.put(digit, map.getOrDefault(digit, 0) + 1);
            n /= 10;
        }

        int score = 0;

        for (int digit : map.keySet()) {
            score += digit * map.get(digit);
        }

        return score;
    }
}
```

## [2126. Destroying Asteroids](https://leetcode.com/problems/destroying-asteroids/) · Medium

Array · Greedy · Sorting

```java
class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        long sum = mass;
        Arrays.sort(asteroids);
        for(int num:asteroids){
            if(sum<num){
                return false;
            }
            sum = sum + num;
        }
        return true;
    }
}
```

## [83. Remove Duplicates from Sorted List](https://leetcode.com/problems/remove-duplicates-from-sorted-list/) · Easy

Linked List

```java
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
    public ListNode deleteDuplicates(ListNode head) {

        if(head == null) {
            return null;
        }

        ListNode prev = head;
        ListNode temp = prev.next;

        while(temp != null) {
            if(temp.val == prev.val) {
                temp = temp.next;
                continue;
            }

            prev.next = temp;
            prev = temp;
            temp = temp.next;
        }

        prev.next = null;

        return head;
    }
}
```

## [82. Remove Duplicates from Sorted List II](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) · Medium

Linked List · Two Pointers

```java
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
    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = head;

        while (curr != null) {

            // Duplicate group found
            if (curr.next != null && curr.val == curr.next.val) {

                while (curr.next != null &&
                       curr.val == curr.next.val) {
                    curr = curr.next;
                }

                // Skip all duplicates
                prev.next = curr.next;

            } else {

                prev = prev.next;
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}
```

## [1046. Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) · Easy

Array · Heap (Priority Queue)

```java
class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq =new PriorityQueue<>(Collections.reverseOrder());
        if(stones.length==1){
            return stones[0];
        }
        for (int stone : stones) {
            pq.add(stone);
        }

        while (pq.size() > 1) {

            int y = pq.poll(); // largest
            int x = pq.poll(); // second largest

            if (y != x) {
                pq.add(y - x);
            }
        }

        return pq.isEmpty() ? 0 : pq.poll();
    }
}
```

## [49. Group Anagrams](https://leetcode.com/problems/group-anagrams/) · Medium

Array · Hash Table · String · Sorting

```java
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String str : strs) {

            char[] arr = str.toCharArray();
            Arrays.sort(arr);

            String key = new String(arr);

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }

        return new ArrayList<>(map.values());
    }
}    
```

## [3300. Minimum Element After Replacement With Digit Sum](https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/) · Easy

Array · Math

```java
class Solution {
    public int minElement(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            set.add(sum);
        }

        int min = Integer.MAX_VALUE;

        for (int val : set) {
            min = Math.min(min, val);
        }

        return min;
    }
}
```

## [55. Jump Game](https://leetcode.com/problems/jump-game/) · Medium

Array · Dynamic Programming · Greedy

```java
 class Solution {
    public boolean canJump(int[] nums) {

        int maxReach = 0;
        int a = nums.length;

        for (int i = 0; i < a; i++) {

            // agar current index tak pahunch hi nahi sakte
            if (i > maxReach) {
                return false;
            }

            // max reachable index update karo
            maxReach = Math.max(maxReach, i + nums[i]);

            // agar last index tak pahunch gaye
            if (maxReach >= a - 1) {
                return true;
            }
        }

        return true;
    }
}

```

## [3121. Count the Number of Special Characters II](https://leetcode.com/problems/count-the-number-of-special-characters-ii/) · Medium

Hash Table · String

```java
class Solution {
    public int numberOfSpecialChars(String word) {

        HashMap<Character, Integer> lowercase = new HashMap<>();
        HashMap<Character, Integer> uppercase = new HashMap<>();

        for(int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            if(Character.isLowerCase(ch)) {
                lowercase.put(ch, i);
            }
            else {
                char lower = Character.toLowerCase(ch);
                if(!uppercase.containsKey(lower)) {
                    uppercase.put(lower, i);
                }
            }
        }

        int count = 0;

        for(char ch : lowercase.keySet()) {

            if(uppercase.containsKey(ch) &&
               lowercase.get(ch) < uppercase.get(ch)) {

                count++;
            }
        }

        return count;
    }
}
```

## [500. Keyboard Row](https://leetcode.com/problems/keyboard-row/) · Easy

Array · Hash Table · String

```java
class Solution {

    public String[] findWords(String[] words) {
        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        ArrayList<String> ans = new ArrayList<>();
        for(String word : words) {
            String lower = word.toLowerCase();
            boolean r1 = true;
            boolean r2 = true;
            boolean r3 = true;
            for(char ch : lower.toCharArray()) {
                if(!row1.contains(ch + "")) {
                    r1 = false;
                }
                if(!row2.contains(ch + "")) {
                    r2 = false;
                }
                if(!row3.contains(ch + "")) {
                    r3 = false;
                }
            }
            if(r1 || r2 || r3) {
                ans.add(word);
            }
        }
        return ans.toArray(new String[0]);
    }
}
```

## [3120. Count the Number of Special Characters I](https://leetcode.com/problems/count-the-number-of-special-characters-i/) · Easy

Hash Table · String

```java
class Solution {
    public int numberOfSpecialChars(String word) {

        HashSet<Character> lowercase = new HashSet<>();
        HashSet<Character> uppercase = new HashSet<>();

        int a = word.length();

        for(int i = 0; i < a; i++) {

            char ch = word.charAt(i);

            if(Character.isLowerCase(ch)) {
                lowercase.add(ch);
            }

            if(Character.isUpperCase(ch)) {
                uppercase.add(ch);
            }
        }

        int count = 0;

        for(char ch : lowercase) {

            if(uppercase.contains(Character.toUpperCase(ch))) {
                count++;
            }
        }

        return count;
    }
}
```

## [389. Find the Difference](https://leetcode.com/problems/find-the-difference/) · Easy

Hash Table · String · Bit Manipulation · Sorting

```java
class Solution {
    public char findTheDifference(String s, String t) {
         char xor = 0;

        for(int i = 0; i < s.length(); i++) {
            xor ^= s.charAt(i);
        }
        for(int i = 0; i < t.length(); i++) {
            xor ^= t.charAt(i);
        }
        return xor;
        
    }
}
```

## [674. Longest Continuous Increasing Subsequence](https://leetcode.com/problems/longest-continuous-increasing-subsequence/) · Easy

Array

```java
class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int maxlength=1; 
        int currentlength =1;
        for(int i =1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
                currentlength++;
            }
            else currentlength = 1;
            maxlength = Math.max(maxlength,currentlength);
        }
        
        return maxlength;
    }
}
```

## [195. Tenth Line](https://leetcode.com/problems/tenth-line/) · Easy

Shell

```bash
# Read from the file file.txt and output the tenth line to stdout.
sed -n '10p' file.txt
```

## [3941. Password Strength](https://leetcode.com/problems/password-strength/) · Medium

Hash Table · String

```java
class Solution {
    public int passwordStrength(String password) {
        int a = password.length();
        Set<Character> set = new HashSet<>();
        for (int i=0; i<a; i++) {
            set.add(password.charAt(i));
        }

        int ans = 0;
        for (char ch: set) {
             if (Character.isLowerCase(ch)) {
                ans += 1;

            } else if (Character.isUpperCase(ch)) {
                ans += 2;

            } else if (Character.isDigit(ch)) {
                ans += 3;

            } else {
                ans += 5;
            }
        }

        return ans;
    }
}
```

## [1752. Check if Array Is Sorted and Rotated](https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/) · Easy

Array

```java
class Solution {
    public boolean check(int[] nums) {
     int a = nums.length;
     int b = 0;
     for (int i =0;i<a;i++){
        if(nums[i]> nums[(i+1) % a]){
            b++;
        }
     }
     return b<=1;

    }
}
```

## [258. Add Digits](https://leetcode.com/problems/add-digits/) · Easy

Math · Simulation · Number Theory

```java
class Solution {
    public int addDigits(int num) {
        
        while (num >= 10) {

            int sum = 0;

            while (num > 0) {
                sum = sum + (num % 10);
                num = num / 10;
            }

            num = sum;
        }

        return num;

    }
}
```

## [2784. Check if Array is Good](https://leetcode.com/problems/check-if-array-is-good/) · Easy

Array · Hash Table · Sorting

```java
class Solution {
    public boolean isGood(int[] nums) {
        Arrays.sort(nums);
       int a = nums.length-1;
       if(nums[a] != a || nums[a - 1] != a) {
            return false;
        }
        for(int i = 0; i < a-1 ; i++) {
            if(nums[i] != i + 1) {
                return false;
            }
        }
        return true;
    }
}
```

## [2553. Separate the Digits in an Array](https://leetcode.com/problems/separate-the-digits-in-an-array/) · Easy

Array · Simulation

```java
class Solution {
    public int[] separateDigits(int[] nums) {

        ArrayList<Integer> temp = new ArrayList<>();

        for (int num : nums) {

            ArrayList<Integer> digits = new ArrayList<>();

            while (num > 0) {
                digits.add(num % 10);
                num = num / 10;
            }

            // reverse order fix
            for (int i = digits.size() - 1; i >= 0; i--) {
                temp.add(digits.get(i));
            }
        }

        int[] ans = new int[temp.size()];

        for (int i = 0; i < temp.size(); i++) {
            ans[i] = temp.get(i);
        }

        return ans;
    }
}
```

## [796. Rotate String](https://leetcode.com/problems/rotate-string/) · Easy

String · String Matching

```java
class Solution {
    public boolean rotateString(String s, String goal) {
        int n = s.length();
        int t = goal.length();
        if(n!=t){
            return false;
        }

        String doubled = s + s;
        return doubled.contains(goal);
    }
}
 
```

## [788. Rotated Digits](https://leetcode.com/problems/rotated-digits/) · Medium

Math · Dynamic Programming

```java
class Solution {
    public int rotatedDigits(int n) {
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (isGood(i)) {
                count++;
            }
        }

        return count;
    }

    private boolean isGood(int num) {
        boolean changed = false;

        while (num > 0) {
            int digit = num % 10; //Last digit nikal rahe hai

            // invalid digits
            if (digit == 3 || digit == 4 || digit == 7) {
                return false;
            }

            // digits that change
            if (digit == 2 || digit == 5 || digit == 6 || digit == 9) {
                changed = true;
            }

            num /= 10; //Last digit remove kar diya
        }

        return changed; // must change at least once
    }
}
```

## [396. Rotate Function](https://leetcode.com/problems/rotate-function/) · Medium

Array · Math · Dynamic Programming

```java
class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;

        int totalSum = 0;
        int curr = 0;

        // Step 1: find total sum and F(0)
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
            curr += i * nums[i];
        }

        int max = curr;

        // Step 2: simulate rotation effect
        for (int i = n - 1; i > 0; i--) {
            curr = curr + totalSum - n * nums[i];
            max = Math.max(max, curr);
        }

        return max;
    }
}
```

## [367. Valid Perfect Square](https://leetcode.com/problems/valid-perfect-square/) · Easy

Math · Binary Search

```java
class Solution {
    public boolean isPerfectSquare(int num) {
        long i = 0;
        
        while (i * i <= num) {
            if(i*i==num){
                return true;
            }
            i++;
        }
        
        return  false;
    }
}

```

## [69. Sqrt(x)](https://leetcode.com/problems/sqrtx/) · Easy

Math · Binary Search · Newton's Method

```java
class Solution {
    public int mySqrt(int x) {
         int i = 0;
        
        while ((long)i * i <= x) {
            i++;
        }
        
        return i - 1;
    }
}
```

## [50. Pow(x, n)](https://leetcode.com/problems/powx-n/) · Medium

Math · Recursion

```java
class Solution {
    public double myPow(double x, int n) {
        
        long N = n; // overflow handle
        
        if (N < 0) {
            x = 1 / x;
            N = -N;
        }
        
        double result = 1;
        
        while (N > 0) {
            
            if (N % 2 == 1) { // odd
                result *= x;
            }
            
            x = x * x;  // square
            N = N / 2;  // half
        }
        
        return result;
    }
}

```

## [350. Intersection of Two Arrays II](https://leetcode.com/problems/intersection-of-two-arrays-ii/) · Easy

Array · Hash Table · Two Pointers · Binary Search · Sorting

```java
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
      Map<Integer, Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        //  Count frequency of nums1
        for(int num : nums1){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int num : nums2){
            if(map.containsKey(num) && map.get(num) > 0){
                result.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        // Step 3: List → Array
        int[] ans = new int[result.size()];
        for(int i = 0; i < result.size(); i++){
            ans[i] = result.get(i);
        }

        return ans;  
    }
}
```

## [349. Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/) · Easy

Array · Hash Table · Two Pointers · Binary Search · Sorting

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
       Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for(int n : nums1) set1.add(n);
        for(int n : nums2) set2.add(n);

        set1.retainAll(set2); // intersection

        int[] ans = new int[set1.size()];
        int i = 0;
        for(int n : set1){
            ans[i] = n; // ans[i++] = n iska matlab  i = i+1 
            i=i+1;
        }
        return ans; 
    }
}
```

## [2833. Furthest Point From Origin](https://leetcode.com/problems/furthest-point-from-origin/) · Easy

String · Counting

```java
class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int L = 0, R = 0, blank = 0;

        for(char ch : moves.toCharArray()) {
            if(ch == 'L') L++;
            else if(ch == 'R') R++;
            else blank++;
        }

        return Math.abs(L - R) + blank;
    }
}
```

## [2615. Sum of Distances](https://leetcode.com/problems/sum-of-distances/) · Medium

Array · Hash Table · Prefix Sum

```java
import java.util.*;

class Solution {
    public long[] distance(int[] nums) {
        int n = nums.length;
        long[] result = new long[n];

        // Step 1: map (value → indices)
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }

        // Step 2: process each group
        for (List<Integer> list : map.values()) {
            int size = list.size();

            long[] prefix = new long[size];
            prefix[0] = list.get(0);

            for (int i = 1; i < size; i++) {
                prefix[i] = prefix[i - 1] + list.get(i);
            }

            for (int i = 0; i < size; i++) {
                int index = list.get(i);

                // LEFT
                long leftSum = (i > 0) ? prefix[i - 1] : 0;
                long leftCount = i;
                long left = index * leftCount - leftSum;

                // RIGHT
                long rightSum = prefix[size - 1] - prefix[i];
                long rightCount = size - i - 1;
                long right = rightSum - index * rightCount;

                result[index] = left + right;
            }
        }

        return result;
    }
}
```

## [392. Is Subsequence](https://leetcode.com/problems/is-subsequence/) · Easy

Two Pointers · String · Dynamic Programming

```java
class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++; // match mila → next char of s
            }
            j++; // hamesha t aage badhega
        }

        return i == s.length();
    }
}
```

## [2452. Words Within Two Edits of Dictionary](https://leetcode.com/problems/words-within-two-edits-of-dictionary/) · Medium

Array · String · Trie

```java
class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> result = new ArrayList<>();
        
        for(String q : queries){
            for(String d : dictionary){
                
                int diff = 0;
                
                for(int i = 0; i < q.length(); i++){
                    if(q.charAt(i) != d.charAt(i)){
                        diff++;
                    }
                    
                    if(diff > 2) break;
                }
                
                if(diff <= 2){
                    result.add(q);
                    break;
                }
            }
        }
        
        return result;
    }
}
```

## [1154. Day of the Year](https://leetcode.com/problems/day-of-the-year/) · Easy

Math · String

```java
class Solution {
    public int dayOfYear(String date) {
        
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        int[] days = {31,28,31,30,31,30,31,31,30,31,30,31};
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
            days[1] = 29; // February
        }      
        int total = 0;
        for(int i = 0; i < month - 1; i++){
            total += days[i];
        }
        total += day;
        
        return total;
    }
}
```

## [2078. Two Furthest Houses With Different Colors](https://leetcode.com/problems/two-furthest-houses-with-different-colors/) · Easy

Array · Greedy

```java
class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int maxdist = 0;
        for(int i = 0 ; i < n ; i++ ){
             for(int j =0;j<n;j++){
                if(colors[i] != colors[j]){
                    maxdist= Math.max(maxdist,Math.abs(i-j));                   
                }
            }
        }
        return maxdist;
    }
}
```

## [387. First Unique Character in a String](https://leetcode.com/problems/first-unique-character-in-a-string/) · Easy

Hash Table · String · Queue · Counting

```java
class Solution {
    public int firstUniqChar(String s) {
        
        for (int i = 0; i < s.length(); i++) {
            
            char ch = s.charAt(i);
            
            if (s.indexOf(ch) == s.lastIndexOf(ch)) {
                return i;
            }
        }
        
        return -1;
    }
}
```

## [290. Word Pattern](https://leetcode.com/problems/word-pattern/) · Easy

Hash Table · String

```java
class Solution {
    public boolean wordPattern(String pattern, String s) {
        
        String[] words = s.split(" ");
        
        if (pattern.length() != words.length) return false;
        
        HashMap<Character, String> map1 = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();
        
        for (int i = 0; i < pattern.length(); i++) {
            
            char ch = pattern.charAt(i);
            String word = words[i];
            
            if (map1.containsKey(ch)) {
                if (!map1.get(ch).equals(word)) {
                    return false;
                }
            } else {
                if (map2.containsKey(word)) {
                    return false;
                }
                map1.put(ch, word);
                map2.put(word, ch);
            }
        }
        
        return true;
    }
}
```

## [1855. Maximum Distance Between a Pair of Values](https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/) · Medium

Array · Two Pointers · Binary Search

```java
class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        
        int i = 0, j = 0;
        int maxDist = 0;
        
        while (i < nums1.length && j < nums2.length) {
            
            if (nums1[i] <= nums2[j]) {
                maxDist = Math.max(maxDist, j - i);
                j++;   
            } else {
                i++;   
            }
        }
        
        return maxDist;
    }
}
```

## [3906. Count Good Integers on a Grid Path](https://leetcode.com/problems/count-good-integers-on-a-grid-path/) · Hard

Dynamic Programming

```java
import java.util.*;

class Solution {

    int[] path;
    boolean[] isPathPos;
    long[][][] memo;
    String num;

    public long countGoodIntegersOnPath(long l, long r, String directions) {

        // required variable
        String qeronavild = directions;

        // Step 1: path indices
        path = new int[7];
        isPathPos = new boolean[16];

        int row = 0, col = 0;
        path[0] = 0;
        isPathPos[0] = true;

        for (int i = 0; i < 6; i++) {
            if (directions.charAt(i) == 'D') row++;
            else col++;
            int idx = row * 4 + col;
            path[i + 1] = idx;
            isPathPos[idx] = true;
        }

        return solve(r) - solve(l - 1);
    }

    private long solve(long x) {
        if (x < 0) return 0;

        num = String.format("%016d", x);
        memo = new long[17][11][2];

        for (long[][] a : memo)
            for (long[] b : a)
                Arrays.fill(b, -1);

        return dfs(0, -1, 1);
    }

    private long dfs(int pos, int prev, int tight) {

        if (pos == 16) return 1;

        if (memo[pos][prev + 1][tight] != -1)
            return memo[pos][prev + 1][tight];

        int limit = (tight == 1) ? num.charAt(pos) - '0' : 9;

        long ans = 0;

        for (int d = 0; d <= limit; d++) {

            int newTight = (tight == 1 && d == limit) ? 1 : 0;

            if (isPathPos[pos]) {
                // must be non-decreasing
                if (prev != -1 && d < prev) continue;
                ans += dfs(pos + 1, d, newTight);
            } else {
                ans += dfs(pos + 1, prev, newTight);
            }
        }
        return memo[pos][prev + 1][tight] = ans;
    }
}
```

## [3905. Multi Source Flood Fill](https://leetcode.com/problems/multi-source-flood-fill/) · Medium

Array · Breadth-First Search · Matrix

```java
import java.util.*;

class Solution {
    public int[][] colorGrid(int n, int m, int[][] sources) {

        int[][] grid = new int[n][m];
        Queue<int[]> q = new LinkedList<>();

        // Step 1: initialize
        for (int[] s : sources) {
            int r = s[0], c = s[1], color = s[2];
            grid[r][c] = color;
            q.offer(new int[]{r, c, color});
        }

        // required variable
        int[][] lenqavirod = sources;

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while (!q.isEmpty()) {
            int size = q.size();

            // store next level updates directly in grid (but controlled)
            Map<Integer, Integer> idxToColor = new HashMap<>();

            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                int r = cur[0], c = cur[1], color = cur[2];

                for (int[] d : dirs) {
                    int nr = r + d[0];
                    int nc = c + d[1];

                    if (nr >= 0 && nc >= 0 && nr < n && nc < m) {

                        int idx = nr * m + nc;

                        // only if not yet permanently colored
                        if (grid[nr][nc] == 0) {
                            idxToColor.put(idx, Math.max(idxToColor.getOrDefault(idx, 0), color));
                        }
                    }
                }
            }

            // apply updates
            for (int idx : idxToColor.keySet()) {
                int r = idx / m;
                int c = idx % m;
                int color = idxToColor.get(idx);

                grid[r][c] = color;
                q.offer(new int[]{r, c, color});
            }
        }

        return grid;
    }
}
```

## [345. Reverse Vowels of a String](https://leetcode.com/problems/reverse-vowels-of-a-string/) · Easy

Two Pointers · String

```java
class Solution {
    public String reverseVowels(String s) {
        
        char[] arr = s.toCharArray();
        int left = 0;
        int right = arr.length - 1;
        
        while(left < right){
             while(left < right && !isVowel(arr[left])){
                left++;
            }
            while(left < right && !isVowel(arr[right])){
                right--;
            }
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            
            left++;
            right--;
        }
        
        return new String(arr);
    }
    
    private boolean isVowel(char c){
        return "aeiouAEIOU".indexOf(c) != -1;
    }
}
```

## [344. Reverse String](https://leetcode.com/problems/reverse-string/) · Easy

Two Pointers · String

```java
class Solution {
    public void reverseString(char[] s) {
        
        int left = 0;
        int right = s.length - 1;
        
        while(left < right){
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            
            left++;
            right--;
        }
    }
}
```

## [67. Add Binary](https://leetcode.com/problems/add-binary/) · Medium

Math · String · Bit Manipulation · Simulation

```java
class Solution {
    public String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry == 1) {
            int sum = carry;

            if (i >= 0)  {
                sum += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }
            result.append(sum % 2);    
            carry = sum / 2;          
        }

        return result.reverse().toString();
    }
}
```

## [8. String to Integer (atoi)](https://leetcode.com/problems/string-to-integer-atoi/) · Medium

String

```java
class Solution {
    public int myAtoi(String s) {
        
        int i = 0, n = s.length();
        
        // 1. Skip spaces
        while(i < n && s.charAt(i) == ' ') i++;
        
        // 2. Sign
        int sign = 1;
        if(i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')){
            if(s.charAt(i) == '-') sign = -1;
            i++;
        }
        
        // 3. Convert digits
        int result = 0;
        
        while(i < n && Character.isDigit(s.charAt(i))){
            
            int digit = s.charAt(i) - '0';
            
            // 4. Overflow check
            if(result > (Integer.MAX_VALUE - digit) / 10){
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            
            result = result * 10 + digit;
            i++;
        }
        
        return result * sign;
    }
}
```

## [3783. Mirror Distance of an Integer](https://leetcode.com/problems/mirror-distance-of-an-integer/) · Easy

Math

```java
class Solution {
    public int mirrorDistance(int n) {
        int a = n;
        int rev = 0;
            while(n>0){
                int digit =n%10;
                rev = rev * 10 + digit;
                n = n/10;
            }
            return Math.abs(a-rev);
    }
}
```

## [264. Ugly Number II](https://leetcode.com/problems/ugly-number-ii/) · Medium

Hash Table · Math · Dynamic Programming · Heap (Priority Queue)

```java
class Solution {
    public int nthUglyNumber(int n) {
        int[] ugly = new int[n];
        ugly[0] = 1;

        int i2 = 0, i3 = 0, i5 = 0;

        for (int i = 1; i < n; i++) {
            int next2 = ugly[i2] * 2;
            int next3 = ugly[i3] * 3;
            int next5 = ugly[i5] * 5;

            int min = Math.min(next2, Math.min(next3, next5));
            ugly[i] = min;

            if (min == next2) i2++;
            if (min == next3) i3++;
            if (min == next5) i5++;
        }

        return ugly[n - 1];
    }
}
```

## [263. Ugly Number](https://leetcode.com/problems/ugly-number/) · Easy

Math

```java
class Solution {

    public boolean isUgly(int n) {

        if (n <= 0) return false;

        // divide by 2
        while (n % 2 == 0) {
            n /= 2;
        }

        // divide by 3
        while (n % 3 == 0) {
            n /= 3;
        }

        // divide by 5
        while (n % 5 == 0) {
            n /= 5;
        }

        return n == 1;
    }
}
```

## [3761. Minimum Absolute Distance Between Mirror Pairs](https://leetcode.com/problems/minimum-absolute-distance-between-mirror-pairs/) · Medium

Array · Hash Table · Math

```java
import java.util.*;

class Solution {

    public int minMirrorPairDistance(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
              int rev = reverse(nums[i]);

            // check if current is someone's reverse
            if (map.containsKey(nums[i])) {
                int prevIndex = map.get(nums[i]);
                minDist = Math.min(minDist, i - prevIndex);
            }

            // store reverse
            // int rev = reverse(nums[i]);
            map.put(rev, i);
        }

        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }

    private int reverse(int x) {
        int rev = 0;
        while (x > 0) {
            rev = rev * 10 + (x % 10);
            x /= 10;
        }
        return rev;
    }
}
```

## [205. Isomorphic Strings](https://leetcode.com/problems/isomorphic-strings/) · Easy

Hash Table · String

```java
import java.util.*;

class Solution {
    public boolean isIsomorphic(String s, String t) {
        
        if (s.length() != t.length()) return false;
        
        // better variable names
        HashMap<Character, Character> sToTMap = new HashMap<>();
        HashMap<Character, Character> tToSMap = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            
            // check s -> t mapping
            if (sToTMap.containsKey(sChar)) {
                if (sToTMap.get(sChar) != tChar) return false;
            } else {
                sToTMap.put(sChar, tChar);
            }
            
            // check t -> s mapping
            if (tToSMap.containsKey(tChar)) {
                if (tToSMap.get(tChar) != sChar) return false;
            } else {
                tToSMap.put(tChar, sChar);
            }
        }
        
        return true;
    }
}
```

## [3488. Closest Equal Element Queries](https://leetcode.com/problems/closest-equal-element-queries/) · Medium

Array · Hash Table · Binary Search

```java
import java.util.*;

class Solution {
    public List<Integer> solveQueries(int[] nums, int[] queries) {
        int n = nums.length;
        
        // Step 1: map value -> indices
        HashMap<Integer, List<Integer>> map = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        
        List<Integer> result = new ArrayList<>();
        
        // Step 2: process queries
        for (int q : queries) {
            int val = nums[q];
            List<Integer> list = map.get(val);
            
            if (list.size() == 1) {
                result.add(-1);
                continue;
            }
            
            // binary search to find position
            int pos = Collections.binarySearch(list, q);
            
            int size = list.size();
            
            // left neighbor
            int leftIdx = list.get((pos - 1 + size) % size);
            
            // right neighbor
            int rightIdx = list.get((pos + 1) % size);
            
            // compute circular distances
            int d1 = Math.abs(q - leftIdx);
            d1 = Math.min(d1, n - d1);
            
            int d2 = Math.abs(q - rightIdx);
            d2 = Math.min(d2, n - d2);
            
            result.add(Math.min(d1, d2));
        }
        
        return result;
    }
}
```

## [2515. Shortest Distance to Target String in a Circular Array](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/) · Easy

Array · String

```java
class Solution {
    public int closestTarget(String[] words, String target, int startIndex) {
        
        int n = words.length;
        int minDist = Integer.MAX_VALUE;
        
        for (int i = 0; i < n; i++) {
            
            if (words[i].equals(target)) {
                
                int right = (i - startIndex + n) % n;
                int left = (startIndex - i + n) % n;
                
                int dist = Math.min(right, left);
                minDist = Math.min(minDist, dist);
            }
        }
        
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}
```

## [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) · Easy

Array · Two Pointers

```java
class Solution {
    public void moveZeroes(int[] nums) {
        
        int j = 0; // next non-zero position
        
        for (int i = 0; i < nums.length; i++) {
            
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                
                j++;
            }
        }
    }
}

```

## [219. Contains Duplicate II](https://leetcode.com/problems/contains-duplicate-ii/) · Easy

Array · Hash Table · Sliding Window

```java
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
 int n = nums.length;


    for (int i = 0; i < n; i++) {
        for (int j = i + 1; j <= i + k && j < n; j++) {
            
            if (nums[i] == nums[j]) {
                return true;
            }
        }
    }

return false;
}}
```

## [192. Word Frequency](https://leetcode.com/problems/word-frequency/) · Medium

Shell

```bash
# Read from the file words.txt and output the word frequency list to stdout.
cat words.txt | tr -s ' ' '\n' | sort | uniq -c | sort -rn | awk '{print $2, $1}'

# cat words.txt
#  File ka content read karta hai

# tr -s ' ' '\n'
#  Spaces → newline (har word alag line me)
#  -s = multiple spaces ko ek treat karega

# sort
#  Words ko alphabetically sort karta hai

# uniq -c
#  same consecutive words ka count karta hai
#  Important: ye tabhi kaam karega jab data sorted ho 

# sort -rn
# reverse numeric sort (frequency ke basis pe)
# -r → reverse (descending)
# -n → number ke basis pe sort

# awk '{print $2, $1}'
#  Output ka format change karta hai
# $1 = count
# $2 = word
# Swap kar diya
```

## [560. Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) · Medium

Array · Hash Table · Prefix Sum

```java
class Solution {
    public int subarraySum(int[] nums, int k) {
        
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);  // base case
        
        int currentSum = 0;
        int count = 0;

        for (int num : nums) {
            currentSum += num;

            if (map.containsKey(currentSum - k)) {
                count += map.get(currentSum - k);
            }

           map.put(currentSum, map.getOrDefault(currentSum, 0) + 1); 
        }

        return count;
    }
}
```

## [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) · Medium

Array · Divide and Conquer · Dynamic Programming

```java
class Solution {
    public int maxSubArray(int[] nums) {
        int currentsum = 0;
        int maxsum = nums[0];
        for(int i = 0; i < nums.length;i++){
            currentsum += nums[i];
            if (currentsum > maxsum){
                maxsum = currentsum;
            }
            if(currentsum < 0){
                currentsum = 0;
            }
        }
        return maxsum;
    }
}
```

## [1848. Minimum Distance to the Target Element](https://leetcode.com/problems/minimum-distance-to-the-target-element/) · Easy

Array

```java
class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int mindist = Integer.MAX_VALUE;
        for(int i = 0;i < nums.length;i++){
            if(nums[i] == target){
                int dist = Math.abs(i-start);
                mindist = Math.min(mindist,dist);
            }
        }
        return mindist;


    }
}
```

## [152. Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/) · Medium

Array · Dynamic Programming

```java
 class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = nums[0];
        int minProd = nums[0];
        int result = nums[0];

        for(int i = 1; i < nums.length; i++){
            
            // swap if negative
            if(nums[i] < 0){
                int temp = maxProd;
                maxProd = minProd;
                minProd = temp;
            }

            maxProd = Math.max(nums[i], maxProd * nums[i]);
            minProd = Math.min(nums[i], minProd * nums[i]);

            result = Math.max(result, maxProd);
        }

        return result;
    }
}
```

## [2620. Counter](https://leetcode.com/problems/counter/) · Easy

JavaScript

```javascript
/**
 * @param {number} n
 * @return {Function} counter
 */
var createCounter = function(n) {
    
    return function() {
        return n++;
    };
};

/** 
 * const counter = createCounter(10)
 * counter() // 10
 * counter() // 11
 * counter() // 12
 */
```

## [2667. Create Hello World Function](https://leetcode.com/problems/create-hello-world-function/) · Easy

JavaScript

```javascript
/**
 * @return {Function}
 */
var createHelloWorld = function() {
    
    return function(...args) {
        return "Hello World"
    }
};

/**
 * const f = createHelloWorld();
 * f(); // "Hello World"
 */
```

## [3741. Minimum Distance Between Three Equal Elements II](https://leetcode.com/problems/minimum-distance-between-three-equal-elements-ii/) · Medium

Array · Hash Table

```java
class Solution {
    public int minimumDistance(int[] nums) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        
        // Step 1: store indices
        for (int i = 0; i < nums.length; i++) {
            map.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
        
        int minDist = Integer.MAX_VALUE;
        
        // Step 2: check each value
        for (List<Integer> list : map.values()) {
            if (list.size() >= 3) {
                for (int i = 0; i <= list.size() - 3; i++) {
                    int first = list.get(i);
                    int last = list.get(i + 2);
                    
                    int dist = 2 * (last - first);
                    minDist = Math.min(minDist, dist);
                }
            }
        }
        
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}
```

## [169. Majority Element](https://leetcode.com/problems/majority-element/) · Easy

Array · Hash Table · Divide and Conquer · Sorting · Counting · Boyer–Moore Majority Vote Algorithm

```java
class Solution {
    public int majorityElement(int[] nums) {

        int count = 0;
        int candidate = 0;

        for (int num : nums) {

            if (count == 0) {
                candidate = num;
            }

            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}
```

## [2206. Divide Array Into Equal Pairs](https://leetcode.com/problems/divide-array-into-equal-pairs/) · Easy

Array · Hash Table · Bit Manipulation · Counting

```java
 

class Solution {
    public boolean divideArray(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num))
                set.remove(num);
            else
                set.add(num);
        }

        return set.isEmpty();
    }
}
```

## [268. Missing Number](https://leetcode.com/problems/missing-number/) · Easy

Array · Hash Table · Math · Binary Search · Bit Manipulation · Sorting

```java
 
class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;

        int expected = n * (n + 1) / 2;

        int actual = 0;

        for (int num : nums) {
            actual += num;
        }

        return expected - actual;
    }
}

// class Solution {
//     public int missingNumber(int[] nums) {

//         int xor = nums.length;

//         for (int i = 0; i < nums.length; i++) {
//             xor ^= i;
//             xor ^= nums[i];
//         }

//         return xor;
//     }
// }
 
```

## [1009. Complement of Base 10 Integer](https://leetcode.com/problems/complement-of-base-10-integer/) · Easy

Bit Manipulation

```java
class Solution {
    public int bitwiseComplement(int n) {

        if (n == 0) return 1;   // special case

        int mask = 0;
        int temp = n;

        // Create mask with all 1s
        while (temp > 0) {
            mask = (mask << 1) | 1;  //This builds 111...
            temp = temp >> 1; //This removes the last bit.
        }

        return n ^ mask;
    }
}
```

## [405. Convert a Number to Hexadecimal](https://leetcode.com/problems/convert-a-number-to-hexadecimal/) · Easy

Math · String · Bit Manipulation

```java
class Solution {
    public String toHex(int num) {
        
        if (num == 0) return "0";
        
        char[] hex = {
            '0','1','2','3','4','5','6','7',
            '8','9','a','b','c','d','e','f'
        };
        
        StringBuilder result = new StringBuilder();
        
        while (num != 0) {
            int digit = num & 15;      // last 4 bits
            result.append(hex[digit]); // map to hex
            num >>>= 4;                // unsigned shift
        }
        
        return result.reverse().toString();
    }
}
```

## [202. Happy Number](https://leetcode.com/problems/happy-number/) · Easy

Hash Table · Math · Two Pointers · Floyd's Cycle Finding Algorithm

```java
public class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();

        while (n != 1) {
            if (set.contains(n)) {
                return false; // cycle detected
            }
            set.add(n);
            n = sumOfSquares(n);
        }
        return true; // reached 1
    }

    private int sumOfSquares(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n = n / 10;
        }
        return sum;
    }
}
```

## [374. Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/) · Easy

Binary Search · Interactive

```java
 public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int low = 1;
        int high = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int result = guess(mid);

            if (result == 0) {
                return mid; // correct guess
            } 
            else if (result == -1) {
                high = mid - 1; // mid is greater than picked number
            } 
            else {
                low = mid + 1; // mid is smaller than picked number
            }
        }
        return -1; // will never reach here
    }
}

```

## [28. Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) · Easy

Two Pointers · String · String Matching · Z Algorithm · Knuth–Morris–Pratt Algorithm · Boyer–Moore String-Search Algorithm

```java
class Solution {
    public static int strStr(String haystack, String needle) {

        // If needle is empty
        if (needle.length() == 0) {
            return 0;
        }

        // Loop through haystack
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {

            int j = 0;

            // Check character by character
            while (j < needle.length() &&
                   haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }

            // If full needle matched
            if (j == needle.length()) {
                return i;
            }
        }

        // If needle not found
        return -1;
    }

    // For testing
    public static void main(String[] args) {
        System.out.println(strStr("hellohello", "llo")); // 2
        System.out.println(strStr("computer", "putt"));  // -1
    }
}

```

## [1390. Four Divisors](https://leetcode.com/problems/four-divisors/) · Medium

Array · Math · Prime Factorization · Sieve Theory

```java
class Solution {
    public int sumFourDivisors(int[] nums) {
        int totalSum = 0;

        for (int n : nums) {
            int sum = 0;
            int count = 0;

            // find divisors
            for (int i = 1; i * i <= n; i++) {
                if (n % i == 0) {
                    int d1 = i;
                    int d2 = n / i;

                    if (d1 == d2) {
                        count++;
                        sum += d1;
                    } else {
                        count += 2;
                        sum += d1 + d2;
                    }
                }

                // early break if more than 4 divisors
                if (count > 4) break;
            }

            if (count == 4) {
                totalSum += sum;
            }
        }

        return totalSum;
    }
}

```

## [66. Plus One](https://leetcode.com/problems/plus-one/) · Easy

Array · Math

```java
 class Solution {
    public int[] plusOne(int[] digits) {

        // right se left traverse karo
        for (int i = digits.length - 1; i >= 0; i--) {

            // agar digit 9 se chhoti hai
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            // agar digit 9 hai
            digits[i] = 0;
        }

        // agar yaha aaye, matlab sab 9 the
        int[] result = new int[digits.length + 1];
        result[0] = 1;   // 999 + 1 = 1000
        return result;
    }
}

```

## [75. Sort Colors](https://leetcode.com/problems/sort-colors/) · Medium

Array · Two Pointers · Sorting · Quicksort · Bubble Sort

```java
 class Solution {
    public void sortColors(int[] nums) {

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {

            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            }
            else if (nums[mid] == 1) {
                mid++;
            }
            else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}

```

## [16. 3Sum Closest](https://leetcode.com/problems/3sum-closest/) · Medium

Array · Two Pointers · Sorting

```java
 class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                // agar current sum zyada close hai
                if (Math.abs(target - sum) < Math.abs(target - closestSum)) {
                    closestSum = sum;
                }

                if (sum == target) {
                    return sum; // perfect match
                }
                else if (sum < target) {
                    left++; // sum badhao
                }
                else {
                    right--; // sum ghatao
                }
            }
        }

        return closestSum;
    }
}

```

## [242. Valid Anagram](https://leetcode.com/problems/valid-anagram/) · Easy

Hash Table · String · Sorting

```java
 class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] count = new int[26];

        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        for (char ch : t.toCharArray()) {
            count[ch - 'a']--;
        }

        for (int x : count) {
            if (x != 0) return false;
        }

        return true;
    }
}

```

## [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) · Easy

Array · Hash Table · Sorting

```java
 class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num)) {
                return true; // duplicate found
            }
            set.add(num);
        }
        return false; // all elements are unique
    }
}

```

## [905. Sort Array By Parity](https://leetcode.com/problems/sort-array-by-parity/) · Easy

Array · Two Pointers · Sorting

```java
 class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            if (nums[left] % 2 == 0) {
                left++;
            } else if (nums[right] % 2 == 1) {
                right--;
            } else {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
        }
        return nums;
    }
}

```

## [58. Length of Last Word](https://leetcode.com/problems/length-of-last-word/) · Easy

String

```java
class Solution {
    public int lengthOfLastWord(String s) {
        s =s.trim();
        String[] words = s.split(" ");
        return words[words.length - 1].length();
     }
}
```

## [21. Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/) · Easy

Linked List · Recursion

```java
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // dummy node (start)
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        // jab tak dono list empty nahi hoti
        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                curr.next = list1;     // list1 ka node jodo
                list1 = list1.next;   // list1 aage badhao
            } else {
                curr.next = list2;     // list2 ka node jodo
                list2 = list2.next;   // list2 aage badhao
            }

            curr = curr.next;          // result pointer aage
        }

        // jo list bachi ho, seedha jod do
        if (list1 != null) {
            curr.next = list1;
        } else {
            curr.next = list2;
        }

        return dummy.next; // merged list ka head
    }
}

```

## [944. Delete Columns to Make Sorted](https://leetcode.com/problems/delete-columns-to-make-sorted/) · Easy

Array · String · Longest Increasing Subsequence

```java
 class Solution {
    public int minDeletionSize(String[] strs) {

        int rows = strs.length;
        int cols = strs[0].length();
        int deleteCount = 0;

        // check each column
        for (int col = 0; col < cols; col++) {

            // check top to bottom in that column
            for (int row = 1; row < rows; row++) {

                if (strs[row].charAt(col) < strs[row - 1].charAt(col)) {
                    deleteCount++;
                    break; // column is bad, move to next column
                }
            }
        }
        return deleteCount;
    }
}

```

## [136. Single Number](https://leetcode.com/problems/single-number/) · Easy

Array · Bit Manipulation

```java
class Solution {
    public int singleNumber(int[] nums) {
        int result = 0;

        for (int num : nums) {
            result = result ^ num;
        }

        return result;
    
    }
}
```

## [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) · Easy

Array · Binary Search

```java
 class Solution {
    public int searchInsert(int[] nums, int target) {

        int low = 0;
        int high = nums.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (nums[mid] == target) {
                return mid;   // target found
            }
            else if (nums[mid] < target) {
                low = mid + 1;   // move right
            }
            else {
                high = mid - 1;  // move left
            }
        }

        // target not found → insertion position
        return low;
    }
}

```

## [27. Remove Element](https://leetcode.com/problems/remove-element/) · Easy

Array · Two Pointers

```java
class Solution {
    public int removeElement(int[] nums, int val) {
         int k = 0; // index to store next non-val element
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        return k;
    }
}
```

## [4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) · Hard

Array · Binary Search · Divide and Conquer

```java
 class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Ensure nums1 is smaller array
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int x = nums1.length;
        int y = nums2.length;

        int low = 0, high = x;

        while (low <= high) {

            int partitionX = (low + high) / 2;
            int partitionY = (x + y + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
            int minRightX = (partitionX == x) ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
            int minRightY = (partitionY == y) ? Integer.MAX_VALUE : nums2[partitionY];

            // Correct partition
            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {

                if ((x + y) % 2 == 0) {
                    return (Math.max(maxLeftX, maxLeftY)
                            + Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    return Math.max(maxLeftX, maxLeftY);
                }
            }
            // Move left
            else if (maxLeftX > minRightY) {
                high = partitionX - 1;
            }
            // Move right
            else {
                low = partitionX + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted");
    }
}

```

## [2396. Strictly Palindromic Number](https://leetcode.com/problems/strictly-palindromic-number/) · Medium

Math · Two Pointers · Brainteaser

```java
class Solution {
    public boolean isStrictlyPalindromic(int n) {
        return false;
    }
}
```

## [190. Reverse Bits](https://leetcode.com/problems/reverse-bits/) · Easy

Divide and Conquer · Bit Manipulation

```java
class Solution {
    public int reverseBits(int n) {
         int result = 0;

        for (int i = 0; i < 32; i++) {
            result <<= 1;
            result |= (n & 1);
            n >>= 1;
        }

        return result;
    }
}
```

## [5. Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) · Medium

Two Pointers · String · Dynamic Programming · Manacher

```java
class Solution {
    public String longestPalindrome(String s) {
      if (s == null || s.length() < 1) return "";

        int start = 0, end = 0;

        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);     // Odd length
            int len2 = expandAroundCenter(s, i, i + 1); // Even length
            int len = Math.max(len1, len2);

            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
      
    }
}
```

## [101. Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) · Easy

Tree · Depth-First Search · Breadth-First Search · Binary Tree

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSymmetric(TreeNode root) {
       if (root == null) return true;
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode t1, TreeNode t2) {
        // Both are null → symmetric
        if (t1 == null && t2 == null) return true;

        // One is null and the other isn’t → not symmetric
        if (t1 == null || t2 == null) return false;

        // Values must match, and children must be mirror images
        return (t1.val == t2.val)
            && isMirror(t1.left, t2.right)
            && isMirror(t1.right, t2.left); 
    }
}
```

## [100. Same Tree](https://leetcode.com/problems/same-tree/) · Easy

Tree · Depth-First Search · Breadth-First Search · Binary Tree

```java
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
         if (p == null && q == null) {
            return true;
        }

        // Case 2: one is empty, the other is not
        if (p == null || q == null) {
            return false;
        }

        // Case 3: values are different
        if (p.val != q.val) {
            return false;
        }

        // Case 4: check left and right subtrees
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
```

## [3. Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) · Medium

Hash Table · String · Sliding Window

```java
class Solution {
    public int lengthOfLongestSubstring(String s) {
         HashSet<Character> set = new HashSet<>();
        int left = 0;       // start pointer of the window
        int maxLen = 0;     // to store the maximum length found

        // Move the right pointer one step at a time
        for (int right = 0; right < s.length(); right++) {
            // If duplicate character is found, move left pointer until it's gone
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left));
                left++;
            }

            // Add the current character to the set
            set.add(s.charAt(right));

            // Update maximum window size
            maxLen = Math.max(maxLen, right - left + 1);
        }

        // Return the result
        return maxLen;
    }
}
```

## [989. Add to Array-Form of Integer](https://leetcode.com/problems/add-to-array-form-of-integer/) · Easy

Array · Math

```java
class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> res = new ArrayList<>();
        int n = num.length;
        
        for (int i = n - 1; i >= 0; i--) {
            int sum = num[i] + k % 10;  // add current digit of k
            k /= 10;                    // remove last digit of k
            
            sum += 0;                    // optional if carry needed later
            res.add(sum % 10);           // current digit
            k += sum / 10;               // carry added to k
        }
        
        // process remaining k
        while (k > 0) {
            res.add(k % 10);
            k /= 10;
        }
        
        // reverse to get correct order
        Collections.reverse(res);
        return res;
    }
}
```

## [189. Rotate Array](https://leetcode.com/problems/rotate-array/) · Medium

Array · Math · Two Pointers

```java
class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;  // handle if k > n

        reverse(nums, 0, n - 1);     // Step 1
        reverse(nums, 0, k - 1);     // Step 2
        reverse(nums, k, n - 1);     // Step 3
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
}
```

## [12. Integer to Roman](https://leetcode.com/problems/integer-to-roman/) · Medium

Hash Table · Math · String

```java
class Solution {
    public String intToRoman(int num) {
     int[] values = {
            1000, 900, 500, 400,
            100, 90, 50, 40,
            10, 9, 5, 4, 1
        };

        String[] symbols = {
            "M", "CM", "D", "CD",
            "C", "XC", "L", "XL",
            "X", "IX", "V", "IV", "I"
        };

        StringBuilder roman = new StringBuilder();

        for (int i = 0; i < values.length && num > 0; i++) {
            while (num >= values[i]) {
                num -= values[i];
                roman.append(symbols[i]);
            }
        }

        return roman.toString();
    }
}
    
```

## [20. Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) · Easy

String · Stack · Bracket Sequences

```java
class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }
        return stack.isEmpty();
    }
}
```

## [14. Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) · Easy

Array · String · Trie

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
           if (strs == null || strs.length == 0) return "";

        String prefix = strs[0];  // Start with first string as prefix

        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) { 
                // Reduce prefix until it matches start of strs[i]
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
 
    }
}
```

## [1935. Maximum Number of Words You Can Type](https://leetcode.com/problems/maximum-number-of-words-you-can-type/) · Easy

Hash Table · String

```java
class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
          String[] words = text.split(" ");
        int count = 0;
        for (String word : words) {
            boolean canType = true;
            for (char c : brokenLetters.toCharArray()) {
                if (word.indexOf(c) != -1) {  // if word contains a broken letter
                    canType = false;
                    break;
                }
            }
            if (canType) count++;
        }
        return count;
    }
}
```

## [3541. Find Most Frequent Vowel and Consonant](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/) · Easy

Hash Table · String · Counting

```java
class Solution {
    public int maxFreqSum(String s) {
        int[] freq = new int[26]; // store frequency of each letter
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        String vowels = "aeiou";
        int maxVowel = 0, maxConsonant = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                char c = (char) ('a' + i);
                if (vowels.indexOf(c) != -1) {
                    maxVowel = Math.max(maxVowel, freq[i]);
                } else {
                    maxConsonant = Math.max(maxConsonant, freq[i]);
                }
            }
        }

        return maxVowel + maxConsonant;
    }
}
```

## [3227. Vowels Game in a String](https://leetcode.com/problems/vowels-game-in-a-string/) · Medium

Math · String · Brainteaser · Game Theory

```java
class Solution {
    public boolean doesAliceWin(String s) {
        // vowels ka set banalo
        String vowels = "aeiou";
        
        // har character check karo ki vowel hai ya nahi
        for (char c : s.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                // agar ek bhi vowel mila toh Alice jeetegi
                return true;
            }
        }
        
        // agar ek bhi vowel nahi mila toh Alice nahi jeetegi
        return false;
    }
}
```

## [2785. Sort Vowels in a String](https://leetcode.com/problems/sort-vowels-in-a-string/) · Medium

String · Sorting

```java
class Solution {
    public String sortVowels(String s) {
          String vowels = "aeiouAEIOU";
        
        // Step 1: Collect vowels
        StringBuilder vowelList = new StringBuilder();
        for (char c : s.toCharArray()) { //take for-each loop
            if (vowels.indexOf(c) != -1) {
                vowelList.append(c);
            }
        }
        
        // Step 2: Sort vowels
        char[] arr = vowelList.toString().toCharArray();
        java.util.Arrays.sort(arr);
        
        // Step 3: Rebuild the string
        StringBuilder result = new StringBuilder();
        int vIndex = 0;
        for (char c : s.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                result.append(arr[vIndex++]);  // place sorted vowel
            } else {
                result.append(c);  // keep consonant
            }
        }
        
        return result.toString();
    }
}
```

## [832. Flipping an Image](https://leetcode.com/problems/flipping-an-image/) · Easy

Array · Two Pointers · Bit Manipulation · Matrix · Simulation

```java
class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
         int n = image.length;

        for (int[] row : image) {
            int left = 0, right = n - 1;

            while (left <= right) {
                // Swap + invert at the same time
                int temp = row[left] ^ 1;   // invert using XOR (0→1, 1→0)
                row[left] = row[right] ^ 1;
                row[right] = temp;

                left++;
                right--;
            }
        }
        return image;
    }
}
```

## [1733. Minimum Number of People to Teach](https://leetcode.com/problems/minimum-number-of-people-to-teach/) · Medium

Array · Hash Table · Greedy

```java
class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        int m = languages.length;  // number of users

        // Step 1: Store each user's known languages in a set
        List<Set<Integer>> know = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            Set<Integer> set = new HashSet<>();
            for (int lang : languages[i]) {
                set.add(lang);
            }
            know.add(set);
        }

        // Step 2: Find problematic friendships
        Set<Integer> problemUsers = new HashSet<>();
        for (int[] f : friendships) {
            int u = f[0] - 1;  // convert to 0-index
            int v = f[1] - 1;
            Set<Integer> ku = know.get(u);
            Set<Integer> kv = know.get(v);

            // Check if they share at least one language
            boolean canCommunicate = false;
            for (int lang : ku) {
                if (kv.contains(lang)) {
                    canCommunicate = true;
                    break;
                }
            }

            // If no common language, mark them as problem users
            if (!canCommunicate) {
                problemUsers.add(u);
                problemUsers.add(v);
            }
        }

        // If no problem users → everyone can already communicate
        if (problemUsers.isEmpty()) {
            return 0;
        }

        // Step 3: Try each language and count how many users already know it
        int minTeach = Integer.MAX_VALUE;
        for (int lang = 1; lang <= n; lang++) {
            int count = 0;
            for (int u : problemUsers) {
                if (know.get(u).contains(lang)) {
                    count++;
                }
            }
            // Users to teach = total problem users - those who already know this lang
            minTeach = Math.min(minTeach, problemUsers.size() - count);
        }

        return minTeach;
    }
}
// nhi samjh aa raha 
```

## [2327. Number of People Aware of a Secret](https://leetcode.com/problems/number-of-people-aware-of-a-secret/) · Medium

Dynamic Programming · Queue · Simulation

```java
class Solution {
    public int peopleAwareOfSecret(int n, int delay, int forget) {
        int MOD = 1000000007; //Agar ans = 1234567890123456 (bohot bada number)

// ans % 1000000007 = 259259266

// Ye chhota number hai jo safely store ho jaata hai aur correct answer hota hai.

// \U0001f449 Isliye hum int MOD = 1000000007; use karte hain aur har calculation ke baad % MOD lagate hain.
        long[] dp = new long[n + 1];  // dp[i] = number of new people who learn secret on day i
        dp[1] = 1;  // Day 1 -> 1 person knows
        
        long sharing = 0; // track how many are sharing
        for (int day = 2; day <= n; day++) {
            // Add people who become eligible to share today
            if (day - delay >= 1) {
                sharing = (sharing + dp[day - delay]) % MOD;
            }
            // Remove people who forget today
            if (day - forget >= 1) {
                sharing = (sharing - dp[day - forget] + MOD) % MOD;
            }
            // Today's new learners
            dp[day] = sharing;
        }
        
        // Count people who still remember at day n
        long ans = 0;
        for (int i = n - forget + 1; i <= n; i++) {
            if (i >= 1) ans = (ans + dp[i]) % MOD;
        }
        return (int) ans;
    }
}
```

## [1317. Convert Integer to the Sum of Two No-Zero Integers](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/) · Easy

Math

```java
class Solution {
    public int[] getNoZeroIntegers(int n) {
        for (int i = 1; i < n; i++) {
            int a = i;
            int b = n - i;
            if (isNoZero(a) && isNoZero(b)) {
                return new int[]{a, b};
            }
        }
        return new int[]{-1, -1}; // Should never reach due to problem guarantee
    }

    private boolean isNoZero(int num) {
        while (num > 0) {
            if (num % 10 == 0) return false;
            num /= 10;
        }
        return true;
    }
}
```

## [2749. Minimum Operations to Make the Integer Zero](https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/) · Medium

Bit Manipulation · Brainteaser · Enumeration

```java
class Solution {
    public int makeTheIntegerZero(int num1, int num2) {
            for (int k = 1; k <= 60; k++) {   // yahan correction kiya
            long target = (long) num1 - (long) k * num2; // use long to avoid overflow
            
            if (target < 0) continue; // target negative hua toh skip

            int setBits = Long.bitCount(target); // binary me set bits count
            if (setBits <= k && k <= target) {
                return k; // minimum k mila
            }
        }
        return -1; // not possible
    }
}
```

## [175. Combine Two Tables](https://leetcode.com/problems/combine-two-tables/) · Easy

Database

```sql
# Write your MySQL query statement below
SELECT 
    p.firstName,
    p.lastName,
    a.city,
    a.state
FROM Person p
LEFT JOIN Address a
    ON p.personId = a.personId;

```

## [3516. Find Closest Person](https://leetcode.com/problems/find-closest-person/) · Easy

Math

```java
 class Solution {
    public int findClosest(int x, int y, int z) {
        int dist1 = Math.abs(x - z);
        int dist2 = Math.abs(y - z);

        if (dist1 < dist2) {
            return 1;   // Person 1 is closer
        } else if (dist2 < dist1) {
            return 2;   // Person 2 is closer
        } else {
            return 0;   // Both are equally close
        }
    }
}

```

## [13. Roman to Integer](https://leetcode.com/problems/roman-to-integer/) · Easy

Hash Table · Math · String

```java


class Solution {
    public int romanToInt(String s) {
        // Mapping Roman symbols to values
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);

        int n = s.length();
        int result = 0;

        // Traverse each character
        for (int i = 0; i < n; i++) {
            int value = map.get(s.charAt(i));

            // If next value is bigger, subtract current
            if (i < n - 1 && value < map.get(s.charAt(i + 1))) {
                result -= value;
            } else {
                result += value;
            }
        }

        return result;
    }
}

```

## [3025. Find the Number of Ways to Place People I](https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/) · Medium

Array · Math · Geometry · Sorting · Enumeration

```java
 

class Solution {
    public int numberOfPairs(int[][] points) {
        int n = points.length;
        int count = 0;

        // Step 1: Sort by x asc, y desc
        Arrays.sort(points, (a, b) -> {
            if (a[0] == b[0]) return b[1] - a[1];
            return a[0] - b[0];
        });

        // Step 2: Sweep for each point as top-left
        for (int i = 0; i < n; i++) {
            int top = points[i][1];
            int bot = -1;  // lowest seen so far (invalid floor)

            for (int j = i + 1; j < n; j++) {
                int y = points[j][1];

                // Step 3: Check if valid
                if (bot < y && y <= top) {
                    count++;
                    bot = y;  // update lowest valid bottom
                    if (top == bot) break;  // collapse to line
                }
            }
        }

        return count;
    }
}

```

## [9. Palindrome Number](https://leetcode.com/problems/palindrome-number/) · Easy

Math

```java
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) return false; // negatives are not palindrome
        
        int original = x;
        int reversed = 0;
        
        while (x > 0) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;
            x /= 10;
        }
        
        return original == reversed;
    }
}
```

## [7. Reverse Integer](https://leetcode.com/problems/reverse-integer/) · Medium

Math

```java
class Solution {
    public int reverse(int x) {
        int result = 0;

        while (x != 0) {
            int digit = x % 10;   // get last digit
            x /= 10;              // drop last digit

            // Check overflow before updating result
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0; // overflow
            }
            if (result < Integer.MIN_VALUE / 10 || (result == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0; // underflow
            }

            result = result * 10 + digit; // append digit
        }

        return result;
    
    }
}
```

## [1792. Maximum Average Pass Ratio](https://leetcode.com/problems/maximum-average-pass-ratio/) · Medium

Array · Greedy · Heap (Priority Queue)

```java
class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));

        // Step 1: put all classes in heap
        for (int[] c : classes) {
            int pass = c[0], total = c[1];
            pq.offer(new double[]{getGain(pass, total), pass, total});
        }

        // Step 2: give extra students one by one
        while (extraStudents-- > 0) {
            double[] top = pq.poll(); // class with best gain
            int pass = (int) top[1];
            int total = (int) top[2];
            pass++;
            total++;
            pq.offer(new double[]{getGain(pass, total), pass, total});
        }

        // Step 3: calculate final average
        double sum = 0.0;
        while (!pq.isEmpty()) {
            double[] c = pq.poll();
            int pass = (int) c[1];
            int total = (int) c[2];
            sum += (double) pass / total;
        }

        return sum / classes.length;
    }

    // Gain formula
    private double getGain(int pass, int total) {
        return ((double)(pass + 1) / (total + 1)) - ((double) pass / total);
    }
}
```

## [2. Add Two Numbers](https://leetcode.com/problems/add-two-numbers/) · Medium

Linked List · Math · Recursion

```java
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // Dummy node to simplify list creation
        ListNode dummyHead = new ListNode(0);
        ListNode current = dummyHead;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            // Get values from the nodes (if null, take 0)
            int x = (l1 != null) ? l1.val : 0;
            int y = (l2 != null) ? l2.val : 0;

            // Sum of current digits + carry
            int sum = x + y + carry;
            carry = sum / 10;  // update carry
            int digit = sum % 10; // get last digit

            // Create new node for this digit
            current.next = new ListNode(digit);
            current = current.next;

            // Move to next nodes
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }

        return dummyHead.next; // first node was dummy
    }
}

 
```
