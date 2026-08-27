class Solution {
    public List<String> buildArray(int[] target, int n) {
        int targetIndex=0;
        List<String> ans=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(targetIndex>=target.length){
                break;
            }
            ans.add("Push");
            if(target[targetIndex]==i){
                targetIndex++;
            }else{
            ans.add("Pop");
            }
        }
        return ans;
    }
}