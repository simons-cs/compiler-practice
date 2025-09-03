import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Stack;
import java.util.ArrayList;

class Visitor implements ASTVisitor{

        //ProgNode
        public void visit(ProgNode node) {

            for (int i = 0; i < node.classList.size(); i++) {

                ClassNode classNode = node.classList.get(i);

                ClassTable classTable = new ClassTable();
                classTable.parentTable = node.globalTable;
                ClassRecord classRecord = new ClassRecord(classNode.idnode.name);
                classRecord.classTable = classTable;
                node.globalTable.classRecords.add(classRecord);
                classNode.classTable = classTable;
                
                //classNode.accept(this); 
                visit(classNode);
            }

            for (FuncDefNode funcDefNode : node.funcDefList) {

                FunctionTable functionTable = new FunctionTable();
                functionTable.parentTable = node.globalTable;
                FuncRecord funcRecord = new FuncRecord(funcDefNode.id.name);
                funcRecord.functionTable = functionTable;
                node.globalTable.funcRecords.add(funcRecord);
                //funcDefNode.accept(this);
                visit(funcDefNode);
            }

            for (ImplementationBlockNode implBlockNode : node.implementationBlockList) {
                implBlockNode.accept(this);
            }

        }
    
        //ClassNode
        public void visit(ClassNode node) {

            /* 
            System.out.println("Debug!");
            System.exit(0);

            node.classTable.className = node.idnode.name;
            
            for (int i = 0; i < node.inheritence.size(); i++){
                node.classTable.inherit.add(node.inheritence.get(i).name);
            }

            for (int i = 0; i < node.attributes.size(); i++){
                VarRecord varRecord = new VarRecord();
                varRecord.ID = node.attributes.get(i).id.name;
                varRecord.type = node.attributes.get(i).type.type;
                varRecord.visibility = node.attributes.get(i).visibility;
                varRecord.dataOrParam = "data";
                node.classTable.varRecords.add(varRecord);
            }

            for (int i = 0; i < node.methods.size(); i++){
            
                FuncRecord funcRecord = new FuncRecord();
            }
            */

            /* 

            for (IdNode inheritanceNode : node.inheritence) {
                inheritanceNode.accept(this);  
            }

            for (AttributeNode attributeNode : node.attributes) {
                attributeNode.accept(this);  
            }

            for (FuncDeclNode methodNode : node.methods) {
                methodNode.accept(this);  
            }

            */
                    
        }
    
        //FuncDefNode
        public void visit(FuncDefNode node) {}
        
        //ImplementationBlockNode
        public void visit(ImplementationBlockNode node) {}
    
        //AttributeNode
        public void visit(AttributeNode node) {}
    
        //FuncDeclNode
        public void visit(FuncDeclNode node) {}
    
        //TypeNode
        public void visit(TypeNode node) {}
    
        //IdNode
        public void visit(IdNode node) {}
    
        //VarDeclNode
        public void visit(VarDeclNode node) {}
    
        //DimNode
        public void visit(DimNode node) {}
    
        //StatBlockNode
        public void visit(StatBlockNode node) {}
    
        //IfStatNode
        public void visit(IfStatNode node) {}
    
        //ExprNode
        public void visit(ExprNode node) {}
    
        //RelOpNode
        public void visit(RelOpNode node) {}
    
        //RelExprNode
        public void visit(RelExprNode node) {}
    
        //RightRel
        public void visit(RightRel node) {}
    
        //ArithExprNode
        public void visit(ArithExprNode node) {}
    
        //RightArith
        public void visit(RightArith node) {}
    
        //FactorNode
        public void visit(FactorNode node) {}
    
        //RightFactor
        public void visit(RightFactor node) {}
    
        //ArithOpNode
        public void visit(ArithOpNode node) {}
    
        //NotExprNode
        public void visit(NotExprNode node) {}
    
        //UnaryExprNode
        public void visit(UnaryExprNode node) {}
    
        //DotNode
        public void visit(DotNode node) {}
    
