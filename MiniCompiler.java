
public class MiniCompiler {
    public static void main(String[] args) {
       
        String codeTest = """
            int age;
            age = 15;
            String status;
            status = age < 18 ? enfant : adulte;
            int erreurSyntaxique = ; 
            int x;
            x = 10 ? 1 : 0;
        """;

        System.out.println("--- Début de l'Analyse ---");
        System.out.println("Code Source :\n" + codeTest);
        System.out.println("--------------------------");

        Lexer lexer = new Lexer(codeTest);
        Parser parser = new Parser(lexer);
        
        parser.parse();

        System.out.println("--------------------------");
        if (parser.getErrors().isEmpty()) {
            System.out.println("Compilation réussie !");
        } else {
            System.out.println("Compilation terminée avec " + parser.getErrors().size() + " erreurs.");
        }
    }
}