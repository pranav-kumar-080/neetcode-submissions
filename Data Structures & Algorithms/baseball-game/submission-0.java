class Solution {
    public int calPoints(String[] operations) {
        Stack <Integer> sta = new Stack<>();
        for(String i:operations){
            if(i.equals("+")){
                int a = sta.pop();
                int b = sta.peek();
                int res = a+b;
                sta.push(a);
                sta.push(res);
            }
            else if(i.equals("D")){
                sta.push(sta.peek()*2);
            }
            else if(i.equals("C")){
                sta.pop();
            }
            else{
                sta.push(Integer.parseInt(i));
            }
        }
        int res = 0;
        
        while(!sta.isEmpty()){
            res+=sta.pop();
        }
        return res;
    }
}