        //RoundElement
        public void visit(RoundElement node) {}
    
        //HardElement
        public void visit(HardElement node) {}
    
        //WhileStatNode
        public void visit(WhileStatNode node) {}
    
        //ReturnStatNode
        public void visit(ReturnStatNode node) {}
    
        //AddOpNode
        public void visit(AddOpNode node) {}
    
        //MultOpNode
        public void visit(MultOpNode node) {}
    
        //IntNumNode
        public void visit(IntNumNode node) {}
    
        //FloatNumNode
        public void visit(FloatNumNode node) {}
    
        //ReadStatNode
        public void visit(ReadStatNode node) {}
    
        //WriteStatNode
        public void visit(WriteStatNode node) {}
}

class Table {}

class GlobalTable extends Table{

    static String output = "";
    static String error = "";
    static String moonCode = "";
    static String classCode = "";
    //static String freeFuncCode = "";
    static StringBuilder memberFuncCode = new StringBuilder();
    static StringBuilder freeFuncCode = new StringBuilder();
    //static String mainFuncCode = "";
    static StringBuilder mainFuncCode = new StringBuilder();
    static StringBuilder dataSet = new StringBuilder(); 
    ArrayList<ClassRecord> classRecords;
    ArrayList<FuncRecord> funcRecords;

    public GlobalTable(){
        this.classRecords = new ArrayList<>();
        this.funcRecords = new ArrayList<>();
    }
    
    //ArrayList<ClassTable> classList;
    //ArrayList<FunctionTable> functionList;

    public ClassRecord getClassRecord(String className){
        for (int i = 0; i < classRecords.size(); i++){
            if (classRecords.get(i).classId.equals(className)){
                return classRecords.get(i);
            }
        }
        return null;
    }

    public FuncRecord getFunctionRecord(String functionId){
        
        for (int i = 0; i < funcRecords.size(); i++){
            if (funcRecords.get(i).ID.equals(functionId)){
                return funcRecords.get(i);
            }
        }
        return null;
    }
    
    public void printStructure(){
        System.out.println("===================================================================================");
        GlobalTable.output += "===================================================================================\n";
        System.out.println("| table: global                                                                    ");
        GlobalTable.output += "| table: global\n";
        System.out.println("===================================================================================");
        GlobalTable.output += "===================================================================================\n";
        for (int i = 0; i < classRecords.size(); i++){
            
            classRecords.get(i).printStructure();

            if (classRecords.get(i).classTable != null){
                classRecords.get(i).classTable.printStructure(1);
            }
                
        }
        for (int i = 0; i < funcRecords.size(); i++){
            
            funcRecords.get(i).printStructure(0);
           // funcRecords.get(i).functionTable.printStructure(1);
        }
        System.out.println("===================================================================================");
        GlobalTable.output += "===================================================================================\n";
    }
}

class FunctionTable extends Table{

    Table parentTable;

    String ID;
    ArrayList<VarRecord> VarList;
    ArrayList<FuncRecord> functionList;
    int scopeSize = 0;

