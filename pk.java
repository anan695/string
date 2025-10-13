//revese words in an sentence

// public class pk {
//     public static String reverseWords(String sentence) {
//     String[] words = sentence.split(" ");
//     StringBuilder sb = new StringBuilder();
//     for (int i = words.length - 1; i >= 0; i--) {
//         sb.append(words[i]).append(" ");
//     }
//     return sb.toString().trim();
// }
// }



//check for notation
// public class pk {
//     public static boolean isRotation(String s1, String s2) {
//     return s1.length() == s2.length() && (s1 + s1).contains(s2);
// }

    
// }


//run length coding
// public static String runLengthEncode(String s) {
//     StringBuilder sb = new StringBuilder();
//     int count = 1;
//     for (int i = 1; i <= s.length(); i++) {
//         if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
//             count++;
//         } else {
//             sb.append(s.charAt(i - 1)).append(count);
//             count = 1;
//         }
//     }
//     return sb.toString();
// }



//first non repeating character
// public class pk {
//     public static Character firstUniqueChar(String s) {
//     map<Character, Integer> map = new pk();
//     for (char c : s.toCharArray()) {
//         map.put(c, map.getOrDefault(c, 0) + 1);
//     }
//     for (Map.Entry<Character, Integer> entry : map.entrySet()) {
//         if (entry.getValue() == 1) return entry.getKey();
//     }
//     return null;
// }

    
// }


//remove character
// public static String removeChars(String str1, String str2) {
//     Set<Character> set = new HashSet<>();
//     for (char c : str2.toCharArray()) set.add(c);
//     StringBuilder sb = new StringBuilder();
//     for (char c : str1.toCharArray()) {
//         if (!set.contains(c)) sb.append(c);
//     }
//     return sb.toString();
// }

//count vowel and consonants
// public static void countVowelsConsonants(String s) {
//     int vowels = 0, consonants = 0;
//     String vowelsSet = "aeiouAEIOU";
//     for (char c : s.toCharArray()) {
//         if (Character.isLetter(c)) {
//             if (vowelsSet.indexOf(c) != -1) vowels++;
//             else consonants++;
//         }
//     }
//     System.out.println("Vowels: " + vowels + ", Consonants: " + consonants);
// }


//check for anangram
// public static boolean isAnagram(String s1, String s2) {
//     char[] a = s1.toCharArray();
//     char[] b = s2.toCharArray();
//     arrays.sort(a);
//     Arrays.sort(b);
//     return Arrays.equals(a, b);
// }


//find all duplicates in string
// import java.util.HashMap;
// import java.util.HashSet;
// import java.util.Map;
// import java.util.Set;

// public static Set<Character> findDuplicates(String s) {
//     Set<Character> seen = new HashSet<>();
//     Set<Character> duplicates = new HashSet<>();
//     for (char c : s.toCharArray()) {
//         if (!seen.add(c)) duplicates.add(c);
//     }
//     return duplicates;
// }


//convert to title case
// public static String toTitleCase(String s) {
//     String[] words = s.split(" ");
//     StringBuilder sb = new StringBuilder();
//     for (String word : words) {
//         sb.append(Character.toUpperCase(word.charAt(0)))
//           .append(word.substring(1)).append(" ");
//     }
//     return sb.toString().trim();
// }

//longest sustring
// public static String longestUniqueSubstring(String s) {
//     Map<Character, Integer> map = new HashMap<>();
//     int start = 0, maxLen = 0;
//     String result = "";
//     for (int end = 0; end < s.length(); end++) {
//         char c = s.charAt(end);
//         if (map.containsKey(c)) start = Math.max(start, map.get(c) + 1);
//         map.put(c, end);
//         if (end - start + 1 > maxLen) {
//             maxLen = end - start + 1;
//             result = s.substring(start, end + 1);
//         }
//     }
//     return result;
// }




//longest palindromic
// public static String longestPalindrome(String s) {
//     String res = "";
//     for (int i = 0; i < s.length(); i++) {
//         String p1 = expand(s, i, i);
//         String p2 = expand(s, i, i + 1);
//         if (p1.length() > res.length()) res = p1;
//         if (p2.length() > res.length()) res = p2;
//     }
//     return res;
// }

// private static String expand(String s, int left, int right) {
//     while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
//         left--; right++;
//     }
//     return s.substring(left + 1, right);
// }


//group anagrams
// public static List<List<String>> groupAnagrams(String[] strs) {
//     Map<String, List<String>> map = new HashMap<>();
//     for (String s : strs) {
//         char[] chars = s.toCharArray();
//         Arrays.sort(chars);
//         String key = new String(chars);
//         map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
//     }
//     return new ArrayList<>(map.values());
// }


//minimum window substring
// import java.util.*;

// public class pk {
//     public static String minWindow(String s, String t) {
//         if (s.length() < t.length()) return "";

//         Map<Character, Integer> tMap = new HashMap<>();
//         for (char c : t.toCharArray())
//             tMap.put(c, tMap.getOrDefault(c, 0) + 1);

//         Map<Character, Integer> window = new HashMap<>();
//         int have = 0, need = tMap.size();
//         int left = 0, minLen = Integer.MAX_VALUE;
//         int start = 0;

//         for (int right = 0; right < s.length(); right++) {
//             char c = s.charAt(right);
//             window.put(c, window.getOrDefault(c, 0) + 1);

//             if (tMap.containsKey(c) && window.get(c).intValue() == tMap.get(c).intValue())
//                 have++;

//             while (have == need) {
//                 if (right - left + 1 < minLen) {
//                     minLen = right - left + 1;
//                     start = left;
//                 }

//                 char leftChar = s.charAt(left);
//                 window.put(leftChar, window.get(leftChar) - 1);
//                 if (tMap.containsKey(leftChar) && window.get(leftChar).intValue() < tMap.get(leftChar).intValue())
//                     have--;

//                 left++;
//             }
//         }

//         return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
//     }

//     public static void main(String[] args) {
//         String s = "ADOBECODEBANC";
//         String t = "ABC";
//         System.out.println("Minimum window substring: " + minWindow(s, t)); // Output: "BANC"
//     }
// }



//find all permutation of a string
// public static void permute(String s, String answer) {
//     if (s.length() == 0) {
//         System.out.println(answer);
//         return;
//     }
//     for (int i = 0; i < s.length(); i++) {
//         char ch = s.charAt(i);
//         String left = s.substring(0, i);
//         String right = s.substring(i + 1);
//         permute(left + right, answer + ch);
//     }
// }



//validate email format
// public static boolean isValidEmail(String email) {
//     return email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$");
// }


//check if string is a number
// public static boolean isNumber(String s) {
//     try {
//         Double.parseDouble(s);
//         return true;
//     } catch (NumberFormatException e) {
//         return false;
//     }
// }


//extract integer from a string
// public static List<Integer> extractIntegers(String s) {
//     List<Integer> result = new ArrayList<>();
//     Matcher m = Pattern.compile("\\d+").matcher(s);
//     while (m.find()) {
//         result.add(Integer.parseInt(m.group()));
//     }
//     return result;
// }


//roman numerals to integer
// public static int romanToInt(String s) {
//     Map<Character, Integer> map = Map.of(
//         'I', 1, 'V', 5, 'X', 10, 'L', 50,
//         'C', 100, 'D', 500, 'M', 1000
//     );
//     int total = 0, prev = 0;
//     for (int i = s.length() - 1; i >= 0; i--) {
//         int curr = map.get(s.charAt(i));
//         total += curr < prev ? -curr : curr;
//         prev = curr;
//     }
//     return total;
// }






