public class pr9 {
    public static void main(String[] args){
        int[] arr={1, 2, 3, 4, 5, 6, 7, 8, 9};
        int n=arr.length;
        System.out.println("case 1: ");
        for(int i=n-1; i>=0; i--){
            System.out.println(arr[i]+" ");
        }
        System.out.println("case 2:");
        int left=0, right=n-1;
        while(left<=right){
            if(left==right)
                System.out.println(arr[left]+" ");
            else
                System.out.println(arr[left]+" "+arr[right]+" ");
                left++;
                right--;

        }
        System.out.println("case 3:");
        int mid=n/2;
        System.out.println(arr[mid]+" ");
        left=mid-1;
        right=mid+1;
        while(left>=0 && right<n){
            System.out.println(arr[left]+" "+arr[right]+" ");
            left--;
            right++;
        }
        System.out.println("case4: ");
        int i=0, j=0;
        while(i<n || j<n){
            if(i<n) System.out.println(arr[i]+" ");
            if(j<n) System.out.println(arr[j]+" ");
            i+=1;
            j+=1;
        }
    }
}