    public int getLastParamSize(){
        int index = 0;
        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).dataOrParam.equals("param")){
                index = i;
            }
        }
        if (VarList.size() == 0){
            return 0;
        }
        else{
            return VarList.get(index).getSize();
        }
    }

    public int getFirstParamSize(){
        int index = 0;
        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).dataOrParam.equals("param")){
                index = i;
                break;
            }
        }
        if (VarList.size() == 0){
            return 0;
        }
        else{
            return VarList.get(index).getSize();
        }
    }

    public void addData(StringBuilder place){
        place.append("\talign\n");
        place.append("\tdw 0\n\n");
        for (int i = 0; i < VarList.size(); i++){
            VarList.get(i).addData(place);
        }
        if (parentTable.getClass() == GlobalTable.class){
            GlobalTable globalTable = (GlobalTable) parentTable;
            for (int i = 0; i < VarList.size(); i++){
                String varType = VarList.get(i).type;
                String varId = VarList.get(i).ID;
                //if (!varType.equals("int") && !varType.equals("float")){
                //    for (int j = 0; j < globalTable.classRecords.size(); j++){
                //        int scopeSize = globalTable.classRecords.get(j).classTable.scopeSize;
                //        if (globalTable.classRecords.get(j).classId.equals(varType)){
                            //place.append(varId).append("_object res ").append(scopeSize).append("\n");
                            //globalTable.mainFuncCode.append("\taddi r1, r0, ").append(varId).append("_object\n");
                            //globalTable.mainFuncCode.append("\taddi r2, r0, ").append(varId).append("\n");
                            //globalTable.mainFuncCode.append("\tsw 0(r2), r1\n\n");
                //        }
                //    }
                //}
            }
        }
        place.append("promptMsg  db \"Enter an integer: \", 0\n");
        place.append("buf\tres 12\n");
        place.append("cr\tdb 13 , 10 , 0");
    }

    public int getOffset(String varID){
        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).ID.equals(varID)){
                return VarList.get(i).offset;
            }
        }
        return -1000;
    }

    public int getSize(String varID){
        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).ID.equals(varID)){
                return VarList.get(i).getSize();
            }
        }
        return -1007;
    }

    public int getParamSize(){
        int paramsSize = 0;
        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).dataOrParam.equals("param")){
                paramsSize += VarList.get(i).getSize();
            }
        }
        return paramsSize;
    } 
   
    public int getParamNum(){
        int paramsNum = 0;
        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).dataOrParam.equals("param")){
                paramsNum++;
            }
        }
        return paramsNum;
    }

    public ArrayList<String> getParamList(){
        ArrayList<String> paramList = new ArrayList<>();
        for (int i = 0; i < VarList.size(); i++){
            if(VarList.get(i).dataOrParam.equals("param")){
                paramList.add(VarList.get(i).type);
            }
        }
        return paramList;
    } 

    public ArrayList<String> getParamNameList(){
        ArrayList<String> paramList = new ArrayList<>();
        for (int i = 0; i < VarList.size(); i++){
            if(VarList.get(i).dataOrParam.equals("param")){
                paramList.add(VarList.get(i).ID);
            }
        }
        return paramList;
    } 

    public String getTypeOfVariable(String objectID){

        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).ID.equals(objectID)){
                return VarList.get(i).type;
            }
        }
        return null;
    }

    public String getDataOrParam(String varID){

        for (int i = 0; i < VarList.size(); i++){
            if (VarList.get(i).ID.equals(varID)){
                return VarList.get(i).dataOrParam;
            }
        }
        return null;
    }

    public VarRecord getVarRecord(String varId){
        for(int i = 0; i < VarList.size(); i++){
            if(VarList.get(i).ID.equals(varId)){
                return VarList.get(i);
            }
        }
        return null;
    }

    public FuncRecord getFuncRecord(){
        
        if(parentTable == null){
            return null;
        }
        else if (parentTable.getClass() == ClassTable.class){

            ClassTable classTable = (ClassTable) parentTable;

            for (int i = 0; i < classTable.funcRecords.size(); i++){
                FuncRecord funcRecord = classTable.funcRecords.get(i);
                if (funcRecord.ID.equals(ID)){
                    return funcRecord;
                }
            }

            return null;

        }
        else if (parentTable.getClass() == GlobalTable.class){

            GlobalTable globalTable = (GlobalTable) parentTable;

            for (int i = 0; i < globalTable.funcRecords.size(); i++){
                FuncRecord funcRecord = globalTable.funcRecords.get(i);
                if (funcRecord.ID.equals(ID)){
                    return funcRecord;
                }
            }

            return null;

        }
        else{
            return null;
        }

    }

    public FunctionTable(){
        VarList = new ArrayList<>();
        functionList = new ArrayList<>();
    }

    public void printStructure(int k){

        String headerLine = "";

        for (int i = 0; i < 5*k+1 ;i++){
            if (i% 6 == 0){
                headerLine += "|";
            }
            else{
                headerLine += " ";
            }
        }


        int h = 82 - 5 * k;

        for (int i = 0; i < h; i++){
            headerLine += "=";
        }

        System.out.println(headerLine);
        GlobalTable.output += headerLine + "\n";

        String tableLine = "";

        for (int i = 0; i < 5*k+1; i++){
            if (i%6 == 0){
                tableLine += "|";
            }
            else{
                tableLine += " ";
            }   
        }

        tableLine += "| table: "; // + ID;

        if (parentTable.getClass() == ClassTable.class){
            tableLine += ((ClassTable) parentTable).className;
        }
        else if (parentTable.getClass() == FunctionTable.class){
            tableLine += ((FunctionTable) parentTable).ID;
        }

        tableLine += "::" + ID;

        int scope = 0;
        for (int i = 0; i < VarList.size(); i++){
            scope += VarList.get(i).getSize();
        }

        int temp = 50 - tableLine.length();
        for (int i = 0; i < temp; i++){
            tableLine += " ";
        }
        tableLine += "scope size: " + scope;
        this.scopeSize = scope;

        System.out.println(tableLine);
        GlobalTable.output += tableLine + "\n";

        System.out.println(headerLine);
        GlobalTable.output += headerLine + "\n";

        //System.out.println("| table: " + ID);

        int accumulate = 0;
        for (int j = 0; j < VarList.size(); j++){
            VarList.get(j).printStructure(k,accumulate);
            accumulate += VarList.get(j).getSize();
        }

        for (int i = 0; i < functionList.size(); i++){
            functionList.get(i).printStructure(k);
        }

        System.out.println(headerLine);
        GlobalTable.output += headerLine + "\n";
    }
}

