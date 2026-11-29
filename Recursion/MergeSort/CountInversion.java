package Recursion.MergeSort;

public class CountInversion {

    static int merge(int[] arr,int s ,int e, int mid){

        // leftarray and right array create kiye the jismem humne
        // original array se values copy ki thi
        // uske bad merge loigic chalaya tha
        int leftarrlen=mid-s+1;
        int rightarrlen=e-mid;
        int[] leftarr=new int[leftarrlen];
        int[] rightarr=new int[rightarrlen];

        int k=s;
        for(int i=0;i<leftarrlen;i++){
            leftarr[i]=arr[k];
            k++;
        }
        k=mid+1;
        for (int i=0;i<rightarrlen;i++){
            rightarr[i]=arr[k];
            k++;
        }

        // marge ka logic
        int i=0;
        int j=0;
        k=s;

        int invCount=0;
        while (i<leftarrlen && j<rightarrlen){

            if (leftarr[i]<= rightarr[j]){
                arr[k]=leftarr[i];
                i++;
                k++;

            }
            else {
                // leftarr[i]>rightarr[j]  yahi logic to inversion ko dikhata hai
                arr[k]=rightarr[j];
                j++;
                k++;
                // inversion ka logic
               invCount=invCount+(leftarrlen-i);

            }
        }
        while (i<leftarrlen){
            arr[k]=leftarr[i];
            i++;
            k++;
        }
        while (j<rightarrlen){
            arr[k]=rightarr[j];
            j++;
            k++;
        }
        // inversion count return karna hai
        return invCount;

    }
    static int mergeSort(int[] arr,int s,int e){
        if(s>=e){
            return 0;
        }

        // break
        int mid=(s+e)/2;
        // left arraay ko sort karwate ahi rec se
        int leftInversions =mergeSort(arr,s,mid);
        // right array ko sort karwate hai rec se
        int rightInversions =mergeSort(arr,mid+1,e);
        // merge both sorted part
        int IntermediateInversions=merge(arr,s,e,mid);
        int InversionCount=leftInversions+rightInversions+IntermediateInversions;
        return InversionCount;
    }
    static int inversionCount(int[] arr){
        int s=0;
        int e=arr.length;
        int ans=mergeSort(arr,s,e);
        return ans;

    }
    static void main() {
//        int[] arr={2,4,1,3,5};
        //int[] arr={2,3,4,5,6};
        int[] arr={10,10,10};
        System.out.println(mergeSort(arr,0,arr.length-1));

    }
    
}
