import java.util.*;
import java.util.function.Function;

// function needs to be complete here!!!
// the one with 
class ASTNode {
    static String output = "";
    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){};
    //public void codeGenerate(int regNum, FunctionTable functable, StringBuilder place){};
    public void printStructure(int k){};
    public void accept(ASTVisitor visitor){};
}

// the thing is the program block, in our part it is the implement keywords, but in his file, its program
// how may I fix this issue?
class ProgNode extends ASTNode {

    GlobalTable globalTable = new GlobalTable();

    List<ClassNode> classList;
    List<FuncDefNode> funcDefList;
    List<ImplementationBlockNode> implementationBlockList; 

    public void codeGenerate(){
        for (int i = 0; i < implementationBlockList.size(); i++){
            implementationBlockList.get(i).codeGenerate(globalTable);
        }
        for (int i = 0; i < funcDefList.size(); i++){
            funcDefList.get(i).codeGenerate(globalTable);
        }
    }

    public ProgNode(List<ClassNode> classList, List<FuncDefNode> funcDefList, List<ImplementationBlockNode> implementationBlockList) {
        this.classList = classList;
        this.funcDefList = funcDefList;
        this.implementationBlockList = implementationBlockList;
    }

    public static String getParams(String input){
        int start = input.indexOf('(');
        int end = input.indexOf(')');
        String content = "";
        if (start != -1 && end != -1 && start < end) {  // Ensure both ( and ) exist and are in order
            content = input.substring(start + 1, end);
            //System.out.println("Extracted: " + content);
        } else {
            System.out.println("No valid parentheses found.");
        }

        return content;
    }

    public void printStructure(int k) {
        System.out.println("Prog");
        output += "Prog\n";
        System.out.println("| ClasseList");
        output += "| ClasseList\n";
        for (int i = 0; i < classList.size(); i++){
            classList.get(i).printStructure(k+1);
        }
        System.out.println("| FuncDefList");
        output += "| FuncDefList\n";
        for (int i = 0; i < funcDefList.size(); i++){
            funcDefList.get(i).printStructure(k+1);
        }
        System.out.println("| ImplementationList");
        output += "| ImplementationList\n";
        for (int i = 0; i < implementationBlockList.size(); i++){
            implementationBlockList.get(i).printStructure(k+1);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    } 

    public void visit(){
        for (int i = 0; i < classList.size(); i++) {

            ClassNode classNode = classList.get(i);

            ClassTable classTable = new ClassTable();
            classTable.parentTable = globalTable;
            ClassRecord classRecord = new ClassRecord(classNode.idnode.name);
            classRecord.classTable = classTable;
            globalTable.classRecords.add(classRecord);
            
            classNode.classTable = classTable;
            
            classNode.visit(globalTable);
        }

        for (int i = 0; i < funcDefList.size(); i++) {

            FuncDefNode funcDefNode = funcDefList.get(i);

            FunctionTable functionTable = new FunctionTable();
            functionTable.parentTable = globalTable;
            FuncRecord funcRecord = new FuncRecord(funcDefNode.id.name);

            //pnt
            funcRecord.pnt = "(";

            for (int j = 0; j < funcDefList.get(i).params.size(); j++){
                funcRecord.pnt += " " + funcDefList.get(i).params.get(j).type.type;

                if (funcDefList.get(i).params.get(j).dimList != null){
                    for ( int k = 0 ; k < funcDefList.get(i).params.get(j).dimList.size(); k++){
                        funcRecord.pnt += "[" + funcDefList.get(i).params.get(j).dimList.get(k).dimensions + "]";
                    }
                }
            }
            
            funcRecord.pnt += " ):" + funcDefList.get(i).returnType.type;

            funcRecord.functionTable = functionTable;
            globalTable.funcRecords.add(funcRecord);

            // end of pnt
            funcDefNode.funcTable = functionTable;
            
            funcDefNode.visit(globalTable);
        }

        for (int i = 0 ; i < implementationBlockList.size(); i++){
            implementationBlockList.get(i).visit(globalTable);
        }
    }

    public void funcVarCheck(FunctionTable functionTable){
        for (int j = 0; j < functionTable.VarList.size(); j++){
            for (int k = j + 1; k < functionTable.VarList.size(); k++){
                if (functionTable.VarList.get(j).ID.equals(functionTable.VarList.get(k).ID)){

                    String errorMessage = "";
                    errorMessage += "Semantic error 8.4: multiply declared local variable -- "
                     + functionTable.VarList.get(j).ID;
                    
                    if (functionTable.parentTable.getClass() == GlobalTable.class){
                        errorMessage += " in free function " + functionTable.ID + "\n";
                    }
                    else{
                        errorMessage += " in memeber function " + ((ClassTable) functionTable.parentTable).className
                        + "::" +functionTable.ID + "\n";
                    }

                    GlobalTable.error += errorMessage;
                }
            }
        }
    }

    public void classVarCheck(ClassTable classTable){
        for (int i = 0; i < classTable.varRecords.size(); i++){
            String var = classTable.varRecords.get(i).ID;
            for (int j = i + 1; j < classTable.varRecords.size(); j++){
                if (var.equals(classTable.varRecords.get(j).ID)){
                    GlobalTable.error += "Semantic error 8.3: multiply declared data member " + var + " in class " + classTable.className + "\n";
                }
            }
        }
    }

    public void check(){

        // symbol table check
        // 1. duplicate class decleration
        for (int i = 0; i < globalTable.classRecords.size(); i++){
            for (int j = i+1 ; j < globalTable.classRecords.size(); j++){
                if (globalTable.classRecords.get(i).classId.equals(globalTable.classRecords.get(j).classId)){
                    //System.out.println("Semantic error: multiply declared class -- " + globalTable.classRecords.get(i).classId);
                    GlobalTable.error += "Semantic error 8.1: multiply declared class -- " + globalTable.classRecords.get(i).classId + "\n";
                }
            }
        }
        // 2. all the function declaration needs to be defined
        //  2.1 all the free functions needs to be set
        for (int i = 0; i < globalTable.funcRecords.size(); i++){
            if (globalTable.funcRecords.get(i).functionTable == null){
                //System.out.println("Semantic error: no definition for free function -- " + globalTable.funcRecords.get(i).ID);
                GlobalTable.error += "Semantic error: no definition for free function -- " + globalTable.funcRecords.get(i).ID + "\n";
            }
        }
        //  2.2 all the membered functions need to be set
        for (int i = 0; i < globalTable.classRecords.size(); i++){
            ClassTable classTable = globalTable.classRecords.get(i).classTable;
            for (int j = 0; j < classTable.funcRecords.size(); j++){
                if (classTable.funcRecords.get(j).functionTable == null){
                    //System.out.println("Semantic error: no definition for declared member function -- " + classTable.funcRecords.get(j).ID);
                    GlobalTable.error += "Semantic error 6.2: no definition for declared member function -- " 
                    + classTable.className + "::" + classTable.funcRecords.get(j).ID + "\n";
                }
            }
        }

        // 3. not allowed for the duplicated function (id + params) in the same scope / symbol table
        //  8.2 and 9.1 free function duplication check - function overloading allowed
        //  "pnt" record the params and inheritance, should be good enough in here
        //  "pnt" is too much, the return type should be included
        for (int i = 0; i < globalTable.funcRecords.size(); i++){
            for (int j = i+1; j < globalTable.funcRecords.size(); j++){
                if (globalTable.funcRecords.get(i).ID.equals(globalTable.funcRecords.get(j).ID)){
                    
                    String parami = getParams(globalTable.funcRecords.get(i).pnt);
                    String paramj = getParams(globalTable.funcRecords.get(j).pnt);

                    if (parami.equals(paramj)){
                        GlobalTable.error += "Semantic error 8.2: multiply declared free function " + globalTable.funcRecords.get(i).ID 
                        + "("+ parami + ")" + "\n";
                    }
                    else{
                        // the function only params different should be working, pnt is too much
                        GlobalTable.error += "Semantic warning 9.1: overload free function " + globalTable.funcRecords.get(i).ID 
                        + "("+ parami + ")" + " and " + globalTable.funcRecords.get(i).ID + "("+ paramj + ")" + "\n";
                    }
                }
            }
        }
        //  3.2 member function duplication check
        //  9.2 overload membered function
        for (int k = 0; k < globalTable.classRecords.size(); k++){
            
            ClassTable classTable = globalTable.classRecords.get(k).classTable;

            for (int i = 0; i < classTable.funcRecords.size(); i++){
                for (int j = i + 1; j < classTable.funcRecords.size(); j++){
                    if (classTable.funcRecords.get(i).ID.equals(classTable.funcRecords.get(j).ID)){

                        String parami = getParams(classTable.funcRecords.get(i).pnt);
                        String paramj = getParams(classTable.funcRecords.get(j).pnt);
                        
                        if (parami.equals(paramj)){
                            GlobalTable.error += "Semantic error 8.?: multiply declared membered function " + classTable.className + "--" + globalTable.funcRecords.get(i).ID + "\n";
                        }
                        else{
                            GlobalTable.error += "Semantic warning 9.2: overload membered function " + classTable.funcRecords.get(i).ID + " (" + parami + ") and " +
                            classTable.funcRecords.get(i).ID + " (" + paramj + ") in class " + classTable.className + "\n";
                        }
                    }
                }
            }
        }
        // 4. not allowed for the duplicated variable in the same scope / symbol table
        //  8.4.1 duplicated variable id for free function
        for (int i = 0; i < globalTable.funcRecords.size(); i++){
            FunctionTable  functionTable;
            if (globalTable.funcRecords.get(i).functionTable != null){
                functionTable = globalTable.funcRecords.get(i).functionTable; 
                // 8.4.1           
                funcVarCheck(functionTable);
            }    
        }
        //  4.2 duplicated variable id for each class
        //  8.4.2 duplicated variable id for functions in the class
        for (int i = 0; i < globalTable.classRecords.size(); i++){
            ClassRecord classRecord = globalTable.classRecords.get(i);

            if (classRecord.classTable != null){
                ClassTable classTable = classRecord.classTable;
                // 8.3
                classVarCheck(classTable);
                
                for (int j = 0; j < classTable.funcRecords.size(); j++){
                    FuncRecord funcRecord = classTable.funcRecords.get(j);

                    if(funcRecord.functionTable != null){
                        FunctionTable functionTable = funcRecord.functionTable;
                        // 8.4.2
                        funcVarCheck(functionTable);
                    }
                }
            }
        }

        // 9.3 overriding check
        // 14 circular inheritance check
        for (int i = 0; i < globalTable.classRecords.size(); i++){
            ClassRecord classRecord = globalTable.classRecords.get(i);

            // ???
        }
        // just go through all the node of AST to check all the semantic error

        for (int i = 0; i < classList.size(); i++) {
            classList.get(i).check();
        }

        for (int i = 0; i < funcDefList.size(); i++){
            funcDefList.get(i).check();
        }
        
        /* 
        for (int i = 0; i < implementationBlockList.size(); i++){
            implementationBlockList.get(i).check(globalTable);
        }
        */
        
    }
}

class ClassNode extends ASTNode {

    ClassTable classTable;

    IdNode idnode;
    List<IdNode> inheritence;
    List<AttributeNode> attributes;
    List<FuncDeclNode> methods;

    public ClassNode(IdNode idnode, List<AttributeNode> attributes, List<FuncDeclNode> methods) {
        this.idnode = idnode;
        this.attributes = attributes;
        this.methods = methods;
        this.inheritence = new ArrayList<>();
    }