class ClassTable extends Table{
    
    Table parentTable;
    String className;
    ArrayList<String> inherit;
    ArrayList<ClassRecord> inheritRecords;
    ArrayList<FuncRecord> funcRecords;
    ArrayList<VarRecord> varRecords;
    int scopeSize = 0;

    public int getOffset(String attribute){
        int offset = 0;
        for (int i = 0; i < varRecords.size(); i++){
            if (varRecords.get(i).ID.equals(attribute)){
                return offset;
            }
            else{
                offset += varRecords.get(i).getSize();
            }
        }

        return -1000;
    }

    public String getTypeOfVariable(String objectID){
        for (int i = 0; i < varRecords.size(); i++){
            if (varRecords.get(i).ID.equals(objectID)){
                return varRecords.get(i).type;
            }
        }
        return null;
    }

    public FuncRecord getFunctionRecord(String functionId){
        
        for (int i = 0; i < funcRecords.size(); i++){
            if (funcRecords.get(i).ID.equals(functionId)){
                return funcRecords.get(i);
            }
        }
        return null;
    }

    public ClassTable (){
        inherit = new ArrayList<>();
        funcRecords = new ArrayList<>();
        varRecords = new ArrayList<>();
    }

    public ArrayList<ClassRecord> generateInheritRecords(){
        GlobalTable globalTable = (GlobalTable) parentTable;
        ArrayList<ClassRecord> classRecords = new ArrayList<>();
        for (int i = 0; i < inherit.size(); i++){
            classRecords.add(globalTable.getClassRecord(inherit.get(i)));
        }
        this.inheritRecords = classRecords;
        return classRecords;
    }

    /*
    public HashSet<ClassRecord> inheritHistory(HashSet<ClassRecord> inheritSet){

        for (int i = 0; i < inherit.size(); i++){

        }

    }
    */

    /* 
    public ClassRecord getClassRecord(String className){
        GlobalTable globalTable = (GlobalTable) parentTable;
        for (int i = 0; i < globalTable.classRecords.size(); i++){
            if (className.equals(globalTable.classRecords.get(i).classId)){
                return globalTable.classRecords.get(i);
            }
        }
        return null;
    }

    public ArrayList<ClassRecord> generateInheritList(ArrayList<ClassRecord> inheritList){
        
        for (int i = 0; i < inherit.size(); i++){
            if (getClassRecord(inherit.get(i)) != null){
                inheritList.add(getClassRecord(inherit.get(i)));
            }
        }
        return inheritList;
    }
    */

