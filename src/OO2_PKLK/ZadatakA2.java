package OO2_PKLK;

interface TextProcess{
    void process(String text);
}

public class ZadatakA2 {
    public static void main(String[] args) {
        TextProcess reverse = new TextProcess() {
            @Override
            public void process(String text) {
                for(int i = text.length()-1; i >= 0; i--){
                    System.out.print(text.charAt(i));
                }
                System.out.println();
            }
        };
        TextProcess removeSpaces = text ->{
            System.out.println(text.replaceAll(" ", ""));
        };

        reverse.process("Objektno programiranje");
        removeSpaces.process("Objektno programiranje u Javi");
    }
}
