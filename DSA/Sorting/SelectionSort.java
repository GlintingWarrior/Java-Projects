class SelectionSort{
    void selectionSort(int array[]){
        int size=array.length;

        for(int step=0;step < size-1;step++){
            int min_idx=step;
            for (int i=step+1;i<size;i++){
                if (array[i]<array[min_idx]){
                    min_idx=i;
                }
            }

            int temp=array[step];
            array[step]=array[min_idx];
            array[min_idx]=temp;
        }
    }

     void printArray(int[] arr){
        for (int i:arr)
        System.out.print(i+" ");
        System.out.println();
    }

    public static void main(String[] args){
        int[] arr={10,7,8,2,4,6};
        SelectionSort ss=new SelectionSort();
        ss.selectionSort(arr);
        System.out.print("Sorted array: ");
        ss.printArray(arr);
    }

}