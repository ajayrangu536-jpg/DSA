class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char left = s.charAt(i);
            map.put(left,map.getOrDefault(left,0)+1);
        }
        for(int i=0;i<t.length();i++){
             char right = t.charAt(i);

             if(!map.containsKey(right)|| map.get(right)==0){
                return false;
             }
             map.put(right,map.get(right)-1);

        }
        return true;
        
    }
}