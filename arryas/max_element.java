public class max_element {
    public static void main(String[] args){

        int[] arr={20,56,54,32,333};
        int max=arr[0];
        for(int i =0;i<arr.length;i++){
            if (arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
    
}
