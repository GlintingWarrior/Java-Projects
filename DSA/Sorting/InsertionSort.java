import java.util.Arrays;

class InsertionSort{
    void insertionsort (int array[]) {
        int size= array.length;
        for (int step = 1;step<size; step++){
            int key=array[step];
            int j = step-1;

            while(j>=0 && key<array[j]){
                array[j+1]=array[j];
                --j;                
            }

            array[j+1]=key;
        }
    }
    void printArray(int[] arr){
        for (int i:arr)
        System.out.print(i+" ");
        System.out.println();
    }

    public static void main(String[] args){
        int[] arr={10,7,8,2,4,6};
        InsertionSort iss=new InsertionSort();
        iss.insertionsort(arr);
        System.out.print("Sorted array: ");
        iss.printArray(arr);
    }


}