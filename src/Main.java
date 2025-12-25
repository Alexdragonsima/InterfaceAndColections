void main() {
    List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);
    List<Integer> oddNums = nums.stream()
            .filter(n -> n % 2 != 0)
            .map(n->n*2)
            .collect(Collectors.toList());
    System.out.println(oddNums);

    //
    List<String> words=List.of("java","python","go","java","rust","go");

    List<String> resoult = words.stream()
            .distinct()
            .filter(word->word.length()>3)
            .sorted()
            .collect(Collectors.toList());
    System.out.println(resoult);
}