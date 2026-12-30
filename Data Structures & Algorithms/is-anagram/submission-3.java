class Solution {
    public boolean isAnagram(String s, String t) {
//check length
        if(s.length() != t.length()){
         return false;   
        }

        HashMap<String, Integer> kv = new HashMap<String, Integer>();
        String[] splitValue = s.split("");
        for(String n : splitValue){
            int count=0;
            if(kv.containsKey(n)){
                int currentCount = kv.get(n);
                kv.put(n, ++currentCount);
            }else{
                kv.put(n, ++count);
            }
        }

        HashMap<String, Integer> mv = new HashMap<String, Integer>();
        String[] splitValueComparable = t.split("");
        for(String m : splitValueComparable){
            int count=0;
            if(mv.containsKey(m)){
                int currentCount = mv.get(m);
                mv.put(m, ++currentCount);
            }else{
                mv.put(m, ++count);
            }
        }

return mv.equals(kv);
        // for(String key :  kv.keySet()){
        //     if(mv.get(key) != kv.get(key)){
        //         return false;
        //     }
        // }
        // ArrayList<String> list = new ArrayList<String>();
        // String[] splitValue = s.split("");
        // for(String n : splitValue){
        //     list.add(n);
        // }
        

        // String[] splitValueComparable = t.split("");
        // for(String m : splitValueComparable){
        //     if(!list.contains(m)){
        //         return false;
        //     }
        // }
         //return true;
    }
}
