public class Lex{
    
    String docString;
    int line;
    int index;

    public Lex(){
        this.docString = "";
        this.line = 1;
        this.index = 0;
    }

    public void addLine(String toBeAdd){
        
        this.docString += toBeAdd;
        this.docString += '\n';
    }

    public int getIndex(){
        return this.index;
    }

    public int getStringLength(){
        return this.docString.length();
    }

    public String getString(){
        return this.docString;
    }

    public int iteration(){
        //System.out.println("iteration check");
        //System.out.println("the content is: \'" + docString.charAt(this.index) + "\'");

        if (this.index >= this.docString.length()){
            return -1;
        }


        if (docString.charAt(this.index) == '\n'){
            this.index++;
            this.line++;
            return iteration();
        }
        else if (Character.isWhitespace(docString.charAt(this.index))){
            //System.out.println("index " + this.index + docString.charAt(this.index));
            //System.out.println("Index before" + this.index);
            this.index++;
            //System.out.println("Index after" + this.index);
            return iteration();
        }
        else{
            //System.out.println("Index after iteration method is: " + this.index);
            //System.out.println("Line after iteration method is: " + this.line);
            return this.index;
        }
    }

    public static boolean floatCheck(String temp){

        //System.out.println("The input string is: " + temp);
        int dotIndex = -1;
        dotIndex = temp.indexOf('.');

        if (dotIndex == -1){
            return false;
        }

        String beforeDot = temp.substring(0, dotIndex);
        //System.out.println("The part before dot is: " + beforeDot);
        
        if (!String.valueOf(Integer.valueOf(beforeDot)).equals(beforeDot)){
            //System.out.println("The result is: " + String.valueOf(Integer.valueOf(beforeDot)).equals(beforeDot));
            return false;
        }

        String middlePart = null;

        if (temp.contains("e") || temp.contains("E")){

            //System.out.println("e existing.");

            int eIndex = temp.toLowerCase().indexOf('e');
            //System.out.println("the eIndex is: " + eIndex);

            middlePart = temp.substring(dotIndex+1, eIndex);
            //System.out.println("The middle part is: " + middlePart);

            String lastPart = temp.substring(eIndex+1);
            //System.out.println("The last part is: " + lastPart);

            if (!String.valueOf(Integer.valueOf(lastPart)).equals(lastPart)){

                //System.out.println("The result is: " + String.valueOf(Integer.valueOf(lastPart)).equals(lastPart));
                return false;
            }

            
        }
        else{

            //System.out.println("The e is not existing. ");

            middlePart = temp.substring(dotIndex+1);

            //System.out.println("The middle part when no e is: " + middlePart);

        }

        if (middlePart.charAt(middlePart.length()-1) == '0' && middlePart.length() > 1){

            //System.out.println("The result is " + (middlePart.charAt(middlePart.length()-1) == '0'));
            return false;
        }
        return true;

    }

