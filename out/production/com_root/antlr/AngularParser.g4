//parser grammar AngularParser;
//
//options { tokenVocab=AngularLexer; }
//
//program:
//(importStatement*  componentDeclaration  classDeclaration ) EOF
//;
//
//importStatement
//: IMPORT (
//            IDENTIFIER
//            | STAR AS IDENTIFIER
//            | importSpecifier) FROM String eos
//            | IMPORT String eos
//            ;
//
//importSpecifier
//: LCURLY (IDENTIFIER (AS IDENTIFIER)? (COMMA IDENTIFIER (AS IDENTIFIER)?)*)? RCURLY;
//
//
//methodDeclaration:
//    ((modifier)? IDENTIFIER parameterList (COLON IDENTIFIER?)? block)
//     |arrowMethod;
//
//arrowMethod:
//  modifier? IDENTIFIER? parameterList  (COLON IDENTIFIER?)?  ARROW LCURLY? statement* RCURLY?;
//
//block:
//  LCURLY statement* returnStatement? RCURLY;
//
//parameterList:
//  LPAREN ((parameter (COMMA parameter)*)?) RPAREN;
//
//parameter:
//  (IDENTIFIER COLON IDENTIFIER (EQUAL literal)?)|IDENTIFIER;
//
//modifier :
//          PUBLIC
//         | PRIVATE
//         | PROTECTED
//         | READONLY
//         | STATIC
//         | ABSTRACT
//         | FINAL
//         | ASYNC
//         |EXPORT;
//
//classDeclaration
//    :(modifier)? CLASS? IDENTIFIER ((
//    EXTENDS| IMPLEMENTS) IDENTIFIER)? LCURLY (classMember)* RCURLY;
//
//classMember
//    : inputDeclaration
//    | outputDeclaration
//    | methodDeclaration
//    | propertyDeclaration
//    | variableDeclaration
//    | objectDecleration
//    | constructorDecleration
//    | ngOn;
//
//ngOn
//:(NGONINIT|NGONCHANGES) parameterList (COLON IDENTIFIER?)? block;
//
//constructorDecleration
//:CONSTRUCTOR parameterList block;
//
//inputDeclaration
//    :( INPUT LPAREN (literal)? RPAREN property) eos;
//
//outputDeclaration
//    :( OUTPUT LPAREN (literal)? RPAREN objectDecleration)eos;
//
//variableDeclaration
//    :(modifier? type)? IDENTIFIER (COLON expression)?  (EQUAL expression)? (AS IDENTIFIER)? eos;
//
//componentDeclaration:
//    COMPONENT LPAREN LCURLY (selector COMMA standalone COMMA imports COMMA url COMMA?)
//    RCURLY RPAREN ;
//
//selector:SELECTOR COLON String;
//
//standalone:STANDALONE COLON Boolean;
//
//imports:IMPORTS COLON LSBRACKET (IDENTIFIER (COMMA IDENTIFIER)*)? RSBRACKET;
//
//url:(TEMPLATEURL COLON String);
//
//type:(CONST
// | LET
// | VAR);
//
//propertyDeclaration:(modifier)? property (EQUAL expression)? eos;
//
//property:(IDENTIFIER COLON expression)|imports;
//
//objectDecleration:
//(property|objectName) EQUAL objectInit eos;
//
//objectName:
//    IDENTIFIER  objectType? ;
//
//objectInit:
//    NEW IDENTIFIER objectType?  LPAREN (expression (COMMA expression)*)? RPAREN;
//
//objectType:
//    LESS_THAN IDENTIFIER list? (COMMA IDENTIFIER list?)* GREATER_THAN
//;
//
//objectLiteral:LCURLY (property (COMMA property)*)? COMMA? RCURLY;
//
//literal
//    : (PLUS | MINUS)? Integer |(PLUS | MINUS)? Float
//    | String
//    | Boolean
//    | Null
//    | Undefined
//    |THIS;
//
//statement
//    : variableDeclaration
//    | objectDecleration
//    | ifStatement
//    | forStatement
//    | whileStatement
//    | expressionStatement;
//
//expression
//    : expression list                                   #ExpressionList//
//    | objectLiteral                                     #ObjectLiteralExpression//
//    | objectDecleration                                 #ObjectDeclarationExpression//
//    | objectName                                        #ObjectNameExpression//
//    | arrowMethod                                       #ArrowMethodExpression//
//    | expression EQUAL (dataStructure | literal)        #AssignmentExpression//
//    | THIS                                              #ThisExpression//
//    | IDENTIFIER                                        #IdentifierExpression//
//    | IDENTIFIER PLUS PLUS                              #PostIncrementExpression//
//    | IDENTIFIER MINUS MINUS                            #PostDecrementExpression//
//    | literal                                           #LiteralExpression//
//    | callingMethod                                     #CallingMethodExpression//
//    | expression DOT expression                         #DotExpression//
//    | expression compersion expression                  #ComparisonExpression//
//    | expression operator expression                    #OperatorExpression//
//    | LESS_THAN expression GREATER_THAN IDENTIFIER      #GenericTypeExpression
//    | LPAREN expression AS IDENTIFIER RPAREN            #TypeCastExpression
//    | dataStructure                                     #DataStructureExpression//
//    ;
//
//
//
//ifStatement
//    :( IF LPAREN expression  RPAREN block elseIfStatment* elseStatment?)
//    |shortIf
//    |arrowIf;
//
//elseIfStatment:ELSEIF LPAREN expression RPAREN block;
//elseStatment:ELSE block;
//
//shortIf:LPAREN? expression  RPAREN? QUESITIONMARK LPAREN?  statement RPAREN?  (shortElseIf )* shortelse ;
//shortElseIf:COLON LPAREN? expression  RPAREN? QUESITIONMARK LPAREN?  statement RPAREN?;
//shortelse:COLON LPAREN?  statement RPAREN?;
//
//arrowIf:LPAREN? expression  RPAREN? ARROW expression;
//
//forStatement
//    : FOR LPAREN (variableDeclaration | expression)? SEMI expression? SEMI expression? RPAREN block;
//
//whileStatement
//    : WHILE LPAREN expression RPAREN block;
//
//expressionStatement
//    : expression eos;
//
//returnStatement
//    : RETURN LPAREN? expression? RPAREN? eos;
//
//    callingMethod
//    :((IDENTIFIER|CATCH) LPAREN (expression (COMMA expression)*)? RPAREN) ((DOT (callingMethod|IDENTIFIER))|dataStructure)*;
//
//    dataStructure:list|map;
//
//    itemsStructures:(literal
//                    |IDENTIFIER
//                    |list
//                    |map
//                    |callingMethod);
//
//map:LCURLY ((itemsStructures COLON itemsStructures) (COMMA (itemsStructures COLON itemsStructures))*)? COMMA? RCURLY;
//
//list:LSBRACKET (itemsStructures (COMMA itemsStructures)*)? COMMA? RSBRACKET;
//
//operator
//    : EQUAL
//    | PLUS
//    | MINUS
//    | STAR
//    | DIVIDE
//    |PLUS EQUAL
//    |MINUS EQUAL;
//
//    compersion
//        :GREATER_THAN
//        |LESS_THAN
//        |GREATER_THAN_OR_EQUAL
//        |LESS_THAN_OR_EQUAL
//        |NOT_EQUAL
//        |EQUAL_TO
//        | AND
//        | OR
//        |EQUAL_TO3
//        |NOT_EQUAL2;
//    eos:SEMI?;
//
//htmlDocument
//    : scriptletOrSeaWs* XML? scriptletOrSeaWs* DTD? scriptletOrSeaWs* htmlElements*
//    ;
//
//scriptletOrSeaWs
//    : SCRIPTLET
//    | SEA_WS
//    ;
//
//htmlElements
//    : htmlMisc* htmlElement htmlMisc*
//    ;
//
//htmlElement
//    : TAG_OPEN TAG_NAME htmlAttribute* (
//        TAG_CLOSE (htmlContent TAG_OPEN TAG_SLASH TAG_NAME TAG_CLOSE)?
//        | TAG_SLASH_CLOSE
//    )
//    | SCRIPTLET
//    | script
//    | style
//    ;
//
//htmlContent
//    : htmlChardata? ((htmlElement
//    | CDATA
//    | htmlComment) htmlChardata?)*
//    ;
//
//htmlAttribute
//    : TAG_NAME (TAG_EQUALS ATTVALUE_VALUE)?
//    ;
//
//htmlChardata
//    : HTML_TEXT
//    | SEA_WS
//    ;
//
//htmlMisc
//    : htmlComment
//    | SEA_WS
//    ;
//
//htmlComment
//    : HTML_COMMENT
//    | HTML_CONDITIONAL_COMMENT
//    ;
//
//script
//    : SCRIPT_OPEN (SCRIPT_BODY | SCRIPT_SHORT_BODY)
//    ;
//
//style
//    : STYLE_OPEN (STYLE_BODY | STYLE_SHORT_BODY)
//    ;
//
parser grammar AngularParser;

