class Solution {
    public String reverseWords(String s) {
        String[] str = s.trim().split("\\s+");
        int n = str.length;
        String ans ="";
        int i =0;
        for(String res : str){
            Stack<Character>st = new Stack<>();
            char[] ch = res.toCharArray();
            for(char cha : ch){
                st.add(cha);
            }
            while(!st.isEmpty()){
                ans = ans + st.pop();
            }
            if(i < n-1)
            ans = ans + " ";
            else
            ans = ans;

            i++;
        }
        return ans;
    }
}