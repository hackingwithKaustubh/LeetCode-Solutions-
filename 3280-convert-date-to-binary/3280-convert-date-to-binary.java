class Solution {
    public String convertDateToBinary(String date) {
       return Arrays.stream(date.split("-"))
             .map(s -> Integer.toBinaryString(Integer.parseInt(s)))
             .collect(Collectors.joining("-")); 
    }
}