public class LeetTranslator {

    public static String toLeetSpeak(String message) {
        
        if (message == null || message.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder();

        for (char letter : message.toCharArray()) {
            
            switch (Character.toUpperCase(letter)) {
                case 'A': result.append('4'); break;
                case 'E': result.append('3'); break;
                case 'I': result.append('1'); break;
                case 'O': result.append('0'); break;
                case 'S': result.append('5'); break;
                case 'T': result.append('7'); break;
                default:  result.append(letter);
            }
        }
        
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("Leet Translator");
        System.out.println(toLeetSpeak("Access Granted!")); 
        System.out.println(toLeetSpeak("Meet at midnight"));
        System.out.println(toLeetSpeak(null));               
    }
}
