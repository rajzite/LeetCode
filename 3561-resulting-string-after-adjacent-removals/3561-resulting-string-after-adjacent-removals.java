class Solution {
    public String resultingString(String s) {
        if (s.length()<2){
            return s;
        }
        Stack<Character> stack = new Stack<>();
        for (int i=0;i<s.length();i++){
             if (!stack.isEmpty()){
                 if (stack.peek() == 'z' && s.charAt(i) =='a' || stack.peek() == 'a' && s.charAt(i) =='z'){
                     stack.pop();
                 }else if (stack.peek() == s.charAt(i)+1 || stack.peek() == s.charAt(i)-1){
                     stack.pop();
                 }else {
                     stack.push(s.charAt(i));
                 }
             }else {
                 stack.push(s.charAt(i));
             }
        }

         StringBuilder s1 = new StringBuilder();
        while (!stack.isEmpty()){
            s1.append(stack.pop());
        }
        s1.reverse();
        String s2 = s1.toString();
        return s2;
    }
}