options { tokenVocab=AngularLexer; }

// البرنامج الرئيسي
program
    : importStatement* componentDeclaration classDeclaration EOF      #MainProgram
    ;

importStatement
    : IMPORT IDENTIFIER FROM String eos                               #SimpleImport
    | IMPORT STAR AS IDENTIFIER FROM String eos                       #StarImport
    | IMPORT importSpecifier FROM String eos                          #ImportWithSpecifier
    | IMPORT String eos                                               #ImportFile
    ;

importSpecifier
    : LCURLY (IDENTIFIER (AS IDENTIFIER)? (COMMA IDENTIFIER (AS IDENTIFIER)?)*)? RCURLY   #ImportSpec
    ;

// تعريف الدوال
methodDeclaration
    : modifier? IDENTIFIER parameterList (COLON IDENTIFIER?)? block   #NormalMethod
    | arrowMethod                                                    #ArrowMethodm
    ;

arrowMethod
    : modifier? IDENTIFIER? parameterList (COLON IDENTIFIER?)? ARROW LCURLY? statement* RCURLY?    #ArrowMethodFull
    ;

block
    : LCURLY statement* returnStatement? RCURLY                      #BlockStatements
    ;

parameterList
    : LPAREN (parameter (COMMA parameter)*)? RPAREN                  #ParameterListFull
    ;