    public void shadows(FunctionTable functionTable){

        ArrayList<VarRecord> VarList = functionTable.VarList;
        ArrayList<VarRecord> varRecords = classTable.varRecords;

        for (int i = 0; i < VarList.size(); i++){
            String variable = VarList.get(i).ID;

            for (int j = 0; j < varRecords.size(); j++){
                String classVariable = varRecords.get(j).ID;
                if (variable.equals(classVariable)){
                    String errorMessage = "Semantic warning 8.6: local variable \"" + variable + "\""
                    + " in a member function \"" + functionTable.ID + "\" shadows a data member of class \""
                    + classTable.className + "\"\n";
                    GlobalTable.error += errorMessage;
                }
            }
        }
    }

    public void printStructure(int k) {
        
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Class");
        output += "Class\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Inheritence");
        output += "Inheritence\n";

        for(int i = 0; i <inheritence.size(); i++){
            inheritence.get(i).printStructure(k+2);
        }

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";
        
        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("VarDecl");
        output += "VarDecl\n";

        for(int i = 0; i < attributes.size(); i++){
            attributes.get(i).printStructure(k+2);
        }
        
        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("FuncDecl");
        output += "FuncDecl\n";

        for(int i = 0; i < methods.size(); i++){
            methods.get(i).printStructure(k+2);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }

    public void visit(Table table){

        classTable.parentTable = table;
        classTable.className = idnode.name;

        for (int i = 0; i < inheritence.size(); i++){
            classTable.inherit.add(inheritence.get(i).name);
        }

        for (int i = 0; i < attributes.size(); i++){
            VarRecord varRecord = new VarRecord();
            varRecord.dataOrParam = "data";
            varRecord.ID = attributes.get(i).id.name;
            varRecord.type = attributes.get(i).type.type;

            for(int j = 0; j < attributes.get(i).dimList.size(); j++){
                varRecord.type += "[" + attributes.get(i).dimList.get(j).dimensions + "]";
            }
            varRecord.visibility = attributes.get(i).visibility;
            classTable.varRecords.add(varRecord);
        }

        for (int i = 0; i < methods.size(); i++){
            FuncRecord funcRecord = new FuncRecord();

            funcRecord.visibility = methods.get(i).visibility;
            funcRecord.ID = methods.get(i).funcName.name;
            
            funcRecord.pnt = "(";

            for (int j = 0; j < methods.get(i).params.size(); j++){
                funcRecord.pnt += " " + methods.get(i).params.get(j).type.type;
            }
            
            funcRecord.pnt += " ):" + methods.get(i).returnType.type;
            classTable.funcRecords.add(funcRecord);
        }
    }
    
    public void check(){
        // 8.5 shadowed inherited data member ???
        // 14. circul inheritance ???
        // okay I need to make a list of inheritance first
        // 9.3 overriding ???


        // 8.6
        for (int i = 0; i < classTable.funcRecords.size(); i++){
            FuncRecord funcRecord = classTable.funcRecords.get(i);
            if (funcRecord.functionTable != null){
                FunctionTable functionTable = funcRecord.functionTable;
                shadows(functionTable);
            }
        }

    }
}

class FuncDefNode extends ASTNode {

    FunctionTable funcTable;

    TypeNode returnType;
    IdNode id;
    List<VarDeclNode> params;
    StatBlockNode body;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        body.codeGenerate(regNum, functionTable, place);
        place.append("\tjr r15\n\n");
    }

    public void codeGenerate(GlobalTable globalTable){

        if (funcTable.ID.equals("main")){
            GlobalTable.mainFuncCode.append("\tentry\n\taddi r14, r0, topaddr\n");
            GlobalTable.mainFuncCode.append("main\n");
            //GlobalTable.mainFuncCode.append("\tsubi r14, r14, ").append(funcTable.scopeSize).append("\n").append("\n");
            // then go through all the statement, to write down the contents
            funcTable.addData(GlobalTable.dataSet);
            body.codeGenerate(0,funcTable, GlobalTable.mainFuncCode);
            GlobalTable.mainFuncCode.append("\thlt\n\n");
        }
        else{
            // other free function
            String funcId = funcTable.ID;
            GlobalTable.freeFuncCode.append(funcId).append("\n");

            int totalParamSize = 0;
            for (int i = 0; i < funcTable.VarList.size(); i++){
                String type = funcTable.VarList.get(i).dataOrParam;
                if (type.equals("param")){
                    String varID = funcTable.VarList.get(i).ID;
                    int paramSize = funcTable.getSize(varID);
                    totalParamSize += paramSize; 
                }
            }
            int scopeSize = funcTable.scopeSize;

            // get some stack for local variable
            //GlobalTable.freeFuncCode.append("\tsubi r14, r14, ").append(scopeSize - totalParamSize).append("\n\n");  

            body.codeGenerate(0, funcTable, GlobalTable.freeFuncCode);
            GlobalTable.freeFuncCode.append("\tjr r15\n\n");
        }

    }

    public FuncDefNode(TypeNode returnType, IdNode id, List<VarDeclNode> params, StatBlockNode body) {
        this.funcTable = new FunctionTable();
        this.returnType = returnType;
        this.id = id;
        this.params = params;
        this.body = body;
    }

    public void printStructure(int k) {

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("FuncDef");
        output += "FuncDef\n";

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Type");
        output += "Type\n";

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ParamList");
        output += "ParamList\n";

        for (int i = 0; i < params.size(); i++){
            params.get(i).printStructure(k+2);
        }

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("StatBlock");
        output += "StatBlock\n";

        body.printStructure(k+1);

    }

    public void visit(Table table){

        funcTable.parentTable = table;

        funcTable.ID = id.name;

           
        for (int i = 0; i < params.size() ; i++){

            VarRecord varRecord = new VarRecord();
            varRecord.ID = params.get(i).id.name;
            varRecord.dataOrParam = "param";
            varRecord.type = params.get(i).type.type;
            funcTable.VarList.add(varRecord);
            
            for (int j = 0; j < params.get(i).dimList.size(); j++){
                varRecord.dimList.add(params.get(i).dimList.get(j).dimensions);
            }

            // how about visibility?
        }
        
        body.visit(funcTable);

    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }

    public void check(){
        body.check(funcTable);
    }
}

class ImplementationBlockNode extends ASTNode{

    ClassTable classTable;
    IdNode className;
    List<FuncDefNode> funcDefList;

    public void codeGenerate(GlobalTable globalTable){
        for (int i = 0; i < funcDefList.size(); i++){
            String funcName = funcDefList.get(i).id.name;
            this.classTable = globalTable.getClassRecord(className.name).classTable;
            FunctionTable functionTable;
            if(classTable.getFunctionRecord(funcName) != null) {
                functionTable = classTable.getFunctionRecord(funcName).functionTable;
                GlobalTable.memberFuncCode.append(className.name).append("_").append(funcName).append("\n");

                for (int j = 0; j < functionTable.VarList.size(); j++){

                    if (functionTable.VarList.get(j).type.equals("int") || 
                        functionTable.VarList.get(j).type.equals("float")){
                    }
                    else {
                            String varId = functionTable.VarList.get(j).ID;
                            String classId = classTable.className;
                            String funcId = functionTable.ID;
                            String instance = varId + "_" + classId + "_" + funcId;
                            GlobalTable.dataSet.append(instance).append(" res ").append(classTable.scopeSize).append("\n");
                    }   
                }
                funcDefList.get(i).codeGenerate(0, functionTable, GlobalTable.memberFuncCode);
            }
        }
    }

    /*
    public void check(GlobalTable globalTable){

        for (int i = 0; i < globalTable.classRecords.size(); i++){
            if (globalTable.classRecords.get(i).classId.equals(className.name)){
                classTable = globalTable.classRecords.get(i).classTable;
            }
        }

        if(classTable != null){
            for (int i = 0; i < funcDefList.size(); i++){
                funcDefList.get(i).check(classTable);
            }
        }
    }
    */

    public ImplementationBlockNode (IdNode className, List<FuncDefNode> funcDefList){
        this.className = className;
        this.funcDefList = funcDefList;
    }

    public void printStructure(int k) {

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Implementation");
        output += "Implementation\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ID");
        output += "Id\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("FuncDefList");
        output += "FuncDefList\n";

        for (int i = 0; i < funcDefList.size(); i++){
            funcDefList.get(i).printStructure(k+1);
        }
    }

    public void visit(GlobalTable globalTable){

        ClassRecord classRecord = null;
        for (int i = 0; i < globalTable.classRecords.size() ; i++){
            if (className.name.equals(globalTable.classRecords.get(i).classId)){
                classRecord = globalTable.classRecords.get(i);
                break;
            }
        }
        if (classRecord != null){
            for (int i = 0; i <funcDefList.size(); i++){
                boolean found = false;
                for (int j = 0; j < classRecord.classTable.funcRecords.size(); j++){
                    if (funcDefList.get(i).id.name.equals(classRecord.classTable.funcRecords.get(j).ID)){

                        funcDefList.get(i).visit(classRecord.classTable);

                        classRecord.classTable.funcRecords.get(j).functionTable = funcDefList.get(i).funcTable;
                        found = true;
                        break;
                    }
                }
                if (found == false){
                    GlobalTable.error += "Semantic error 6.1: definition provided for undeclared member function -- " + className.name + "::" + funcDefList.get(i).id.name +  "\n";
                }
            }
        }
        else{
            // 11.5 semantic error implementation class is not found
            GlobalTable.error += "Semantic error 11.5: Undeclared class -- " + className.name + "\n";
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class AttributeNode extends ASTNode {
    String visibility;  
    IdNode id;
    TypeNode type;
    List<DimNode> dimList; // For arrays

    public AttributeNode(String visibility, IdNode id, List<DimNode> dimList, TypeNode type) {
        this.visibility = visibility;
        this.id = id;
        this.dimList = dimList;
        this.type = type;
    }

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Attribute");
        output += "Attribute\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Visibility");
        output += "Visibility\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Type");
        output += "Type\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("DimList");
        output += "DimList\n";

        for (int i = 0; i < dimList.size(); i++){
            dimList.get(i).printStructure(k+2);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class FuncDeclNode extends ASTNode {
    String visibility;  
    IdNode funcName;
    List<VarDeclNode> params;
    TypeNode returnType;

    public FuncDeclNode(String visibility, IdNode funcName, List<VarDeclNode> params, TypeNode returnType) {
        this.visibility = visibility;
        this.funcName = funcName;
        this.params = params;
        this.returnType = returnType;
    }

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Function");
        output += "Function\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Visibility");
        output += "Visibility\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Type");
        output += "Type\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ParamList");
        output += "ParamList\n";

        for(int i = 0; i < params.size();i++){
            params.get(i).printStructure(k+2);
        }

    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

// leaf node
class TypeNode extends ASTNode {
    String type;

    public TypeNode(String type) {
        this.type = type;
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }  
}

// leaf node
class IdNode extends ASTNode {
    String name;

    public IdNode(String name) {
        this.name = name;
    }