    /* 
    public ArrayList<String> inheritList(){

        if (inherit != null){
            ArrayList<String> inheritList = new ArrayList<>(inherit);

            for (int i = 0; i < inherit.size(); i++){



            }


        }
        else{
            return null;
        }
    }
    */

    public void printStructure(int k){
        String headerLine = "|";

        for (int i = 0; i < 5*k ;i++){
            headerLine += " ";
        }

        int h = 82 - 5 * k;

        for (int i = 0; i < h; i++){
            headerLine += "=";
        }

        System.out.println(headerLine);
        GlobalTable.output += headerLine + "\n";

        String tableLine = "|";

        for (int i = 0; i < 5*k; i++){
            tableLine += " ";
        }

        tableLine += "| table: " + className;

        int scope = 0;
        for (int i = 0; i < varRecords.size(); i++){
            scope += varRecords.get(i).getSize();
        }

        int temp = 50 - tableLine.length();
        for (int i = 0; i < temp; i++){
            tableLine += " ";
        }
        tableLine += "scope size: " + scope;
        this.scopeSize = scope;

        System.out.println(tableLine);
        GlobalTable.output += tableLine + "\n";
        //System.out.println("Table   |" + className);

        String gapLine = "|";
        for(int i = 0; i < 5*k; i++){
            gapLine += " ";
        }
        for (int i = 0; i < h; i++){
            gapLine += "=";
        }

        System.out.println(gapLine);
        GlobalTable.output += gapLine + "\n";

        String inheritString = "|";

        for (int i = 0; i < 5*k; i++){
            inheritString += " ";
        }
        
        inheritString += "| inherit   |";
        
        if (inherit.size() == 0){
            inheritString += " none        |";
        }
        else{
            int sizeOfSpace;
            for (int i = 0; i < inherit.size(); i++){
                sizeOfSpace = 12 - inherit.get(i).length();
                inheritString += " " + inherit.get(i);
                for (int j = 0; j < sizeOfSpace; j++){
                    inheritString += " ";
                }
                inheritString += "|";
            }
        }

        System.out.println(inheritString);
        GlobalTable.output += inheritString + "\n";

        int accumulate = 0;
        for (int i = 0; i<varRecords.size(); i++){
            varRecords.get(i).printStructure(k,accumulate);
            accumulate += varRecords.get(i).getSize();
        }

        for(int i = 0; i <funcRecords.size(); i++){
            funcRecords.get(i).printStructure(k);
        }  
        
        System.out.println(headerLine);
        GlobalTable.output += headerLine + "\n";
    }
}

class VarRecord{

    String dataOrParam;
    String ID;
    String type;
    ArrayList<String> dimList;
    String visibility;
    int offset;
    int byteSize;

    public void addData(StringBuilder place){
        place.append(ID).append("\tres ").append(byteSize).append("\n");
    }

    public String getDimValue(int i){
        if (i < dimList.size())
            return dimList.get(i);
        else
            return null;
    }

    public VarRecord(){
        dataOrParam = "";
        ID = "";
        type = "";
        dimList = new ArrayList<>();
        visibility = "";
    }

    public int getSize(){
        int size = 4; // by default, int or pointer would be 4
        if (type.equals("float")){
            size = 8; // only for float, base size would be 8
        }

        for (int i = 0; i< dimList.size(); i++){
            String dim = dimList.get(i);
            if (dim.equals("")){ // this means it's an array pointer
                return 4;
            }
            else{
                size *= Integer.parseInt(dim);
            }
        }

        this.byteSize = size;
        return size;
    }
    
