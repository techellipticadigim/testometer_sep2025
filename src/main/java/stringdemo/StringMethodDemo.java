package stringdemo;

public class StringMethodDemo {
    public static void main(String[] args) {
        String city = "Pune";
        String city2 ="PUne";
        System.out.println(city.equalsIgnoreCase(city2));

        String s1 = "hello this is java";
        String[] parts = s1.split(" ");
        for(String part : parts){
            System.out.println(part);
        }

        //System.out.println(city.length());
        //System.out.println(city.charAt(2));

      // hw many vowel we have in this string aeiou
        // non-vowel
        int vowelCount = 0;
        int nonVowel = 0;
        for(int i = 0 ; i < city.length() ; i++){
            char ch = city.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vowelCount++;
            }else{
            nonVowel++;
            }
        }

        System.out.println("Total Vowels " + vowelCount);
        System.out.println("Total Non-Vowel : " + nonVowel);

        // StringBuffer and StringBuilder
    }
}