    @Override
    public void printStructure(int k) {
        for (int i = 0; i <k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class VarDeclNode extends ASTNode {
    boolean local;
    TypeNode type;
    IdNode id;
    List<DimNode> dimList; // For arrays

    public VarDeclNode(TypeNode type, IdNode id, List<DimNode> dimList) {
        this.type = type;
        this.id = id;
        this.dimList = dimList;
    }

    public void printStructure(int k){

        for (int i = 0; i <= k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("VarDecl");
        output += "VarDecl\n";

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Type");
        output += "Type\n";

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";

        for (int i = 0; i <= k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("DimList");
        output += "DimList\n";

        for ( int i = 0; i < dimList.size() ; i++){
            dimList.get(i).printStructure(k+2);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class DimNode extends ASTNode {

    String dimensions;

    public DimNode(){
        this.dimensions = "";
    }

    public DimNode(String dimensions) {
        this.dimensions = dimensions;
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Dim");
        output += "Dim\n";
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }   
}

// modify the statment block node
// add back the localVariables list
class StatBlockNode extends ASTNode {
    List<VarDeclNode> localVariables;
    List<ASTNode> statements;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        for (int i = 0; i < statements.size(); i++){

            /*
            if (statements.get(i).getClass() == WhileStatNode.class){
                WhileStatNode whileStatNode = (WhileStatNode) statements.get(i);
                whileStatNode.codeGenerate(0,functionTable, place);
            }
            else if (statements.get(i).getClass() == IfStatNode.class){
                IfStatNode ifStatNode = (IfStatNode) statements.get(i);
                ifStatNode.codeGenerate(0,functionTable, place);
            }
            else{
            */
                statements.get(i).codeGenerate(regNum, functionTable, place);
            //}
        }
    }

    public StatBlockNode(List<VarDeclNode> localVariables, List<ASTNode> statements) {
        this.localVariables = localVariables;
        this.statements = statements;
    }

    public void printStructure(int k){
        for ( int i = 0; i < localVariables.size() ; i++){
            localVariables.get(i).printStructure(k+1);
        }
        /*
        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
        }
        System.out.println("AssignStat");
        */
        
        for ( int i = 0; i < statements.size() ; i++){
            statements.get(i).printStructure(k+1);
        }
    }

    public void visit(FunctionTable table){
        for (int i = 0; i < localVariables.size(); i++){
            
            VarRecord varRecord = new VarRecord();
            varRecord.ID = localVariables.get(i).id.name;
            varRecord.dataOrParam = "local";
            varRecord.type = localVariables.get(i).type.type;

            for (int j = 0; j < localVariables.get(i).dimList.size(); j++){
                varRecord.dimList.add(localVariables.get(i).dimList.get(j).dimensions);
            }

            table.VarList.add(varRecord);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    
    public void returnBlockInclude(FunctionTable functionTable){

        if(functionTable.getFuncRecord().getReturnType().equals("void")){
            for (int i = 0; i < statements.size(); i++){
                if (statements.get(i).getClass() == ReturnStatNode.class){
                    
                    GlobalTable.error += "Semantic error 10.3: no return block required for function " 
                    + functionTable.ID;

                    if (functionTable.parentTable != null && functionTable.parentTable.getClass() == ClassTable.class){
                        ClassTable classTable = (ClassTable) functionTable.parentTable;
                        GlobalTable.error += "::" + classTable.className + "\n";
                    }
                    else{
                        GlobalTable.error += "\n";
                    }
                }
            }
        }
        /*
        else{
            boolean returnFound = false;
            for (int i = 0; i < statements.size(); i++){
                if (statements.get(i).getClass() == ReturnStatNode.class){
                    returnFound = true;
                    break;
                }
            }
            if (returnFound == false){
                GlobalTable.error += "Semantic error 10.3: return block is not found for function " 
                    + functionTable.ID + "\n";
            }
        }
        */
    }

    public void check(FunctionTable functionTable){

        returnBlockInclude(functionTable);

        // from the statment function, there will be 
        //  1. if   2.while   3.read   4.write   5. return  6.Dot (assign and function call)
        for (int i = 0 ; i < statements.size() ; i++){
            //statements.get(i).check(table);
            // if statement
            if (statements.get(i).getClass() == IfStatNode.class){
                IfStatNode ifStatNode = (IfStatNode) statements.get(i);
                ifStatNode.check(functionTable);
            }
            // while statement
            else if (statements.get(i).getClass() == WhileStatNode.class){
                WhileStatNode whileStatNode = (WhileStatNode) statements.get(i);
                whileStatNode.check(functionTable);
            }
            // read statement
            else if (statements.get(i).getClass() == ReadStatNode.class){
                ReadStatNode readStatNode = (ReadStatNode) statements.get(i);
                readStatNode.check(functionTable);
            }
            // write statement
            else if (statements.get(i).getClass() == WriteStatNode.class){
                WriteStatNode writeStatNode = (WriteStatNode) statements.get(i);
                writeStatNode.check(functionTable);
            }
            // Dot Node
            //  10.2 Assignment Statement
            //  -- I will start with single assignment statement
            else if (statements.get(i).getClass() == DotNode.class){
                
                DotNode dotNode = (DotNode) statements.get(i);
                dotNode.check("AssignFunc",functionTable);
            }

            //  10.3 return statement   
            //  if void, then any other return type would be reported as error
            //  but if missing return type, this should be included in the outside
            
            else if (statements.get(i).getClass() == ReturnStatNode.class){
                ReturnStatNode returnStatNode = (ReturnStatNode) statements.get(i);
                returnStatNode.check("return",functionTable);
            }


            // DotNode check: including the AssignStatCheck and function call check
            // under the statment block AssignFunctionFirst function part
        }
    }
    
}

class IfStatNode extends ASTNode {
    RelExprNode condition;      // Condition (e.g., x > 0)
    StatBlockNode trueBody;   // Statements inside "if"
    StatBlockNode elseBody; // Statements inside "else" (nullable)

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        place.append("\n");//\tif_r").append(regNum).append("\n");
        condition.codeGenerate(regNum + 1, functionTable, place);
        String elseLabel = "else_r" + regNum;
        String endLabel = "end_if_r" + regNum;
        place.append("\n\tbz r").append(regNum + 3).append(", ").append(elseLabel).append("\n\n");

        if (trueBody != null){
            
            for(int i = 0; i < trueBody.statements.size(); i++){
                trueBody.statements.get(i).codeGenerate(regNum, functionTable, place);
            }
            place.append("\tj ").append(endLabel).append("\n");
        }
        place.append("\t").append(elseLabel).append("\n");
        if (elseBody.statements.size() > 0){
            
            for (int i = 0; i < trueBody.statements.size(); i++){
                elseBody.statements.get(i).codeGenerate(regNum, functionTable, place);
            }
            place.append("\tj ").append(endLabel).append("\n");
        }

        place.append("\t").append(endLabel).append("\n");
    }

    public IfStatNode(RelExprNode condition, StatBlockNode trueBody, StatBlockNode elseBody) {
        this.condition = condition;
        this.trueBody = trueBody;
        this.elseBody = elseBody;
    }

    public void check(FunctionTable functionTable){
        condition.check("type",functionTable);
        trueBody.check(functionTable);
        elseBody.check(functionTable);
    }

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("IfStatment");
        output += "IfStatment\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Condition");
        output += "Condition\n";

        if (condition!=null){
            condition.printStructure(k+1);
        }

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("TrueStat");
        output += "TrueStat\n";

        if (trueBody!=null){
            trueBody.printStructure(k+1);
        }
        
        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ElseStat");
        output += "ElseStat\n";

        if (elseBody!=null){
            elseBody.printStructure(k+1);
        }


    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class ExprNode extends ASTNode{

    List<RelExprNode> exprList;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        for (int i = 0; i < exprList.size(); i++){
            exprList.get(i).codeGenerate(regNum, functionTable, place);
        }
    }

    public String getType(FunctionTable functionTable){
        if (exprList.size() == 1){
            return exprList.get(0).getType(functionTable);
        }
        else{
            return null;
        }
    }

    public String getValue(int index){
        RelExprNode relExprNode = exprList.get(index);
        return relExprNode.getValue();
    }

    public void check(String checkContent, FunctionTable functionTable){

        for (int i = 0; i < exprList.size(); i++){
            RelExprNode relExprNode = exprList.get(i);
            relExprNode.check(checkContent,functionTable);
        }
    }

    public ExprNode (List<RelExprNode> exprList1){

        exprList = exprList1;

    }

    public void printStructure(int k){
        for (int i = 0; i <exprList.size(); i++){
            exprList.get(i).printStructure(k);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class RelOpNode extends ASTNode{

    String operator;

    public RelOpNode (String operator){
        this.operator = operator;
    }
    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("RelOp");
        output += "RelOp\n";
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class RelExprNode extends ASTNode {
    
    ArithExprNode left;   // Left operand
    List<RightRel> right;  // Right operand

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        // i need first get the left, then get right 
        // the problem is should i only write local or i need also consider the param
        // here, theoritically several arithmetic expression can compare together
        // but to simplify, i only consider one-to-one compare

        /* 
        String leftValue = left.getValue();
        int offset = functionTable.getOffset(leftValue);
        int scopeSize = functionTable.scopeSize;
        String type = functionTable.getDataOrParam(leftValue);

        if (type.equals("local")){
            place.append("\tlw r").append(regNum).append(", ").append(offset - scopeSize).append("(r14)\n");
        }
        else if (type.equals("param")){
            place.append("\tlw r").append(regNum).append(", ").append(offset).append("(r14)\n");
        }
        */
        left.codeGenerate(regNum, functionTable, place);
        // not finished yet, possible to be 


        for (int i = 0; i < right.size(); i++){
            // not necessary to pass the lead, i can just make it here
            right.get(i).codeGenerate(regNum + i,functionTable, place);;
            // okay first a - b?
            // possible int - int?
            // maybe a - b ?
            // maybe pass the lead
            // maybe i could also add one more argument in the method
            //  -- could be as the target Node is known, but need to be careful
            //  -- i could also overload the method if required later, so it would be save
        }

    }

    public String getValue(){
        return left.getValue();
    }

    public String getType(FunctionTable functionTable){
        if (left == null){
            return null;
        }
        else{
            return left.getType(functionTable);
        }
    }

    public void check(String checkContent, FunctionTable functionTable){

        if(checkContent.equals("type")){
            left.check(checkContent, functionTable);
            String leftType = left.getType(functionTable);

            for(int i = 0; i <right.size(); i++){
                right.get(i).right.check("type",functionTable);
                String rightType = right.get(i).right.getType(functionTable);
                if (leftType!=rightType){
                    GlobalTable.error += "Semantic error 10.1: Type error in expression in function" + functionTable.ID + "\n"; 
                    return;
                }
            }

        }

        if (checkContent.equals("return")){
            String returnType = left.getType(functionTable);
            if( returnType != functionTable.getFuncRecord().getReturnType()){
                GlobalTable.error += "Semantic error 10.3: Type error in return statement, the function " +
                functionTable.ID + " requires " + functionTable.getFuncRecord().getReturnType() 
                + " but the return type shows " + returnType + " \n";
                return;
            }
        }


        if (left != null){
            left.check(checkContent, functionTable);
        }
        else{
            System.out.println("Relation Expression Left is null");
        }


    }

    public RelExprNode(ArithExprNode left, List<RightRel> right) {
   
        this.left = left;
        this.right = right;
    }

    public void printStructure(int k){
 
        if ( left != null ){

            left.printStructure(k);   
        }

        for (int i = 0; i < right.size() ; i++){
            right.get(i).printStructure(k);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class RightRel extends ASTNode{
    RelOpNode operator; 
    ArithExprNode right;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){

        if (operator == null){
            return;
        }

        right.codeGenerate(regNum + 1,functionTable, place);
        
        // gt > ==> cgt
        if (operator.operator.equals("gt")){
            place.append("\tcgt r").append(regNum + 2).append(", r").append(regNum)
                 .append(", r").append(regNum + 1).append("\n");
        }
        // geq >=
        else if(operator.operator.equals("geq")){
            place.append("\tcge r").append(regNum + 2).append(", r").append(regNum)
                 .append(", r").append(regNum + 1).append("\n");
        }
        // lt <
        else if (operator.operator.equals("lt")){
            place.append("\tclt r").append(regNum + 2).append(", r").append(regNum)
                 .append(", r").append(regNum + 1).append("\n");
        }
        // leq <=
        else if (operator.operator.equals("leq")){
            place.append("\tcle r").append(regNum + 2).append(", r").append(regNum)
                 .append(", r").append(regNum + 1).append("\n");
        }
        // eq ==
        else if (operator.operator.equals("eq")){
            place.append("\tceq r").append(regNum + 2).append(", r").append(regNum)
                 .append(", r").append(regNum + 1).append("\n");
        }
        // noteq !=
        else if (operator.operator.equals("noteq")){
            place.append("\tcne r").append(regNum + 2).append(", r").append(regNum)
                 .append(", r").append(regNum + 1).append("\n");
        }

    }

    public RightRel (RelOpNode operator, ArithExprNode right){
        this.operator = operator;
        this.right = right;
    }

    public void printStructure(int k) {
        if (operator != null){
            operator.printStructure(k+1);
            right.printStructure(k+1);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class ArithExprNode extends ASTNode{

    FactorNode left;
    List<RightArith> right;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        left.codeGenerate(regNum, functionTable, place); // left code be a * b, so.
        for (int i = 0; i < right.size(); i++){
            right.get(i).codeGenerate(regNum, functionTable, place);
        }
    }

    // get result could be int or float
    public int getIntResult(){
        int result = left.getIntResult();
        for (int i = 0; i < right.size(); i++){
            result = right.get(i).getIntResult(result);
        }
        return result;
    }

    /*
    public float getFloatResult(){
        float leftResult = left.getFloatResult();
        return right.getFloatResult(leftResult);
    }
    */

    public String getType(FunctionTable functionTable){
        return left.getType(functionTable);
    }

    public String getValue(){
        return left.getValue();
    }

    public void check(String checkContent, FunctionTable functionTable){

        if(checkContent.equals("type")){
            String leftType = left.getType(functionTable);

            for (int i = 0; i < right.size(); i++){
                
                if(right.get(i).operator != null){
                    String rightType = right.get(i).right.getType(functionTable);
                    if (!leftType.equals(rightType)){
                        GlobalTable.error += "Semantic error 10.1: Type error in expression in function " + functionTable.ID + "\n";
                        return;
                    }
                }
            }
        }

        if (left != null){
            left.check(checkContent, functionTable);
        }
        else{
            System.out.println("Left of Arithmatic Expression is null.");
        }
    }

    public ArithExprNode (FactorNode left, List<RightArith> right){
        this.left = left;
        this.right = right;
    }

    public void printStructure(int k){

        // big issue here!
        if (left != null){
            
            left.printStructure(k);
        }
        for (int i = 0; i < right.size() ; i++){
            right.get(i).printStructure(k);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class RightArith extends ASTNode{
    ArithOpNode operator;
    FactorNode right;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){

        if (operator == null){
            return;
        }

        right.codeGenerate(regNum+1, functionTable, place);
        if (operator.operator.equals("plus")){
            place.append("\tadd r").append(regNum).append(", r").append(regNum)
            .append(", r").append(regNum + 1).append("\n");
        }
        else if (operator.operator.equals("minus")){
            place.append("\tsub r").append(regNum).append(", r").append(regNum)
            .append(", r").append(regNum + 1).append("\n");
        }

    }

    public int getIntResult(int operand){

        if (operator == null){
            return operand;
        }
        else if (operator.operator.equals("plus")){
            return operand + right.getIntResult();
        }
        else if (operator.operator.equals("mius")){
            return operand - right.getIntResult();
        }
        else{
            return -7;
        }
    }

    public RightArith (ArithOpNode operator, FactorNode right){
        this.operator = operator;
        this.right = right;
    }

    public void printStructure(int k) {
        if (operator != null){
            operator.printStructure(k);
            right.printStructure(k+1);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class FactorNode extends ASTNode{

    ASTNode left;
    List<RightFactor> right;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        String leftValue = getValue();

        if (left.getClass() == IntNumNode.class || left.getClass() == FloatNumNode.class){
            //place.append("\tloadi r").append(regNum).append(", ").append(leftValue).append("\n");
            place.append("\taddi r").append(regNum).append(", r0, ").append(leftValue).append("\n");
        }
        else if (left.getClass() == UnaryExprNode.class){
            ((UnaryExprNode) left).codeGenerate(regNum, functionTable, place);
        }
        else if (left.getClass() == DotNode.class){ // in here, it is also possible to have hardelement as left of dotNode
            int offset = functionTable.getOffset(leftValue);
            int scopeSize = functionTable.scopeSize;
            String type = functionTable.getDataOrParam(leftValue);
            int offsetModificationFactor = functionTable.getParamSize() - 4;
            if(((DotNode)left).left.getClass() == IdNode.class){
                //if (type.equals("local")){
                if (functionTable.ID.equals("main")){
                    ASTNode node = ((DotNode)left).right;
                    if(node == null || node.getClass() != DotNode.class){
                        place.append("\taddi r").append(regNum).append(", r0, ").append(((IdNode)(((DotNode)left).left)).name).append("\n");
                        place.append("\tlw r").append(regNum + 1).append(", 0(r").append(regNum).append(")\n");
                        place.append("\tadd r").append(regNum).append(", r0, r").append(regNum + 1).append("\n");
                    }
                    else if (node.getClass() == DotNode.class){
                        
                        DotNode dotNode = (DotNode) node; // this.left is round element
                        GlobalTable globalTable = (GlobalTable) functionTable.parentTable; // main's parent must be GlobalTable
                        String instanceId = ((IdNode) (((DotNode)left).left)).name; //f1
                        String classId = functionTable.getTypeOfVariable(instanceId); // Linear
                        ClassTable classTable = globalTable.getClassRecord(classId).classTable; // Linear Class Table
                        //place.append("\tsubi r14, r14, ").append(classTable.scopeSize).append("\n");
                        RoundElement round = (RoundElement) dotNode.left; // the round element
                        
                        // here I need to first pass self, then pass the variables in order
                        String memberFuncName = round.id.name; // evaluate
                        FunctionTable memberFuncTable = classTable.getFunctionRecord(memberFuncName).functionTable; // evaluate's function table       
                        
                        // first step, pass self
                        place.append("\n");
                        place.append("\taddi r").append(regNum).append(", r0, ").append(instanceId).append("\n");
                        place.append("\tsw -4(r14), r").append(regNum).append("\n");
                        place.append("\tsubi r14, r14, 4\n");
                        
                        // I can't pass this one, as it miss the anchor of the class ID, what if i pass the class ID?
                        // round.codeGenerate(regNum + 1, functionTable, place); // this is not working as the expr the functionable is not main anymore
                        // first, write argument
                        int offsetModifier = memberFuncTable.getFirstParamSize();
                        ArrayList<String> paramList = memberFuncTable.getParamNameList();

                        for (int i = 0; i < round.expr.exprList.size(); i ++){
                            round.expr.exprList.get(i).codeGenerate(regNum, functionTable, place);
                            // push the thing expr into the stack
                            int stackOffset = - offsetModifier - memberFuncTable.getOffset(paramList.get(i));
                            place.append("\tsw ").append(stackOffset).append("(r14), r").append(regNum).append("\n");
                        }
                        
                        // second, assign stack space
                        place.append("\tsubi r14, r14, ").append(memberFuncTable.getParamSize()).append("\n");

                        // third, jump
                        String compositeMemberFuncName = classId + "_" + memberFuncName;
                        place.append("\tjl r15, ").append(compositeMemberFuncName).append("\n");

                        // fourth, get back the stack space
                        place.append("\taddi r14, r14, ").append(memberFuncTable.getParamSize()).append("\n");

                        place.append("\taddi r14, r14, 4\n");
                        place.append("\tadd r").append(regNum).append(", r0, r13\n");
                        //dotNode.left.codeGenerate(regNum, memberFuncTable, place);
                        //place.append("\taddi r14, r14, ").append(classTable.scopeSize).append("\n");
                    }
                }
                else{
                    if (offset == -1000 && functionTable.parentTable.getClass() != GlobalTable.class){

                        ClassTable classTable = (ClassTable) functionTable.parentTable;
                        String classId = classTable.className;
                        String funcId = functionTable.ID;
                        String instanceCheck = classId + "_" + funcId;

                        int paramSize = functionTable.getParamSize();
                        place.append("\tlw r").append(regNum).append(", ").append(paramSize).append("(r14)\n");
                        // load the pointer
                        int attributeOffset = classTable.getOffset(leftValue);
                        place.append("\tlw r").append(regNum + 1).append(", 0(r").append(regNum).append(")\n");
                        place.append("\tlw r").append(regNum + 2).append(", ").append(attributeOffset).append("(r").append(regNum + 1).append(")\n");
                        place.append("\tadd r").append(regNum).append(", r0, r").append(regNum + 2).append("\n");
                    }
                    else {
                        place.append("\tlw r").append(regNum).append(", ").append(offsetModificationFactor - offset)
                         .append("(r14)\n");
                    }   
                }
                //}
                //else if (type.equals("param")){
                //    place.append("\tlw r").append(regNum).append(", ").append(offset)
                //    .append("(r14)\n");
                //}
            }
            // in here, it is also possible to have hardelement as left of dotNode
            // in this case, i will need to recalculate the offset
            else if (((DotNode)left).left.getClass() == HardElement.class){
                HardElement hardLeft = (HardElement)((DotNode)left).left;
                // only support 1 array size
                // even if the it's local, it doesn't really matter, as they also increse the offset from -28 to -20
                hardLeft.codeGenerate(regNum, functionTable, place);
                /*
                hardLeft.arguments.get(0).codeGenerate(regNum+1, functionTable, place);
                place.append("\tmuli r").append(regNum + 1).append(", r").append(regNum + 1)
                     .append(", 4\n");
                place.append("\tadd r").append(regNum).append(", r").append(regNum).append(", r")
                     .append(regNum + 1).append("\n");
                */
            } 
        }
        
        for (int i = 0; i < right.size(); i++){
            right.get(i).codeGenerate(regNum, functionTable, place);
        }
        
    }

    public int getIntResult(){
        int leftValue = -11;
        if (left.getClass() == IntNumNode.class){
            leftValue = ((IntNumNode)left).value;
        }
        int result = leftValue;
        for (int i = 0; i < right.size(); i++){
            result = right.get(i).getIntResult(result);
        }
        return result;
    }

    public String getValue(){
        if (left == null){
            return null;
        }
        else if (left.getClass() == IntNumNode.class){
            IntNumNode intNumNode = (IntNumNode) left;
            return String.valueOf(intNumNode.value);
        }
        else if(left.getClass() == FloatNumNode.class){
            FloatNumNode floatNumNode = (FloatNumNode) left;
            return String.valueOf(floatNumNode.value);
        }
        else if(left.getClass() == IdNode.class){
            IdNode idNode = (IdNode) left;
            return idNode.name;
        }
        else if (left.getClass() == DotNode.class){

            DotNode leftDot = (DotNode) left;

            if (leftDot.left.getClass() == IdNode.class){
                IdNode idNode = (IdNode)((DotNode) left).left;
                return idNode.name;
            }
            else if (leftDot.left.getClass() == HardElement.class){
                HardElement leftHard = (HardElement) leftDot.left;
                return leftHard.functionName.name;
            }
            else {
                return null;
            }
            
        }
        else{
            // factor's left could also be 
            // dotNode -- done, need check
            // arithExprNode
            // not factor node
            // unary expression node -- what is this?
            return null;
        }
    }

    public String getType(FunctionTable functionTable){
        if (left == null){
            return null;
        }
        else if (left.getClass() == IntNumNode.class){
            return "int";
        }
        else if(left.getClass() == FloatNumNode.class){
            return "float";
        }
        else if(left.getClass() == IdNode.class){
            return ((IdNode)left).name;
        }
        else if (left.getClass() == DotNode.class){
            return ((DotNode) left).getType(functionTable);
        }
        else{
            return null;
        }
    }

    public void check(String checkContent, FunctionTable functionTable){

        // from the Parser Class, there could be a few options for the left part of factor node
        if (checkContent.equals("return")){
            returnCheck(functionTable);
        }
        
    }

    public void returnCheck(FunctionTable functionTable){
        //  intnum
        if (left.getClass() == IntNumNode.class){
            if (!functionTable.getFuncRecord().getReturnType().equals("int")){
                GlobalTable.error += "Semantic error 10.3: Type error in return statement for function " + functionTable.ID;
                if (functionTable.parentTable.getClass() == ClassTable.class){
                    GlobalTable.error += "::" + ((ClassTable)functionTable.parentTable).className + "\n";
                }
                else{
                    GlobalTable.error += "\n";
                }
            }
        }
        //  floatNum
        else if (left.getClass() == FloatNumNode.class){
            if (!functionTable.getFuncRecord().getReturnType().equals("float")){
                GlobalTable.error += "Semantic error 10.3: Type error in return statement for function " + functionTable.ID;
                if (functionTable.parentTable.getClass() == ClassTable.class){
                    GlobalTable.error += "::" + ((ClassTable)functionTable.parentTable).className + "\n";
                }
                else{
                    GlobalTable.error += "\n";
                }
            }
        }
        // arithNode ???
        else if (left.getClass() == ArithExprNode.class){
            ArithExprNode arithExprNode = (ArithExprNode) left;
            arithExprNode.check("return", functionTable);
        }
        // dotNode ???
        else if(left.getClass() == DotNode.class){
            DotNode dotNode = (DotNode) left;
            dotNode.check("return", functionTable);
        }
        

        
    }

    public FactorNode (ASTNode left, List<RightFactor> right){
        this.left = left;
        this.right = right;
    }

    public void printStructure(int k){

        if (left != null){

            left.printStructure(k);
        }
        
        for (int i = 0; i < right.size() ; i++){
            right.get(i).printStructure(k);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class RightFactor extends ASTNode{
    MultOpNode operator;
    ASTNode rightElement;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){

        if (operator == null){
            return;
        }

        if (rightElement.getClass() == IntNumNode.class || rightElement.getClass() == FloatNumNode.class){
            if (operator.operator.equals("mult")){
                place.append("\tmuli r").append(regNum).append(", r").append(regNum).append(", ").
                append(((IntNumNode)rightElement).value).append("\n");
            }
            else if (operator.operator.equals("div"))
            {
                place.append("\tdivi r").append(regNum).append(", r").append(regNum).append(", ").
                append(((IntNumNode)rightElement).value).append("\n");
            }
        }
        else if (rightElement.getClass() == DotNode.class){
            IdNode varIdNode = (IdNode) ((DotNode)rightElement).left;
            String varID = varIdNode.name;
            int offset = functionTable.getOffset(varID);
            int scopeSize = functionTable.scopeSize;
            String type = functionTable.getDataOrParam(varID);
            if (type.equals("local")){
                place.append("\tlw r").append(regNum+1).append(", ").append(offset - scopeSize)
                .append("(r14)\n");
            }
            else if (type.equals("param")){
                place.append("\tlw r").append(regNum+1).append(", ").append(offset)
                .append("(r14)\n");
            }
            if (operator.operator.equals("mult")){
                place.append("\tmul r").append(regNum).append(", r").append(regNum)
                .append(", r").append(regNum + 1).append("\n");
            }
            else if (operator.operator.equals("div")){
                place.append("\tdiv r").append(regNum).append(", r").append(regNum)
                .append(", r").append(regNum + 1).append("\n");
            }
        }
        
    }

    public int getIntResult(int operand){
        if (rightElement == null){
            return operand;
        }
        else if (rightElement.getClass() != IntNumNode.class){
            return -7;
        }
        else{
            if (operator.operator.equals("mult")){
                return operand * ((IntNumNode)rightElement).value;
            }
            else if (operator.operator.equals("div")){
                return operand / ((IntNumNode)rightElement).value;
            }
            else{
                return -7;
            }
        }
    }

    public RightFactor (MultOpNode operator, ASTNode rightElement){
        this.operator = operator;
        this.rightElement = rightElement;
    }

    public void printStructure(int k) {
        if (operator != null){
            operator.printStructure(k);
            rightElement.printStructure(k+1);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class ArithOpNode extends ASTNode{
    String operator;

    public ArithOpNode (String operator){
        this.operator = operator;
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("AddOp");
        output += "AddOp\n";
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class NotExprNode extends ASTNode {

    FactorNode factor; // The negated expression

    public NotExprNode(FactorNode factor) {
        this.factor = factor;
    }
    

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("NotStat");
        output += "NotStat\n";

        if (factor != null){
            factor.printStructure(k+1);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    
}

class UnaryExprNode extends ASTNode {

    String operator; // "+" or "-"

    ASTNode factor;  // The actual factor being modified

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){        
        if (factor.getClass() == FloatNumNode.class){
            FloatNumNode floatNum = (FloatNumNode) factor;
            float floatValue = floatNum.value;
            if (operator.equals("minus")){
                place.append("\tsubi r").append(regNum).append(", r0, ").append(floatValue).append("\n");
            }
            else{
                place.append("\taddi r").append(regNum).append(", r0, ").append(floatValue).append("\n");
            }
        }
        else if (factor.getClass() == IntNumNode.class){
            IntNumNode intNum = (IntNumNode) factor;
            int intValue = intNum.value;
            if (operator.equals("minus")){
                place.append("\tsubi r").append(regNum).append(", r0, ").append(intValue).append("\n");
            }
            else{
                place.append("\taddi r").append(regNum).append(", r0, ").append(intValue).append("\n");
            }
        }
    }

    public UnaryExprNode(String operator, FactorNode factor) {
        this.operator = operator;
        this.factor = factor;
    }

    public void printStructure (int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("SignStat");
        output += "SignStat\n";

        if (factor != null){
            factor.printStructure(k+1);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    
}

class DotNode extends ASTNode{
    String attribute;
    ASTNode left;
    ASTNode right;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        // seems like I should start with attribute content to see whether its assign or funcCall?
        // mainly assign, but does it has to be the 

        if (attribute.equals("AssignStat")){

            // the tope is assign do i need to reorginize the node?
            // first one is  id := int / float;
            if (left.getClass() == IdNode.class){
                int offset = functionTable.getOffset(((IdNode)left).name);
                int scopeSize = functionTable.scopeSize;
                int offsetModificationFactor = functionTable.getParamNum() * 4 - 4;
                /*
                if (right.getClass() == IntNumNode.class){
                    //place.append("\tloadi r").append(regNum+1).append(", ").append(((IntNumNode)right).value).append("\n");
                    place.append("\taddi r").append(regNum+1).append(", r0, ").append(((IntNumNode)right).value).append("\n");
                    // i need to find the offset of the id and load into it
                    //  which means the table is still required
                    // in pure idNode, the [] is not required
                    place.append("\tsw ").append(offsetModificationFactor - offset).append("(r14), r").append(regNum+1).append("\n");
                }
                else if (right.getClass() == FloatNumNode.class){
                    //place.append("\tloadi r").append(regNum+1).append(", ").append(((FloatNumNode)right).value).append("\n");
                    place.append("\taddi r").append(regNum+1).append(", r0, ").append(((FloatNumNode)right).value).append("\n");
                    place.append("\tsw ").append(offsetModificationFactor - offset).append("(r14), r").append(regNum+1).append("\n");
                }   // below is for local := param
                else 
                */
                if (right.getClass() == ExprNode.class){
                    // first, i need to find the offset for the param
                    //  before, i need to find the param id
                    //  there are 2 options, another one is int/float
                    ExprNode rightNode = (ExprNode) right;
                    String param = rightNode.getValue(0);

                    FactorNode factorNode = rightNode.exprList.get(0).left.left;
                    // f1 := f1.build(2, 3.5)
                    // this condition is not very tight
                    if (factorNode.left.getClass() == DotNode.class && ((DotNode)factorNode.left).right != null){

                        String instanceName = ((IdNode)((DotNode) factorNode.left).left).name; // f1
                        DotNode right = (DotNode) ((DotNode) factorNode.left).right; // factor node -- right -- dot node
                        RoundElement rightRound = (RoundElement) (right.left); // build (2, 3)
                        String functionName = rightRound.id.name; // build
                        String classId = functionTable.getTypeOfVariable(instanceName); // Linear
                        String memberFunc = classId + "_" + functionName; // Linear_build -- this is the function i need to call
                        GlobalTable globalTable = (GlobalTable) (functionTable.parentTable); 
                        // i need to pass the arguments over
                        ClassTable classTable = globalTable.getClassRecord(classId).classTable;
                        // scopeSize in classTable
                        // pass f1 and pass arguments
                        //place.append("\tsubi r14, r14, ").append(classTable.scopeSize + 4).append("\n"); // this is not required
                        // i need to pass self first
                        place.append("\n");
                        place.append("\taddi r").append(regNum + 1).append(", r0, ").append(instanceName).append("\n");
                        place.append("\tsw -4(r14), r").append(regNum + 1).append("\n");
                        place.append("\tsubi r14, r14, 4\n");
                        FunctionTable invokedFunctionTable = classTable.getFunctionRecord(functionName).functionTable;
                        rightRound.codeGenerate(regNum + 1, invokedFunctionTable, place);
                        /* 
                        // which one may contains the paramsize                        
                        place.append("\tsubi r14, r14, ").append(invokedFunctionTable.scopeSize).append("\n");
                        //rightRound.expr.codeGenerate(regNum + 1, functionTable, place);
                        for(int i = 0 ; i < rightRound.expr.exprList.size(); i++){

                            rightRound.expr.exprList.get(i).codeGenerate(regNum + 1, invokedFunctionTable, place);

                            int modifier = invokedFunctionTable.getParamSize() - invokedFunctionTable.getLastParamSize();
                            //System.out.println(modifier);
                            ArrayList<String> paramList = invokedFunctionTable.getParamNameList();
                            //System.out.println(paramList.get(i));
                            int innerOffset = invokedFunctionTable.getOffset(paramList.get(i));

                            place.append("\tsw ").append(modifier - innerOffset).append("(r14), r").append(regNum + 1).append("\n");
                        }
                        place.append("\tjl r15, ").append(memberFunc).append("\n");
                        place.append("\taddi r14, r14, ").append(invokedFunctionTable.scopeSize + 4).append("\n");
                        */
                        
                        // place.append("\taddi r14, r14, ").append(classTable.scopeSize + 4).append("\n"); // this is not required
                        place.append("\taddi r14, r14, ").append(4).append("\n");
                        place.append("\tadd r").append(regNum + 1).append(", r0, r13\n");
                        // how to deal with return here? although this one does not required
                        //System.out.println("Simon check");
                        //System.out.println(place);
                        //System.exit(0);
                    }
                    else{
                        rightNode.exprList.get(0).codeGenerate(regNum+1, functionTable, place);

                        //  after I need to find the local variable             
                    }  
                    if (functionTable.ID.equals("main")){
                        place.append("\taddi r").append(regNum + 2).append(", r0, ").append(((IdNode)left).name).append("\n");
                        place.append("\tsw 0(r").append(regNum + 2).append("), r").append(regNum + 1).append("\n");
                    }
                    else{
                        place.append("\tsw ").append(offsetModificationFactor - offset).append("(r14), r").append(regNum + 1).append("\n");
                    }                                       
                }
            }

            if (left.getClass() == HardElement.class){
                HardElement hardLeft = (HardElement)left;
                int initialOffset = functionTable.getOffset(hardLeft.functionName.name);
                int complementOffset = hardLeft.complementOffset();
                int offset = initialOffset + complementOffset;

                // it seems the offset for array is from the -28 to 0 for index from 0 to the last
                int size = functionTable.getSize(hardLeft.functionName.name);
                
                // it seems this if brach will never be reached as the right must be expr node
                if (right.getClass() == IntNumNode.class || right.getClass() == FloatNumNode.class){
                    // i need to find the offset of the id and load into it
                    //  which means the table is still required
                    // in pure idNode, the [] is not required
                    //place.append("\tloadi r").append(regNum+1).append(", ").append(((IntNumNode)right).value).append("\n");
                    place.append("\taddi r").append(regNum+1).append(", r0, r").append(((IntNumNode)right).value).append("\n");
                    hardLeft.codeGenerate(regNum+1, functionTable, place); // need test here. 
                    if (functionTable.ID.equals("main")){
                        place.append("\tsw 0").append("(r").append(regNum+1).append("), r").append(regNum).append("\n");
                    }
                    else{
                        place.append("\tsw ").append(offset-size).append("(r14), r").append(regNum+1).append("\n");
                    }
                    
                }/*
                else if (right.getClass() == FloatNumNode.class){
                    place.append("\tloadi r").append(regNum+1).append(", ").append(((FloatNumNode)right).value).append("\n");
                    place.append("\tsw ").append(offset-size).append("(r14), r").append(regNum+1).append("\n");
                }*/
                else if (right.getClass() == ExprNode.class){
                    ExprNode rightPart = (ExprNode)right;
                    int value = rightPart.exprList.get(0).left.getIntResult();
                    //(ArithExprNode) i did not consider if it's possible to be relation expression?
                    // it seems like it's possible, but i didn't set them up
                    // below is the old version, which is not considering the arithematic expression
                    //place.append("\tloadi r").append(regNum+1).append(", ").append(value).append("\n");
                    //place.append("\tsw ").append(offset-size).append("(r14), r").append(regNum+1).append("\n");
                    rightPart.codeGenerate(regNum+1, functionTable, place); // should be the expr node is not setup properly
                    hardLeft.codeGenerate(regNum+2, functionTable, place);
                    place.append("\tsw 0(r").append(regNum + 4).append(")").append(", r").append(regNum + 1).append("\n");
                }   
                
            }

            // left could also be id[int] which refers to an array, but here is a hard element node
            
            place.append("\n");
        }
        else{ // from here, it would be not assign, but the problem is not solved yet
            // first would be function call
            // free function call
            if (left.getClass() == RoundElement.class){
                RoundElement leftRound = (RoundElement) left;
                ExprNode exprNode = leftRound.expr;

                place.append("\tsubi r14, r14, ").append(4 * exprNode.exprList.size()).append("\n");

                for (int i = 0; i < exprNode.exprList.size(); i++){
                    ASTNode node = exprNode.exprList.get(i).left.left.left;

                    if (node.getClass() == IntNumNode.class){
                        int value = ((IntNumNode)node).value;
                        //place.append("\tloadi r").append(regNum+i+1).append(", ").append(value).append("\n");
                        place.append("\taddi r").append(regNum+i+1).append(", r0, ").append(value).append("\n");
                    }
                    else if (node.getClass() == DotNode.class){
                        String arrId = ((IdNode)((DotNode) node).left).name;
                        int offset = functionTable.getOffset(arrId);
                        int size = functionTable.getSize(arrId);
                        if (functionTable.ID.equals("main")){
                            //place.append("\taddi r").append(regNum+i+1).append(", r14, ").append(offset + 4 * exprNode.exprList.size()).append("\n");
                            place.append("\taddi r").append(regNum+i+1).append(", r0, ").append(arrId).append("\n");
                        }
                        else{ // not sure if correct?
                            place.append("\taddi r").append(regNum+i+1).append(", r14, ").append(offset - size + exprNode.exprList.size() * 4).append("\n");
                        }
                    } 

                    place.append("\tsw ").append(i*4).append("(r14), r").append(regNum+i+1).append("\n");

                }
                place.append("\tjl r15, ").append(leftRound.id.name).append("\n");
                place.append("\taddi r14, r14, ").append(4 * exprNode.exprList.size()).append("\n\n");
            }
            else if (left.getClass() == IdNode.class){  //new_function.a := A;

                String instanceName = ((IdNode)left).name; //new_function
                String classId = functionTable.getTypeOfVariable(instanceName); // QUADRATIC

                if (right != null && right.getClass() == DotNode.class && ((DotNode)right).left.getClass() == IdNode.class){ // this is assume this if function call
                    
                    DotNode dotNode = (DotNode) right;
                    String attribute = ((IdNode)((DotNode)right).left).name;
                    ExprNode exprNode = (ExprNode) dotNode.right;
                    //FunctionTable memberFunctionTable = null;

                    // the major problem is to find the location of the new_function.a
                    // I could actually assume that this one is new creation?
                    //  I need the global Table first
                    GlobalTable globalTable = null;
                    ClassTable classTable = null;
                    if (functionTable.parentTable != null && functionTable.parentTable.getClass() == ClassTable.class){
                        classTable = (ClassTable) functionTable.parentTable;
                        globalTable = (GlobalTable) classTable.parentTable;
                    }
                    
                    String complexInstance = instanceName + "_" + classId + "_" + functionTable.ID;
                    // so the stack for class is just offset + 4 (which is self)

                    // first, I need to load the one to be assigned first
                    // i also need to override the thing into
                    for(int i = 0; i < exprNode.exprList.size(); i++){
                        exprNode.exprList.get(i).codeGenerate(regNum + 1, functionTable, place);
                        int attributeOffset = classTable.scopeSize - classTable.getOffset(attribute) - 4;
                        place.append("\taddi r").append(regNum + 2).append(", r0, ").append(complexInstance).append("\n");
                        place.append("\tsw ").append(attributeOffset).append("(r").append(regNum + 2).append("), r").append(regNum + 1).append("\n");
                    }

                    /* 
                    if (functionTable.parentTable.getClass() == GlobalTable.class){
                        ClassTable classTable = ((GlobalTable)functionTable.parentTable).getClassRecord(classId).classTable;

                        System.out.println("Simon check");
                        System.out.println(classTable.className);
                        System.exit(0);


                        memberFunctionTable = classTable.getFunctionRecord(classId).functionTable;
                    }
                    dotNode.right.codeGenerate(regNum + 1, functionTable, place);
                    */
                    
                    

                }
                
            }

        }
    }

    public String getType(FunctionTable functionTable){
        if (left.getClass() == IntNumNode.class){
            return "int";
        }
        else if (left.getClass() == FloatNumNode.class){
            return "float";
        }
        else if (left.getClass() == IdNode.class){
            return functionTable.getTypeOfVariable(((IdNode) left).name);
        }
        else if (left.getClass() == RoundElement.class){
            
            if (functionTable.parentTable.getClass() == GlobalTable.class){
                
                GlobalTable globalTable = (GlobalTable) functionTable.parentTable;
                RoundElement roundElement = (RoundElement) left;
                String funcID = roundElement.id.name;

                FuncRecord funcRecord = globalTable.getFunctionRecord(funcID);
                if (funcRecord != null){
                    return funcRecord.getReturnType();
                }
                else{
                    GlobalTable.error += "Semantic error 11.4: Undelared free function " + funcID + " called in function "
                    + functionTable.ID + "\n";
                    return null;
                }
                
            }
            else if (functionTable.parentTable.getClass() == ClassTable.class){

                ClassTable classTable = (ClassTable) functionTable.parentTable;
                RoundElement roundElement = (RoundElement) left;
                String funcID = roundElement.id.name;
                FuncRecord funcRecord = classTable.getFunctionRecord(funcID);

                if (funcRecord != null){
                    return funcRecord.getReturnType();
                }
                else{
                    GlobalTable.error += "Semantic error 11.4: Undelared membered function " + funcID + " called in function "
                    + functionTable.ID + "\n";
                    return null;
                }
            }
            else{
                return null;
            }
        }
        else if (left.getClass() == HardElement.class){
            HardElement hardElement = (HardElement) left;
            String arr = hardElement.functionName.name;

            // search self first
            String type = functionTable.getTypeOfVariable(arr);

            if (type == null && functionTable.parentTable.getClass() == ClassTable.class){
                ClassTable classTable = (ClassTable) functionTable.parentTable;
                type = classTable.getTypeOfVariable(arr);
            }

            if (type == null){
                GlobalTable.error += "Semantic error 11.2: Undeclared data member " + arr + " in function "
                + functionTable.ID + "\n";
                return null;
            }
            else{
                return type;
            }

        }
        else{
            return null;
        }
    }

    public void returnCheck(FunctionTable functionTable){
        if (left.getClass() == IdNode.class && right == null){
            IdNode returntype = (IdNode) left;
            if(!functionTable.getFuncRecord().getReturnType().equals(returntype.name)){
                GlobalTable.error += "Semantic error 10.3: Type error in return statement for function "
                + functionTable.ID;
                if (functionTable.parentTable.getClass() == ClassTable.class){
                    ClassTable classTable = (ClassTable) functionTable.parentTable;
                    GlobalTable.error += "::" + classTable.className + "\n";
                } 
                else{
                    GlobalTable.error += "\n";
                }
            }
        }
    }

    public void assignFuncCheck(FunctionTable functionTable){
        
        // left could be hardelement, round element or idnode
        // attribute could be AssignStat or FunctionCall
        // I could also report the free function could not have self

        // if left is either hard element or id, then it could be assignstat
        // if it's hard elemenet, then I can only check the type of the idnode

        if(left.getClass() == HardElement.class){
            
            HardElement arr = (HardElement) left;

            String varId = arr.functionName.name;
            VarRecord varRecord = functionTable.getVarRecord(varId);

            for (int i = 0; i < arr.arguments.size(); i++){
                String type = ((ArithExprNode) arr.arguments.get(i)).getType(functionTable);
                if (type != "int"){
                    GlobalTable.error += "Semantic error 13.2: Array index is not an integer for function \""
                    + functionTable.ID + "\"\n";
                    break;
                }
                else{ // there is another one which is the wrong number of dimension
                      // another issue is that it may be arr [j] which is a variable
                      // i did not handle this!
                      try{
                        int dim = Integer.parseInt(((ArithExprNode) arr.arguments.get(i)).getValue());
                        String range = null;
                        // i need to first find the variable record
                        if (varRecord != null){
                            range = varRecord.getDimValue(i);
                        }
                        if (range == null){
                            GlobalTable.error += "Semantic error 13.1: Use of array with wrong number of dimensions \""
                            + varId + "\" in the free function \"" + functionTable.ID + "\"\n";
                        }
                        else {
                            int rangCheck = Integer.parseInt(range);
                            if (dim < 0 || dim >= rangCheck){
                                GlobalTable.error += "Semantic error 13.3: Array parameter using wrong number of dimensions \""
                                + varId + "\" in the free function \"" + functionTable.ID + "\"\n";
                            }
                        }
                      }
                      catch(Exception e){

                      }
                    
                }
            }

            if (attribute.equals("AssignStat")){
            
                String leftType = functionTable.getTypeOfVariable(((HardElement) left).functionName.name);

                String rightType = null;
                if (right.getClass() == HardElement.class){
                    rightType = functionTable.getTypeOfVariable(((HardElement) right).functionName.name);
                }
                else if(right.getClass() == IdNode.class){
                    rightType = functionTable.getTypeOfVariable(((IdNode) right).name);
                }
                else if(right.getClass() == IntNumNode.class){
                    rightType = "int";
                }
                else if(right.getClass() == FloatNumNode.class){
                    rightType = "float";
                }
                else if(right.getClass() == ExprNode.class){
                    ExprNode exprNode = (ExprNode) right;
                    exprNode.check("type",functionTable);
                    rightType = exprNode.getType(functionTable);                
                }
    
                if (!leftType.equals(rightType)){
                    GlobalTable.error += "Semantic error 10.2: Type error in assignment statement, the type for " 
                    + ((HardElement) left).functionName.name + " is " + leftType + " not " + rightType + "\n";
                }
            }
        }

        // if round elements, could be functioncall
        // for function call, I need to check the number of argument and the type of each element
        
        if(left.getClass() == RoundElement.class && attribute.equals("FunctionCall")){

            // first check the number of argument
            //  i need to locate the function first, what i have on hand is function table and round element - function id
            RoundElement roundElement = (RoundElement) left;
            String functionID = roundElement.id.name; 

            // now get function record
            // it seems free function will only call the free function?
            FuncRecord funcRecord = null;
            if (functionTable.parentTable.getClass() == GlobalTable.class){
                GlobalTable globalTable = (GlobalTable) functionTable.parentTable;
                funcRecord = globalTable.getFunctionRecord(functionID);
            }

            
            if (funcRecord != null){

                // number check
                int paramNum = funcRecord.functionTable.getParamNum();
                int argumNum = roundElement.expr.exprList.size();

                if (paramNum != argumNum){
                    GlobalTable.error += "Semantic errorc 12.1: Function call with wrong number of parameters for function call \"" 
                    + functionID + "\" in the free function \"" + functionTable.ID + "\"\n";
                }
                // another thing is function parameter type not match
                // this will be trigger only after number matches
                // my parameter set is reversed -- I have funcRecord on hand
                else {

                    ArrayList<String> typeCollection = funcRecord.functionTable.getParamList();

                    
                    
                    //for (int i = 0; i < roundElement.expr.exprList.size(); i++){
                        //System.out.println("this is the " + i + " time");
                        //System.out.println(roundElement.expr.exprList.get(i).getType(functionTable));
                    //}
                    
                    for (int i = 0; i < typeCollection.size(); i++){
                        if (!typeCollection.get(i).equals(roundElement.expr.exprList.get(i).getType(functionTable))){
                            GlobalTable.error += "Semantic error 12.2: Function call with wrong type of parameters for \""
                            + funcRecord.ID + "\" in the free function " + functionTable.ID + "\n"; 
                        }
                    }
                   
                }

            }
            else{
                GlobalTable.error += "Semantic error 11.4: Undeclared/undefined free function \"" + functionID
                + "\" called in the function \"" + functionTable.ID + "\"\n";
            }
        }
        
        if (left.getClass() == IdNode.class){
            IdNode idNode = (IdNode) left;
            String id = idNode.name;

            if (attribute.equals("AssignStat")){

                /*
                boolean exist = false;
                for (int i = 0; i < functionTable.VarList.size(); i++){
                    if (functionTable.VarList.get(i).ID.equals(id)){
                        exist = true;
                        break;
                    }
                }
                if (exist == false){
                    GlobalTable.error += "Semantice error 11.2: Undeclared variable " + id + " in the function "
                    + functionTable.ID + "\n";
                }
                */

                // I need to first get the type of it
                String type = null;
                if (functionTable.getTypeOfVariable(id) != null){
                    type = functionTable.getTypeOfVariable(id);
                }
                else{
                    // possible to be inherit class
                    if (functionTable.parentTable.getClass() == GlobalTable.class){
                        GlobalTable.error += "Semantic error 11.2: Undeclared data member " + id + " in free function "
                        + functionTable.ID + "\n";
                        return;
                    }
                    else{ // function table's parent class cannot be null, either class table or global table
                        ClassTable classTable = (ClassTable) functionTable.parentTable;
                        type = classTable.getTypeOfVariable(id);
                    }
                }
                if(type == null){
                    GlobalTable.error += "Semantic error 11.1: Undeclared variable " + id + " in function "
                    + functionTable.ID + "\n";
                    return;
                }

                // then get the right type
                ExprNode exprNode = (ExprNode) right;
                String rightType = exprNode.getType(functionTable);

                if (rightType != null && type != rightType){
                    GlobalTable.error += "Semantic error 10.2: Type error in assignment statement " + id 
                    + " in the function " + functionTable.ID + "\n";
                } 
            }
            else if (right != null && right.getClass() == DotNode.class){
                GlobalTable globalTable = null;
                if (functionTable.parentTable.getClass() == GlobalTable.class){
                    globalTable = (GlobalTable) functionTable.parentTable;
                }
                else if(functionTable.parentTable.getClass() == ClassTable.class){
                    ClassTable classTable = (ClassTable) functionTable.parentTable;
                    globalTable = (GlobalTable) classTable.parentTable;
                }
                boolean found = false;

                String varType = functionTable.getTypeOfVariable(id);

                for (int i = 0; i < globalTable.classRecords.size(); i++){
                    System.out.println(globalTable.classRecords.get(i).classId);
                    if (globalTable.classRecords.get(i).classId.equals(varType)){
                        found = true;
                        break;
                    }
                }
                
                if (found == false){
                    GlobalTable.error += "Semantic error 15.1: dot operator used on non-class type "
                    + id + " in the function " + functionTable.ID + "\n";
                }
            }
        }
        
        
    }

    public void check(String checkContent, FunctionTable functionTable){
        if (checkContent.equals("return")){
            returnCheck(functionTable);
        }
        else if(checkContent.equals("AssignFunc")){
            assignFuncCheck(functionTable);
        }
    }

    public DotNode(ASTNode left, ASTNode right){
        this.left = left;
        this.right = right;
    }

    public void printStructure(int k){

        
        // this one does not work as the recrusive will keep calling this until the end
        /*
        ASTNode pre = null;
        ASTNode temp = right;
        while(true){
            if (temp == null){
                break;
            }
            else if (temp.getClass() != DotNode.class){
                break;
            }
            else if (temp.getClass() ==  DotNode.class){
                pre = temp;
                temp = ((DotNode) temp).right;
            }
            else{
                break;
            }
        }

        if (temp == right){
            if (attribute.equals("AssignStat")){
                for (int i = 0; i <=k ; i++){
                    System.out.print("| ");
                }
                System.out.println("AssignStat");
            }
            else if (attribute.equals("FunctionCall")){
                for (int i = 0; i <=k ; i++){
                    System.out.print("| ");
                }
                System.out.println("AssignStat");
            }
        }
        else{
            if (((DotNode )pre).attribute.equals("AssignStat")){
                for (int i = 0; i <=k ; i++){
                    System.out.print("| ");
                }
                System.out.println("AssignStat");
            }
            else if (((DotNode )pre).attribute.equals("FunctionCall")){
                for (int i = 0; i <=k ; i++){
                    System.out.print("| ");
                }
                System.out.println("FunctionCallStat");
            }
        }
        */

        if (attribute.equals("AssignStat")){
            for (int i = 0; i <=k ; i++){
                System.out.print("| ");
                output += "| ";
            }
            System.out.println("AssignStat");
            output += "AssignStat\n";
        }
        else if (attribute.equals("FunctionCall")){
            for (int i = 0; i <=k ; i++){
                System.out.print("| ");
                output += "| ";
            }
            System.out.println("FuncCallStat");
            output += "FuncCallStat\n";
        }

        /*
        if (left == null){
            System.out.println("left is null");
            System.exit(0);
        }
        */
        /*
        if (left == null){
            System.out.println("Left of dotnode is null");
        }
        if (right == null){
            System.out.println("right of dotnode is null");
        }
        */

        if (left != null){
            //System.out.println(left.getClass());
            left.printStructure(k+1);

        }
        /*
        if (right == null){
            System.out.println("right is null");
            System.exit(0);
        }
        */
        if (right != null){
            //System.out.println("right below");
            right.printStructure(k+1);
        }
    }
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class RoundElement extends ASTNode{

    IdNode id;
    ExprNode expr;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){ // this original function table is the main function table        
        
        int pullDownSize = functionTable.getParamSize();
        ArrayList<String> paramList = functionTable.getParamNameList();
        int offsetModifier = functionTable.getFirstParamSize();

        //expr.codeGenerate(regNum, functionTable, place);
        for (int i = 0; i < expr.exprList.size(); i++){
            expr.exprList.get(i).codeGenerate(regNum, functionTable, place);
            int offset = - offsetModifier - functionTable.getOffset(paramList.get(i));
            place.append("\tsw ").append(offset).append("(r14), r").append(regNum).append("\n");
        }

        place.append("\tsubi r14, r14, ").append(pullDownSize).append("\n");
        ClassTable classTable = null;
        if (functionTable.parentTable.getClass() == ClassTable.class){
            classTable = (ClassTable) functionTable.parentTable;
        }
        String classId;
        if(classTable == null){
            classId = "";
        }
        else{
            classId = classTable.className;
        }
        String memberFuncName = classId + "_" + id.name;
        place.append("\tjl r15, ").append(memberFuncName).append("\n");
        place.append("\taddi r14, r14, ").append(pullDownSize).append("\n");
    }

    public RoundElement (IdNode id, ExprNode expr){
        this.id = id;
        this.expr = expr;
    }

    public void printStructure(int k) {
        for (int i = 0; i <k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("FuncId");
        output += "FuncId\n";

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Arguments");
        output += "Arguments\n";

        expr.printStructure(k+1);
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}
 
class HardElement extends ASTNode {
    IdNode functionName; // this is not functionName, this should be array name, but i not change it
    List<ArithExprNode> arguments; // same, this is dim, not the arguments

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        String arrID = functionName.name;
        int offset = functionTable.getOffset(arrID);
        int scopeSize = functionTable.scopeSize;
        String type = functionTable.getDataOrParam(arrID);
        int offsetModificationFactor = functionTable.getParamNum() * 4 - 4;
        //if (type.equals("local")){
        if(functionTable.ID.equals("main")){
            place.append("\taddi r").append(regNum).append(", r0, ").append(functionName.name).append("\n");
        }
        else{
            place.append("\tlw r").append(regNum).append(", ").append(offsetModificationFactor - offset).append("(r14)\n");
        }
        //}
        //else if (type.equals("param")){
        //    place.append("\tlw r").append(regNum).append(", ").append(offset).append("(r14)\n");
        //}

        for (int i = 0; i < arguments.size(); i++){
            arguments.get(i).codeGenerate(regNum+1, functionTable, place);
            place.append("\tmuli r").append(regNum + 1).append(", r").append(regNum + 1).append(", 4\n");
            place.append("\tadd r").append(regNum+2).append(", r").append(regNum).append(", r").append(regNum + 1).append("\n");
        }

        place.append("\tlw r").append(regNum).append(", 0(r").append(regNum + 2).append(")\n");
        /* 
        if (type.equals("local")){
            place.append("\tlw r").append(regNum).append(", ").append(offset - scopeSize).append("(r").append(regNum + 2).append(")\n");
        }
        else if (type.equals("param")){
            place.append("\tlw r").append(regNum).append(", ").append(offset).append("(r").append(regNum + 2).append(")\n");
        }
        */
        
    }

    public int complementOffset(){
        int complementOffset = 0;
        // I decided to make it only 1 array size allowed here.
        /*
        for (int i = 0; i < arguments.size(); i++){
            complementOffset *= arguments.get(i).getIntResult();
        }
        */
        complementOffset += arguments.get(0).getIntResult() * 4;

        return complementOffset;
    }
    

    public HardElement(IdNode functionName, List<ArithExprNode> arguments) {
        this.functionName = functionName;
        this.arguments = arguments;
    }

    public void printStructure(int k){
        for (int i = 0; i <k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ID");
        output += "Id\n";

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("DimList");
        output += "DimList\n";

        for (int i = 0; i < arguments.size() ; i++){
            for (int j = 0; j <=k+1 ; j++){
                System.out.print("| ");
                output += "| ";
            }
            System.out.println("Dim");
            output += "Dim\n";
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    
}

class WhileStatNode extends ASTNode {
    RelExprNode condition;
    StatBlockNode body; // The block inside the loop

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){

        String temp = condition.getValue(); // this should be while's main count variable

        if (regNum != 0){ // which means, it's a inner loop and 
                          //we need to reset the count variable first and store the updated result
            //place.append("\n\tloadi r").append(regNum + 1).append(", 0\n");
            place.append("\n\taddi r").append(regNum + 1).append(", r0, 0\n");
            int offset = functionTable.getOffset(temp);
            int scopeSize = functionTable.scopeSize;
            String type = functionTable.getDataOrParam(temp);
            int offsetModificationFactor = functionTable.getParamNum() * 4 - 4;
            //if (type.equals("local")){
                
            if (functionTable.ID.equals("main")){
                place.append("\tsw ").append(offset).append("(r14), r").append(regNum + 1).append("\n\n");
            }
            else{
                place.append("\tsw ").append(offsetModificationFactor - offset).append("(r14), r").append(regNum + 1).append("\n\n");
            }
            //}
            //else if (type.equals("param")){
            //    place.append("\n\tsw ").append(offset).append("(r14), r").append(regNum + 1).append("\n\n");
            //}
        }
        
        place.append("\twhile_").append(temp).append("_").append(functionTable.ID).append("\n\n");

        condition.codeGenerate(regNum + 1, functionTable, place);
        // here the r3 is hardcoded, is it possible that it's not good?
        place.append("\n\tbz r").append(regNum + 3).append(", end_while_").append(temp).append("_").append(functionTable.ID).append("\n");
        
        for (int i = 0; i < body.statements.size(); i++){
            if (body.statements.get(i).getClass() == WhileStatNode.class){
                WhileStatNode whileStatNode = (WhileStatNode) body.statements.get(i);
                whileStatNode.codeGenerate(regNum + 3, functionTable, place);
            }
            else if (body.statements.get(i).getClass() == IfStatNode.class){
                IfStatNode ifStatNode = (IfStatNode) body.statements.get(i);
                ifStatNode.codeGenerate(regNum + 3, functionTable, place);
            }
            else{
                place.append("\n");
                body.statements.get(i).codeGenerate(regNum, functionTable, place);
            }
        }

        place.append("\tj while_").append(temp).append("_").append(functionTable.ID).append("\n");
        place.append("\tend_while_").append(temp).append("_").append(functionTable.ID).append("\n\n");
    }

    public void check(FunctionTable functionTable){
        condition.check("type",functionTable);
        body.check(functionTable);
    }

    public WhileStatNode(RelExprNode condition, StatBlockNode body) {
        this.condition = condition;
        this.body = body;
    }

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("WhileStat");
        output += "WhileStat\n";

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Condition");
        output += "Condition\n";

        if(condition != null){
            condition.printStructure(k+2);
        }

        for (int i = 0; i <=k+1 ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("StatBlock");
        output += "StatBlock\n";

        if(body != null){
            body.printStructure(k+1);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
    
}

class ReturnStatNode extends ASTNode {
    ExprNode returnValue;

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){

        if (returnValue.getType(functionTable).equals("int") || returnValue.getType(functionTable).equals("float")){
            returnValue.codeGenerate(regNum + 1, functionTable, place);
            place.append("\tadd r13, r0, r").append(regNum + 1).append("\n");
        }
        else{
            String instance = returnValue.getValue(regNum);
            if (functionTable.parentTable.getClass() != GlobalTable.class){
                ClassTable classTable = (ClassTable) functionTable.parentTable;
                instance = returnValue.getValue(regNum) + "_" + classTable.className + "_" + functionTable.ID;
            }

            place.append("\taddi r13, r0, ").append(instance).append("\n");
        }
        
    }    

    public ReturnStatNode(ExprNode returnValue) {
        this.returnValue = returnValue;
    }

    public void check(String returnCheck, FunctionTable functionTable){
        returnValue.check(returnCheck, functionTable);
    }

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ReturnStat");
        output += "ReturnStat\n";

        if (returnValue != null){
            returnValue.printStructure(k+1);
        }
    }

    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class AddOpNode extends ASTNode {
    ASTNode left;
    ASTNode right;
    String operator;

    public AddOpNode(ASTNode left, ASTNode right, String operator) {
        this.left = left;
        this.right = right;
        this.operator = operator;
    }

    public void printStructure(int k){

        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("Id");
        output += "Id\n";

        if (right != null){
            for (int i = 0; i <=k ; i++){
                System.out.print("| ");
                output += "| ";
            }
            System.out.println("AddOp");
            output += "AddOp\n";
            right.printStructure(k+1);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class MultOpNode extends ASTNode {

    String operator;

    public MultOpNode(String operator) {
        this.operator = operator;
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("MulOp");
        output += "MulOp\n";
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class IntNumNode extends ASTNode {
    int value;

    public IntNumNode(String value) {
        this.value = Integer.parseInt(value);
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("IntNum");
        output += "IntNum\n";
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class FloatNumNode extends ASTNode {
    float value;

    public FloatNumNode(String value) {
        this.value = Float.parseFloat(value);
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("FloatNum");
        output += "FloatNum\n";
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class ReadStatNode extends ASTNode {
    DotNode variable; // Variable to store input

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){

        place.append("\taddi r").append(regNum + 1).append(", r0, promptMsg\n");
        place.append("\tsw -8(r14), r").append(regNum + 1).append("\n");
        place.append("\tjl r15, putstr\n\n");

        place.append("\taddi r").append(regNum + 1).append(", r0, buf\n");
        place.append("\tsw -8(r14), r").append(regNum + 1).append("\n");
        place.append("\tjl r15, getstr\n\n");

        place.append("\taddi r").append(regNum + 1).append(", r0, buf\n");
        place.append("\tsw -8(r14), r").append(regNum + 1).append("\n");
        place.append("\tjl r15, strint\n\n");

        String id = ((IdNode) variable.left).name;
        //place.append("\tsw -8(r14), r13\n");
        place.append("\taddi r").append(regNum + 1).append(", r0, ").append(id).append("\n");
        place.append("\tsw 0(r").append(regNum + 1).append("), r13\n");
        //place.append("\tsw 0(r").append(regNum + 1).append("), r13\n");
        //place.append("\tjl r15, intstr\n");

    }

    public void check(FunctionTable functionTable){
        variable.check("AssignFunc", functionTable);
    }

    public ReadStatNode(DotNode variable) {
        this.variable = variable;
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("ReadStat");
        output += "ReadStat";

        if (variable != null){
            variable.printStructure(k+1);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

class WriteStatNode extends ASTNode {
    ExprNode exprNode; // Variable to store input

    public void codeGenerate(int regNum, FunctionTable functionTable, StringBuilder place){
        exprNode.codeGenerate(regNum+1, functionTable, place);
        place.append("\n\tsubi r14, r14, ").append(functionTable.scopeSize - functionTable.getParamSize()).append("\n");
        place.append("\tsw -4(r14), r15 \n" + //
                        "\tsw -8(r14), r").append(regNum+1).append("\n" + //
                        "\taddi r1, r0, buf\n" + //
                        "\tsw -12(r14), r1\n" + //
                        "\tjl r15, intstr          \n" + //
                        "\tsw -8(r14), r13\n" + //
                        "\tjl r15, putstr         \n" + //
                        "\taddi r1, r0, cr\n" + //
                        "\tsw -8(r14), r1\n" + //
                        "\tjl r15, putstr          \n" + //
                        "\tlw r15, -4(r14)   \n");
        place.append("\taddi r14, r14, ").append(functionTable.scopeSize - functionTable.getParamSize()).append("\n");
    }

    public void check(FunctionTable functionTable){
        //exprNode.check("type",functionTable);
        return;
    }


    public WriteStatNode(ExprNode exprNode) {
        this.exprNode = exprNode;
    }

    public void printStructure(int k){
        for (int i = 0; i <=k ; i++){
            System.out.print("| ");
            output += "| ";
        }
        System.out.println("WriteStat");
        output += "WriteStat\n";

        if(exprNode != null){
            exprNode.printStructure(k+1);
        }
    }
    
    @Override
    public void accept(ASTVisitor visitor) {
        visitor.visit(this);
    }
}

interface ASTVisitor {
    void visit(ProgNode node);
    void visit(ClassNode node);
    void visit(FuncDefNode node);
    void visit(TypeNode node);
    void visit(IdNode node);
    void visit(VarDeclNode node);
    void visit(StatBlockNode node);
    void visit(ReturnStatNode node);
    void visit(AddOpNode node);
    void visit(MultOpNode node);
    void visit(ImplementationBlockNode node);
    void visit(AttributeNode node);
    void visit(FuncDeclNode node);
    void visit(DimNode node);
    void visit(IfStatNode node);
    void visit(ExprNode node);
    void visit(RelOpNode node);
    void visit(RelExprNode node);
    void visit(RightRel node);
    void visit(ArithExprNode node);
    void visit(RightArith node);
    void visit(FactorNode node);
    void visit(RightFactor node);
    void visit(ArithOpNode node);
    void visit(NotExprNode node);
    void visit(UnaryExprNode node);
    void visit(DotNode node);
    void visit(RoundElement node);
    void visit(HardElement node);
    void visit(WhileStatNode node);
    void visit(IntNumNode node);
    void visit(FloatNumNode node);
    void visit(ReadStatNode node);
    void visit(WriteStatNode node);
}
