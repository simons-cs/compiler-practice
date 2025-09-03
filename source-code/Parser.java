import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
class Parser{

    String lookahead;
    Lex doc;
    String derivation = "";
    String errorMessage = "";
    int lineOfCurrentToken;
    String contents;
    ASTNode start;
    ProgNode prog;
    
    Set<String> aParamsFirst = new HashSet<>();
    Set<String> aParamsTailFirst = new HashSet<>();
    Set<String> addOpFirst = new HashSet<>();
    Set<String> arraySizeFirst = new HashSet<>();
    Set<String> home_add_twoFirst = new HashSet<>();
    Set<String> assignOpFirst = new HashSet<>();
    Set<String> attributeDeclFirst = new HashSet<>();
    Set<String> classDeclFirst = new HashSet<>();
    Set<String> fParamsFirst = new HashSet<>();
    Set<String> fParamsTailFirst = new HashSet<>();
    Set<String> factorFirst = new HashSet<>();

    // changed from home-add-three and four to f and a
    Set<String> functionAndVariableFirst = new HashSet<>();
    Set<String> fakeFirst = new HashSet<>();
    Set<String> fake1First = new HashSet<>();
    Set<String> possibleFirst = new HashSet<>();
    Set<String> possible1First = new HashSet<>();

    Set<String> funcBodyFirst = new HashSet<>();
    Set<String> funcHeadFirst = new HashSet<>();
    Set<String> functionCallFirst = new HashSet<>();
    Set<String> idOrSelfFirst = new HashSet<>();
    Set<String> home_add_fiveFirst = new HashSet<>();
    Set<String> implDefFirst = new HashSet<>();
    Set<String> indiceFirst = new HashSet<>();
    Set<String> localVarDeclFirst = new HashSet<>();
    Set<String> multOpFirst = new HashSet<>();
    Set<String> opt_classDecl2First = new HashSet<>();
    Set<String> home_add_oneFirst = new HashSet<>();
    Set<String> relOpFirst = new HashSet<>();
    Set<String> rept_aParams1First = new HashSet<>();
    Set<String> rept_classDecl4First = new HashSet<>();
    Set<String> rept_fParams3First = new HashSet<>();
    Set<String> rept_fParams4First = new HashSet<>();
    Set<String> rept_fParamsTail4First = new HashSet<>();
    Set<String> rept_funcBody1First = new HashSet<>();
    
    //delete the functionCall0

    Set<String> rept_idnest1First = new HashSet<>();
    Set<String> rept_implDef3First = new HashSet<>();
    Set<String> rept_opt_classDecl22First = new HashSet<>();
    Set<String> rept_prog0First = new HashSet<>();
    Set<String> rept_statBlock1First = new HashSet<>();
    Set<String> rept_varDecl3First = new HashSet<>();
    Set<String> rept_variable0First = new HashSet<>();
    Set<String> rept_variable2First = new HashSet<>();
    Set<String> returnTypeFirst = new HashSet<>();
    Set<String> rightrec_arithExprFirst = new HashSet<>();
    Set<String> rightrec_termFirst = new HashSet<>();
    Set<String> signFirst = new HashSet<>();
    Set<String> statBlockFirst = new HashSet<>();
    Set<String> statementFirst = new HashSet<>();

    // add AssignFunction
    // delete home-add-six
    Set<String> AssignFunctionFirst = new HashSet<>();
    Set<String> AF1First = new HashSet<>();
    Set<String> AF2First = new HashSet<>();
    Set<String> AF4First = new HashSet<>();
    Set<String> AF5First = new HashSet<>();
    Set<String> rejectFirst = new HashSet<>();
    Set<String> reject1First = new HashSet<>();
    Set<String> chanceFirst = new HashSet<>();
    Set<String> chance1First = new HashSet<>();
    

    Set<String> typeFirst = new HashSet<>();
    Set<String> varDeclFirst = new HashSet<>();
    Set<String> variableFirst = new HashSet<>();

    Set<String> visibilityFirst = new HashSet<>();
    Set<String> classOrImplOrFuncFirst = new HashSet<>();
    Set<String> funcDeclFirst = new HashSet<>();
    Set<String> funcDefFirst = new HashSet<>();
    Set<String> idnestFirst = new HashSet<>();
    Set<String> localVarDeclOrStatFirst = new HashSet<>();
    
    // delete assignStat

    Set<String> memberDeclFirst = new HashSet<>();
    Set<String> termFirst = new HashSet<>();
    Set<String> arithExprFirst = new HashSet<>();
    Set<String> progFirst = new HashSet<>();
    Set<String> relExprFirst = new HashSet<>();
    Set<String> startFirst = new HashSet<>();
    Set<String> exprFirst = new HashSet<>();


    // follow set starts here
    // follow set starts here
    // follow set starts here

    Set<String> aParamsFollow = new HashSet<>();
    Set<String> aParamsTailFollow = new HashSet<>();
    Set<String> addOpFollow = new HashSet<>();
    Set<String> arraySizeFollow = new HashSet<>();
    Set<String> home_add_twoFollow = new HashSet<>();
    Set<String> assignOpFollow = new HashSet<>();
    Set<String> attributeDeclFollow = new HashSet<>();
    Set<String> classDeclFollow = new HashSet<>();
    Set<String> fParamsFollow = new HashSet<>();
    Set<String> fParamsTailFollow = new HashSet<>();
    Set<String> factorFollow = new HashSet<>();

    // change three and four into  f and a
    Set<String> functionAndVariableFollow = new HashSet<>();
    Set<String> fakeFollow = new HashSet<>();
    Set<String> fake1Follow = new HashSet<>();
    Set<String> possibleFollow = new HashSet<>();
    Set<String> possible1Follow = new HashSet<>();

    Set<String> funcBodyFollow = new HashSet<>();
    Set<String> funcHeadFollow = new HashSet<>();
    Set<String> functionCallFollow = new HashSet<>();
    Set<String> idOrSelfFollow = new HashSet<>();
    Set<String> home_add_fiveFollow = new HashSet<>();
    Set<String> implDefFollow = new HashSet<>();
    Set<String> indiceFollow = new HashSet<>();
    Set<String> localVarDeclFollow = new HashSet<>();
    Set<String> multOpFollow = new HashSet<>();
    Set<String> opt_classDecl2Follow = new HashSet<>();
    Set<String> home_add_oneFollow = new HashSet<>();
    Set<String> relOpFollow = new HashSet<>();
    Set<String> rept_aParams1Follow = new HashSet<>();
    Set<String> rept_classDecl4Follow = new HashSet<>();
    Set<String> rept_fParams3Follow = new HashSet<>();
    Set<String> rept_fParams4Follow = new HashSet<>();
    Set<String> rept_fParamsTail4Follow = new HashSet<>();
    Set<String> rept_funcBody1Follow = new HashSet<>();
    Set<String> rept_functionCall0Follow = new HashSet<>();
    Set<String> rept_idnest1Follow = new HashSet<>();
    Set<String> rept_implDef3Follow = new HashSet<>();
    Set<String> rept_opt_classDecl22Follow = new HashSet<>();
    Set<String> rept_prog0Follow = new HashSet<>();
    Set<String> rept_statBlock1Follow = new HashSet<>();
    Set<String> rept_varDecl3Follow = new HashSet<>();
    Set<String> rept_variable0Follow = new HashSet<>();
    Set<String> rept_variable2Follow = new HashSet<>();
    Set<String> returnTypeFollow = new HashSet<>();
    Set<String> rightrec_arithExprFollow = new HashSet<>();
    Set<String> rightrec_termFollow = new HashSet<>();
    Set<String> signFollow = new HashSet<>();
    Set<String> statBlockFollow = new HashSet<>();
    Set<String> statementFollow = new HashSet<>();
    
    // add AssignFunction
    // delete home-add-six
    Set<String> AssignFunctionFollow = new HashSet<>();
    Set<String> AF1Follow = new HashSet<>();
    Set<String> AF2Follow = new HashSet<>();
    Set<String> AF4Follow = new HashSet<>();
    Set<String> AF5Follow = new HashSet<>();
    Set<String> rejectFollow = new HashSet<>();
    Set<String> reject1Follow = new HashSet<>();
    Set<String> chanceFollow = new HashSet<>();
    Set<String> chance1Follow = new HashSet<>();

    Set<String> typeFollow = new HashSet<>();
    Set<String> varDeclFollow = new HashSet<>();
    Set<String> variableFollow = new HashSet<>();
    Set<String> visibilityFollow = new HashSet<>();
    Set<String> classOrImplOrFuncFollow = new HashSet<>();
    Set<String> funcDeclFollow = new HashSet<>();
    Set<String> funcDefFollow = new HashSet<>();
    Set<String> idnestFollow = new HashSet<>();
    Set<String> localVarDeclOrStatFollow = new HashSet<>();
    Set<String> assignStatFollow = new HashSet<>();
    Set<String> memberDeclFollow = new HashSet<>();
    Set<String> termFollow = new HashSet<>();
    Set<String> arithExprFollow = new HashSet<>();
    Set<String> progFollow = new HashSet<>();
    Set<String> relExprFollow = new HashSet<>();
    Set<String> startFollow = new HashSet<>();
    Set<String> exprFollow = new HashSet<>();

