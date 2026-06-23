package FilterWords;

public class FilterWords {
    public FilterWords(String[] words){
        String voewls = "აეიოუ";
        for(int i = 0; i < words.length; i++){
            String word = words[i];
            if(!voewls.contains(String.valueOf(word.charAt(0)))){
                System.out.println(words[i]);
            }
        }
    }
    public static void main(String[] args) {
        FilterWords filter = new FilterWords(
                new String[] {"ვაშლი", "ფანჯარა", "ია", "ბარი"}
        );
    }
}
