package Recursion1.src;

import java.util.ArrayList;

public class RecursionInArray {
    public static void main(String[] args) {
        int[] arr = {3, 4,8,5,1,2};
//        System.out.println(sortArry(arr, 0));
//        System.out.println(findALLIndex2(arr,8,0)) ;
////        System.out.println(list);
        System.out.println(search(arr,3,0,arr.length));
    }

    static boolean leanerSearch(int[] arr, int i, int target) {
        if (i == arr.length) {
            return false;
        }
//
        return arr[i] == target || leanerSearch(arr, i + 1, target);
    }

    static int findIndex(int[] arr, int target ,int index){
        if(index==arr.length){
            return -1;
        }
        if(arr[index]==target){
            return index;
        }else{
            return   findIndex(arr ,target,index+1);
        }
    }

    static boolean sortArry(int[] arr, int i) {
//        base condition
        if (i == arr.length - 1) {
            return true;
        }
        if ((arr[i] < arr[i + 1]) && (sortArry(arr, i + 1))) {
            return true;
        } else {
            return false;
        }

    }
    static ArrayList<Integer> list =new ArrayList<>();
    static void  findALLIndex(int[] arr, int target ,int index){
        if(index==arr.length){
            return ;
        }
        if(arr[index]==target){
            list.add(index);
        }
        findALLIndex(arr ,target,index+1);
    }

    static ArrayList<Integer>  findALLIndex2(int[] arr, int target ,int index){
        ArrayList<Integer> list =new ArrayList<>();
        if(index==arr.length){
            return list ;
        }

//      this will contain for that function call only
        if(arr[index]==target){
            list.add(index);
        }
        ArrayList<Integer> ansFormBelowcall = findALLIndex2(arr ,target,index+1);

        list.addAll(ansFormBelowcall);
        return list ;
    }

//    rotat Binary seacrh
    static int search(int [] arr ,int target, int s, int e){
        if(s>e){
            return -1;
        }
        int m =s+ (e-s)/2;
        if(arr[m] == target){
            return m;
        }
        if(arr[s]<=arr[m]){
            if(target>=arr[s] && target<=arr[m]){
                return  search(arr, target, s,e=m-1);
            }
            else{
                return search(arr ,target,s=m+1,e);
            }
        }
        else{
            if(target>=arr[m] && arr[e]>=target){
                return search(arr,target,s=m+1,e);
            }else{
                return search(arr,target,s, e=m-1);
            }
        }
    }
}
