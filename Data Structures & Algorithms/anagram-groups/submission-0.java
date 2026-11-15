class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map= new HashMap<>();
        int n= strs.length;

        for(int i=0;i<n;i++){
            char [] chars= strs[i].toCharArray();
            Arrays.sort(chars);
            String s= new String(chars);
            if(! map.containsKey(s)){
                map.put(s,new ArrayList<>());
            }
            map.get(s).add(strs[i]);
        }
            return new ArrayList<>(map.values());

        
    }
}
