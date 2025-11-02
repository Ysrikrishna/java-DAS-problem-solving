package Recursion1.src;

import java.util.Arrays;

public class mergesort {
    public static void main(String[] args) {
          int[]arr= {5,4,3,6,2,1};
          mergeInplace(arr,0,arr.length);
        System.out.println(Arrays.toString(arr));
    }
    static int[] merge(int [] arr){
        if(arr.length==1){
            return arr;
        }
        int mid= arr.length/2;
        int [] left= merge(Arrays.copyOfRange(arr,0, mid ));
        int [] right =merge(Arrays.copyOfRange(arr,mid, arr.length));

        return mergearr(left ,right);
    }
    static int[] mergearr(int[] mleft ,int[] mright){
        int[] mix= new int[mleft.length + mright.length ];

        int i=0;
        int j=0;
        int k=0;

        while(i< mleft.length && j< mright.length){
            if(mleft[i]<mright[j]){
                mix[k]=mleft[i];
                i++;
            }else{
                mix[k]=mright[j];
                j++;
            }
            k++;

        }
        //it may be possiable that one of the array is not complete
        // copy the remaining elemants
         while (i< mleft.length){

             mix[k]=mleft[i];
             i++;
             k++;
         }

        while (j< mright.length){

            mix[k]=mright[j];
            j++;
            k++;
        }
        return mix;


    }

    static void  mergeInplace(int [] arr ,int s ,int e){
        if(e-s==1){
            return ;
        }
        int mid= (s+e)/2;
         mergeInplace(arr,s, mid );
        mergeInplace(arr,mid,e);

     inPlaceMergearr(arr , s,mid,e);
    }
    static void inPlaceMergearr(int[] arr ,int s,int m, int e){
        int[] mix= new int[e-s];

        int i=s;
        int j=m;
        int k=0;

        while(i< m && j< e){
            if(arr[i]<arr[j]){
                mix[k]=arr[i];
                i++;
            }else{
                mix[k]=arr[j];
                j++;
            }
            k++;

        }
        //it may be possiable that one of the array is not complete
        // copy the remaining elemants
        while (i< m){

            mix[k]=arr[i];
            i++;
            k++;
        }

        while (j< e){

            mix[k]=arr[j];
            j++;
            k++;
        }
        for(int l=0 ; l<mix.length;l++){
            arr[s+l] =mix[l];
        }
    }
}
