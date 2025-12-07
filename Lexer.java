

public class Lexer {
    private String source;
    private int pos = 0;
    private int line = 1;
    private char currentChar;

    
    public Lexer(String source) {
        this.source = source;
        
        if (source.length() > 0) {
            this.currentChar = source.charAt(0);
        } else {
            this.currentChar = '\0';
        }
    }

    
    private void advance() {
        pos++;
        if (pos >= source.length()) {
            currentChar = '\0'; 
        } else {
            currentChar = source.charAt(pos);
        }
    }

    
    private void skipWhitespace() {
        while (currentChar == ' ' || currentChar == '\t' || currentChar == '\n' || currentChar == '\r') {
            if (currentChar == '\n') {
                line++; 
            }
            advance();
        }
    }

    
    private Token scanWord() {
        StringBuilder sb = new StringBuilder();
        
        
        while ((currentChar >= 'a' && currentChar <= 'z') || 
               (currentChar >= 'A' && currentChar <= 'Z') || 
               (currentChar >= '0' && currentChar <= '9') || 
               currentChar == '_') {
            sb.append(currentChar);
            advance();
        }

        String word = sb.toString();

        
        return switch (word) {
            case "int" -> new Token(TokenType.KEYWORD_INT, word, line);
            case "String" -> new Token(TokenType.KEYWORD_STRING, word, line);
            case "Massil" -> new Token(TokenType.NOM_PRENOM, word, line);
            case "Lamriben" -> new Token(TokenType.NOM_PRENOM, word, line);
            default -> new Token(TokenType.ID, word, line);
        }; 
        
        
    }

    
    private Token scanNumber() {
        StringBuilder sb = new StringBuilder();
        while (currentChar >= '0' && currentChar <= '9') {
            sb.append(currentChar);
            advance();
        }
        return new Token(TokenType.NUMBER, sb.toString(), line);
    }

    
    public Token nextToken() {
        skipWhitespace();

        
        if (currentChar == '\0') {
            return new Token(TokenType.EOF, "", line);
        }

        
        if ((currentChar >= 'a' && currentChar <= 'z') || (currentChar >= 'A' && currentChar <= 'Z')) {
            return scanWord();
        }

        
        if (currentChar >= '0' && currentChar <= '9') {
            return scanNumber();
        }

      
        switch (currentChar) {
            case '?' -> {
                advance(); 
                return new Token(TokenType.QUESTION, "?", line);
            }
            case ':' -> { 
                advance();
                return new Token(TokenType.COLON, ":", line);
            }
            case ';' -> { 
                advance();
                return new Token(TokenType.SEMICOLON, ";", line);
            }
            case '=' -> { 
                advance();
                
                if(currentChar == '=') {
                    advance();
                    return new Token(TokenType.EQ, "==", line); 
                }
                return new Token(TokenType.ASSIGN, "=", line);
            }
            case '<' -> { 
                advance();
                return new Token(TokenType.LT, "<", line);
            }
            case '>' -> { 
                advance();
                return new Token(TokenType.GT, ">", line);
            }
            default -> {
                
                char unknown = currentChar;
                advance();
                return new Token(TokenType.UNKNOWN, String.valueOf(unknown), line);
            }
        }
    }
}