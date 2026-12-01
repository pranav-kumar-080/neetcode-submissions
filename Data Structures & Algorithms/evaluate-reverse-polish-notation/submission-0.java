class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
      Stack<Integer> sta = new Stack<>();

      for(int i=0;i<n;i++){
        String s = tokens[i];
        if(s.equals("+") || s.equals("-")||s.equals("*")||s.equals("/")){
            int b = sta.pop();
            int a =sta.pop();
            if(s.equals("+")){
                sta.push(a+b);
            }
            if(s.equals("-")){
                sta.push(a-b);
            }
            if(s.equals("*")){
                sta.push(a*b);
            }
            if(s.equals("/")){
                sta.push(a/b);
            }
        }
        else{
            sta.push(Integer.parseInt(s));
        }
      }  
      return sta.pop();
    }
}