class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m=nums1.length;
        int n=nums2.length;
        int totallength =m+n;
        int newArr[]=new int[totallength];
        int i =0,j=0,k=0;
         while(i<m && j<n){
            if(nums1[i]<nums2[j]){
                newArr[k]=nums1[i];
                i++;
            }else{
                newArr[k]=nums2[j];
                j++;
            }
            k++;

        }
        while(i<m){
            newArr[k]=nums1[i];
            k++;
            i++;

        }
        while(j<n){
           newArr[k]=nums2[j];
            k++;
            j++;
        }
        if (totallength % 2==1){
            return newArr[totallength/2];
        }
         return (newArr[totallength/2]+ newArr[(totallength/2)-1])/2.0;
    }
}
