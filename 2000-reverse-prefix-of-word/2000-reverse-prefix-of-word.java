class Solution {
    public String reversePrefix(String word, char ch) {
        Stack<Character> stack = new Stack<>();
        int idx = -1;
        String ans = "";
        for(int i = 0; i < word.length(); i++) {
            while(i < word.length() && word.charAt(i) != ch) {
                stack.push(word.charAt(i));
                i++;
            }
            if(i < word.length() && word.charAt(i) == ch) {
                stack.push(word.charAt(i));
                idx = i;
                break;
            }
        }
        if(idx == -1) {
            return word;
        }
        while(!stack.isEmpty()) {
            ans += stack.pop();
        }
        for(int i = idx + 1; i < word.length(); i++) {
            ans += word.charAt(i);
        }
        return ans;
    }
}