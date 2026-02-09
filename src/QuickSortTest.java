import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuickSortTest {
    //lomuto partition tests
    @Test
    void lomutoShouldReturnIdenticalArray(){
        int[] array = {10,17,19,21,44,55,57,63,65,67};
        int[] expected = {10,17,19,21,44,55,57,63,65,67};
        QuickSortPartition sort = new QuickSortPartition();
        int[] actual = sort.lomutoPartition(array);

        assertArrayEquals(expected, actual);
    }

    @Test
    void lomutoShouldReturnEmptyArray(){
        int[] array = {};
        int[] expected = {};
        QuickSortPartition sort = new QuickSortPartition();
        int[] actual = sort.lomutoPartition(array);

        assertArrayEquals(expected, actual);

    }

    @Test
    void lomutoShouldReturnPartitionedArray(){
        int[] array = {84,3,7,1,9,6,2,5};
        int[] expected = {3,1,2,5,9,6,7,84};
        QuickSortPartition sort = new QuickSortPartition();
        int[] actual = sort.lomutoPartition(array);

        assertArrayEquals(expected, actual);

    }

    //hoare partition tests
    @Test
    void hoareShouldReturnIdenticalArray(){
        int[] array = {10,17,19,21,44,55,57,63,65,67};
        int[] expected = {10,17,19,21,44,55,57,63,65,67};
        QuickSortPartition sort = new QuickSortPartition();
        int[] actual = sort.hoarePartition(array);

        assertArrayEquals(expected, actual);
    }

    @Test
    void hoareShouldReturnEmptyArray(){
        int[] array = {};
        int[] expected = {};
        QuickSortPartition sort = new QuickSortPartition();
        int[] actual = sort.hoarePartition(array);

        assertArrayEquals(expected, actual);
    }

    @Test
    void hoareShouldReturnPartitionedArray(){
        int[] array = {84,3,7,1,9,6,2,5};
        int[] expected = {5,3,7,1,9,6,2,84};
        QuickSortPartition sort = new QuickSortPartition();
        int[] actual = sort.hoarePartition(array);

        assertArrayEquals(expected, actual);
    }

}