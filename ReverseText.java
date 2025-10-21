package chapter07;


public class ReverseText {
    public static void main(String[] args) {
        String str = "Tarik";

        System.out.println(getReverseText(str));
    }

    public static String getReverseText(String str) {
        String rev = "";
        char[] arr = new char[str.length()];
        for (int i = 0 ; i < str.length() ; i++){
            arr[i] = str.charAt(i);
        }
        rev = arr.toString();
        return rev;
    }

}
