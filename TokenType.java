
public enum TokenType {
    // Mots-clés
    KEYWORD_INT, 
    KEYWORD_STRING, 
    NOM_PRENOM, 
    // Identifiants et Littéraux
    ID, 
    NUMBER, 
    
    // Opérateurs Ternaires et Affectation
    QUESTION,   // ?
    COLON,      // :
    ASSIGN,     // =
    
    // Comparaisons
    LT,         // <
    GT,         // >
    EQ,         // ==
    
    // Syntaxe
    SEMICOLON,  // ;
    EOF,        // Fin de fichier
    UNKNOWN     // Caractère inconnu
}