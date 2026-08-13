class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> bracketPairs = new HashMap<>();
        bracketPairs.put('(',')');
        bracketPairs.put('{','}');
        bracketPairs.put('[',']');
        
        
        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()){

           if (c == '{' || c == '(' || c == '[')  stack.push(c);
            
         
           if (c == '}'|| c == ')' || c == ']'){
              if (stack.isEmpty()) {
                return false;
            } 
               char peek = stack.peek(); 
                 
           if (bracketPairs.get(peek) != c) {
        return false;
    }

    stack.pop();
}
           }
            return stack.isEmpty();      

        }

    }
    