parameter
    : IDENTIFIER COLON IDENTIFIER (EQUAL literal)?                   #TypedParamWithDefault
    | IDENTIFIER                                                     #SimpleParam
    ;

modifier
    : PUBLIC       #PublicModifier
    | PRIVATE      #PrivateModifier
    | PROTECTED    #ProtectedModifier
    | READONLY     #ReadonlyModifier
    | STATIC       #StaticModifier
    | ABSTRACT     #AbstractModifier
    | FINAL        #FinalModifier
    | ASYNC        #AsyncModifier
    | EXPORT       #ExportModifier
    ;

classDeclaration
    : modifier? CLASS? IDENTIFIER ((EXTENDS|IMPLEMENTS) IDENTIFIER)? LCURLY classMember* RCURLY   #ClassDecl
    ;

classMember
    : inputDeclaration            #InputMember
    | outputDeclaration           #OutputMember
    | methodDeclaration           #MethodMember
    | propertyDeclaration         #PropertyMember
    | variableDeclaration         #VariableMember
    | objectDecleration           #ObjectDeclarationMember
    | constructorDecleration      #ConstructorMember
    | ngOn                        #NgOnMember
    ;

ngOn
    : NGONINIT parameterList (COLON IDENTIFIER?)? block              #NgOnInit
    | NGONCHANGES parameterList (COLON IDENTIFIER?)? block           #NgOnChanges
    ;

constructorDecleration
    : CONSTRUCTOR parameterList block                                #ConstructorDecl
    ;

inputDeclaration
    : INPUT LPAREN literal? RPAREN property eos                      #InputDecl
    ;

outputDeclaration
    : OUTPUT LPAREN literal? RPAREN objectDecleration eos            #OutputDecl
    ;

variableDeclaration
    : (modifier? type)? IDENTIFIER (COLON expression)? (EQUAL expression)? (AS IDENTIFIER)? eos   #VariableDecl
    ;

componentDeclaration
    : COMPONENT LPAREN LCURLY selector COMMA standalone COMMA imports COMMA url COMMA? RCURLY RPAREN   #ComponentDecl
    ;

