public class BS {
    public static void main(String[] args) {
        int[]arr ={1,2,3,455,66,13};
        int target =66;
        System.out.println(search(arr,target,arr.length-1,0));
    }
    static int search(int[] arr ,int target ,int e,int s){
         if(s >e){
             return -1;
         }
         int m=s+(e-s)/2;
         if(arr[m] ==target){
             return m;
         }
         if(target>arr[m]){
           return   search(arr,target,e,m+1);
         }else{
           return   search(arr,target,m-1,s);
         }

    }
}
