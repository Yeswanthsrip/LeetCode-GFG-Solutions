class Solution {
    public int calPoints(String[] operations) {
        ArrayList<Integer> al=new ArrayList<>();
        for(String x:operations){
            if(x.equals("C")){
                al.removeLast();
            }
            else if(x.equals("D")){
                al.add(al.get(al.size()-1)*2);
            }
            else if(x.equals("+")){
                al.add(al.get(al.size()-1)+al.get(al.size()-2));
            }
            else{
                al.add(Integer.parseInt(x));
            }
        }
        int la=0;
        for(int x:al){
            la +=x;
        }
        return la;
    }
}