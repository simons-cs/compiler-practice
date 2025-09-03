import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Driver {

    public static int getLine(String token){

        char [] temp = new char [token.length()];

        for (int i = 0; i < token.length() ; i++){
            temp[i] = token.charAt(token.length() - i - 1);
            //System.out.println(temp[i]);
        }

        String reversedString = new String (temp);
        //System.out.println(reversedString);
        
        int commaIndex = reversedString.indexOf(',');
        //System.out.println(commaIndex);

        String reversedNumber = reversedString.substring(1,commaIndex - 1);
        //System.out.println(reversedNumber);

        char [] numberArray = new char [reversedNumber.length()];


        for (int k = 0; k < reversedNumber.length();k++){
            numberArray[k] = reversedNumber.charAt(reversedNumber.length()-k-1);
        }

        String number = new String(numberArray);

        return Integer.valueOf(number);
    }

    public static String getContents(String token){

        int commaIndex = token.indexOf(',');

        int lineLength = String.valueOf(getLine(token)).length();

        return token.substring(commaIndex + 2, token.length() - lineLength - 3);

    }

    public static void reverseFile(String filePath) {
        List<String> lines = new ArrayList<>();

        // Read the file and store lines in a list
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Reverse the list
        Collections.reverse(lines);

        // Write the reversed lines back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        // read the file
        
        String fileName = "test.txt";
        //bubblesort.src
        //polynomial.src

        Lex doc = new Lex();
        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                doc.addLine(line);
                // System.out.println(line);  Process the line here
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        //int stringLength = doc.getStringLength();
        Parser parser = new Parser(doc);
        parser.parse();
        
        String outDerivationFileName = fileName + ".outderivation";
        String outsyntaxerrorsFile = fileName + ".outsyntaxerrors";
        String resultFile = fileName + ".result";

        try (PrintWriter derivationFile = new PrintWriter(new File(outDerivationFileName));
             PrintWriter syntaxerrorsFile = new PrintWriter(new File(outsyntaxerrorsFile))){
            derivationFile.print(parser.derivation);
            syntaxerrorsFile.print(parser.errorMessage);
            derivationFile.close();
            syntaxerrorsFile.close();
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + e.getMessage());
        }

        reverseFile(outDerivationFileName);
        System.out.println("File contents have been reversed.");


        System.out.println(parser.prog.getClass());

        ProgNode prog = parser.prog;

        
        //prog.printStructure(0);
        //System.out.println(prog.classList.size());
        //System.out.println(prog.funcDefList.size());
        //System.out.println(prog.implementationBlockList.size());

        // Create output file name
        String outputFileName = fileName + ".ast.outast";

        // Writing to file using PrintWriter
        try (PrintWriter writer = new PrintWriter(outputFileName)) {

            prog.printStructure(0);
            writer.println(ASTNode.output);

            System.out.println("Output written to: " + outputFileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        


        prog.visit();


        prog.globalTable.printStructure();

        // Create output file name
        String symbolTable = fileName + ".outsymboltables";

        try (PrintWriter writer = new PrintWriter(symbolTable)) {

            
            writer.println(prog.globalTable.output);

            System.out.println("Output written to: " + symbolTable);
        } catch (IOException e) {
            e.printStackTrace();
        }

        prog.check();

        String semanticError = fileName + ".outsemanticerrors";

        try (PrintWriter writer = new PrintWriter(semanticError)) {

            
            writer.println(prog.globalTable.error);

            System.out.println("Output written to: " + semanticError);
        } catch (IOException e) {
            e.printStackTrace();
        }

        StringBuilder lib = new StringBuilder();
        String filePath = "lib.m"; // Replace with your file path

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                lib.append(line).append("\n"); // Keep newline if you want the original formatting
            }

            //System.out.println(lib.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

        prog.codeGenerate();

        String runningCode = fileName + ".moon";
        StringBuilder outScript = new StringBuilder(GlobalTable.mainFuncCode).append(GlobalTable.freeFuncCode).append(GlobalTable.memberFuncCode).append(GlobalTable.dataSet).append("\n").append(lib);

        try (PrintWriter writer = new PrintWriter(runningCode)) {

            
            writer.println(outScript);


            System.out.println("Output written to: " + runningCode);
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}