    void firstSet(){
        aParamsFirst.add("");
        aParamsFirst.add("intnum");
        aParamsFirst.add("floatnum");
        aParamsFirst.add("openpar");
        aParamsFirst.add("not");
        aParamsFirst.add("plus");
        aParamsFirst.add("minus");
        aParamsFirst.add("self");
        aParamsFirst.add("id");
        
        aParamsTailFirst.add("comma");

        addOpFirst.add("plus");
        addOpFirst.add("minus");
        addOpFirst.add("or");

        arraySizeFirst.add("opensqbr");

        home_add_twoFirst.add("intnum");
        home_add_twoFirst.add("closesqbr");

        assignOpFirst.add("assign");

        attributeDeclFirst.add("attribute");

        classDeclFirst.add("class");

        fParamsFirst.add("id");
        fParamsFirst.add("");

        fParamsTailFirst.add("comma");

        factorFirst.add("intnum");
        factorFirst.add("floatnum");
        factorFirst.add("openpar");
        factorFirst.add("not");
        factorFirst.add("plus");
        factorFirst.add("minus");
        // delete the empty in first factor in v2
        factorFirst.add("self");
        factorFirst.add("id");

        // delete three and four
        // add the functionAndVariable
        functionAndVariableFirst.add("self");
        functionAndVariableFirst.add("id");
        
        fakeFirst.add("openpar");
        fakeFirst.add("");
        fakeFirst.add("opensqbr");
        fakeFirst.add("dot");

        fake1First.add("dot");

        possibleFirst.add("openpar");
        possibleFirst.add("");
        possibleFirst.add("opensqbr");
        possibleFirst.add("dot");

        possible1First.add("");
        possible1First.add("dot");
        // change end here in v2

        funcBodyFirst.add("opencubr");

        funcHeadFirst.add("function");
        funcHeadFirst.add("constructor");

        // remove functionCall in v2

        idOrSelfFirst.add("id");
        idOrSelfFirst.add("self");

        home_add_fiveFirst.add("dot");
        home_add_fiveFirst.add("openpar");
        home_add_fiveFirst.add("");
        home_add_fiveFirst.add("opensqbr");

        implDefFirst.add("implementation");

        indiceFirst.add("opensqbr");

        localVarDeclFirst.add("local");
  
        multOpFirst.add("mult");
        multOpFirst.add("div");
        multOpFirst.add("and");

        opt_classDecl2First.add("isa");
        opt_classDecl2First.add("");

        home_add_oneFirst.add("");
        home_add_oneFirst.add("eq");
        home_add_oneFirst.add("noteq");
        home_add_oneFirst.add("lt");
        home_add_oneFirst.add("gt");
        home_add_oneFirst.add("leq");
        home_add_oneFirst.add("geg");
   
        relOpFirst.add("eq");
        relOpFirst.add("noteq");
        relOpFirst.add("lt");
        relOpFirst.add("gt");
        relOpFirst.add("leq");
        relOpFirst.add("geg");

        rept_aParams1First.add("");
        rept_aParams1First.add("comma");

        rept_classDecl4First.add("");
        rept_classDecl4First.add("public");
        rept_classDecl4First.add("private");

        rept_fParams3First.add("");
        rept_fParams3First.add("opensqbr");

        rept_fParams4First.add("");
        rept_fParams4First.add("comma");

        rept_fParamsTail4First.add("");
        rept_fParamsTail4First.add("opensqbr");
 
        rept_funcBody1First.add("");
        rept_funcBody1First.add("local");
        rept_funcBody1First.add("if");
        rept_funcBody1First.add("while");
        rept_funcBody1First.add("read");
        rept_funcBody1First.add("write");
        rept_funcBody1First.add("return");
        rept_funcBody1First.add("id");
        rept_funcBody1First.add("self");

        // delete rept-functionCall

        rept_idnest1First.add("");
        rept_idnest1First.add("opensqbr");

        rept_implDef3First.add("");
        rept_implDef3First.add("function");
        rept_implDef3First.add("constructor");

        rept_opt_classDecl22First.add("");
        rept_opt_classDecl22First.add("comma");

        rept_prog0First.add("");
        rept_prog0First.add("class");
        rept_prog0First.add("implementation");
        rept_prog0First.add("function");
        rept_prog0First.add("constructor");
   
        rept_statBlock1First.add("");
        rept_statBlock1First.add("if");
        rept_statBlock1First.add("while");
        rept_statBlock1First.add("read");
        rept_statBlock1First.add("write");
        rept_statBlock1First.add("return");
        rept_statBlock1First.add("id");
        rept_statBlock1First.add("self");

        rept_varDecl3First.add("");
        rept_varDecl3First.add("opensqbr");

        rept_variable0First.add("");
        rept_variable0First.add("id");
        rept_variable0First.add("self");

        rept_variable2First.add("");
        rept_variable2First.add("opensqbr");

        returnTypeFirst.add("void");
        returnTypeFirst.add("int");
        returnTypeFirst.add("float");
        returnTypeFirst.add("id");

        rightrec_arithExprFirst.add("");
        rightrec_arithExprFirst.add("plus");
        rightrec_arithExprFirst.add("minus");
        rightrec_arithExprFirst.add("or");

        rightrec_termFirst.add("");
        rightrec_termFirst.add("mult");
        rightrec_termFirst.add("div");
        rightrec_termFirst.add("and");

        signFirst.add("plus");
        signFirst.add("minus");

        statBlockFirst.add("opencubr");
        statBlockFirst.add("");
        statBlockFirst.add("if");
        statBlockFirst.add("while");
        statBlockFirst.add("read");
        statBlockFirst.add("write");
        statBlockFirst.add("return");
        statBlockFirst.add("id");
        statBlockFirst.add("self");

        statementFirst.add("if");
        statementFirst.add("while");
        statementFirst.add("read");
        statementFirst.add("write");
        statementFirst.add("return");
        statementFirst.add("id");
        // delete the empty for statement in v2
        statementFirst.add("self");

        //add Assignment and Function in v2
        AssignFunctionFirst.add("self");
        AssignFunctionFirst.add("id");

        AF1First.add("openpar");
        AF1First.add("dot");
        AF1First.add("");
        AF1First.add("opensqbr");

        AF2First.add("dot");
        AF2First.add("assign");
        AF2First.add("openpar");
        AF2First.add("opensqbr");

        AF4First.add("dot");
        AF4First.add("assign");

        AF5First.add("dot");
        AF5First.add("semi");
        
        rejectFirst.add("openpar");
        rejectFirst.add("");
        rejectFirst.add("opensqbr");
        rejectFirst.add("dot");

        reject1First.add("dot");

        chanceFirst.add("");
        chanceFirst.add("openpar");
        chanceFirst.add("opensqbr");
        chanceFirst.add("dot");

        chance1First.add("");
        chance1First.add("dot");

        // delete six in v2
    
        typeFirst.add("int");
        typeFirst.add("float");
        typeFirst.add("id");
        
        varDeclFirst.add("id");

        variableFirst.add("");
        variableFirst.add("id");
        variableFirst.add("self");

        visibilityFirst.add("public");
        visibilityFirst.add("private");

        classOrImplOrFuncFirst.add("class");
        classOrImplOrFuncFirst.add("implementation");
        classOrImplOrFuncFirst.add("function");
        classOrImplOrFuncFirst.add("constructor");

        funcDeclFirst.add("function");
        funcDeclFirst.add("constructor");

        funcDefFirst.add("function");
        funcDefFirst.add("constructor");

        idnestFirst.add("id");
        idnestFirst.add("self");

        localVarDeclOrStatFirst.add("local");
        localVarDeclOrStatFirst.add("if");
        localVarDeclOrStatFirst.add("while");
        localVarDeclOrStatFirst.add("read");
        localVarDeclOrStatFirst.add("write");
        localVarDeclOrStatFirst.add("return");
        localVarDeclOrStatFirst.add("id");
        // delete the empty for local and stat in v2
        localVarDeclOrStatFirst.add("self");

        memberDeclFirst.add("function");
        memberDeclFirst.add("constructor");
        memberDeclFirst.add("attribute");

        // delete assignStat in v2
   
        termFirst.add("intnum");
        termFirst.add("floatnum");
        termFirst.add("openpar");
        termFirst.add("not");
        termFirst.add("id");
        termFirst.add("plus");
        termFirst.add("minus");
        // delete empty for term in v2
        termFirst.add("self");

        arithExprFirst.add("intnum");
        arithExprFirst.add("floatnum");
        arithExprFirst.add("openpar");
        arithExprFirst.add("not");
        arithExprFirst.add("id");
        arithExprFirst.add("plus");
        arithExprFirst.add("minus");
        // delete empty in arithExpr in v2
        arithExprFirst.add("self");

        progFirst.add("");
        progFirst.add("class");
        progFirst.add("implementation");
        progFirst.add("function");
        progFirst.add("constructor");
   
        startFirst.add("");
        startFirst.add("class");
        startFirst.add("implementation");
        startFirst.add("function");
        startFirst.add("constructor");
  
        relExprFirst.add("intnum");
        relExprFirst.add("floatnum");
        relExprFirst.add("openpar");
        relExprFirst.add("not");
        relExprFirst.add("id");
        relExprFirst.add("plus");
        relExprFirst.add("minus");
        relExprFirst.add("intnum");
        // delete empty in rel in v2
        relExprFirst.add("self");
        
        exprFirst.add("intnum");
        exprFirst.add("floatnum");
        exprFirst.add("openpar");
        exprFirst.add("not");
        exprFirst.add("id");
        exprFirst.add("plus");
        exprFirst.add("minus");
        // delete empty in expr in v2
        exprFirst.add("self");
    }

