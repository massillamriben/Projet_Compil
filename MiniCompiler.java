

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;

public class MiniCompiler {
    public static void main(String[] args) {
        
        System.out.println("--- Démarrage du Mini-Compilateur ---");
        System.out.println("Veuillez sélectionner votre fichier test.txt dans la fenêtre qui s'ouvre...");

        
        JFileChooser fileChooser = new JFileChooser();
        
        
      
        fileChooser.setCurrentDirectory(new File("C:\\Users\\LATITUDE\\Documents\\NetBeansProjects\\Mini_Compilateur\\src"));
        
       
        FileNameExtensionFilter filter = new FileNameExtensionFilter("Fichiers Texte", "txt", "text");
        fileChooser.setFileFilter(filter);

        
        int resultat = fileChooser.showOpenDialog(null);

        if (resultat == JFileChooser.APPROVE_OPTION) {
           
            File fichierSelectionne = fileChooser.getSelectedFile();
            System.out.println("Fichier choisi : " + fichierSelectionne.getAbsolutePath());

            try {
               
                String codeSource = new String(Files.readAllBytes(fichierSelectionne.toPath()));

                System.out.println("\n--- Code Source ---");
                System.out.println(codeSource);
                System.out.println("-------------------\n");

                
                Lexer lexer = new Lexer(codeSource);
                Parser parser = new Parser(lexer);
                parser.parse();

               
                System.out.println("\n-----------------------------------");
                if (parser.getErrors().isEmpty()) {
                    System.out.println("SUCCÈS : Aucune erreur détectée.");
                } else {
                    System.out.println("ÉCHEC : " + parser.getErrors().size() + " erreurs trouvées.");
                }

            } catch (IOException e) {
                System.err.println("Erreur : Impossible de lire le fichier.");
            }
        } else {
            System.out.println("Aucun fichier sélectionné. Annulation.");
        }
    }
}
