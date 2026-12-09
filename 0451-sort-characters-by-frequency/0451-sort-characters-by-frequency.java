class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(hm.containsKey(ch)){
                hm.put(ch,hm.get(ch)+1);
            }else{
                hm.put(ch,1);
            }
            
        }ArrayList<Character> al=new ArrayList<>(hm.keySet());
        Collections.sort(al,(a,b)->(hm.get(b)-hm.get(a)));
        String ans="";
        for(Character ch:al){
            int freq=hm.get(ch);
            for(int i=0;i<freq;i++){
                ans+=ch;
            }
        }return ans;



        
    }
}


