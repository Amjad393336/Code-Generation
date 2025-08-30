// Generated from C:/Users/User/Desktop/com_root/com/src/antlr/AngularParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link AngularParser}.
 */
public interface AngularParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by the {@code MainProgram}
	 * labeled alternative in {@link AngularParser#program}.
	 * @param ctx the parse tree
	 */
	void enterMainProgram(AngularParser.MainProgramContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MainProgram}
	 * labeled alternative in {@link AngularParser#program}.
	 * @param ctx the parse tree
	 */
	void exitMainProgram(AngularParser.MainProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SimpleImport}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterSimpleImport(AngularParser.SimpleImportContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SimpleImport}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitSimpleImport(AngularParser.SimpleImportContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StarImport}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterStarImport(AngularParser.StarImportContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StarImport}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitStarImport(AngularParser.StarImportContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportWithSpecifier}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportWithSpecifier(AngularParser.ImportWithSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportWithSpecifier}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportWithSpecifier(AngularParser.ImportWithSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportFile}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void enterImportFile(AngularParser.ImportFileContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportFile}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 */
	void exitImportFile(AngularParser.ImportFileContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportSpec}
	 * labeled alternative in {@link AngularParser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterImportSpec(AngularParser.ImportSpecContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportSpec}
	 * labeled alternative in {@link AngularParser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitImportSpec(AngularParser.ImportSpecContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NormalMethod}
	 * labeled alternative in {@link AngularParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterNormalMethod(AngularParser.NormalMethodContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NormalMethod}
	 * labeled alternative in {@link AngularParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitNormalMethod(AngularParser.NormalMethodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowMethodm}
	 * labeled alternative in {@link AngularParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterArrowMethodm(AngularParser.ArrowMethodmContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowMethodm}
	 * labeled alternative in {@link AngularParser#methodDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitArrowMethodm(AngularParser.ArrowMethodmContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowMethodFull}
	 * labeled alternative in {@link AngularParser#arrowMethod}.
	 * @param ctx the parse tree
	 */
	void enterArrowMethodFull(AngularParser.ArrowMethodFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowMethodFull}
	 * labeled alternative in {@link AngularParser#arrowMethod}.
	 * @param ctx the parse tree
	 */
	void exitArrowMethodFull(AngularParser.ArrowMethodFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BlockStatements}
	 * labeled alternative in {@link AngularParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlockStatements(AngularParser.BlockStatementsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BlockStatements}
	 * labeled alternative in {@link AngularParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlockStatements(AngularParser.BlockStatementsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParameterListFull}
	 * labeled alternative in {@link AngularParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void enterParameterListFull(AngularParser.ParameterListFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParameterListFull}
	 * labeled alternative in {@link AngularParser#parameterList}.
	 * @param ctx the parse tree
	 */
	void exitParameterListFull(AngularParser.ParameterListFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypedParamWithDefault}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterTypedParamWithDefault(AngularParser.TypedParamWithDefaultContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypedParamWithDefault}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitTypedParamWithDefault(AngularParser.TypedParamWithDefaultContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SimpleParam}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterSimpleParam(AngularParser.SimpleParamContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SimpleParam}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitSimpleParam(AngularParser.SimpleParamContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PublicModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterPublicModifier(AngularParser.PublicModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PublicModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitPublicModifier(AngularParser.PublicModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrivateModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterPrivateModifier(AngularParser.PrivateModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrivateModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitPrivateModifier(AngularParser.PrivateModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ProtectedModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterProtectedModifier(AngularParser.ProtectedModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ProtectedModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitProtectedModifier(AngularParser.ProtectedModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReadonlyModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterReadonlyModifier(AngularParser.ReadonlyModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReadonlyModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitReadonlyModifier(AngularParser.ReadonlyModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StaticModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterStaticModifier(AngularParser.StaticModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StaticModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitStaticModifier(AngularParser.StaticModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AbstractModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterAbstractModifier(AngularParser.AbstractModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AbstractModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitAbstractModifier(AngularParser.AbstractModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FinalModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterFinalModifier(AngularParser.FinalModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FinalModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitFinalModifier(AngularParser.FinalModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AsyncModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterAsyncModifier(AngularParser.AsyncModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AsyncModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitAsyncModifier(AngularParser.AsyncModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExportModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void enterExportModifier(AngularParser.ExportModifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExportModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 */
	void exitExportModifier(AngularParser.ExportModifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDecl}
	 * labeled alternative in {@link AngularParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDecl(AngularParser.ClassDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDecl}
	 * labeled alternative in {@link AngularParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDecl(AngularParser.ClassDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InputMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterInputMember(AngularParser.InputMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InputMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitInputMember(AngularParser.InputMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OutputMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterOutputMember(AngularParser.OutputMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OutputMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitOutputMember(AngularParser.OutputMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MethodMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterMethodMember(AngularParser.MethodMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MethodMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitMethodMember(AngularParser.MethodMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterPropertyMember(AngularParser.PropertyMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitPropertyMember(AngularParser.PropertyMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterVariableMember(AngularParser.VariableMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitVariableMember(AngularParser.VariableMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectDeclarationMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterObjectDeclarationMember(AngularParser.ObjectDeclarationMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectDeclarationMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitObjectDeclarationMember(AngularParser.ObjectDeclarationMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstructorMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterConstructorMember(AngularParser.ConstructorMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstructorMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitConstructorMember(AngularParser.ConstructorMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgOnMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void enterNgOnMember(AngularParser.NgOnMemberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgOnMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 */
	void exitNgOnMember(AngularParser.NgOnMemberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgOnInit}
	 * labeled alternative in {@link AngularParser#ngOn}.
	 * @param ctx the parse tree
	 */
	void enterNgOnInit(AngularParser.NgOnInitContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgOnInit}
	 * labeled alternative in {@link AngularParser#ngOn}.
	 * @param ctx the parse tree
	 */
	void exitNgOnInit(AngularParser.NgOnInitContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NgOnChanges}
	 * labeled alternative in {@link AngularParser#ngOn}.
	 * @param ctx the parse tree
	 */
	void enterNgOnChanges(AngularParser.NgOnChangesContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NgOnChanges}
	 * labeled alternative in {@link AngularParser#ngOn}.
	 * @param ctx the parse tree
	 */
	void exitNgOnChanges(AngularParser.NgOnChangesContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstructorDecl}
	 * labeled alternative in {@link AngularParser#constructorDecleration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDecl(AngularParser.ConstructorDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstructorDecl}
	 * labeled alternative in {@link AngularParser#constructorDecleration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDecl(AngularParser.ConstructorDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code InputDecl}
	 * labeled alternative in {@link AngularParser#inputDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterInputDecl(AngularParser.InputDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code InputDecl}
	 * labeled alternative in {@link AngularParser#inputDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitInputDecl(AngularParser.InputDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OutputDecl}
	 * labeled alternative in {@link AngularParser#outputDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterOutputDecl(AngularParser.OutputDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OutputDecl}
	 * labeled alternative in {@link AngularParser#outputDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitOutputDecl(AngularParser.OutputDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link AngularParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDecl(AngularParser.VariableDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link AngularParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDecl(AngularParser.VariableDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComponentDecl}
	 * labeled alternative in {@link AngularParser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterComponentDecl(AngularParser.ComponentDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComponentDecl}
	 * labeled alternative in {@link AngularParser#componentDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitComponentDecl(AngularParser.ComponentDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SelectorDecl}
	 * labeled alternative in {@link AngularParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelectorDecl(AngularParser.SelectorDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SelectorDecl}
	 * labeled alternative in {@link AngularParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelectorDecl(AngularParser.SelectorDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StandaloneDecl}
	 * labeled alternative in {@link AngularParser#standalone}.
	 * @param ctx the parse tree
	 */
	void enterStandaloneDecl(AngularParser.StandaloneDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StandaloneDecl}
	 * labeled alternative in {@link AngularParser#standalone}.
	 * @param ctx the parse tree
	 */
	void exitStandaloneDecl(AngularParser.StandaloneDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ImportsDecl}
	 * labeled alternative in {@link AngularParser#imports}.
	 * @param ctx the parse tree
	 */
	void enterImportsDecl(AngularParser.ImportsDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ImportsDecl}
	 * labeled alternative in {@link AngularParser#imports}.
	 * @param ctx the parse tree
	 */
	void exitImportsDecl(AngularParser.ImportsDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#url}.
	 * @param ctx the parse tree
	 */
	void enterUrl(AngularParser.UrlContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#url}.
	 * @param ctx the parse tree
	 */
	void exitUrl(AngularParser.UrlContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 */
	void enterConstType(AngularParser.ConstTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 */
	void exitConstType(AngularParser.ConstTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LetType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 */
	void enterLetType(AngularParser.LetTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LetType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 */
	void exitLetType(AngularParser.LetTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VarType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 */
	void enterVarType(AngularParser.VarTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VarType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 */
	void exitVarType(AngularParser.VarTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link AngularParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterPropertyDecl(AngularParser.PropertyDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link AngularParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitPropertyDecl(AngularParser.PropertyDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void enterStringTypeName(AngularParser.StringTypeNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void exitStringTypeName(AngularParser.StringTypeNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumberTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void enterNumberTypeName(AngularParser.NumberTypeNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumberTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void exitNumberTypeName(AngularParser.NumberTypeNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BooleanTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void enterBooleanTypeName(AngularParser.BooleanTypeNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BooleanTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void exitBooleanTypeName(AngularParser.BooleanTypeNameContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void enterIdTypeName(AngularParser.IdTypeNameContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 */
	void exitIdTypeName(AngularParser.IdTypeNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link AngularParser#styleUrl}.
	 * @param ctx the parse tree
	 */
	void enterStyleUrl(AngularParser.StyleUrlContext ctx);
	/**
	 * Exit a parse tree produced by {@link AngularParser#styleUrl}.
	 * @param ctx the parse tree
	 */
	void exitStyleUrl(AngularParser.StyleUrlContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PropWithType}
	 * labeled alternative in {@link AngularParser#property}.
	 * @param ctx the parse tree
	 */
	void enterPropWithType(AngularParser.PropWithTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PropWithType}
	 * labeled alternative in {@link AngularParser#property}.
	 * @param ctx the parse tree
	 */
	void exitPropWithType(AngularParser.PropWithTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectDecl}
	 * labeled alternative in {@link AngularParser#objectDecleration}.
	 * @param ctx the parse tree
	 */
	void enterObjectDecl(AngularParser.ObjectDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectDecl}
	 * labeled alternative in {@link AngularParser#objectDecleration}.
	 * @param ctx the parse tree
	 */
	void exitObjectDecl(AngularParser.ObjectDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectNameType}
	 * labeled alternative in {@link AngularParser#objectName}.
	 * @param ctx the parse tree
	 */
	void enterObjectNameType(AngularParser.ObjectNameTypeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectNameType}
	 * labeled alternative in {@link AngularParser#objectName}.
	 * @param ctx the parse tree
	 */
	void exitObjectNameType(AngularParser.ObjectNameTypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectInitNew}
	 * labeled alternative in {@link AngularParser#objectInit}.
	 * @param ctx the parse tree
	 */
	void enterObjectInitNew(AngularParser.ObjectInitNewContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectInitNew}
	 * labeled alternative in {@link AngularParser#objectInit}.
	 * @param ctx the parse tree
	 */
	void exitObjectInitNew(AngularParser.ObjectInitNewContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectTypeTemplate}
	 * labeled alternative in {@link AngularParser#objectType}.
	 * @param ctx the parse tree
	 */
	void enterObjectTypeTemplate(AngularParser.ObjectTypeTemplateContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectTypeTemplate}
	 * labeled alternative in {@link AngularParser#objectType}.
	 * @param ctx the parse tree
	 */
	void exitObjectTypeTemplate(AngularParser.ObjectTypeTemplateContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectLiteralFull}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteralFull(AngularParser.ObjectLiteralFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectLiteralFull}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteralFull(AngularParser.ObjectLiteralFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IntLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterIntLiteral(AngularParser.IntLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IntLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitIntLiteral(AngularParser.IntLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FloatLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterFloatLiteral(AngularParser.FloatLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FloatLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitFloatLiteral(AngularParser.FloatLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StringLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterStringLiteral(AngularParser.StringLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StringLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitStringLiteral(AngularParser.StringLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BoolLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterBoolLiteral(AngularParser.BoolLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BoolLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitBoolLiteral(AngularParser.BoolLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NullLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterNullLiteral(AngularParser.NullLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NullLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitNullLiteral(AngularParser.NullLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UndefinedLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterUndefinedLiteral(AngularParser.UndefinedLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UndefinedLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitUndefinedLiteral(AngularParser.UndefinedLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterThisLiteral(AngularParser.ThisLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitThisLiteral(AngularParser.ThisLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVariableStmt(AngularParser.VariableStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVariableStmt(AngularParser.VariableStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectDeclStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterObjectDeclStmt(AngularParser.ObjectDeclStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectDeclStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitObjectDeclStmt(AngularParser.ObjectDeclStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(AngularParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(AngularParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterForStmt(AngularParser.ForStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitForStmt(AngularParser.ForStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(AngularParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(AngularParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStmt(AngularParser.ExpressionStmtContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStmt(AngularParser.ExpressionStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PostIncrementExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostIncrementExpression(AngularParser.PostIncrementExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PostIncrementExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostIncrementExpression(AngularParser.PostIncrementExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DataStructureExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDataStructureExpression(AngularParser.DataStructureExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DataStructureExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDataStructureExpression(AngularParser.DataStructureExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DotExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDotExpression(AngularParser.DotExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DotExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDotExpression(AngularParser.DotExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteralExpression(AngularParser.ObjectLiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteralExpression(AngularParser.ObjectLiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TypeCastExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterTypeCastExpression(AngularParser.TypeCastExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TypeCastExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitTypeCastExpression(AngularParser.TypeCastExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LiteralExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterLiteralExpression(AngularParser.LiteralExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LiteralExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitLiteralExpression(AngularParser.LiteralExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CallingMethodExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterCallingMethodExpression(AngularParser.CallingMethodExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CallingMethodExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitCallingMethodExpression(AngularParser.CallingMethodExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierExpression(AngularParser.IdentifierExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierExpression(AngularParser.IdentifierExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowMethodExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterArrowMethodExpression(AngularParser.ArrowMethodExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowMethodExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitArrowMethodExpression(AngularParser.ArrowMethodExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterThisExpression(AngularParser.ThisExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitThisExpression(AngularParser.ThisExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ComparisonExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterComparisonExpression(AngularParser.ComparisonExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ComparisonExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitComparisonExpression(AngularParser.ComparisonExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectNameExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectNameExpression(AngularParser.ObjectNameExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectNameExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectNameExpression(AngularParser.ObjectNameExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpression(AngularParser.AssignmentExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpression(AngularParser.AssignmentExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OperatorExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterOperatorExpression(AngularParser.OperatorExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OperatorExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitOperatorExpression(AngularParser.OperatorExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GenericTypeExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterGenericTypeExpression(AngularParser.GenericTypeExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GenericTypeExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitGenericTypeExpression(AngularParser.GenericTypeExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PostDecrementExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPostDecrementExpression(AngularParser.PostDecrementExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PostDecrementExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPostDecrementExpression(AngularParser.PostDecrementExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectDeclarationExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterObjectDeclarationExpression(AngularParser.ObjectDeclarationExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectDeclarationExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitObjectDeclarationExpression(AngularParser.ObjectDeclarationExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionList}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionList(AngularParser.ExpressionListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionList}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionList(AngularParser.ExpressionListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NormalIf}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterNormalIf(AngularParser.NormalIfContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NormalIf}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitNormalIf(AngularParser.NormalIfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShortIF}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterShortIF(AngularParser.ShortIFContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShortIF}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitShortIF(AngularParser.ShortIFContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowIF}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterArrowIF(AngularParser.ArrowIFContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowIF}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitArrowIF(AngularParser.ArrowIFContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ElseIfBlock}
	 * labeled alternative in {@link AngularParser#elseIfStatment}.
	 * @param ctx the parse tree
	 */
	void enterElseIfBlock(AngularParser.ElseIfBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ElseIfBlock}
	 * labeled alternative in {@link AngularParser#elseIfStatment}.
	 * @param ctx the parse tree
	 */
	void exitElseIfBlock(AngularParser.ElseIfBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ElseBlock}
	 * labeled alternative in {@link AngularParser#elseStatment}.
	 * @param ctx the parse tree
	 */
	void enterElseBlock(AngularParser.ElseBlockContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ElseBlock}
	 * labeled alternative in {@link AngularParser#elseStatment}.
	 * @param ctx the parse tree
	 */
	void exitElseBlock(AngularParser.ElseBlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShortIfFull}
	 * labeled alternative in {@link AngularParser#shortIf}.
	 * @param ctx the parse tree
	 */
	void enterShortIfFull(AngularParser.ShortIfFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShortIfFull}
	 * labeled alternative in {@link AngularParser#shortIf}.
	 * @param ctx the parse tree
	 */
	void exitShortIfFull(AngularParser.ShortIfFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShortElseIF}
	 * labeled alternative in {@link AngularParser#shortElseIf}.
	 * @param ctx the parse tree
	 */
	void enterShortElseIF(AngularParser.ShortElseIFContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShortElseIF}
	 * labeled alternative in {@link AngularParser#shortElseIf}.
	 * @param ctx the parse tree
	 */
	void exitShortElseIF(AngularParser.ShortElseIFContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShortElse}
	 * labeled alternative in {@link AngularParser#shortelse}.
	 * @param ctx the parse tree
	 */
	void enterShortElse(AngularParser.ShortElseContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShortElse}
	 * labeled alternative in {@link AngularParser#shortelse}.
	 * @param ctx the parse tree
	 */
	void exitShortElse(AngularParser.ShortElseContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowIfExpr}
	 * labeled alternative in {@link AngularParser#arrowIf}.
	 * @param ctx the parse tree
	 */
	void enterArrowIfExpr(AngularParser.ArrowIfExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowIfExpr}
	 * labeled alternative in {@link AngularParser#arrowIf}.
	 * @param ctx the parse tree
	 */
	void exitArrowIfExpr(AngularParser.ArrowIfExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStmtFull}
	 * labeled alternative in {@link AngularParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStmtFull(AngularParser.ForStmtFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStmtFull}
	 * labeled alternative in {@link AngularParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStmtFull(AngularParser.ForStmtFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStmtFull}
	 * labeled alternative in {@link AngularParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmtFull(AngularParser.WhileStmtFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStmtFull}
	 * labeled alternative in {@link AngularParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmtFull(AngularParser.WhileStmtFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionStAtement}
	 * labeled alternative in {@link AngularParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStAtement(AngularParser.ExpressionStAtementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionStAtement}
	 * labeled alternative in {@link AngularParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStAtement(AngularParser.ExpressionStAtementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStAtement}
	 * labeled alternative in {@link AngularParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStAtement(AngularParser.ReturnStAtementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStAtement}
	 * labeled alternative in {@link AngularParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStAtement(AngularParser.ReturnStAtementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CallMethodExpr}
	 * labeled alternative in {@link AngularParser#callingMethod}.
	 * @param ctx the parse tree
	 */
	void enterCallMethodExpr(AngularParser.CallMethodExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CallMethodExpr}
	 * labeled alternative in {@link AngularParser#callingMethod}.
	 * @param ctx the parse tree
	 */
	void exitCallMethodExpr(AngularParser.CallMethodExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListStructure}
	 * labeled alternative in {@link AngularParser#dataStructure}.
	 * @param ctx the parse tree
	 */
	void enterListStructure(AngularParser.ListStructureContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListStructure}
	 * labeled alternative in {@link AngularParser#dataStructure}.
	 * @param ctx the parse tree
	 */
	void exitListStructure(AngularParser.ListStructureContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MapStructure}
	 * labeled alternative in {@link AngularParser#dataStructure}.
	 * @param ctx the parse tree
	 */
	void enterMapStructure(AngularParser.MapStructureContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MapStructure}
	 * labeled alternative in {@link AngularParser#dataStructure}.
	 * @param ctx the parse tree
	 */
	void exitMapStructure(AngularParser.MapStructureContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ItemsLiteral}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void enterItemsLiteral(AngularParser.ItemsLiteralContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ItemsLiteral}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void exitItemsLiteral(AngularParser.ItemsLiteralContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ItemsIdentifier}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void enterItemsIdentifier(AngularParser.ItemsIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ItemsIdentifier}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void exitItemsIdentifier(AngularParser.ItemsIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ItemsList}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void enterItemsList(AngularParser.ItemsListContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ItemsList}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void exitItemsList(AngularParser.ItemsListContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ItemsMap}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void enterItemsMap(AngularParser.ItemsMapContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ItemsMap}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void exitItemsMap(AngularParser.ItemsMapContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ItemsCallingMethod}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void enterItemsCallingMethod(AngularParser.ItemsCallingMethodContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ItemsCallingMethod}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 */
	void exitItemsCallingMethod(AngularParser.ItemsCallingMethodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MapFull}
	 * labeled alternative in {@link AngularParser#map}.
	 * @param ctx the parse tree
	 */
	void enterMapFull(AngularParser.MapFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MapFull}
	 * labeled alternative in {@link AngularParser#map}.
	 * @param ctx the parse tree
	 */
	void exitMapFull(AngularParser.MapFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ListFull}
	 * labeled alternative in {@link AngularParser#list}.
	 * @param ctx the parse tree
	 */
	void enterListFull(AngularParser.ListFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ListFull}
	 * labeled alternative in {@link AngularParser#list}.
	 * @param ctx the parse tree
	 */
	void exitListFull(AngularParser.ListFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterEqualOp(AngularParser.EqualOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitEqualOp(AngularParser.EqualOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PlusOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterPlusOp(AngularParser.PlusOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PlusOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitPlusOp(AngularParser.PlusOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MinusOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterMinusOp(AngularParser.MinusOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MinusOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitMinusOp(AngularParser.MinusOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StarOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterStarOp(AngularParser.StarOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StarOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitStarOp(AngularParser.StarOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DivideOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterDivideOp(AngularParser.DivideOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DivideOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitDivideOp(AngularParser.DivideOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PlusEqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterPlusEqualOp(AngularParser.PlusEqualOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PlusEqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitPlusEqualOp(AngularParser.PlusEqualOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MinusEqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void enterMinusEqualOp(AngularParser.MinusEqualOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MinusEqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 */
	void exitMinusEqualOp(AngularParser.MinusEqualOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GreaterThanComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterGreaterThanComp(AngularParser.GreaterThanCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GreaterThanComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitGreaterThanComp(AngularParser.GreaterThanCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LessThanComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterLessThanComp(AngularParser.LessThanCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LessThanComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitLessThanComp(AngularParser.LessThanCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GreaterEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterGreaterEqualComp(AngularParser.GreaterEqualCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GreaterEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitGreaterEqualComp(AngularParser.GreaterEqualCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LessEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterLessEqualComp(AngularParser.LessEqualCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LessEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitLessEqualComp(AngularParser.LessEqualCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NotEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterNotEqualComp(AngularParser.NotEqualCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NotEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitNotEqualComp(AngularParser.NotEqualCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EqualToComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterEqualToComp(AngularParser.EqualToCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EqualToComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitEqualToComp(AngularParser.EqualToCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AndComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterAndComp(AngularParser.AndCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AndComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitAndComp(AngularParser.AndCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code OrComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterOrComp(AngularParser.OrCompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code OrComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitOrComp(AngularParser.OrCompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EqualTo3Comp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterEqualTo3Comp(AngularParser.EqualTo3CompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EqualTo3Comp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitEqualTo3Comp(AngularParser.EqualTo3CompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NotEqual2Comp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void enterNotEqual2Comp(AngularParser.NotEqual2CompContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NotEqual2Comp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 */
	void exitNotEqual2Comp(AngularParser.NotEqual2CompContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EndOfStatement}
	 * labeled alternative in {@link AngularParser#eos}.
	 * @param ctx the parse tree
	 */
	void enterEndOfStatement(AngularParser.EndOfStatementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EndOfStatement}
	 * labeled alternative in {@link AngularParser#eos}.
	 * @param ctx the parse tree
	 */
	void exitEndOfStatement(AngularParser.EndOfStatementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlDOcument}
	 * labeled alternative in {@link AngularParser#htmlDocument}.
	 * @param ctx the parse tree
	 */
	void enterHtmlDOcument(AngularParser.HtmlDOcumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlDOcument}
	 * labeled alternative in {@link AngularParser#htmlDocument}.
	 * @param ctx the parse tree
	 */
	void exitHtmlDOcument(AngularParser.HtmlDOcumentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Scriptlet}
	 * labeled alternative in {@link AngularParser#scriptletOrSeaWs}.
	 * @param ctx the parse tree
	 */
	void enterScriptlet(AngularParser.ScriptletContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Scriptlet}
	 * labeled alternative in {@link AngularParser#scriptletOrSeaWs}.
	 * @param ctx the parse tree
	 */
	void exitScriptlet(AngularParser.ScriptletContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SeaWs}
	 * labeled alternative in {@link AngularParser#scriptletOrSeaWs}.
	 * @param ctx the parse tree
	 */
	void enterSeaWs(AngularParser.SeaWsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SeaWs}
	 * labeled alternative in {@link AngularParser#scriptletOrSeaWs}.
	 * @param ctx the parse tree
	 */
	void exitSeaWs(AngularParser.SeaWsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlElementsFull}
	 * labeled alternative in {@link AngularParser#htmlElements}.
	 * @param ctx the parse tree
	 */
	void enterHtmlElementsFull(AngularParser.HtmlElementsFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlElementsFull}
	 * labeled alternative in {@link AngularParser#htmlElements}.
	 * @param ctx the parse tree
	 */
	void exitHtmlElementsFull(AngularParser.HtmlElementsFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TagElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterTagElement(AngularParser.TagElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TagElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitTagElement(AngularParser.TagElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ScriptletElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterScriptletElement(AngularParser.ScriptletElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ScriptletElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitScriptletElement(AngularParser.ScriptletElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ScriptElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterScriptElement(AngularParser.ScriptElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ScriptElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitScriptElement(AngularParser.ScriptElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StyleElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void enterStyleElement(AngularParser.StyleElementContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StyleElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 */
	void exitStyleElement(AngularParser.StyleElementContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlContentFull}
	 * labeled alternative in {@link AngularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void enterHtmlContentFull(AngularParser.HtmlContentFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlContentFull}
	 * labeled alternative in {@link AngularParser#htmlContent}.
	 * @param ctx the parse tree
	 */
	void exitHtmlContentFull(AngularParser.HtmlContentFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlAttributeFull}
	 * labeled alternative in {@link AngularParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void enterHtmlAttributeFull(AngularParser.HtmlAttributeFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlAttributeFull}
	 * labeled alternative in {@link AngularParser#htmlAttribute}.
	 * @param ctx the parse tree
	 */
	void exitHtmlAttributeFull(AngularParser.HtmlAttributeFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlText}
	 * labeled alternative in {@link AngularParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void enterHtmlText(AngularParser.HtmlTextContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlText}
	 * labeled alternative in {@link AngularParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void exitHtmlText(AngularParser.HtmlTextContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlWs}
	 * labeled alternative in {@link AngularParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void enterHtmlWs(AngularParser.HtmlWsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlWs}
	 * labeled alternative in {@link AngularParser#htmlChardata}.
	 * @param ctx the parse tree
	 */
	void exitHtmlWs(AngularParser.HtmlWsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlCommentMisc}
	 * labeled alternative in {@link AngularParser#htmlMisc}.
	 * @param ctx the parse tree
	 */
	void enterHtmlCommentMisc(AngularParser.HtmlCommentMiscContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlCommentMisc}
	 * labeled alternative in {@link AngularParser#htmlMisc}.
	 * @param ctx the parse tree
	 */
	void exitHtmlCommentMisc(AngularParser.HtmlCommentMiscContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlWsMisc}
	 * labeled alternative in {@link AngularParser#htmlMisc}.
	 * @param ctx the parse tree
	 */
	void enterHtmlWsMisc(AngularParser.HtmlWsMiscContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlWsMisc}
	 * labeled alternative in {@link AngularParser#htmlMisc}.
	 * @param ctx the parse tree
	 */
	void exitHtmlWsMisc(AngularParser.HtmlWsMiscContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlCommentNode}
	 * labeled alternative in {@link AngularParser#htmlComment}.
	 * @param ctx the parse tree
	 */
	void enterHtmlCommentNode(AngularParser.HtmlCommentNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlCommentNode}
	 * labeled alternative in {@link AngularParser#htmlComment}.
	 * @param ctx the parse tree
	 */
	void exitHtmlCommentNode(AngularParser.HtmlCommentNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code HtmlConditionalComment}
	 * labeled alternative in {@link AngularParser#htmlComment}.
	 * @param ctx the parse tree
	 */
	void enterHtmlConditionalComment(AngularParser.HtmlConditionalCommentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code HtmlConditionalComment}
	 * labeled alternative in {@link AngularParser#htmlComment}.
	 * @param ctx the parse tree
	 */
	void exitHtmlConditionalComment(AngularParser.HtmlConditionalCommentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ScriptFull}
	 * labeled alternative in {@link AngularParser#script}.
	 * @param ctx the parse tree
	 */
	void enterScriptFull(AngularParser.ScriptFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ScriptFull}
	 * labeled alternative in {@link AngularParser#script}.
	 * @param ctx the parse tree
	 */
	void exitScriptFull(AngularParser.ScriptFullContext ctx);
	/**
	 * Enter a parse tree produced by the {@code StyleFull}
	 * labeled alternative in {@link AngularParser#style}.
	 * @param ctx the parse tree
	 */
	void enterStyleFull(AngularParser.StyleFullContext ctx);
	/**
	 * Exit a parse tree produced by the {@code StyleFull}
	 * labeled alternative in {@link AngularParser#style}.
	 * @param ctx the parse tree
	 */
	void exitStyleFull(AngularParser.StyleFullContext ctx);
}