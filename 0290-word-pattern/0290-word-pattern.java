class Solution {
    public boolean wordPattern(String pattern, String s) {
    String[]words=s.split(" ");

    if(pattern.length() !=words.length){
        return false;
    }
    HashMap<Character,String>map=new HashMap<>();

    for(int i=0;i<pattern.length();i++){
        char letter=pattern.charAt(i);
        String word=words[i];

        if(map.containsKey(letter)){

            if(!map.get(letter).equals(word)){
                return false;
            }
        }else{
            if(map.containsValue(word)){
                return false;
            }
            map.put(letter,word);
        }
    }
    return true;

    }
}