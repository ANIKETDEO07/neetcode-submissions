class Solution {
    public boolean isValid(String s) {
        
        HashMap<Character,Character> map = new HashMap<>();
        Stack<Character> stack = new Stack<>();
        map.put('(' , ')');
        map.put('[' , ']');
        map.put('{' , '}');

        for(char ch : s.toCharArray()){
            if(map.containsKey(ch))
                stack.push(ch);

            else{
                if(stack.isEmpty() || map.get(stack.pop())!= ch)
                    return false;
            }
        }
        return stack.isEmpty();


    }
}
