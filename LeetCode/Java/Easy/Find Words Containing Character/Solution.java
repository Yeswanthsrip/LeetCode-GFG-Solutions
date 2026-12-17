class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> la=new ArrayList<>();
        int i=0;
        for(String y:words){
            char ch[]=y.toCharArray();
            for(char c:ch){
                if(c==x){
                    la.add(i);
                    break;
                }
            }
            i++;
        }
        return la;
    }
}