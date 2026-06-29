package OO2_PKLK;

interface TextProcesi{
    void process(String text);
}

class Inverzna implements TextProcesi{
    private String text;

    public Inverzna(String text){
        this.text = text;
    }


    @Override
    public void process(String text) {
        String reverse = "";
        StringBuilder sb = new StringBuilder(reverse);
        for(int i = text.length()-1; i >= 0; i--){
            sb.append(text.charAt(i));
        }
        text = sb.toString();
        System.out.println(text);
    }

    @Override
    public String toString(){
        return text;
    }

}



class Test {
    public static void main(String[] args) {

    Inverzna inverzna = new Inverzna("Test proba proba");
    inverzna.process("Test proba proba");


    System.out.println(inverzna);
    }
}