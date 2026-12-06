class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
     HashMap<String,ArrayList<String>>map=new HashMap<>();  
     for(String i:strs) {
     char[]word=i.toCharArray();
     Arrays.sort(word);
     String key=new String(word);
     map.putIfAbsent(key,new ArrayList<>());
     map.get(key).add(i);}
             return new ArrayList<>(map.values());

    }

}