selector
    : SELECTOR COLON String                                         #SelectorDecl
    ;

standalone
    : STANDALONE COLON Boolean                                      #StandaloneDecl
    ;

imports
    : IMPORTS COLON LSBRACKET (IDENTIFIER (COMMA IDENTIFIER)*)? RSBRACKET   #ImportsDecl
    ;

url
    : TEMPLATEURL
     COLON String
    ;

type
    : CONST      #ConstType
    | LET        #LetType
    | VAR        #VarType
    ;

propertyDeclaration
    : modifier? property (EQUAL expression)? eos                    #PropertyDecl
    ;

// إضافة typeName كـ Label rule
typeName
    : STRING        #StringTypeName
    | NUMBER        #NumberTypeName
    | BOOLEAN       #BooleanTypeName
    | IDENTIFIER    #IdTypeName
    ;
styleUrl:STYLEURL;
property
    : IDENTIFIER COLON typeName                                     #PropWithType
    ;

objectDecleration
    : (property | objectName) EQUAL objectInit eos                  #ObjectDecl
    ;

objectName
    : IDENTIFIER objectType?                                        #ObjectNameType
    ;

objectInit
    : NEW IDENTIFIER objectType? LPAREN (expression (COMMA expression)*)? RPAREN   #ObjectInitNew
    ;

objectType
    : LESS_THAN IDENTIFIER list? (COMMA IDENTIFIER list?)* GREATER_THAN            #ObjectTypeTemplate
    ;

objectLiteral
    : LCURLY (property (COMMA property)*)? COMMA? RCURLY             #ObjectLiteralFull
    ;

literal
    : (PLUS | MINUS)? Integer       #IntLiteral
    | (PLUS | MINUS)? Float         #FloatLiteral
    | String                        #StringLiteral
    | Boolean                       #BoolLiteral
    | Null                          #NullLiteral
    | Undefined                     #UndefinedLiteral
    | THIS                          #ThisLiteral
    ;

statement
    : variableDeclaration           #VariableStmt
    | objectDecleration             #ObjectDeclStmt
    | ifStatement                   #IfStmt
    | forStatement                  #ForStmt
    | whileStatement                #WhileStmt
    | expressionStatement           #ExpressionStmt
    ;

expression
    : expression list                                   #ExpressionList
    | objectLiteral                                     #ObjectLiteralExpression
    | objectDecleration                                 #ObjectDeclarationExpression
    | objectName                                        #ObjectNameExpression
    | arrowMethod                                       #ArrowMethodExpression
    | expression EQUAL (dataStructure | literal)        #AssignmentExpression
    | THIS                                              #ThisExpression
    | IDENTIFIER                                        #IdentifierExpression
    | IDENTIFIER PLUS PLUS                              #PostIncrementExpression
    | IDENTIFIER MINUS MINUS                            #PostDecrementExpression
    | literal                                           #LiteralExpression
    | callingMethod                                     #CallingMethodExpression
    | expression DOT expression                         #DotExpression
    | expression compersion expression                  #ComparisonExpression
    | expression operator expression                    #OperatorExpression
    | LESS_THAN expression GREATER_THAN IDENTIFIER      #GenericTypeExpression
    | LPAREN expression AS IDENTIFIER RPAREN            #TypeCastExpression
    | dataStructure                                     #DataStructureExpression
    ;

ifStatement
    : IF LPAREN expression RPAREN block elseIfStatment* elseStatment?  #NormalIf
    | shortIf                                                         #ShortIF
    | arrowIf                                                         #ArrowIF
    ;

elseIfStatment
    : ELSEIF LPAREN expression RPAREN block               #ElseIfBlock
    ;

elseStatment
    : ELSE block                                          #ElseBlock
    ;

shortIf
    : LPAREN? expression RPAREN? QUESITIONMARK LPAREN? statement RPAREN? (shortElseIf)* shortelse   #ShortIfFull
    ;

shortElseIf
    : COLON LPAREN? expression RPAREN? QUESITIONMARK LPAREN? statement RPAREN?        #ShortElseIF
    ;

shortelse
    : COLON LPAREN? statement RPAREN?                         #ShortElse
    ;

