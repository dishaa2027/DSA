class Solution {
    int start=0;
    int maxLength=0;
    public String longestPalindrome(String s) {
    char[]chars=s.toCharArray();

    for(int i=0;i<chars.length;i++){
    expand(chars,i,i);
    expand(chars,i,i+1);
    }
    return s.substring (start,start+maxLength);
}
public void expand(char[]chars,int left,int right){
    while(left>=0 && right<chars.length && chars[left]==chars[right]){
        left--;
        right++;
    }
    int currentLength=right-left-1;

    if(currentLength>maxLength){
        maxLength=currentLength;
        start=left+1;
    }
}
}