    public void printStructure(int k, int accumulate){

        String result = "";

        for (int i = 0 ; i < 5*k+1; i++){
            if (i%6 == 0){
                result += "|";
            }
            else{
                result += " ";
            }
        }

        result += "| " + dataOrParam;

        int s1 = 10 - dataOrParam.length();

        for (int i = 0; i < s1; i++){
            result += " ";
        }

        result += "| " + ID;

        int s2 = 12 - ID.length();

        for (int i = 0; i < s2; i++){
            result += " ";
        }

        result += "| " + type;

        String arraySize = "";
        if (dimList.size() != 0){
            for (int i = 0; i < dimList.size(); i++){
                arraySize += "[" + dimList.get(i) +"]";
            }
        }

        result += arraySize;

        int sa = 12 - arraySize.length() - type.length();

        for (int i = 0; i < sa; i++){
            result += " ";
        }

        result += "| " + getSize();

        int sb = 12 - String.valueOf(getSize()).length();

        for (int i = 0; i < sb; i++){
            result += " ";
        }

        result += "| " + accumulate;
        this.offset = accumulate;

        if (!visibility.equals("")){

            //int s3 = 16 - type.length() - arraySize.length();
            int s3 = 12 - String.valueOf(accumulate).length();

            for (int i = 0; i < s3; i++){
                result += " ";
            }
    
            result += "| " + visibility;
        }

        System.out.println(result);
        GlobalTable.output += result + "\n";
    }
}

class ClassRecord{

    ClassTable classTable;

    String classId;

    public ClassRecord(String classId){
        this.classId = classId;
    }

    public void printStructure(){
        System.out.println("| class     | " + classId);
        GlobalTable.output += "| class     | " + classId + "\n";
        //System.out.println("|    ===========================================================================  |");
    }

}

class FuncRecord{

    FunctionTable functionTable;

    String ID;
    String pnt = ""; // parameters and return types, i plan to use += to remake it
    String visibility;

    public String getReturnType(){
        //System.out.println(pnt.substring(pnt.indexOf(":")+1));
        return pnt.substring(pnt.indexOf(":")+1);
    }

    public FuncRecord(){
        ID = "";
        pnt = "";
        visibility = "";
    }

    public FuncRecord (String ID){
        this.ID = ID;
    }

    public void printStructure(int k){
        String printLine = "|";

        if (k != 0){
            for (int i = 0; i < 5*k; i++){
                printLine += " ";
            }
            printLine += "|";
        }
        
        printLine += " function  | " + ID;

        int sizeOfSpace = 12 - ID.length();

        for (int i = 0; i < sizeOfSpace; i++){
            printLine += " ";
        }

        if (!pnt.equals("")){
            printLine += "| " + pnt;
        }

        int sizeOfRest = 40 - pnt.length();

        if (visibility != null){
            for (int i = 0; i < sizeOfRest; i++){
                printLine += " ";
            }
    
            printLine += "| " + visibility;
        }

        System.out.println(printLine);
        GlobalTable.output += printLine + "\n";

        if (functionTable != null)
            functionTable.printStructure(k+1);
        //System.out.println("| function    | " + ID);
        //System.out.println("|    ===========================================================================  |");
    }
}

public class SymbolTable {

    private Stack<Map<String, String>> scopeStack;  

    public SymbolTable() {
        scopeStack = new Stack<>();
        enterScope("global"); 
    }

    public void enterScope(String scopeName) {
        scopeStack.push(new HashMap<>());  
    }

    public void exitScope() {
        if (!scopeStack.isEmpty()) {
            scopeStack.pop(); 
        }
    }

    public void add(String name, String type) {
        if (scopeStack.isEmpty()) {
            throw new RuntimeException("No active scope");
        }
        scopeStack.peek().put(name, type); 
    }

    public String lookup(String name) {
        for (int i = scopeStack.size() - 1; i >= 0; i--) {  
            if (scopeStack.get(i).containsKey(name)) {
                return scopeStack.get(i).get(name);
            }
        }
        return null;  
    }

    public String lookupCurrentScope(String name) {
        if (!scopeStack.isEmpty() && scopeStack.peek().containsKey(name)) {
            return scopeStack.peek().get(name);
        }
        return null;
    }
}

