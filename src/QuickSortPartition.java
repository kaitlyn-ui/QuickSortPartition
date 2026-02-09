public class QuickSortPartition {

    public int[] lomutoPartition(int[] array) {
        //case for empty array
        if(array.length <= 1){
            return array;
        }

        int pivot = array[array.length-1]; //element at end of array
        int index = -1;

        for(int i = 0;i < array.length; i++){
            //if element is smaller than pivot, increment index and swap
            if (array[i] < pivot) {
                index++;
                int temp = array[index];
                array[index] = array[i];
                array[i] = temp;
            }
        }

        //swap pivot into position
        int temp = array[index + 1];
        array[index + 1] = pivot;
        array[array.length - 1] = temp;

        return array;

    }

    public int[] hoarePartition(int[] array) {
        //case for empty array
        if(array.length <= 1){
            return array;
        }

        int pivot = array[0];
        int j = array.length; //decrementing index
        int i = -1; //incrementing index

        while(true){

            do{
                i++;
            } while(array[i] < pivot); //increment until element is less than pivot

            do{
                j--;
            } while(array[j] > pivot); //decrement until element is greater than pivot


            if(i>=j){ //stop searching when index i and index j cross
                break;
            }

            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;

        }

        return array;
    }

}