arrowIf
    : LPAREN? expression RPAREN? ARROW expression             #ArrowIfExpr
    ;

forStatement
    : FOR LPAREN (variableDeclaration | expression)? SEMI expression? SEMI expression? RPAREN block   #ForStmtFull
    ;

whileStatement
    : WHILE LPAREN expression RPAREN block                    #WhileStmtFull
    ;

expressionStatement
    : expression eos                                          #ExpressionStAtement
    ;

returnStatement
    : RETURN LPAREN? expression? RPAREN? eos                  #ReturnStAtement
    ;

callingMethod
    : (IDENTIFIER | CATCH) LPAREN (expression (COMMA expression)*)? RPAREN ((DOT (callingMethod | IDENTIFIER)) | dataStructure)*   #CallMethodExpr
    ;

dataStructure
    : list   #ListStructure
    | map    #MapStructure
    ;

itemsStructures
    : literal                #ItemsLiteral
    | IDENTIFIER             #ItemsIdentifier
    | list                   #ItemsList
    | map                    #ItemsMap
    | callingMethod          #ItemsCallingMethod
    ;

map
    : LCURLY ((itemsStructures COLON itemsStructures) (COMMA (itemsStructures COLON itemsStructures))*)? COMMA? RCURLY     #MapFull
    ;

list
    : LSBRACKET (itemsStructures (COMMA itemsStructures)*)? COMMA? RSBRACKET            #ListFull
    ;

operator
    : EQUAL             #EqualOp
    | PLUS              #PlusOp
    | MINUS             #MinusOp
    | STAR              #StarOp
    | DIVIDE            #DivideOp
    | PLUS EQUAL        #PlusEqualOp
    | MINUS EQUAL       #MinusEqualOp
    ;

compersion
    : GREATER_THAN              #GreaterThanComp
    | LESS_THAN                 #LessThanComp
    | GREATER_THAN_OR_EQUAL     #GreaterEqualComp
    | LESS_THAN_OR_EQUAL        #LessEqualComp
    | NOT_EQUAL                 #NotEqualComp
    | EQUAL_TO                  #EqualToComp
    | AND                       #AndComp
    | OR                        #OrComp
    | EQUAL_TO3                 #EqualTo3Comp
    | NOT_EQUAL2                #NotEqual2Comp
    ;

eos
    : SEMI?                   #EndOfStatement
    ;

// HTML PART

htmlDocument
    : scriptletOrSeaWs* XML? scriptletOrSeaWs* DTD? scriptletOrSeaWs* htmlElements*         #HtmlDOcument
    ;

scriptletOrSeaWs
    : SCRIPTLET           #Scriptlet
    | SEA_WS              #SeaWs
    ;

htmlElements
    : htmlMisc* htmlElement htmlMisc*             #HtmlElementsFull
    ;

htmlElement
    : TAG_OPEN TAG_NAME htmlAttribute* (TAG_CLOSE (htmlContent TAG_OPEN TAG_SLASH TAG_NAME TAG_CLOSE)? | TAG_SLASH_CLOSE)    #TagElement
    | SCRIPTLET           #ScriptletElement
    | script              #ScriptElement
    | style               #StyleElement
    ;

htmlContent
    : htmlChardata? ((htmlElement | CDATA | htmlComment) htmlChardata?)*      #HtmlContentFull
    ;

htmlAttribute
    : TAG_NAME (TAG_EQUALS ATTVALUE_VALUE)?                #HtmlAttributeFull
    ;

htmlChardata
    : HTML_TEXT            #HtmlText
    | SEA_WS               #HtmlWs
    ;

htmlMisc
    : htmlComment          #HtmlCommentMisc
    | SEA_WS               #HtmlWsMisc
    ;

htmlComment
    : HTML_COMMENT                  #HtmlCommentNode
    | HTML_CONDITIONAL_COMMENT      #HtmlConditionalComment
    ;

script
    : SCRIPT_OPEN (SCRIPT_BODY | SCRIPT_SHORT_BODY)    #ScriptFull
    ;

style
    : STYLE_OPEN (STYLE_BODY | STYLE_SHORT_BODY)       #StyleFull
    ;



