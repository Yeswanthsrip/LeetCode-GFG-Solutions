class Solution {
    public int firstUniqChar(String s) {
        char[] ch=s.toCharArray();
        LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
        
		for(int i=0;i<ch.length;i++){
		    String a=String.valueOf(ch[i]);
		    if(hm.containsKey(a)){
                hm.put(a,hm.get(a)+1);
            }
            else{
                hm.put(a,1);
            }		    
        }
        System.out.println(hm);
        Set<String> s1=hm.keySet();
        char c='1';
        for(String x:s1){
            if(hm.get(x)==1){
                c=x.charAt(0);
                break;
            }
        }
        for(int i=0;i<ch.length;i++){
            if(ch[i]==c)
                return i;
        }
        return -1;
    }
}