    void followSet(){

        // add eof for start in v2
        startFollow.add("eof");

        aParamsFollow.add("closepar");

        aParamsTailFollow.add("comma");
        aParamsTailFollow.add("closepar");

        addOpFollow.add("intnum");
        addOpFollow.add("floatnum");
        addOpFollow.add("openpar");
        addOpFollow.add("not");
        addOpFollow.add("id");
        addOpFollow.add("plus");
        addOpFollow.add("minus");
        addOpFollow.add("self");

        arithExprFollow.add("eq");
        arithExprFollow.add("noteq");
        arithExprFollow.add("lt");
        arithExprFollow.add("gt");
        arithExprFollow.add("leq");
        arithExprFollow.add("geg");
        arithExprFollow.add("closesqbr");
        arithExprFollow.add("closepar");
        arithExprFollow.add("comma");
        arithExprFollow.add("semi");
        // delete semi for arithExpr in v2
        // change back in V3

        arraySizeFollow.add("opensqbr");
        arraySizeFollow.add("semi");
        arraySizeFollow.add("comma");
        arraySizeFollow.add("closepar");

        home_add_twoFollow.add("opensqbr");
        home_add_twoFollow.add("semi");
        home_add_twoFollow.add("comma");
        home_add_twoFollow.add("closepar");

        // delete assignOP

        attributeDeclFollow.add("public");
        attributeDeclFollow.add("private");
        attributeDeclFollow.add("closecubr");
     
        classDeclFollow.add("class");
        classDeclFollow.add("implementation");
        classDeclFollow.add("function");
        classDeclFollow.add("constructor");
        classDeclFollow.add("eof");
       
        classOrImplOrFuncFollow.add("class");
        classOrImplOrFuncFollow.add("implementation");
        classOrImplOrFuncFollow.add("function");
        classOrImplOrFuncFollow.add("constructor");
        classOrImplOrFuncFollow.add("eof");
        
        exprFollow.add("closepar");
        exprFollow.add("comma");
        //exprFollow.add("semi");
        // delete semi for exprFollow in v2
        
        fParamsFollow.add("closepar");

        fParamsTailFollow.add("comma");
        fParamsTailFollow.add("closepar");
   
        factorFollow.add("mult");
        factorFollow.add("div");
        factorFollow.add("and");
        factorFollow.add("plus");
        factorFollow.add("minus");
        factorFollow.add("or");
        factorFollow.add("eq");
        factorFollow.add("noteq");
        factorFollow.add("lt");
        factorFollow.add("gt");
        factorFollow.add("leq");
        factorFollow.add("geg");
        factorFollow.add("closesqbr");
        factorFollow.add("closepar");
        factorFollow.add("comma");
        factorFollow.add("semi");
        // delete semi for factorFollow in v2

        // delete three and four in v2
        // add functionAndVariable

        functionAndVariableFollow.add("mult");
        functionAndVariableFollow.add("div");
        functionAndVariableFollow.add("and");
        functionAndVariableFollow.add("plus");
        functionAndVariableFollow.add("minus");
        functionAndVariableFollow.add("or");
        functionAndVariableFollow.add("eq");
        functionAndVariableFollow.add("noteq");
        functionAndVariableFollow.add("lt");
        functionAndVariableFollow.add("gt");
        functionAndVariableFollow.add("leq");
        functionAndVariableFollow.add("geq");
        functionAndVariableFollow.add("closesqbr");
        functionAndVariableFollow.add("closepar");
        functionAndVariableFollow.add("comma");
        functionAndVariableFollow.add("semi");
        // add semi here

        fakeFollow.add("mult");
        fakeFollow.add("div");
        fakeFollow.add("and");
        fakeFollow.add("plus");
        fakeFollow.add("minus");
        fakeFollow.add("or");
        fakeFollow.add("eq");
        fakeFollow.add("noteq");
        fakeFollow.add("lt");
        fakeFollow.add("gt");
        fakeFollow.add("leq");
        fakeFollow.add("geq");
        fakeFollow.add("closesqbr");
        fakeFollow.add("closepar");
        fakeFollow.add("comma");

        fake1Follow.add("mult");
        fake1Follow.add("div");
        fake1Follow.add("and");
        fake1Follow.add("plus");
        fake1Follow.add("minus");
        fake1Follow.add("or");
        fake1Follow.add("eq");
        fake1Follow.add("noteq");
        fake1Follow.add("lt");
        fake1Follow.add("gt");
        fake1Follow.add("leq");
        fake1Follow.add("geq");
        fake1Follow.add("closesqbr");
        fake1Follow.add("closepar");
        fake1Follow.add("comma");

        possibleFollow.add("mult");
        possibleFollow.add("div");
        possibleFollow.add("and");
        possibleFollow.add("plus");
        possibleFollow.add("minus");
        possibleFollow.add("or");
        possibleFollow.add("eq");
        possibleFollow.add("noteq");
        possibleFollow.add("lt");
        possibleFollow.add("gt");
        possibleFollow.add("leq");
        possibleFollow.add("geq");
        possibleFollow.add("closesqbr");
        possibleFollow.add("closepar");
        possibleFollow.add("comma");
        possibleFollow.add("semi");
        

        possible1Follow.add("mult");
        possible1Follow.add("div");
        possible1Follow.add("and");
        possible1Follow.add("plus");
        possible1Follow.add("minus");
        possible1Follow.add("or");
        possible1Follow.add("eq");
        possible1Follow.add("noteq");
        possible1Follow.add("lt");
        possible1Follow.add("gt");
        possible1Follow.add("leq");
        possible1Follow.add("geq");
        possible1Follow.add("closesqbr");
        possible1Follow.add("closepar");
        possible1Follow.add("comma");
        possible1Follow.add("semi");

        // ends here


        funcBodyFollow.add("function");
        funcBodyFollow.add("constructor");
        funcBodyFollow.add("closecubr");
        funcBodyFollow.add("class");
        funcBodyFollow.add("implementation");
        funcBodyFollow.add("eof");
        
        funcDeclFollow.add("public");
        funcDeclFollow.add("private");
        funcDeclFollow.add("closecubr");
        
        funcDefFollow.add("function");
        funcDefFollow.add("constructor");
        funcDefFollow.add("closecubr");
        funcDefFollow.add("class");
        funcDefFollow.add("implementation");
        funcDefFollow.add("eof");

        funcHeadFollow.add("opencubr");
        funcHeadFollow.add("semi");
        
        idOrSelfFollow.add("dot");
        idOrSelfFollow.add("openpar");
        idOrSelfFollow.add("opensqbr");
        
        idnestFollow.add("id");
        idnestFollow.add("self");

        home_add_fiveFollow.add("id");
        home_add_fiveFollow.add("self");

        implDefFollow.add("class");
        implDefFollow.add("implementation");
        implDefFollow.add("function");
        implDefFollow.add("constructor");
        implDefFollow.add("eof");
        
        // remove openpar for indice follow in v2
        // add opensqbr in v2
        indiceFollow.add("dot");
        indiceFollow.add("assign");
        indiceFollow.add("opensqbr");
        indiceFollow.add("mult");
        indiceFollow.add("div");
        indiceFollow.add("and");
        indiceFollow.add("plus");
        indiceFollow.add("minus");
        indiceFollow.add("or");
        indiceFollow.add("closepar");
        indiceFollow.add("eq");
        indiceFollow.add("noteq");
        indiceFollow.add("lt");
        indiceFollow.add("gt");
        indiceFollow.add("leq");
        indiceFollow.add("geg");
        indiceFollow.add("closesqbr");
        indiceFollow.add("comma");
        indiceFollow.add("semi");
        // delete semi in v2
        

        localVarDeclFollow.add("local");
        localVarDeclFollow.add("if");
        localVarDeclFollow.add("while");
        localVarDeclFollow.add("read");
        localVarDeclFollow.add("write");
        localVarDeclFollow.add("return");
        localVarDeclFollow.add("id");
        localVarDeclFollow.add("self");
        localVarDeclFollow.add("closecubr");
        
        localVarDeclOrStatFollow.add("local");
        localVarDeclOrStatFollow.add("if");
        localVarDeclOrStatFollow.add("while");
        localVarDeclOrStatFollow.add("read");
        localVarDeclOrStatFollow.add("write");
        localVarDeclOrStatFollow.add("return");
        localVarDeclOrStatFollow.add("id");
        localVarDeclOrStatFollow.add("self");
        localVarDeclOrStatFollow.add("closecubr");
        
        memberDeclFollow.add("public");
        memberDeclFollow.add("private");
        memberDeclFollow.add("closecubr");

        multOpFollow.add("intnum");
        multOpFollow.add("floatnum");
        multOpFollow.add("openpar");
        multOpFollow.add("not");
        multOpFollow.add("id");
        multOpFollow.add("plus");
        multOpFollow.add("minus");
        multOpFollow.add("self");
        
        opt_classDecl2Follow.add("opencubr");

        progFollow.add("eof");

        relExprFollow.add("closepar");
        relExprFollow.add("comma");
        //relExprFollow.add("semi");
        // delete semi in v2

        home_add_oneFollow.add("closepar");
        home_add_oneFollow.add("comma");
        home_add_oneFollow.add("semi");
        // delete semi in v2

        relOpFollow.add("intnum");
        relOpFollow.add("floatnum");
        relOpFollow.add("openpar");
        relOpFollow.add("not");
        relOpFollow.add("id");
        relOpFollow.add("plus");
        relOpFollow.add("minus");
        relOpFollow.add("self");

        rept_aParams1Follow.add("closepar");

        rept_classDecl4Follow.add("closecubr");

        rept_fParams3Follow.add("comma");
        rept_fParams3Follow.add("closepar");
        
        rept_fParams4Follow.add("closepar");

        rept_fParamsTail4Follow.add("comma");
        rept_fParamsTail4Follow.add("closepar");

        rept_funcBody1Follow.add("closecubr");

        // add many in v2
        rept_idnest1Follow.add("dot");
        rept_idnest1Follow.add("assign");
        rept_idnest1Follow.add("mult");
        rept_idnest1Follow.add("div");
        rept_idnest1Follow.add("and");
        rept_idnest1Follow.add("plus");
        rept_idnest1Follow.add("minus");
        rept_idnest1Follow.add("or");
        rept_idnest1Follow.add("closepar");
        rept_idnest1Follow.add("eq");
        rept_idnest1Follow.add("noteq");
        rept_idnest1Follow.add("lt");
        rept_idnest1Follow.add("gt");
        rept_idnest1Follow.add("leq");
        rept_idnest1Follow.add("geq");
        rept_idnest1Follow.add("closesqbr");
        rept_idnest1Follow.add("comma");
        rept_idnest1Follow.add("semi");
        // add semi here

        rept_implDef3Follow.add("closecubr");

        rept_opt_classDecl22Follow.add("opencubr");

        rept_prog0Follow.add("eof");

        rept_statBlock1Follow.add("closecubr");

        rept_varDecl3Follow.add("semi");

        // delete rept_variable2 in v2
        

        returnTypeFollow.add("opencubr");
        returnTypeFollow.add("semi");

        rightrec_arithExprFollow.add("eq");
        rightrec_arithExprFollow.add("noteq");
        rightrec_arithExprFollow.add("lt");
        rightrec_arithExprFollow.add("gt");
        rightrec_arithExprFollow.add("leq");
        rightrec_arithExprFollow.add("geg");
        rightrec_arithExprFollow.add("closesqbr");
        rightrec_arithExprFollow.add("closepar");
        rightrec_arithExprFollow.add("comma");
        rightrec_arithExprFollow.add("semi");
        // delete semi in v2

        rightrec_termFollow.add("plus");
        rightrec_termFollow.add("minus");
        rightrec_termFollow.add("or");
        rightrec_termFollow.add("eq");
        rightrec_termFollow.add("noteq");
        rightrec_termFollow.add("lt");
        rightrec_termFollow.add("gt");
        rightrec_termFollow.add("leq");
        rightrec_termFollow.add("geg");
        rightrec_termFollow.add("closesqbr");
        rightrec_termFollow.add("closepar");
        rightrec_termFollow.add("comma");
        rightrec_termFollow.add("semi");
        // delete semi in v2
        
        signFollow.add("intnum");
        signFollow.add("floatnum");
        signFollow.add("openpar");
        signFollow.add("not");
        signFollow.add("id");
        signFollow.add("plus");
        signFollow.add("minus");
        signFollow.add("self");

        statBlockFollow.add("else");
        statBlockFollow.add("semi");

        statementFollow.add("if");
        statementFollow.add("while");
        statementFollow.add("read");
        statementFollow.add("write");
        statementFollow.add("return");
        statementFollow.add("id");
        statementFollow.add("self");
        statementFollow.add("else");
        statementFollow.add("semi");
        statementFollow.add("closecubr");
        statementFollow.add("local");

        // delete six in v2
        // add AssignFunction in v2
        AssignFunctionFollow.add("if");
        AssignFunctionFollow.add("while");
        AssignFunctionFollow.add("read");
        AssignFunctionFollow.add("write");
        AssignFunctionFollow.add("return");
        AssignFunctionFollow.add("self");
        AssignFunctionFollow.add("id");
        AssignFunctionFollow.add("else");
        AssignFunctionFollow.add("semi");
        AssignFunctionFollow.add("closecubr");
        AssignFunctionFollow.add("local");

        AF1Follow.add("if");
        AF1Follow.add("while");
        AF1Follow.add("read");
        AF1Follow.add("write");
        AF1Follow.add("return");
        AF1Follow.add("self");
        AF1Follow.add("id");
        AF1Follow.add("else");
        AF1Follow.add("semi");
        AF1Follow.add("closecubr");
        AF1Follow.add("local");

        AF2Follow.add("if");
        AF2Follow.add("while");
        AF2Follow.add("read");
        AF2Follow.add("write");
        AF2Follow.add("return");
        AF2Follow.add("self");
        AF2Follow.add("id");
        AF2Follow.add("else");
        AF2Follow.add("semi");
        AF2Follow.add("closecubr");
        AF2Follow.add("local");

        AF4Follow.add("if");
        AF4Follow.add("while");
        AF4Follow.add("read");
        AF4Follow.add("write");
        AF4Follow.add("return");
        AF4Follow.add("self");
        AF4Follow.add("id");
        AF4Follow.add("else");
        AF4Follow.add("semi");
        AF4Follow.add("closecubr");
        AF4Follow.add("local");

        AF5Follow.add("if");
        AF5Follow.add("while");
        AF5Follow.add("read");
        AF5Follow.add("write");
        AF5Follow.add("return");
        AF5Follow.add("self");
        AF5Follow.add("id");
        AF5Follow.add("else");
        AF5Follow.add("semi");
        AF5Follow.add("closecubr");
        AF5Follow.add("local");

        // finish adding

        termFollow.add("plus");
        termFollow.add("minus");
        termFollow.add("or");
        termFollow.add("eq");
        termFollow.add("noteq");
        termFollow.add("lt");
        termFollow.add("gt");
        termFollow.add("leq");
        termFollow.add("geg");
        termFollow.add("closesqbr");
        termFollow.add("closepar");
        termFollow.add("comma");
        termFollow.add("semi");
        // delete semi in v2
        // add back in v3

        typeFollow.add("int");
        typeFollow.add("float");
        typeFollow.add("id");
        typeFollow.add("opensqbr");
        typeFollow.add("opencubr");
        typeFollow.add("semi");
        typeFollow.add("comma");
        typeFollow.add("closepar");

        varDeclFollow.add("local");
        varDeclFollow.add("if");
        varDeclFollow.add("while");
        varDeclFollow.add("read");
        varDeclFollow.add("write");
        varDeclFollow.add("return");
        varDeclFollow.add("id");
        varDeclFollow.add("self");
        varDeclFollow.add("public");
        varDeclFollow.add("private");
        varDeclFollow.add("closecubr");

        variableFollow.add("closepar");
        // delete assign in v2
        
        // add reject in v2
        rejectFollow.add("closepar");
        reject1Follow.add("closepar");
        chanceFollow.add("closepar");
        chance1Follow.add("closepar");

        visibilityFollow.add("function");
        visibilityFollow.add("constructor");
        visibilityFollow.add("attribute");
    }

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
    
    boolean skipErrors(Set<String> firstSet, Set<String> followSet, String variableName){
        //if (firstSet.contains(lookahead) || (firstSet.contains("") && followSet.contains(lookahead))){
        if (firstSet.contains(lookahead) || followSet.contains(lookahead)){
            return true;
        }
        else{
            //errorMessage += "syntax error at line " + lineOfCurrentToken + '\n';
            while (!firstSet.contains(lookahead) && !followSet.contains(lookahead)){
                
                if (lookahead.contains("invalid")){
                    errorMessage += "syntax error at line " + lineOfCurrentToken + ", " + lookahead + '\n';
                }
                else{
                    errorMessage += "syntax error at line " + lineOfCurrentToken + ", '" + lookahead + "' is not in the first and/or follow set '" + variableName + "'"+ '\n';
                }
                String str = doc.nextToken();
                System.out.println(str);
                lookahead = keyExtract(str);
                lineOfCurrentToken = getLine(str);
                contents = getContents(str);
                 
                do{
                    if (lookahead.equals("inlinecmt") || lookahead.equals("blockcmt") 
                     || lookahead.equals("unterminated block comment error") || lookahead.contains("invalid")){
                        
                        if (lookahead.contains("invalid")){
                            errorMessage += "syntax error at line " + lineOfCurrentToken + ", " + lookahead + '\n';
                        }

                        String str1 = doc.nextToken();
                        System.out.println(str1);
                        lookahead = keyExtract(str1);
                        lineOfCurrentToken = getLine(str1);
                        contents = getContents(str1);
                    }
                    else{
                        break;
                    }
                }while(true);
                
                /*
                if (firstSet.contains("") && followSet.contains(lookahead)){
                    return false;
                }
                */
            }
            return true;
        }
    }


    // I also need to fix the problem of $ at the end of the string
    // the problem of eof is still here !!!???
    // can generate eof as the last token
    // my first solution is to provide the last token as [eof,,line]
    // think about the logic of functionCall -> home-add-four 'id' '(' aParams ')' , see if its correct
    Parser(Lex input){
        this.doc = input;
        firstSet();
        followSet();
    }

    static Set<String> first(Set<String> firstSet, Set<String> secondSet) {
        if (firstSet.contains("")){
            Set<String> combinedSet = new HashSet<>(firstSet); // Create a new set from set1
            combinedSet.addAll(secondSet); // Add all elements from set2
            return combinedSet; // Return the merged set
        }
        else{
            return firstSet;
        }
    }

    boolean parse(){

        String str = doc.nextToken();
        System.out.println(str);
        lookahead = keyExtract(str);
        lineOfCurrentToken = getLine(str);
        contents = getContents(str);

        do{
            if (lookahead.equals("inlinecmt") || lookahead.equals("blockcmt") 
             || lookahead.equals("unterminated block comment error") || lookahead.contains("invalid")){

                if (lookahead.contains("invalid")){
                    errorMessage += "syntax error at line from " + lineOfCurrentToken + ", " + lookahead + '\n';
                }

                String str1 = doc.nextToken();
                System.out.println(str1);
                lookahead = keyExtract(str1);
                lineOfCurrentToken = getLine(str1);
                contents = getContents(str1);
            }
            else{
                break;
            }
        }while(true);
        
        if (start(this.start) && match("eof")){ // need to think about this eof too
            return true;
        }
        else{
            return false;
        }
    }