    // Another question, what if it reaches the end of the string?
    public String nextToken(){

        //System.out.println("before iteration");
        iteration();
        //System.out.println("index after iteration" + this.index);
        
        if (this.index >= (docString.length())){
            return "[eof,endOfFile," + line + "]";
        }

        // then, I will need to grab the string clip
        // white space could be an delimiter, but maybe not the only one. Question to be solved!
        //System.out.println("before String built");
        String temp = "";

        // I also need to record the line here as the line may be added later.
        int lineRecord = this.line;

        // But this option will assume that \n is not a valid String, maybe acceptable in our compiler
        // Another problem I wrote like this is that \n maybe included in the comments?
        // Therefore, comment \* is still need to be handled first!

        
        //System.out.println("before logic");
        if (docString.charAt(this.index) == '/'){
            //System.out.println("it works.");
            temp += "/";
            this.index++;
            
            if (docString.charAt(this.index) == '*'){
                temp += "*";
                this.index++;
                int count = 1;
                do{
                    // it is possible to have block comments never ends
                    // therefore, I need to check the length first
                    if (this.index >= docString.length()){
                        return "[unterminated block comment error, " + temp + ", " + lineRecord +"]";
                    }


                    // count increment when meet /* 
                    if (docString.charAt(this.index) == '/'){
                        temp += docString.charAt(this.index);
                        index++;
                        if (docString.charAt(this.index) == '*'){
                            temp += docString.charAt(this.index);
                            this.index++;
                            count++;
                        }
                        else{
                            if (docString.charAt(this.index) == '\n'){
                                this.line++;
                                temp += "\\n";
                                this.index++;
                                continue;
                            }
                            else{
                                temp += docString.charAt(this.index);
                                this.index++;
                                continue;
                            }
                        }
                    }
                    else if (docString.charAt(this.index) == '*'){
                        temp += docString.charAt(this.index);
                        index++;
                        if (docString.charAt(this.index) == '/'){
                            temp += docString.charAt(this.index);
                            this.index++;
                            count--;
                            if (count == 0){
                                return "[blockcmt, " + temp + ", " + lineRecord + "]";
                            }
                        }
                        else{
                            if (docString.charAt(this.index) == '\n'){
                                this.line++;
                                temp += "\\n";
                                this.index++;
                                continue;
                            }
                            else{
                                temp += docString.charAt(this.index);
                                this.index++;
                                continue;
                            }
                        }
                    }
                    else if (docString.charAt(this.index) == '\n'){
                        this.line++;
                        temp += "\\n";
                        this.index++;
                    }
                    else{
                        temp += docString.charAt(this.index);
                        this.index++;
                    }

                    
                    /* below is the second option, in which the block comment rule need only one ending
                        which is the same as java.
                    
                    if (docString.charAt(this.index) == '*'){
                        temp += docString.charAt(this.index);
                        this.index++;
                        if (docString.charAt(this.index) == '/'){
                            temp += docString.charAt(this.index);
                            this.index++;
                            return "[blockcmt, " + temp + ", " + lineRecord + "]";
                        }
                        else {  
                            // line increament
                            if (docString.charAt(this.index) == '\n'){
                                this.line++;
                                temp += "\\n";
                                this.index++;
                            }
                            else {
                                temp += docString.charAt(this.index);
                                this.index++;
                            } 
                            
                        }
                    }
                    else{
                        // line increament
                        if (docString.charAt(this.index) == '\n'){
                            this.line++;
                            temp += "\\n";
                            this.index++;
                        }
                        else{
                            temp += docString.charAt(this.index);
                        this.index++;
                        }
                        
                    }
                    */
                } while (true);  
            }
            else if(docString.charAt(this.index) == '/'){
                temp += docString.charAt(this.index);
                this.index++;
                //[inlinecmt, // this is an inline comment, 31]
                do{
                    if (docString.charAt(this.index) == '\n'){
                        this.line++;
                        this.index++;
                        return "[inlinecmt, " + temp + ", " + lineRecord + "]";
                    }
                    else{
                        temp += docString.charAt(this.index);
                        this.index++;
                    }
                } while (true);
            }
            else {
                //[div, /, 4]
                return "[div, /, " + lineRecord + "]";
            }
        }

        // my second portion is to check if a char is a number
        // this is because the id cannot start with digit
        // in the last check if
        if (Character.isDigit(docString.charAt(this.index))){

            temp += docString.charAt(this.index);
            this.index++;
            
            while (Character.isDigit(docString.charAt(this.index))){
                temp += docString.charAt(this.index);
                this.index++;
            }

            // possible that there is letters followed by numbers, only this form will be considered as invalid id
            if (Character.isLetter(docString.charAt(this.index))){
                temp += docString.charAt(this.index);
                this.index++;
                while (Character.isLetter(docString.charAt(this.index)) || Character.isDigit(docString.charAt(this.index)) ){
                    temp += docString.charAt(this.index);
                    this.index++;
                }
                return "[invalidnum, " + temp + ", " + lineRecord + "]";
            }
            else if (docString.charAt(this.index) == '.'){
                
                // this is going to be a float

                temp += docString.charAt(this.index);
                this.index++;

                while (Character.isDigit(docString.charAt(this.index))){

                    temp += docString.charAt(this.index);
                    this.index++;
                }
                // still possible to be scientific way
                if (docString.charAt(this.index) == 'e' || docString.charAt(this.index) == 'E'){

                    temp += docString.charAt(this.index);
                    this.index++;

                    if (docString.charAt(this.index) == '-'){
                        temp += docString.charAt(this.index);
                        this.index++;
                    }

                    while (Character.isDigit(docString.charAt(this.index))){

                        temp += docString.charAt(this.index);
                        this.index++;
                    }
                }

                if (Lex.floatCheck(temp)){
                    // [floatnum, 120.34e10, 22]
                    return "[floatnum, " + temp + ", " + lineRecord + "]";
                }
                else{
                    // [invalidnum, 012.34e10, 15]	
                    // Lexical error: Invalid number: "012.34e10": line 15.
                    return "[invalidnum, " + temp + ", " + line + "]";
                }
            }
            else{

                // possible of invalid
                //System.out.println(String.valueOf(Integer.valueOf(temp)));
                //System.out.println(temp);
                if (!String.valueOf(Integer.valueOf(temp)).equals(temp)){

                    // [intnum, 0, 13]
                    // [invalidnum, 0120, 6]
                    return "[invalidnum, " + temp + ", " + line + "]";
                    //return "Lexical error: Invalid number: \"" + temp + "\": line " + lineRecord + ".";
                    
                }
                else {
                    // Lexical error: Invalid number: "12.340": line 12.
                    return "[intnum, " + temp + ", " + lineRecord + "]"; 
                }
            }
        }
        // end of digit check


        // next one is operator check
        // because the operator notation is also unique
        // but this need to be hardcode
        // start with single one notation, followed by those possible to have 2 notation together

        // single notation: + - * /--> division has been setup before ( ) { } [ ] : ; , .
        // [plus, +, 1]
        if (docString.charAt(this.index) == '+'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[plus, " + temp + ", " + lineRecord + "]";
        }

        // [minus, -, 2]
        if (docString.charAt(this.index) == '-'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[minus, " + temp + ", " + lineRecord + "]";
        }

        // [mult, *, 3]
        if (docString.charAt(this.index) == '*'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[mult, " + temp + ", " + lineRecord + "]";
        }

        // [openpar, (, 1]
        if (docString.charAt(this.index) == '('){
            temp += docString.charAt(this.index);
            this.index++;
            return "[openpar, " + temp + ", " + lineRecord + "]";
        }

        // [closepar, ), 2]
        if (docString.charAt(this.index) == ')'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[closepar, " + temp + ", " + lineRecord + "]";
        }

        // [opencubr, {, 3]
        if (docString.charAt(this.index) == '{'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[opencubr, " + temp + ", " + lineRecord + "]";
        }

        // [closecubr, }, 4]
        if (docString.charAt(this.index) == '}'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[closecubr, " + temp + ", " + lineRecord + "]";
        }

        // [opensqbr, [, 5]
        if (docString.charAt(this.index) == '['){
            temp += docString.charAt(this.index);
            this.index++;
            return "[opensqbr, " + temp + ", " + lineRecord + "]";
        }

        // [closesqbr, ], 6]
        if (docString.charAt(this.index) == ']'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[closesqbr, " + temp + ", " + lineRecord + "]";
        }

        // [semi, ;, 1]
        if (docString.charAt(this.index) == ';'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[semi, " + temp + ", " + lineRecord + "]";
        }

        // [comma, ,, 2]
        if (docString.charAt(this.index) == ','){
            temp += docString.charAt(this.index);
            this.index++;
            return "[comma, " + temp + ", " + lineRecord + "]";
        }

        // [dot, ., 3]
        if (docString.charAt(this.index) == '.'){
            temp += docString.charAt(this.index);
            this.index++;
            return "[dot, " + temp + ", " + lineRecord + "]";
        }

        // follow up with those can be 2 notations
        // possibly have 2 continous marks: =(==, =>), <(<>, <=), :(:=), >(>=)
        // = (==, =>)
        if (docString.charAt(this.index) == '='){
            temp += docString.charAt(this.index);
            this.index++;
            
            if (docString.charAt(this.index) == '=') {
                // [eq, ==, 1]
                temp += docString.charAt(this.index);
                this.index++;
                return "[eq, " + temp + ", " + lineRecord + "]";
            }
            else if (docString.charAt(this.index) == '>') {
                // [arrow, =>, 5]
                temp += docString.charAt(this.index);
                this.index++;
                return "[arrow, " + temp + ", " + lineRecord + "]";
            }
            else{
                // it seems there is not a single =, but it doesn't make sense, so I made one
                // [assign, =, 1]
                return "[assign, " + temp + ", " + lineRecord + "]";
            }
        }

        // < (<>, <=)
        if (docString.charAt(this.index) == '<'){
            temp += docString.charAt(this.index);
            this.index++;

            if (docString.charAt(this.index) == '='){
                // [leq, <=, 5]
                temp += docString.charAt(this.index);
                this.index++;
                return "[leq, " + temp + ", " + lineRecord + "]";
            }
            else if (docString.charAt(this.index) == '>'){
                // [noteq, <>, 2]
                temp += docString.charAt(this.index);
                this.index++;
                return "[noteq, " + temp + ", " + lineRecord + "]";
            }
            else{
                // [lt, <, 3]
                return "[lt, " + temp + ", " + lineRecord + "]";
            }
        }

        // > (>=)
        if (docString.charAt(this.index) == '>'){
            temp += docString.charAt(this.index);
            this.index++;

            if (docString.charAt(this.index) == '='){
                // [geq, >=, 6]
                temp += docString.charAt(this.index);
                this.index++;
                return "[geg, " + temp + ", " + lineRecord + "]";
            }
            else {
                // [gt, >, 4]
                return "[gt, " + temp + ", " + lineRecord + "]";
            }
        }

        // :(:=)
        if (docString.charAt(this.index) == ':'){
            temp += docString.charAt(this.index);
            this.index++;

            if(docString.charAt(this.index) == '='){
                temp += docString.charAt(this.index);
                this.index++;
                // [assign, :=, 5]
                return "[assign, " + temp + ", " + lineRecord + "]";
            }
            else{
                // [colon, :, 4]
                return "[colon, " + temp + ", " + lineRecord + "]";
            }
        }

        // the last part would be the one started by letter, either keywords or id
        // there are 2 steps: 
        // 1. get the segementation, break when not followed up by letter or figure
        // 2. check all the keywords and if not match then id
        if (Character.isLetter(docString.charAt(this.index))){
            temp += docString.charAt(this.index);
            this.index++;

            while (Character.isLetter(docString.charAt(this.index)) 
                    || Character.isDigit(docString.charAt(this.index))
                    || docString.charAt(this.index) == '_'){
                temp += docString.charAt(this.index);
                this.index++;
            }

            // finish the segmentation part
            // now start with the checking, if keywords, match, else id
            if (temp.toLowerCase().equals("int") || temp.toLowerCase().equals("while") || temp.toLowerCase().equals("local") ||
                temp.toLowerCase().equals("float") || temp.toLowerCase().equals("if") || temp.toLowerCase().equals("constructor") ||
                temp.toLowerCase().equals("void") || temp.toLowerCase().equals("then") || temp.toLowerCase().equals("attribute") ||
                temp.toLowerCase().equals("class") || temp.toLowerCase().equals("else") || temp.toLowerCase().equals("function") ||
                temp.toLowerCase().equals("self") || temp.toLowerCase().equals("read") || temp.toLowerCase().equals("public") ||
                temp.toLowerCase().equals("isa") || temp.toLowerCase().equals("write") || temp.toLowerCase().equals("private") ||
                temp.toLowerCase().equals("implementation") || temp.toLowerCase().equals("return")|| temp.toLowerCase().equals("or")
                ){
                    // [float, float, 2]
                    return "[" + temp.toLowerCase() + ", " + temp + ", " + lineRecord + "]";
            }
            else{
                // [id, abc, 25]	
                return "[id, " + temp + ", " + lineRecord + "]";
            }
        }

        while (docString.charAt(this.index) != ' ' && docString.charAt(this.index) != '\n'){
            temp += docString.charAt(this.index);
            this.index++;
        }
        if (temp.length() > 1){
            // [invalidid, _1abc, 20]
            return "[invalidid, " + temp + ", " + lineRecord + "]";
        }
        else{
            // [invalidchar, @, 1]
            return "[invalidchar, " + temp + ", " + lineRecord + "]";
        }
    }
}