// //First approach by dynamically creating the array-:
// class Solution {
//     public int[] twoSum(int[] numbers, int target) {
//         int low = 0;
//         int high = numbers.length-1;
//         while(low<=high) {
//             if(numbers[low]+numbers[high] == target)  return new int[]{low+1,high+1};
//             else if(numbers[low]+numbers[high] < target) {
//                 low++;
//             }
//             else {
//                 high--;
//             }
//         }
//         return new int[]{};
//     }
// }

//Second approach- by creating the array beforehand:
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length-1;
        int arr[] = new int[2];
        while(low<=high) {
            if(numbers[low]+numbers[high] == target)  
            {
                arr[0] = low+1;
                arr[1] = high+1;
                return arr;
            }
            else if(numbers[low]+numbers[high] < target) {
                low++;
            }
            else {
                high--;
            }
        }
        return arr;
    }
}