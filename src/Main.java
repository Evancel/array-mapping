public class Main {

    @FunctionalInterface
    interface Function<T> {
        T apply(T o);
    }

    public static <T> T[] arrayMapping(T[] array, Function<T> function) {
        T[] result = array.clone(); // создаём новый массив того же типа и размера

        for (int i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }

        return result;
    }

    public static void main(String[] args) {
        //Пример1
        Integer[] numbers = {1, 2, 3, 4};

        Integer[] doubled = arrayMapping(numbers, new Function<Integer>() {
            @Override
            public Integer apply(Integer o) {
                return o * 2;
            }
        });

        for (Integer number : doubled) {
            System.out.println(number);
        }

        //Пример2
        String[] words = {"java", "spring", "sql"};

        String[] upperWords = arrayMapping(words, word -> word.toUpperCase());

        for (String word : upperWords) {
            System.out.println(word);
        }
    }
}