    boolean start(ASTNode start){

        ProgNode prog = new ProgNode(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        start = prog;
        this.prog = prog;
        if (!skipErrors(startFirst, startFollow,"start")) return false;
        boolean success;
        if (progFirst.contains(lookahead)){
            if (prog(prog)){
                System.out.println("start -> prog");
                derivation += "start -> prog" + '\n';
                //start = prog;
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean prog(ProgNode prog){
        if (!skipErrors(progFirst, progFirst,"prog")) return false;
        boolean success;
        if(rept_prog0First.contains(lookahead)){
            if(rept_prog0(prog)){
                System.out.println("prog -> rept-prog0");
                derivation += "prog -> rept-prog0" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_prog0(ProgNode prog){
        if (!skipErrors(rept_prog0First, rept_prog0Follow,"rept_prog0")) return false;
        boolean success;
        if(first(classOrImplOrFuncFirst,rept_prog0First).contains(lookahead)){
            if(classOrImplOrFunc(prog) && rept_prog0(prog)){
                System.out.println("rept-prog0 -> classOrImplOrFunc rept-prog0");
                derivation += "rept-prog0 -> classOrImplOrFunc rept-prog0" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_prog0Follow.contains(lookahead)){
            System.out.println("rept-prog0 -> EPSILON");
            derivation += "rept-prog0 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean classOrImplOrFunc(ProgNode prog){

        ClassNode classNode = new ClassNode(null, new ArrayList<>(), new ArrayList<>());
        FuncDefNode funcDefNode = new FuncDefNode(null, null, new ArrayList<>(), null);
        ImplementationBlockNode implementationNode = new ImplementationBlockNode(null, new ArrayList<>());

        if (!skipErrors(classOrImplOrFuncFirst, classOrImplOrFuncFollow,"classOrImplOrFunc")) return false;
        boolean success;
        if(classDeclFirst.contains(lookahead)){
            if(classDecl(classNode)){
                System.out.println("classOrImplOrFunc -> classDecl");
                derivation += "classOrImplOrFunc -> classDecl" + '\n';
                prog.classList.add(classNode);
                return true;
            }
            else{
                success = false;
            }
        }
        else if(implDefFirst.contains(lookahead)){
            if (implDef(implementationNode)){
                System.out.println("classOrImplOrFunc -> implDef");
                derivation += "classOrImplOrFunc -> implDef" + '\n';
                prog.implementationBlockList.add(implementationNode);
                return true;
            }
            else{
                success = false;
            }
        }
        else if(funcDefFirst.contains(lookahead)){
            if(funcDef(funcDefNode)){
                System.out.println("classOrImplOrFunc -> funcDef");
                derivation += "classOrImplOrFunc -> funcDef" + '\n';
                prog.funcDefList.add(funcDefNode);
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean funcDef(FuncDefNode funcDefNode){

        StatBlockNode statBlockNode = new StatBlockNode(new ArrayList<>(), new ArrayList<>());
        funcDefNode.body = statBlockNode;

        if (!skipErrors(funcDefFirst, funcDefFirst,"funcDef")) return false;
        boolean success;
        if(first(funcHeadFirst,funcBodyFirst).contains(lookahead)){
            if(funcHead(funcDefNode) && funcBody(statBlockNode)){
                System.out.println("funcDef -> funcHead funcBody");
                derivation += "funcDef -> funcHead funcBody" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean funcBody(StatBlockNode statBlockNode){
        if (!skipErrors(funcBodyFirst, funcBodyFirst,"funcBody")) return false;
        boolean success;
        if(lookahead.equals("opencubr")){
            if(match("opencubr") && rept_funcBody1(statBlockNode) && match("closecubr")){
                System.out.println("funcBody -> '{' rept-funcBody1 '}'");
                derivation += "funcBody -> '{' rept-funcBody1 '}'" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_funcBody1(StatBlockNode statBlockNode){
        if (!skipErrors(rept_funcBody1First, rept_funcBody1Follow,"rept_funcBody1")) return false;
        boolean success;
        if(first(localVarDeclOrStatFirst, rept_funcBody1First).contains(lookahead)){
            if(localVarDeclOrStat(statBlockNode) && rept_funcBody1(statBlockNode)){
                System.out.println("rept-funcBody1 -> localVarDeclOrStat rept-funcBody1");
                derivation += "rept-funcBody1 -> localVarDeclOrStat rept-funcBody1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (rept_funcBody1Follow.contains(lookahead)){
            System.out.println("rept-funcBody1 -> EPSILON");
            derivation += "rept-funcBody1 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean localVarDeclOrStat(StatBlockNode statBlockNode){
        if (!skipErrors(localVarDeclOrStatFirst, localVarDeclOrStatFirst,"localVarDeclOrStat")) return false;
        boolean success;
        if (localVarDeclFirst.contains(lookahead)){
            if(localVarDecl(statBlockNode)){
                System.out.println("localVarDeclOrStat -> localVarDecl");
                derivation += "localVarDeclOrStat -> localVarDecl" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(statementFirst.contains(lookahead)){
            if(statement(statBlockNode)){
                System.out.println("localVarDeclOrStat -> statement");
                derivation += "localVarDeclOrStat -> statement" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean localVarDecl(StatBlockNode statBlockNode){
        if (!skipErrors(localVarDeclFirst, localVarDeclFirst,"localVarDecl")) return false;
        boolean success;
        if(lookahead.equals("local")){
            if(match("local") && varDecl(statBlockNode)){
                System.out.println("localVarDecl -> 'local' varDecl");
                derivation += "localVarDecl -> 'local' varDecl" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean varDecl(StatBlockNode statBlockNode){

        VarDeclNode varDeclNode = new VarDeclNode(null, null, new ArrayList<>());
        statBlockNode.localVariables.add(varDeclNode);

        if (!skipErrors(varDeclFirst, varDeclFirst,"varDecl")) return false;
        boolean success;
        if(lookahead.equals("id")){
            varDeclNode.id = new IdNode(contents);
            if(match("id") && match("colon") && type(varDeclNode) && rept_varDecl3(varDeclNode) && match("semi")){
                System.out.println("varDecl -> 'id' ':' type rept-varDecl3 ';'");
                derivation += "varDecl -> 'id' ':' type rept-varDecl3 ';'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean statement(StatBlockNode statBlockNode){

        if (!skipErrors(statementFirst, statementFirst,"statement")) return false;
        boolean success;
        if(lookahead.equals("if")){
  
            RelExprNode condition = new RelExprNode(null, new ArrayList<>());
            StatBlockNode trueBody = new StatBlockNode(new ArrayList<>(), new ArrayList<>());
            StatBlockNode elseBody = new StatBlockNode(new ArrayList<>(), new ArrayList<>());
            IfStatNode ifStatNode = new IfStatNode(condition, trueBody, elseBody);
            statBlockNode.statements.add(ifStatNode);

            if(match("if") && match("openpar") && relExpr(condition) && match("closepar")
            && match("then") && statBlock(trueBody) && match("else") && statBlock(elseBody) && match("semi")){
                System.out.println("statement -> 'if' '(' relExpr ')' 'then' statBlock 'else' statBlock ';'");
                derivation += "statement -> 'if' '(' relExpr ')' 'then' statBlock 'else' statBlock ';'" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("while")){

            RelExprNode condition = new RelExprNode(null, new ArrayList<>());
            StatBlockNode body = new StatBlockNode(new ArrayList<>(), new ArrayList<>());
            WhileStatNode whileStatNode = new WhileStatNode(condition, body);
            statBlockNode.statements.add(whileStatNode);

            if(match("while") && match("openpar") && relExpr(condition) && match("closepar")
            && statBlock(body) && match("semi")){

                


                System.out.println("statement -> 'while' '(' relExpr ')' statBlock ';'");
                derivation += "statement -> 'while' '(' relExpr ')' statBlock ';'" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("read")){

            DotNode dotNode = new DotNode(null, null);
            ReadStatNode  readStatNode = new ReadStatNode(dotNode);
            statBlockNode.statements.add(readStatNode);

            if(match("read") && match("openpar") && variable(dotNode) && match("closepar")
            && match("semi")){
                System.out.println("statement -> 'read' '(' variable ')' ';'");
                derivation += "statement -> 'read' '(' variable ')' ';'" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("write")){

            ExprNode exprNode = new ExprNode(new ArrayList<>());
            WriteStatNode writeStatNode = new WriteStatNode(exprNode);
            statBlockNode.statements.add(writeStatNode);

            if(match("write") && match("openpar") && expr(exprNode) && match("closepar")
            && match("semi")){
                System.out.println("statement -> 'write' '(' expr ')' ';'");
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("return")){

            ExprNode exprNode = new ExprNode(new ArrayList<>());
            ReturnStatNode returnStatNode = new ReturnStatNode(exprNode);
            statBlockNode.statements.add(returnStatNode);
            
            if(match("return") && match("openpar") && expr(exprNode) && match("closepar")
            && match("semi")){
                System.out.println("statement -> 'return' '(' expr ')' ';'");
                return true;
            }
            else{
                success = false;
            }
        } // change from four to AssignFunction
        else if(AssignFunctionFirst.contains(lookahead)){

            DotNode dotNode = new DotNode(null, null);
            statBlockNode.statements.add(dotNode);

            if(AssignFunction(dotNode)) {
                System.out.println("statement ->  AssignFunction");
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean statBlock(StatBlockNode statBlockNode){
        if (!skipErrors(statBlockFirst, statBlockFollow,"statBlock")) return false;
        boolean success;
        if(lookahead.equals("opencubr")){
            if(match("opencubr") && rept_statBlock1(statBlockNode) && match("closecubr")){
                System.out.println("statBlock -> '{' rept-statBlock1 '}'");
                derivation += "statBlock -> '{' rept-statBlock1 '}'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(statementFirst.contains(lookahead)){
            if(statement(statBlockNode)){
                System.out.println("statBlock -> statement");
                derivation += "statBlock -> statement" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(statBlockFollow.contains(lookahead)){
            System.out.println("statBlock -> EPSILON");
            derivation += "statBlock -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_statBlock1(StatBlockNode statBlockNode){
        if (!skipErrors(rept_statBlock1First, rept_statBlock1Follow,"rept_statBlock1")) return false;
        boolean success;
        if (first(statementFirst,rept_statBlock1First).contains(lookahead)){
            if(statement(statBlockNode) && rept_statBlock1(statBlockNode)){
                System.out.println("rept-statBlock1 -> statement rept-statBlock1");
                derivation += "rept-statBlock1 -> statement rept-statBlock1" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_statBlock1Follow.contains(lookahead)){
            System.out.println("rept-statBlock1 -> EPSILON");
            derivation += "rept-statBlock1 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean relExpr(RelExprNode relExprNode){
        if (!skipErrors(relExprFirst, relExprFirst,"relExpr")) return false;
        boolean success;
        if(first(arithExprFirst,home_add_oneFirst).contains(lookahead)){

            ArithExprNode arithExprNode = new ArithExprNode(null, new ArrayList<>());

            if(arithExpr(arithExprNode) && home_add_one(relExprNode)){
                System.out.println("relExpr -> arithExpr home-add-one");
                derivation += "relExpr -> arithExpr home-add-one" + '\n';

                relExprNode.left = arithExprNode;

                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean home_add_one(RelExprNode relExprNode){
        if (!skipErrors(home_add_oneFirst, home_add_oneFollow,"home_add_one")) return false;
        boolean success;
        if (first(relOpFirst,first(arithExprFirst,home_add_oneFirst)).contains(lookahead)){
            
            AtomicReference<RelOpNode> operatorRef = new AtomicReference<>(null);
            ArithExprNode arithExprNode = new ArithExprNode(null, new ArrayList<>());
            RightRel rightRel = new RightRel(null, null);
            relExprNode.right.add(rightRel);    

            if(relOp(operatorRef) && arithExpr(arithExprNode) && home_add_one(relExprNode)){
                System.out.println("home-add-one -> relOp arithExpr home-add-one");
                derivation += "home-add-one -> relOp arithExpr home-add-one" + '\n';

                rightRel.operator = operatorRef.get();
                rightRel.right = arithExprNode;

                return true;
            }
            else{
                success = false;
            }
        }
        else if(home_add_oneFollow.contains(lookahead)){
            System.out.println("home-add-one -> EPSILON");
            derivation += "home-add-one -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean relOp(AtomicReference<RelOpNode> operatorRef){
        if (!skipErrors(relOpFirst, relOpFirst,"relOp")) return false;
        boolean success;
        if (lookahead.equals("eq")){
            if(match("eq")){
                System.out.println("relOp -> '=='");
                derivation += "relOp -> '=='" + '\n';
                operatorRef.set(new RelOpNode("eq"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("noteq")){
            if(match("noteq")){
                System.out.println("relOp -> '<>'");
                derivation += "relOp -> '<>'" + '\n';
                operatorRef.set(new RelOpNode("noteq"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("lt")){
            if(match("lt")){
                System.out.println("relOp -> '<'");
                derivation += "relOp -> '<'" + '\n';
                operatorRef.set(new RelOpNode("lt"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("gt")){
            if(match("gt")){
                System.out.println("relOp -> '>'");
                derivation += "relOp -> '>'" + '\n';
                operatorRef.set(new RelOpNode("gt"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("leq")){
            if(match("leq")){
                System.out.println("relOp -> '<='");
                derivation += "relOp -> '<='" + '\n';
                operatorRef.set(new RelOpNode("leq"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("geg")){
            if(match("geg")){
                System.out.println("relOp -> '>='");
                derivation += "relOp -> '>='" + '\n';
                operatorRef.set(new RelOpNode("geq"));
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    /*
    boolean arithExpr(RelExprNode relExprNode){

        ArithExprNode arithExprNode = new ArithExprNode(null, null, null);
        
        if (!skipErrors(arithExprFirst, arithExprFirst,"arithExpr")) return false;
        boolean success;
        if (first(termFirst,rightrec_arithExprFirst).contains(lookahead)){
            if(term(arithExprNode) && rightrec_arithExpr(arithExprNode)){
                System.out.println("arithExpr -> term rightrec-arithExpr");
                derivation += "arithExpr -> term rightrec-arithExpr" + '\n';

                relExprNode.left = arithExprNode;

                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }
    */

    boolean rightrec_arithExpr(ArithExprNode arithExprNode){
        if (!skipErrors(rightrec_arithExprFirst, rightrec_arithExprFollow,"rightrec_arithExpr")) return false;
        boolean success;

            
        AtomicReference<ArithOpNode> arithOpNodeRef = new AtomicReference<>(null);
        FactorNode factorNode = new FactorNode(null, new ArrayList<>());
        RightArith rightHand = new RightArith(null, null);
        arithExprNode.right.add(rightHand);
        

        if (first(addOpFirst,first(termFirst,rightrec_arithExprFirst)).contains(lookahead)){
            if(addOp(arithOpNodeRef) && term(factorNode) && rightrec_arithExpr(arithExprNode)){
                System.out.println("rightrec-arithExpr -> addOp term rightrec-arithExpr");
                derivation += "rightrec-arithExpr -> addOp term rightrec-arithExpr" + '\n';

                rightHand.operator = arithOpNodeRef.get();
                rightHand.right = factorNode;

                return true;
            }
            else{
                success = false;
            }
        }
        else if(rightrec_arithExprFollow.contains(lookahead)){
            System.out.println("rightrec-arithExpr -> EPSILON");
            derivation += "rightrec-arithExpr -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean term(FactorNode factorNode){

        if (!skipErrors(termFirst, termFirst,"term")) return false;
        boolean success;
        if(first(factorFirst,rightrec_termFirst).contains(lookahead)){

            AtomicReference<ASTNode> left1Ref = new AtomicReference<>();

            if(factor(left1Ref) && rightrec_term(factorNode)){
                System.out.println("term -> factor rightrec-term");
                derivation += "term -> factor rightrec-term" + '\n';

                factorNode.left = left1Ref.get();



                /*
                System.out.println("Test");
                System.out.println(left1Ref.get().getClass());
                System.out.println(factorNode.left.getClass());
                System.exit(0);
                */

                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rightrec_term(FactorNode factorNode){

        AtomicReference<MultOpNode> mulOpNodeRef = new AtomicReference<>();
        AtomicReference<ASTNode> rightElement1Ref = new AtomicReference<>();
        RightFactor rightHand = new RightFactor(null, null);
        factorNode.right.add(rightHand);

        if (!skipErrors(rightrec_termFirst, rightrec_termFollow,"rightrec_term")) return false;
        boolean success;
        if (first(multOpFirst,first(factorFirst,rightrec_termFirst)).contains(lookahead)){
            if(multOp(mulOpNodeRef) && factor(rightElement1Ref) && rightrec_term(factorNode)){
                System.out.println("rightrec-term -> multOp factor rightrec-term");
                derivation += "rightrec-term -> multOp factor rightrec-term" + '\n';

                rightHand.operator = mulOpNodeRef.get();
                rightHand.rightElement = rightElement1Ref.get(); 

                return true;
            }
            else{
                success = false;
            }
        }
        else if(rightrec_termFollow.contains(lookahead)){
            System.out.println("rightrec-term -> EPSILON");
            derivation += "rightrec-term -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean factor(AtomicReference<ASTNode> nodeRef){
        if (!skipErrors(factorFirst, factorFirst,"factor")) return false;
        boolean success;
        if(lookahead.equals("intnum")){
            String value = contents;
            if(match("intnum")){
                System.out.println("factor -> 'intnum'");
                derivation += "factor -> 'intnum'" +'\n';
                nodeRef.set(new IntNumNode(value));
                /*
                System.out.println("Test");
                System.out.println(generalNode.getClass());
                generalNode.printStructure(0);
                System.exit(0);
                */

                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("floatnum")){
            String value = contents;
            if (match("floatnum")){
                System.out.println("factor -> 'floatnum'");
                derivation += "factor -> 'floatnum'" +'\n';
                nodeRef.set(new FloatNumNode(value));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("openpar")){

            ArithExprNode arithExprNode = new ArithExprNode(null, new ArrayList<>());
            
            if(match("openpar") && arithExpr(arithExprNode) && match("closepar")){
                System.out.println("factor -> '(' arithExpr ')'");

                nodeRef.set(arithExprNode);
                
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("not")){

            FactorNode realFactorNode = new FactorNode(null, new ArrayList<>());
            NotExprNode notFactor = new NotExprNode(null);
            
            if(match("not") && factor(new AtomicReference<>(realFactorNode))){
                System.out.println("factor -> 'not' factor");

                notFactor.factor = realFactorNode;
                nodeRef.set(notFactor);
                
                return true;
            }
            else{
                success = false;
            }
        }
        else if(first(signFirst,factorFirst).contains(lookahead)){
            
            
            //FactorNode realFactorNode = new FactorNode(null, new ArrayList<>());
            UnaryExprNode unaryExprNode = new UnaryExprNode(null, null);
            AtomicReference<ASTNode> tempRef = new AtomicReference<>();
            
            if(sign(unaryExprNode) && factor(tempRef)){
                System.out.println("factor -> sign factor");

                //unaryExprNode.factor = realFactorNode;
                //ASTNode temp = tempRef.get();
                
                unaryExprNode.factor = tempRef.get();
                nodeRef.set(unaryExprNode);

                return true;
            }
            else{
                success = false;
            }
        } // change four to function and variable in v2
        else if(functionAndVariableFirst.contains(lookahead)){

            DotNode dotNode = new DotNode(null, null); 

            if(functionAndVariable(dotNode)){
                System.out.println("factor -> functionAndVariable");
                nodeRef.set(dotNode);


                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean arithExpr(ArithExprNode arithExprNode){
        if (!skipErrors(arithExprFirst, arithExprFirst,"arithExpr")) return false;
        boolean success;
        if (first(termFirst,rightrec_arithExprFirst).contains(lookahead)){

            FactorNode factorNode = new FactorNode(null, new ArrayList<>());
            
            if(term(factorNode) && rightrec_arithExpr(arithExprNode)){
                System.out.println("arithExpr -> term rightrec-arithExpr");
                derivation += "arithExpr -> term rightrec-arithExpr" + '\n';

                arithExprNode.left = factorNode;

                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_varDecl3(VarDeclNode varDeclNode){
        if (!skipErrors(rept_varDecl3First, rept_varDecl3Follow,"rept_varDecl3")) return false;
        boolean success;
        if (first(arraySizeFirst, rept_varDecl3First).contains(lookahead)){
            if(arraySize(varDeclNode) && rept_varDecl3(varDeclNode)){
                System.out.println("rept-varDecl3 -> arraySize rept-varDecl3");
                derivation += "rept-varDecl3 -> arraySize rept-varDecl3" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_varDecl3Follow.contains(lookahead)){
            System.out.println("rept-varDecl3 -> EPSILON");
            derivation += "rept-varDecl3 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean funcHead(FuncDefNode funcDefNode){
        if (!skipErrors(funcHeadFirst, funcHeadFirst,"funcHead")) return false;
        boolean success;
        if(lookahead.equals("function")){
            if(match("function")){
                String name = contents;
                if(match("id") && match("openpar")
                    && fParams(funcDefNode) && match("closepar") && match("arrow")){
                    String retureType = contents;
                    if (returnType()){
                        System.out.println("funcHead -> 'function' 'id' '(' fParams ')' '=>' returnType");
                        derivation += "funcHead -> 'function' 'id' '(' fParams ')' '=>' returnType" + '\n';
                        funcDefNode.id = new IdNode(name);
                        funcDefNode.returnType = new TypeNode(retureType);
                        return true;
                    }
                    else {
                        success = false;
                    }
                }
                else{
                    success = false;
                }
            }
            else {
                success = false;
            }        
        }
        else if (lookahead.equals("constructor")){
            if(match("constructor") && match("openpar") && fParams(funcDefNode) && match("closepar")){
                System.out.println("funcHead -> 'constructor' '(' fParams ')'");
                derivation += "funcHead -> 'constructor' '(' fParams ')'" +'\n';
                funcDefNode.id = new IdNode("constructor");
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean fParams(FuncDefNode funcDefNode){

        VarDeclNode varDeclNode = new VarDeclNode(null, null, new ArrayList<>());
        

        if (!skipErrors(fParamsFirst, fParamsFollow,"fParams")) return false;
        boolean success;
        if (lookahead.equals("id")){
            varDeclNode.id = new IdNode(contents);
            if (match("id") && match("colon") && type(varDeclNode) && rept_fParams3(varDeclNode) && rept_fParams4(funcDefNode)){
                System.out.println("fParams -> 'id' ':' type rept-fParams3 rept-fParams4");
                derivation += "fParams -> 'id' ':' type rept-fParams3 rept-fParams4" + '\n';

                // Simon note: here is a potential problem here:
                // if i write in here, then the parameter will be reversed in the symbol table
                // but if i write on top, when the parameter is null, there will be exception in ASTNode
                funcDefNode.params.add(varDeclNode);
                
                return true;
            }
            else{
                success = false;
            }
        }
        else if (fParamsFollow.contains(lookahead)){
            System.out.println("fParams -> EPSILON");
            derivation += "fParams -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_fParams4(FuncDefNode funcDefNode){
        if (!skipErrors(rept_fParams4First, rept_fParams4Follow,"rept_fParams4")) return false;
        boolean success;
        if(first(fParamsTailFirst,rept_fParams4First).contains(lookahead)){
            if(fParamsTail(funcDefNode) && rept_fParams4(funcDefNode)){
                System.out.println("rept-fParams4 -> fParamsTail rept-fParams4");
                derivation += "rept-fParams4 -> fParamsTail rept-fParams4" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_fParams4Follow.contains(lookahead)){
            System.out.println("rept-fParams4 -> EPSILON");
            derivation += "rept-fParams4 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean fParamsTail(FuncDefNode funcDefNode){

        VarDeclNode varDeclNode = new VarDeclNode(null, null, new ArrayList<>());
        funcDefNode.params.add(varDeclNode);


        if (!skipErrors(fParamsTailFirst, fParamsTailFirst,"fParamsTail")) return false;
        boolean success;
        if(lookahead.contains("comma")){
            if (match("comma")){
                varDeclNode.id = new IdNode(contents);
                if (match("id") && match("colon") 
                && type(varDeclNode) && rept_fParamsTail4(varDeclNode)){
                System.out.println("fParamsTail -> ',' 'id' ':' type rept_fParamsTail4");
                derivation += "fParamsTail -> ',' 'id' ':' type rept_fParamsTail4" + '\n';
                

                return true;
                }
                else{
                    success = false;
                }
            }
            else{
                success = false;
            } 
        }
        else{
            success = false;
        }
        return success;
    }

    boolean classDecl(ClassNode classNode){
        if (!skipErrors(classDeclFirst, classDeclFirst,"classDecl")) return false;
        boolean success;
        if (lookahead.equals("class")){
            if (match("class")){
                String className = contents;
                if(match("id") && opt_classDecl2(classNode)
                   && match("opencubr") && rept_classDecl4(classNode) && match("closecubr")
                   && match("semi")){
                    System.out.println("classDecl -> 'class' 'id' opt-classDecl2 '{' rept-classDecl4 '}' ';'");
                    derivation += "classDecl -> 'class' 'id' opt-classDecl2 '{' rept-classDecl4 '}' ';'" + '\n';
                    classNode.idnode = new IdNode(className);
                    return true;
                }
                else success = false; 
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_classDecl4(ClassNode classNode){
        if (!skipErrors(rept_classDecl4First, rept_classDecl4Follow,"rept_classDecl4")) return false;
        boolean success;
        if(visibilityFirst.contains(lookahead)){
            String visibility = contents;
            if(visibility() && memberDecl(classNode,visibility) && rept_classDecl4(classNode)){
                System.out.println("rept-classDecl4 -> visibility memberDecl rept-classDecl4");
                derivation += "rept-classDecl4 -> visibility memberDecl rept-classDecl4" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_classDecl4Follow.contains(lookahead)){
            System.out.println("rept-classDecl4 -> EPSILON");
            derivation += "rept-classDecl4 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean memberDecl(ClassNode classNode, String visibility){
        if (!skipErrors(memberDeclFirst, memberDeclFirst,"memberDecl")) return false;
        boolean success;
        if(funcDeclFirst.contains(lookahead)){
            if(funcDecl(classNode, visibility)){
                System.out.println("memberDecl -> funcDecl");
                derivation += "memberDecl -> funcDecl" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(attributeDeclFirst.contains(lookahead)){
            if(attributeDecl(classNode, visibility)){
                System.out.println("memberDecl -> attributeDecl");
                derivation += "memberDecl -> attributeDecl" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean funcDecl(ClassNode classNode, String visibility){

        FuncDeclNode funcDeclNode = new FuncDeclNode(visibility, null, new ArrayList<>(), null);
        
        if (!skipErrors(funcDeclFirst, funcDeclFirst,"funcDecl")) return false;
        boolean success;
        if(funcHeadFirst.contains(lookahead)){
            if(funcHead(funcDeclNode) && match("semi")){
                System.out.println("funcDecl -> funcHead ';'");
                derivation += "funcDecl -> funcHead ';'" +'\n';
                classNode.methods.add(funcDeclNode);
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean funcHead(FuncDeclNode funcDeclNode){
        if (!skipErrors(funcHeadFirst, funcHeadFirst,"funcHead")) return false;
        boolean success;
        if(lookahead.equals("function")){
            if(match("function")){
                String name = contents;
                if(match("id") && match("openpar")
                    && fParams(funcDeclNode) && match("closepar") && match("arrow")){
                    String retureType = contents;
                    if (returnType()){
                        System.out.println("funcHead -> 'function' 'id' '(' fParams ')' '=>' returnType");
                        derivation += "funcHead -> 'function' 'id' '(' fParams ')' '=>' returnType" + '\n';
                        funcDeclNode.funcName = new IdNode(name);
                        funcDeclNode.returnType = new TypeNode(retureType);
                        return true;
                    }
                    else {
                        success = false;
                    }
                }
                else{
                    success = false;
                }
            }
            else {
                success = false;
            }        
        }
        else if (lookahead.equals("constructor")){
            if(match("constructor") && match("openpar") && fParams(funcDeclNode) && match("closepar")){
                System.out.println("funcHead -> 'constructor' '(' fParams ')'");
                derivation += "funcHead -> 'constructor' '(' fParams ')'" +'\n';
                funcDeclNode.funcName = new IdNode("constructor");
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }
    
    boolean fParams(FuncDeclNode funcDeclNode){

        VarDeclNode varDeclNode = new VarDeclNode(null, null, new ArrayList<>());

        if (!skipErrors(fParamsFirst, fParamsFollow,"fParams")) return false;
        boolean success;
        if (lookahead.equals("id")){
            varDeclNode.id = new IdNode(contents);
            if (match("id") && match("colon") && type(varDeclNode) && rept_fParams3(varDeclNode) && rept_fParams4(funcDeclNode)){
                System.out.println("fParams -> 'id' ':' type rept-fParams3 rept-fParams4");
                derivation += "fParams -> 'id' ':' type rept-fParams3 rept-fParams4" + '\n';
                
                funcDeclNode.params.add(varDeclNode);
                return true;
            }
            else{
                success = false;
            }
        }
        else if (fParamsFollow.contains(lookahead)){
            System.out.println("fParams -> EPSILON");
            derivation += "fParams -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }
    
    boolean type(VarDeclNode varDeclNode){
        if (!skipErrors(typeFirst, typeFirst,"type")) return false;
        boolean success;
        if(lookahead.equals("int")){
            if(match("int")){
                System.out.println("type -> 'int'");
                derivation += "type -> 'int'" +'\n';
                varDeclNode.type = new TypeNode("int");
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("float")){
            if(match("float")){
                System.out.println("type -> 'float'");
                derivation += "type -> 'float'" +'\n';
                varDeclNode.type = new TypeNode("float");
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("id")){
            String type = contents;
            if(match("id")){
                System.out.println("type -> 'id'");
                derivation += "type -> 'id'" +'\n';
                varDeclNode.type = new TypeNode(type);
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_fParams3(VarDeclNode varDeclNode){
        if (!skipErrors(rept_fParams3First, rept_fParams3Follow,"rept_fParams3")) return false;
        boolean success;
        if(first(arraySizeFirst,rept_fParams3First).contains(lookahead)){
            if(arraySize(varDeclNode) && rept_fParams3(varDeclNode)){
                System.out.println("rept-fParams3 -> arraySize rept-fParams3");
                derivation += "rept-fParams3 -> arraySize rept-fParams3" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_fParams3Follow.contains(lookahead)){
            System.out.println("rept-fParams3 -> EPSILON");
            derivation += "rept-fParams3 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean arraySize(VarDeclNode varDeclNode){
        if (!skipErrors(arraySizeFirst, arraySizeFirst,"arraySize")) return false;
        boolean success;
        if (lookahead.equals("opensqbr")){
            if (match("opensqbr") && home_add_two(varDeclNode)){
                System.out.println("arraySize -> '[' home-add-two");
                derivation += "arraySize -> '[' home-add-two" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean home_add_two(VarDeclNode varDeclNode){
        if (!skipErrors(home_add_twoFirst, home_add_twoFirst,"home_add_two")) return false;
        boolean success;
        if (lookahead.equals("intnum")){
            String value = contents;
            if (match("intnum") && match("closesqbr")){
                System.out.println("home-add-two -> 'intnum' ']'");
                derivation += "home-add-two -> 'intnum' ']'" + '\n';
                varDeclNode.dimList.add(new DimNode(value));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("closesqbr")){
            if (match("closesqbr")){
                System.out.println("home-add-two -> ']'");
                derivation += "home-add-two -> ']'" + '\n';
                varDeclNode.dimList.add(new DimNode());
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_fParams4(FuncDeclNode funcDeclNode){
        if (!skipErrors(rept_fParams4First, rept_fParams4Follow,"rept_fParams4")) return false;
        boolean success;
        if(first(fParamsTailFirst,rept_fParams4First).contains(lookahead)){
            if(fParamsTail(funcDeclNode) && rept_fParams4(funcDeclNode)){
                System.out.println("rept-fParams4 -> fParamsTail rept-fParams4");
                derivation += "rept-fParams4 -> fParamsTail rept-fParams4" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_fParams4Follow.contains(lookahead)){
            System.out.println("rept-fParams4 -> EPSILON");
            derivation += "rept-fParams4 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean fParamsTail(FuncDeclNode funcDeclNode){

        VarDeclNode varDeclNode = new VarDeclNode(null, null, new ArrayList<>());

        if (!skipErrors(fParamsTailFirst, fParamsTailFirst,"fParamsTail")) return false;
        boolean success;
        if(lookahead.contains("comma")){
            if (match("comma")){
                varDeclNode.id = new IdNode(contents);
                if (match("id") && match("colon") 
                && type(varDeclNode) && rept_fParamsTail4(varDeclNode)){
                System.out.println("fParamsTail -> ',' 'id' ':' type rept_fParamsTail4");
                derivation += "fParamsTail -> ',' 'id' ':' type rept_fParamsTail4" + '\n';
                funcDeclNode.params.add(varDeclNode);
                return true;
                }
                else{
                    success = false;
                }
            }
            else{
                success = false;
            } 
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_fParamsTail4(VarDeclNode varDeclNode){
        if (!skipErrors(rept_fParamsTail4First, rept_fParamsTail4Follow,"rept_fParamsTail4")) return false;
        boolean success;
        if(first(arraySizeFirst,rept_fParamsTail4First).contains(lookahead)){
            if (arraySize(varDeclNode) && rept_fParamsTail4(varDeclNode)){
                System.out.println("rept-fParamsTail4 -> arraySize rept-fParamsTail4");
                derivation += "rept-fParamsTail4 -> arraySize rept-fParamsTail4" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_fParamsTail4Follow.contains(lookahead)){
            System.out.println("rept-fParamsTail4 -> EPSILON");
            derivation += "rept-fParamsTail4 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean attributeDecl(ClassNode classNode, String visibility){

        AttributeNode attributeNode = new AttributeNode(visibility, null, new ArrayList<>(), null);

        if (!skipErrors(attributeDeclFirst, attributeDeclFirst,"attributeDecl")) return false;
        boolean success;
        if (lookahead.equals("attribute")){
            if(match("attribute") && varDecl(attributeNode)){
                System.out.println("attributeDecl -> 'attribute' varDecl");
                derivation += "attributeDecl -> 'attribute' varDecl" + '\n';
                classNode.attributes.add(attributeNode);
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean varDecl(AttributeNode attributeNode){
        if (!skipErrors(varDeclFirst, varDeclFirst,"varDecl")) return false;
        boolean success;
        if(lookahead.equals("id")){
            attributeNode.id = new IdNode(contents);
            if(match("id") && match("colon") && type(attributeNode) && rept_varDecl3(attributeNode) && match("semi")){
                System.out.println("varDecl -> 'id' ':' type rept-varDecl3 ';'");
                derivation += "varDecl -> 'id' ':' type rept-varDecl3 ';'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean type(AttributeNode attributeNode){
        if (!skipErrors(typeFirst, typeFirst,"type")) return false;
        boolean success;
        if(lookahead.equals("int")){
            if(match("int")){
                System.out.println("type -> 'int'");
                derivation += "type -> 'int'" +'\n';
                attributeNode.type = new TypeNode("int");
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("float")){
            if(match("float")){
                System.out.println("type -> 'float'");
                derivation += "type -> 'float'" +'\n';
                attributeNode.type = new TypeNode("float");
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("id")){
            String type = contents;
            if(match("id")){
                System.out.println("type -> 'id'");
                derivation += "type -> 'id'" +'\n';
                attributeNode.type = new TypeNode(type);
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }
    
    boolean rept_varDecl3(AttributeNode attributeNode){
        if (!skipErrors(rept_varDecl3First, rept_varDecl3Follow,"rept_varDecl3")) return false;
        boolean success;
        if (first(arraySizeFirst, rept_varDecl3First).contains(lookahead)){
            if(arraySize(attributeNode) && rept_varDecl3(attributeNode)){
                System.out.println("rept-varDecl3 -> arraySize rept-varDecl3");
                derivation += "rept-varDecl3 -> arraySize rept-varDecl3" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_varDecl3Follow.contains(lookahead)){
            System.out.println("rept-varDecl3 -> EPSILON");
            derivation += "rept-varDecl3 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean arraySize(AttributeNode attributeNode){
        if (!skipErrors(arraySizeFirst, arraySizeFirst,"arraySize")) return false;
        boolean success;
        if (lookahead.equals("opensqbr")){
            if (match("opensqbr") && home_add_two(attributeNode)){
                System.out.println("arraySize -> '[' home-add-two");
                derivation += "arraySize -> '[' home-add-two" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean home_add_two(AttributeNode attributeNode){
        if (!skipErrors(home_add_twoFirst, home_add_twoFirst,"home_add_two")) return false;
        boolean success;
        if (lookahead.equals("intnum")){
            String value = contents;
            if (match("intnum") && match("closesqbr")){
                System.out.println("home-add-two -> 'intnum' ']'");
                derivation += "home-add-two -> 'intnum' ']'" + '\n';
                attributeNode.dimList.add(new DimNode(value));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("closesqbr")){
            if (match("closesqbr")){
                System.out.println("home-add-two -> ']'");
                derivation += "home-add-two -> ']'" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean addOp(AtomicReference<ArithOpNode> arithOpNodeRef){
        if (!skipErrors(addOpFirst, addOpFirst,"addOp")) return false;
        boolean success;
        if (lookahead.equals("plus")){
            if (match("plus")){
                System.out.println("addOp -> '+'");
                derivation += "addOp -> '+'" + '\n';
                arithOpNodeRef.set(new ArithOpNode("plus"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("minus")){
            if (match("minus")){
                System.out.println("addOp -> '-'");
                derivation += "addOp -> '-'" + '\n';
                arithOpNodeRef.set(new ArithOpNode("minus"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("or")){
            if (match("or")){
                System.out.println("addOp -> 'or'");
                derivation += "addOp -> 'or'" + '\n';
                arithOpNodeRef.set(new ArithOpNode("or"));
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }  

    boolean assignOp(){
        if (!skipErrors(assignOpFirst, assignOpFirst,"assignOp")) return false;
        boolean success;
        if (lookahead.equals("assign")){
            if(match("assign")){
                System.out.println("assignOp -> ':='");
                derivation += "assignOp -> ':='" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    /* delete assignStat
    boolean assignStat(){
        if (first(variableFirst,first(assignOpFirst,exprFirst)).contains(lookahead)){
            if(variable() && assignOp() && expr()){
                System.out.println("assignStat -> variable assignOp expr ");
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
    */

    // add new function and variable in v2
    boolean functionAndVariable(DotNode dotNode){
        if (!skipErrors(functionAndVariableFirst, functionAndVariableFirst,"functionAndVariable")) return false;
        boolean success;
        if (lookahead.equals("self")){
            dotNode.attribute = "self";
            if(match("self") && fake(dotNode)){
                System.out.println("functionAndVariable -> 'self' fake");
                derivation += "functionAndVariable -> 'self' fake" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("id")){
            dotNode.attribute = contents;
            if(match("id") && possible(dotNode)){
                System.out.println("functionAndVariable -> 'id' possible");
                derivation += "functionAndVariable -> 'id' possible" +'\n';


                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean fake(DotNode dotNode){
        if (!skipErrors(fakeFirst, fakeFirst,"fake")) return false;
        boolean success;
        if (lookahead.equals("openpar")){

            //ArithExprNode arithExprNode = new ArithExprNode(null, new ArrayList<>());
            //RelExprNode relExprNode = new RelExprNode(arithExprNode, new ArrayList<>());
            ExprNode exprNode = new ExprNode(new ArrayList<>());
            //exprNode.exprList.add(relExprNode);
            RoundElement roundElement = new RoundElement(new IdNode(dotNode.attribute), exprNode);
            dotNode.left = roundElement;

            if(match("openpar") && aParams(exprNode) && match("closepar") && fake1(dotNode)){
                System.out.println("fake -> '(' aParams ')' fake1");
                derivation += "fake -> '(' aParams ')' fake1" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_idnest1First.contains(lookahead)){

            HardElement funcCallNode = new HardElement(new IdNode("self"), new ArrayList<>());
            dotNode.left = funcCallNode;

            if(rept_idnest1(funcCallNode) && fake1(dotNode)){
                System.out.println("fake -> rept-idnest1 fake1");
                derivation += "fake -> rept-idnest1 fake1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }
    
    boolean fake1(DotNode dotNode){
        if (!skipErrors(fake1First, fake1First,"fake1")) return false;
        boolean success;
        if(lookahead.equals("dot")){

            DotNode dot2 = new DotNode(null, null);
            dotNode.right = dot2;
            if(match("dot") && functionAndVariable(dot2)){
                System.out.println("fake1 -> '.' functionAndVariable");
                derivation += "fake1 -> '.' functionAndVariable" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_idnest1(HardElement funcCallNode){
        if (!skipErrors(rept_idnest1First, rept_idnest1Follow,"rept_idnest1")) return false;
        boolean success;
        if (first(indiceFirst,rept_idnest1First).contains(lookahead)){
            if(indice(funcCallNode) && rept_idnest1(funcCallNode)){
                System.out.println("rept-idnest1 -> indice rept-idnest1");
                derivation += "rept-idnest1 -> indice rept-idnest1" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (rept_idnest1Follow.contains(lookahead)){
            System.out.println("rept-idnest1 -> EPSILON");
            derivation += "rept-idnest1 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean indice(HardElement funcCallNode){
        if (!skipErrors(indiceFirst, indiceFirst,"indice")) return false;
        boolean success;
        if (lookahead.equals("opensqbr")){

            ArithExprNode arithExprNode = new ArithExprNode(null, new ArrayList<>());
            funcCallNode.arguments.add(arithExprNode);

            if(match("opensqbr") && arithExpr(arithExprNode) && match("closesqbr")){
                System.out.println("indice -> '[' arithExpr ']'");
                derivation += "indice -> '[' arithExpr ']'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean possible(DotNode dotNode){
        if (!skipErrors(possibleFirst, possibleFollow,"possible")) return false;
        boolean success;
        if (lookahead.equals("openpar")){


            //ArithExprNode arithExprNode = new ArithExprNode(null, new ArrayList<>());
            //RelExprNode relExprNode = new RelExprNode(arithExprNode, new ArrayList<>());
            ExprNode exprNode = new ExprNode(new ArrayList<>());
            //exprNode.exprList.add(relExprNode);
            RoundElement roundElement = new RoundElement(new IdNode(dotNode.attribute), exprNode);
            dotNode.left = roundElement;


            if(match("openpar") && aParams(exprNode) && match("closepar") && possible1(dotNode)){
                System.out.println("possible -> '(' aParams ')' possible1");
                derivation += "possible -> '(' aParams ')' possible1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(indiceFirst.contains(lookahead)){
            HardElement funcCallNode = new HardElement(new IdNode(dotNode.attribute), new ArrayList<>());
            dotNode.left = funcCallNode;
            if(indice(funcCallNode) && rept_idnest1(funcCallNode) && possible1(dotNode)){
                System.out.println("possible -> indice rept-idnest1 possible1");
                derivation += "possible -> indice rept-idnest1 possible1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("dot")){

            dotNode.left = new IdNode(dotNode.attribute);
            DotNode dotNode2 = new DotNode(null, null);
            dotNode.right = dotNode2;

            if(match("dot") && functionAndVariable(dotNode2)){
                System.out.println("possible -> '.' functionAndVariable");
                derivation += "possible -> '.' functionAndVariable" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (possibleFollow.contains(lookahead)){
            System.out.println("possible -> EPSILON");
            derivation += "possible -> EPSILON" +'\n';
            dotNode.left = new IdNode(dotNode.attribute);
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean possible1(DotNode dotNode){
        if (!skipErrors(possible1First, possible1Follow,"possible1")) return false;
        boolean success;
        if(lookahead.equals("dot")){

            DotNode p2 = new DotNode(null, null);
            dotNode.right = p2;

            if(match("dot") && functionAndVariable(p2)){
                System.out.println("possible1 -> '.' functionAndVariable");
                derivation += "possible1 -> '.' functionAndVariable" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(possible1Follow.contains(lookahead)){
            System.out.println("possible1 -> EPSILON");
            derivation += "possible1 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }
    // adding end here.

    /* delete three and four
    boolean home_add_four(){
        if(first(idnestFirst,home_add_fourFirst).contains(lookahead)){
            if(idnest() && home_add_four()){
                System.out.println("home-add-four -> idnest home-add-four");
                return true;
            }
            else{
                return false;
            }
        }
        else if(home_add_fourFollow.contains(lookahead)){
            System.out.println("home-add-four -> EPSILON");
            return true;
        }
        else{
            return false;
        }
    }

    boolean home_add_three(){
        if(lookahead.equals("openpar")){
            if (match("openpar") && aParams() && match("closepar")){
                System.out.println("home-add-three -> '(' aParams ')'");
                return true;
            }
            else{
                return false;
            }
        }
        else if(rept_variable2First.contains(lookahead)){
            if(rept_variable2()){
                System.out.println("home-add-three -> rept-variable2");
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
    */

    /* delete functionCall in v2
    boolean functionCall(){
        if (home_add_fourFirst.contains(lookahead) || lookahead.equals("id")){
            if(home_add_four() && match("id") && match("openpar")
            && aParams() && match("closepar")){
                System.out.println("functionCall -> home-add-four 'id' '(' aParams ')'");
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
    */

    boolean idOrSelf(){
        if (!skipErrors(idOrSelfFirst, idOrSelfFirst,"idOrSelf")) return false;
        boolean success;
        if(lookahead.equals("id")){
            if(match("id")){
                System.out.println("idOrSelf -> 'id'");
                derivation += "idOrSelf -> 'id'" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("self")){
            if(match("self")){
                System.out.println("idOrSelf -> 'self'");
                derivation += "idOrSelf -> 'self'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    /*
    boolean idnest(){
        if (!skipErrors(idnestFirst, idnestFirst,"idnest")) return false;
        boolean success;
        if (first(idOrSelfFirst,home_add_fiveFirst).contains(lookahead)){
            if (idOrSelf() && home_add_five()){
                System.out.println("idnest -> idOrSelf home-add-five");
                derivation += "idnest -> idOrSelf home-add-five" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean home_add_five(){
        if (!skipErrors(home_add_fiveFirst, home_add_fiveFirst,"home_add_five")) return false;
        boolean success;
        if (rept_idnest1First.contains(lookahead) || lookahead.equals("dot")){
            if(rept_idnest1() && match("dot")){
                System.out.println("home-add-five -> rept-idnest1 '.'");
                derivation += "home-add-five -> rept-idnest1 '.'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("openpar")){
            if(match("openpar") && aParams() && match("closepar") && match("dot")){
                System.out.println("home-add-five -> '(' aParams ')' '.'");
                derivation += "home-add-five -> '(' aParams ')' '.'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }
    */

    boolean implDef(ImplementationBlockNode implementation){
        if (!skipErrors(implDefFirst, implDefFirst,"implDef")) return false;
        boolean success;
        if(lookahead.equals("implementation")){
            if (match("implementation")){
                implementation.className = new IdNode(contents);
                if(match("id") && match("opencubr")
                && rept_implDef3(implementation) && match("closecubr")){
                System.out.println("implDef -> 'implementation' 'id' '{' rept-implDef3 '}'");
                derivation += "implDef -> 'implementation' 'id' '{' rept-implDef3 '}'" +'\n';
                    return true;
                }
                else{
                    success = false;
            }
            }
            else{
                success = false;
            }
            
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_implDef3(ImplementationBlockNode implementation){
        if (!skipErrors(rept_implDef3First, rept_implDef3Follow,"rept_implDef3")) return false;
        boolean success;
        if (first(funcDefFirst,rept_implDef3First).contains(lookahead)){

            FuncDefNode funcDefNode = new FuncDefNode(null, null, new ArrayList<>(), null);
            implementation.funcDefList.add(funcDefNode);

            if (funcDef(funcDefNode) && rept_implDef3(implementation)){
                System.out.println("rept-implDef3 -> funcDef rept-implDef3");
                derivation += "rept-implDef3 -> funcDef rept-implDef3" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_implDef3Follow.contains(lookahead)){
            System.out.println("rept-implDef3 -> EPSILON");
            derivation += "rept-implDef3 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean multOp(AtomicReference<MultOpNode> mulOpNodeRef){
        if (!skipErrors(multOpFirst, multOpFirst,"multOp")) return false;
        boolean success;
        if(lookahead.equals("mult")){
            if(match("mult")){
                System.out.println("multOp -> '*'");
                derivation += "multOp -> '*'" +'\n';
                mulOpNodeRef.set(new MultOpNode("mult"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("div")){
            if(match("div")){
                System.out.println("multOp -> '/'");
                derivation += "multOp -> '/'" + '\n';
                mulOpNodeRef.set(new MultOpNode("div"));
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("and")){
            if(match("and")){
                System.out.println("multOp -> 'and'");
                derivation += "multOp -> 'and'" +'\n';
                mulOpNodeRef.set(new MultOpNode("and")); 
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean opt_classDecl2(ClassNode classNode){
        if (!skipErrors(opt_classDecl2First, opt_classDecl2Follow,"opt_classDecl2")) return false;
        boolean success;
        if(lookahead.equals("isa")){
            if (match("isa")){
                classNode.inheritence.add(new IdNode(contents));
                if(match("id") && rept_opt_classDecl22(classNode)){
                    System.out.println("opt-classDecl2 -> 'isa' 'id' rept-opt-classDecl22");
                    derivation += "opt-classDecl2 -> 'isa' 'id' rept-opt-classDecl22" +'\n';
                    return true;
                }
                else{
                    success = false;
                }
            }
            else{
                success = false;
            }   
        }
        else if(opt_classDecl2Follow.contains(lookahead)){
            System.out.println("opt-classDecl2 -> EPSILON");
            derivation += "opt-classDecl2 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }    

    boolean rept_opt_classDecl22(ClassNode classNode){
        if (!skipErrors(rept_opt_classDecl22First, rept_opt_classDecl22Follow,"rept_opt_classDecl22")) return false;
        boolean success;
        if(lookahead.equals("comma")){
            if (match("comma")){
                classNode.inheritence.add(new IdNode(contents));
                if(match("id") && rept_opt_classDecl22(classNode)){
                    System.out.println("rept-opt-classDecl22 -> ',' 'id' rept-opt-classDecl22");
                    derivation += "rept-opt-classDecl22 -> ',' 'id' rept-opt-classDecl22" + '\n';
                    return true;
                }
                else{
                    success = false;
                }
            }
            else{
                success = false;
            }      
        }
        else if (rept_opt_classDecl22Follow.contains(lookahead)){
            System.out.println("rept-opt-classDecl22 -> EPSILON");
            derivation += "rept-opt-classDecl22 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    
    /*
    boolean rept_variable2(){
        if (!skipErrors(rept_variable2First, rept_variable2Follow,"rept_variable2")) return false;
        boolean success;
        if (first(indiceFirst,rept_variable2First).contains(lookahead)){
            if(indice() && rept_variable2()){
                System.out.println("rept-variable2 -> indice rept-variable2");
                derivation += "rept-variable2 -> indice rept-variable2" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_variable2Follow.contains(lookahead)){
            System.out.println("rept-variable2 -> EPSILON");
            derivation += "rept-variable2 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }
    */

    boolean returnType(){
        if (!skipErrors(returnTypeFirst, returnTypeFirst,"returnType")) return false;
        boolean success;
        if(typeFirst.contains(lookahead)){
            if(type(new VarDeclNode(null, null, new ArrayList<>()))){
                System.out.println("returnType -> type");
                derivation += "returnType -> type" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("void")){
            if (match("void")){
                System.out.println("returnType -> 'void'");
                derivation += "returnType -> 'void'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean sign(UnaryExprNode unaryExprNode){
        if (!skipErrors(signFirst, signFirst,"sign")) return false;
        boolean success;
        if(lookahead.equals("plus")){
            if(match("plus")){
                System.out.println("sign -> '+'");
                derivation += "sign -> '+'" +'\n';
                unaryExprNode.operator = "plus";
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("minus")){
            if(match("minus")){
                System.out.println("sign -> '-'");
                derivation += "sign -> '-'" + '\n';
                unaryExprNode.operator = "minus";
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    // adding new AssignFunction function
    boolean AssignFunction(DotNode dotNode){
        if (!skipErrors(AssignFunctionFirst, AssignFunctionFirst,"AssignFunction")) return false;
        boolean success;
        if(lookahead.equals("self")){
            dotNode.attribute = "self";
            if(match("self") && AF1(dotNode)){
                System.out.println("AssignFunction -> 'self' AF1");
                derivation += "AssignFunction -> 'self' AF1" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("id")){
            dotNode.attribute = contents;
            if(match("id") && AF2(dotNode)){
                System.out.println("AssignFunction -> 'id' AF2");
                derivation += "AssignFunction -> 'id' AF2" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean AF1(DotNode dotNode){
        if (!skipErrors(AF1First, AF1First,"AF1")) return false;
        boolean success;
        if (lookahead.equals("openpar")){

            ExprNode exprNode = new ExprNode(new ArrayList<>());
            RoundElement leftPart = new RoundElement(new IdNode(dotNode.attribute), exprNode);
            dotNode.left = leftPart; 
            DotNode p2 = new DotNode(null, null);
            dotNode.right = p2;

            if(match("openpar") && aParams(exprNode) && match("closepar") && match("dot") && AssignFunction(p2)){
                System.out.println("AF1 -> '(' aParams ')' '.' AssignFunction");
                derivation += "AF1 -> '(' aParams ')' '.' AssignFunction" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(rept_idnest1First.contains(lookahead) || lookahead.equals("dot")){

            HardElement hardElement = new HardElement(new IdNode("self"), new ArrayList<>());
            dotNode.left = hardElement;
            DotNode p2 = new DotNode(null, null);
            dotNode.right = p2;

            if(rept_idnest1(hardElement) && match("dot") && AssignFunction(p2)){
                System.out.println("AF1 -> rept-idnest1 '.' AssignFunction");
                derivation += "AF1 -> rept-idnest1 '.' AssignFunction" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean AF2(DotNode dotNode){
        if (!skipErrors(AF2First, AF2First,"AF2")) return false;
        boolean success;
        if (lookahead.equals("dot")){

            dotNode.left = new IdNode(dotNode.attribute);
            DotNode p2 = new DotNode(dotNode, dotNode);
            dotNode.right = p2;

            if(match("dot") && AssignFunction(p2)){
                System.out.println("AF2 -> '.' AssignFunction");
                derivation += "AF2 -> '.' AssignFunction" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("assign")){

            IdNode id = new IdNode(dotNode.attribute);
            
            ExprNode exprNode = new ExprNode(new ArrayList<>());
            
            dotNode.left = id;
            
            dotNode.attribute = "AssignStat";      
            
            if(match("assign") && expr(exprNode) && match("semi")){
                System.out.println("AF2 -> ':=' <expr> ';'");
                derivation += "AF2 -> ':=' <expr> ';'" +'\n';


                dotNode.right = exprNode;

                /*
                System.out.println("Test if right end is null");
                if (dotNode.right == null){
                    System.out.println("Right is null");
                    System.exit(0);
                }
                else{
                    System.out.println("what is in right");
                    System.out.println(dotNode.right.getClass());
                    System.out.println(((ExprNode)dotNode.right).exprList.size());
                    System.out.println(
                    ((FactorNode)(((ArithExprNode)(((RelExprNode)((ExprNode)dotNode.right).exprList.get(0)).left)).left)).left.getClass()
                    );
                    System.exit(0);
                }
                */

                return true;
            }
            else{
                success = false;
            }
        }
        else if (first(indiceFirst,first(rept_idnest1First,AF4First)).contains(lookahead)){

            HardElement funcCallNode = new HardElement(new IdNode(dotNode.attribute), new ArrayList<>());            
            dotNode.left = funcCallNode;

            if(indice(funcCallNode) && rept_idnest1(funcCallNode) && AF4(dotNode)){
                System.out.println("AF2 -> indice rept-idnest1 AF4");
                derivation += "AF2 -> indice rept-idnest1 AF4" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("openpar")){

            ExprNode exprNode = new ExprNode(new ArrayList<>());
            IdNode id = new IdNode(dotNode.attribute);
            RoundElement roundElement = new RoundElement(id, exprNode);
            dotNode.left = roundElement;

            if (match("openpar") && aParams(exprNode) && match("closepar") && AF5(dotNode)){
                System.out.println("AF2 -> '(' aParams ')' AF5");
                derivation += "AF2 -> '(' aParams ')' AF5" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean AF4(DotNode dotNode){
        if (!skipErrors(AF4First, AF4First,"AF4")) return false;
        boolean success;
        if (lookahead.equals("dot")){

            DotNode p2 = new DotNode(null, null);
            dotNode.right = p2;

            if(match("dot") && AssignFunction(p2)){
                System.out.println("AF4 -> '.' AssignFunction");
                derivation += "AF4 -> '.' AssignFunction" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("assign")){

            ExprNode exprNode = new ExprNode(new ArrayList<>());
            dotNode.right = exprNode;
            dotNode.attribute = "AssignStat";

            if(match("assign") && expr(exprNode) && match("semi")){
                System.out.println("AF4 -> ':=' <expr> ';'");
                derivation += "AF4 -> ':=' <expr> ';'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean AF5(DotNode dotNode){
        if (!skipErrors(AF5First, AF5First,"AF5")) return false;
        boolean success;
        if(lookahead.equals("dot")){

            DotNode p2 = new DotNode(null,null);
            dotNode.right = p2;

            if(match("dot") && AssignFunction(p2)){
                System.out.println("AF5 -> '.' AssignFunction");
                derivation += "AF5 -> '.' AssignFunction" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("semi")){
            if(match("semi")){
                dotNode.attribute = "FunctionCall";
                System.out.println("AF5 -> ';'");
                derivation += "AF5 -> ';'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    // override the variable in v2
    boolean variable(DotNode dotNode){
        if (!skipErrors(variableFirst, variableFirst,"variable")) return false;
        boolean success;
        if(lookahead.equals("self")){
            dotNode.attribute = "self";
            if (match("self") && reject(dotNode)){
                System.out.println("variable -> 'self' reject");
                derivation += "variable -> 'self' reject" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (lookahead.equals("id")){
            dotNode.attribute = contents;
            if(match("id") && chance(dotNode)){
                System.out.println("variable -> 'id' chance");
                derivation += "variable -> 'id' chance" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean reject(DotNode dotNode){
        if (!skipErrors(rejectFirst, rejectFirst,"reject")) return false;
        boolean success;
        if(first(rept_idnest1First,reject1First).contains(lookahead)){
            HardElement funcCallNode = new HardElement(new IdNode("self"), new ArrayList<>());
            dotNode.left = funcCallNode;
            if(rept_idnest1(funcCallNode) && reject1(dotNode)){
                System.out.println("reject -> rept-idnest1 reject1");
                derivation += "reject -> rept-idnest1 reject1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("openpar")){
            ExprNode exprNode = new ExprNode(new ArrayList<>());
            dotNode.left = exprNode;
            DotNode right = new DotNode(null, null);
            dotNode.right = right;
            if(match("openpar") && aParams(exprNode) && match("closepar") && reject1(right)){
                System.out.println("reject -> '(' aParams ')' reject1");
                derivation += "reject -> '(' aParams ')' reject1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean aParams(ExprNode exprNode){
        
        if (!skipErrors(aParamsFirst, aParamsFollow,"aParams")) return false;
        boolean success;
        if (first(exprFirst,rept_aParams1First).contains(lookahead)){
            if (expr(exprNode) && rept_aParams1(exprNode)){
                System.out.println("aParams -> expr rept-aParams1");
                derivation += "aParams -> expr rept-aParams1" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(aParamsFollow.contains(lookahead)){
            System.out.println("aParams -> EPSILON");
            derivation += "aParams -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean rept_aParams1(ExprNode exprNode){
        if (!skipErrors(rept_aParams1First, rept_aParams1Follow,"rept_aParams1")) return false;
        boolean success;
        if (first(aParamsTailFirst,rept_aParams1First).contains(lookahead)){
            if(aParamsTail(exprNode) && rept_aParams1(exprNode)){
                System.out.println("rept-aParams1 -> aParamsTail rept-aParams1");
                derivation += "rept-aParams1 -> aParamsTail rept-aParams1" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (rept_aParams1Follow.contains(lookahead)){
            System.out.println("rept-aParams1 -> EPSILON");
            derivation += "rept-aParams1 -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean expr(ExprNode exprNode){
        if (!skipErrors(exprFirst, exprFirst,"expr")) return false;
        boolean success;
        if (relExprFirst.contains(lookahead)){

            RelExprNode relExprNode = new RelExprNode(null, new ArrayList<>());
            exprNode.exprList.add(relExprNode);

            if(relExpr(relExprNode)){
                System.out.println("expr -> relExpr");
                derivation += "expr -> relExpr" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean aParamsTail(ExprNode exprNode){
        if (!skipErrors(aParamsTailFirst, aParamsTailFirst,"aParamsTail")) return false;
        boolean success;
        if (lookahead.equals("comma")){
            if (match("comma") && expr(exprNode)){
                System.out.println("aParamsTail -> ',' expr");
                derivation += "aParamsTail -> ',' expr" + '\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean reject1(DotNode dotNode){
        if (!skipErrors(reject1First, reject1First,"reject1")) return false;
        boolean success;
        if(lookahead.equals("dot")){
            DotNode p2 = new DotNode(null, null);
            dotNode.right = p2;
            if(match("dot") && variable(p2)){
                System.out.println("reject1 -> '.' variable");
                derivation += "reject1 -> '.' variable" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean chance(DotNode dotNode){
        if (!skipErrors(chanceFirst, chanceFollow,"chance")) return false;
        boolean success;
        if(lookahead.equals("openpar")){

            ExprNode exprNode = new ExprNode(new ArrayList<>());
            dotNode.left = exprNode;

            if(match("openpar") && aParams(exprNode) && match("closepar") && reject1(dotNode)){
                System.out.println("chance -> '(' aParams ')' reject1");
                derivation += "chance -> '(' aParams ')' reject1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (first(rept_idnest1First,chance1First).contains(lookahead)){

            HardElement funcCallNode = new HardElement(new IdNode(dotNode.attribute), new ArrayList<>());
            dotNode.left = funcCallNode;

            if(rept_idnest1(funcCallNode) && chance1(dotNode)){
                System.out.println("chance -> rept-idnest1 chance1");
                derivation += "chance -> rept-idnest1 chance1" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if (chanceFollow.contains(lookahead)){
            dotNode.left = new IdNode(dotNode.attribute);
            System.out.println("chance -> EPSILON");
            derivation += "chance -> EPSILON" + '\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }

    boolean chance1(DotNode dotNode){
        if (!skipErrors(chance1First, chance1Follow,"chance1")) return false;
        boolean success;
        if(lookahead.equals("dot")){

            DotNode p2 = new DotNode(null, null);
            dotNode.right = p2;

            if(match("dot") && variable(p2)){
                System.out.println("chance1 -> '.' variable");
                derivation += "chance1 -> '.' variable" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(chance1Follow.contains(lookahead)){
            System.out.println("chance1 -> EPSILON");
            derivation += "chance1 -> EPSILON" +'\n';
            return true;
        }
        else{
            success = false;
        }
        return success;
    }
    
    boolean visibility(){
        if (!skipErrors(visibilityFirst, visibilityFirst,"visibility")) return false;
        boolean success;
        if(lookahead.equals("public")){
            if(match("public")){
                System.out.println("visibility -> 'public'");
                derivation += "visibility -> 'public'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else if(lookahead.equals("private")){
            if(match("private")){
                System.out.println("visibility -> 'private'");
                derivation += "visibility -> 'private'" +'\n';
                return true;
            }
            else{
                success = false;
            }
        }
        else{
            success = false;
        }
        return success;
    }

    boolean match(String token){
        if (lookahead.equals(token)){

            String str = doc.nextToken();
            System.out.println(str);
            lookahead = keyExtract(str);
            lineOfCurrentToken = getLine(str);
            contents = getContents(str);

            do{
                if (lookahead.equals("inlinecmt") || lookahead.equals("blockcmt") 
                 || lookahead.equals("unterminated block comment error")|| lookahead.contains("invalid")){

                    if (lookahead.contains("invalid")){
                        errorMessage += "syntax error at line " + lineOfCurrentToken + ", " + lookahead + '\n';
                    }
    
                    String str1 = doc.nextToken();
                    System.out.println(str1);
                    lookahead = keyExtract(str1);
                    lineOfCurrentToken = getLine(str1);
                    contents = getContents(str1);

                }
                else{
                    break;
                }
            }while(true);
            
            return true;
        }
        else{ // why if not match, we still need to pass this token?
            System.out.println("ERROR Here!" + token);
            errorMessage += "syntax error at line " + lineOfCurrentToken + ", expected token '" + token + "' is not found"+ '\n';
            
            String str = doc.nextToken();
            System.out.println(str);
            lookahead = keyExtract(str);
            lineOfCurrentToken = getLine(str);
            contents = getContents(str);

            do{
                if (lookahead.equals("inlinecmt") || lookahead.equals("blockcmt") 
                 || lookahead.equals("unterminated block comment error") || lookahead.contains("invalid")){
    
                    if (lookahead.contains("invalid")){
                        errorMessage += "syntax error at line " + lineOfCurrentToken + ", " + lookahead + '\n';
                    }

                    String str1 = doc.nextToken();
                    System.out.println(str1);
                    lookahead = keyExtract(str1);
                    lineOfCurrentToken = getLine(str1);
                    contents = getContents(str1);

                }
                else{
                    break;
                }
            }while(true);
            
            return true;
        }
        
    }

    public static String keyExtract(String token){
        return token.substring(1, token.indexOf(","));
    }

    public void invalidCounter(){
        while(lookahead.contains("invalid")){
            errorMessage += "syntax error at line " + lineOfCurrentToken + ", invalid token"+'\n';
            String str = doc.nextToken();
            lookahead = keyExtract(str);
            lineOfCurrentToken = getLine(str);
        }
        return;
    }

    public static String getContents(String token){

        int commaIndex = token.indexOf(',');

        int lineLength = String.valueOf(getLine(token)).length();

        return token.substring(commaIndex + 2, token.length() - lineLength - 3);

    }
}