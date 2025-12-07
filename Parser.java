
import java.util.ArrayList;
import java.util.List;

public class Parser {
    private Lexer lexer;
    private Token currentToken;
    private List<String> errors = new ArrayList<>();

    public Parser(Lexer lexer) {
        this.lexer = lexer;
        this.currentToken = lexer.nextToken();
    }

    
    private void eat(TokenType type) {
        if (this.currentToken.type == type) {
            this.currentToken = lexer.nextToken();
        } else {
            error("Attendu: " + type + " mais trouvé: " + currentToken.type);
            this.currentToken = lexer.nextToken(); 
        }
    }

    private void error(String msg) {
        String err = "Erreur Syntaxique ligne " + currentToken.line + " : " + msg;
        errors.add(err);
        System.err.println(err); 
    }

    
    public void parse() {
        while (currentToken.type != TokenType.EOF) {
            try {
                parseStatement();
            } catch (Exception e) {
                
                while (currentToken.type != TokenType.SEMICOLON && currentToken.type != TokenType.EOF) {
                    currentToken = lexer.nextToken();
                }
                if (currentToken.type == TokenType.SEMICOLON) eat(TokenType.SEMICOLON);
            }
        }
    }

    
    private void parseStatement() {
        if (null == currentToken.type) {
            error("Instruction invalide débutant par " + currentToken.value);
            currentToken = lexer.nextToken();
        } else switch (currentToken.type) {
            case KEYWORD_INT, KEYWORD_STRING -> parseDeclaration();
            case ID -> parseAssignmentOrTernary();
            default -> {
                error("Instruction invalide débutant par " + currentToken.value);
                currentToken = lexer.nextToken();
            }
        }
    }

    
    private void parseDeclaration() {
        currentToken = lexer.nextToken(); 
        eat(TokenType.ID);
        eat(TokenType.SEMICOLON);
        System.out.println("-> Déclaration valide.");
    }

    
    
    private void parseAssignmentOrTernary() {
        eat(TokenType.ID);
        eat(TokenType.ASSIGN);

        
        parseExpression(); 

        
        if (currentToken.type == TokenType.QUESTION) {
            System.out.println("   [Opérateur Ternaire détecté]");
            eat(TokenType.QUESTION);
            parseExpression(); 
            eat(TokenType.COLON);  
            parseExpression(); 
        }

        eat(TokenType.SEMICOLON);
        System.out.println("-> Affectation (ou Ternaire) valide.");
    }

    private void parseExpression() {
        parseTerm();
        
        if (currentToken.type == TokenType.LT || currentToken.type == TokenType.GT || currentToken.type == TokenType.EQ) {
            currentToken = lexer.nextToken(); 
            parseTerm();
        }
    }

    private void parseTerm() {
        if (currentToken.type == TokenType.ID || currentToken.type == TokenType.NUMBER || currentToken.type == TokenType.NOM_PRENOM) {
            currentToken = lexer.nextToken();
        } else {
            error("Attendu: ID, Nombre ou mot-clé personnel dans l'expression");
        }
    }
    
    public List<String> getErrors() { return errors; }
}