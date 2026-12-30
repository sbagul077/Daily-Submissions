class Solution {
    public int evalRPN(String[] tokens) {
        if(tokens == null || tokens.length == 0){
            return 0;
        }

        List<Integer> li = new ArrayList<>();

        for(int i = 0; i < tokens.length; i++){
            String ch = tokens[i];

            if(ch.equals("+")){
                int first = li.remove(li.size() - 1);
                int second = li.remove(li.size() - 1);
                li.add(second + first);
            }
            else if (ch.equals("-")){
                int first = li.remove(li.size() - 1);
                int second = li.remove(li.size() - 1);
                li.add(second - first);
            }
            else if (ch.equals("*")){
                int first = li.remove(li.size() - 1);
                int second = li.remove(li.size() - 1);
                li.add(second * first);
            }
            else if(ch.equals("/")){
                int first = li.remove(li.size() - 1);
                int second = li.remove(li.size() - 1);
                li.add(second / first);
            }
            else{
                li.add(Integer.parseInt(ch));
            }
        }

        return li.get(li.size() - 1);
    }
}

// Stack
// Time Complexity: O(n)
// Space Complexity: O(n)