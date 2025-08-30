// Generated from C:/Users/User/Desktop/com_root/com/src/antlr/AngularParser.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link AngularParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface AngularParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by the {@code MainProgram}
	 * labeled alternative in {@link AngularParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMainProgram(AngularParser.MainProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SimpleImport}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleImport(AngularParser.SimpleImportContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StarImport}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStarImport(AngularParser.StarImportContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportWithSpecifier}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportWithSpecifier(AngularParser.ImportWithSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportFile}
	 * labeled alternative in {@link AngularParser#importStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportFile(AngularParser.ImportFileContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportSpec}
	 * labeled alternative in {@link AngularParser#importSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportSpec(AngularParser.ImportSpecContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NormalMethod}
	 * labeled alternative in {@link AngularParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalMethod(AngularParser.NormalMethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowMethodm}
	 * labeled alternative in {@link AngularParser#methodDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowMethodm(AngularParser.ArrowMethodmContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowMethodFull}
	 * labeled alternative in {@link AngularParser#arrowMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowMethodFull(AngularParser.ArrowMethodFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BlockStatements}
	 * labeled alternative in {@link AngularParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStatements(AngularParser.BlockStatementsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParameterListFull}
	 * labeled alternative in {@link AngularParser#parameterList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameterListFull(AngularParser.ParameterListFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypedParamWithDefault}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypedParamWithDefault(AngularParser.TypedParamWithDefaultContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SimpleParam}
	 * labeled alternative in {@link AngularParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleParam(AngularParser.SimpleParamContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PublicModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPublicModifier(AngularParser.PublicModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrivateModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrivateModifier(AngularParser.PrivateModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ProtectedModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProtectedModifier(AngularParser.ProtectedModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReadonlyModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReadonlyModifier(AngularParser.ReadonlyModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StaticModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStaticModifier(AngularParser.StaticModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AbstractModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAbstractModifier(AngularParser.AbstractModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FinalModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinalModifier(AngularParser.FinalModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AsyncModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAsyncModifier(AngularParser.AsyncModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExportModifier}
	 * labeled alternative in {@link AngularParser#modifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportModifier(AngularParser.ExportModifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDecl}
	 * labeled alternative in {@link AngularParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDecl(AngularParser.ClassDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InputMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputMember(AngularParser.InputMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OutputMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutputMember(AngularParser.OutputMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MethodMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodMember(AngularParser.MethodMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyMember(AngularParser.PropertyMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableMember(AngularParser.VariableMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectDeclarationMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDeclarationMember(AngularParser.ObjectDeclarationMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstructorMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorMember(AngularParser.ConstructorMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgOnMember}
	 * labeled alternative in {@link AngularParser#classMember}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgOnMember(AngularParser.NgOnMemberContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgOnInit}
	 * labeled alternative in {@link AngularParser#ngOn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgOnInit(AngularParser.NgOnInitContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NgOnChanges}
	 * labeled alternative in {@link AngularParser#ngOn}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNgOnChanges(AngularParser.NgOnChangesContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstructorDecl}
	 * labeled alternative in {@link AngularParser#constructorDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstructorDecl(AngularParser.ConstructorDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code InputDecl}
	 * labeled alternative in {@link AngularParser#inputDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInputDecl(AngularParser.InputDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OutputDecl}
	 * labeled alternative in {@link AngularParser#outputDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOutputDecl(AngularParser.OutputDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link AngularParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDecl(AngularParser.VariableDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComponentDecl}
	 * labeled alternative in {@link AngularParser#componentDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComponentDecl(AngularParser.ComponentDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SelectorDecl}
	 * labeled alternative in {@link AngularParser#selector}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectorDecl(AngularParser.SelectorDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StandaloneDecl}
	 * labeled alternative in {@link AngularParser#standalone}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStandaloneDecl(AngularParser.StandaloneDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ImportsDecl}
	 * labeled alternative in {@link AngularParser#imports}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportsDecl(AngularParser.ImportsDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#url}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUrl(AngularParser.UrlContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstType(AngularParser.ConstTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LetType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLetType(AngularParser.LetTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VarType}
	 * labeled alternative in {@link AngularParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarType(AngularParser.VarTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropertyDecl}
	 * labeled alternative in {@link AngularParser#propertyDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyDecl(AngularParser.PropertyDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringTypeName(AngularParser.StringTypeNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumberTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberTypeName(AngularParser.NumberTypeNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BooleanTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBooleanTypeName(AngularParser.BooleanTypeNameContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdTypeName}
	 * labeled alternative in {@link AngularParser#typeName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdTypeName(AngularParser.IdTypeNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link AngularParser#styleUrl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleUrl(AngularParser.StyleUrlContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PropWithType}
	 * labeled alternative in {@link AngularParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropWithType(AngularParser.PropWithTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectDecl}
	 * labeled alternative in {@link AngularParser#objectDecleration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDecl(AngularParser.ObjectDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectNameType}
	 * labeled alternative in {@link AngularParser#objectName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectNameType(AngularParser.ObjectNameTypeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectInitNew}
	 * labeled alternative in {@link AngularParser#objectInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectInitNew(AngularParser.ObjectInitNewContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectTypeTemplate}
	 * labeled alternative in {@link AngularParser#objectType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectTypeTemplate(AngularParser.ObjectTypeTemplateContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectLiteralFull}
	 * labeled alternative in {@link AngularParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteralFull(AngularParser.ObjectLiteralFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IntLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIntLiteral(AngularParser.IntLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FloatLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloatLiteral(AngularParser.FloatLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StringLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStringLiteral(AngularParser.StringLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BoolLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBoolLiteral(AngularParser.BoolLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NullLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNullLiteral(AngularParser.NullLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UndefinedLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUndefinedLiteral(AngularParser.UndefinedLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisLiteral}
	 * labeled alternative in {@link AngularParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisLiteral(AngularParser.ThisLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableStmt(AngularParser.VariableStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectDeclStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDeclStmt(AngularParser.ObjectDeclStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(AngularParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(AngularParser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(AngularParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionStmt}
	 * labeled alternative in {@link AngularParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStmt(AngularParser.ExpressionStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PostIncrementExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostIncrementExpression(AngularParser.PostIncrementExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DataStructureExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDataStructureExpression(AngularParser.DataStructureExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DotExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDotExpression(AngularParser.DotExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectLiteralExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteralExpression(AngularParser.ObjectLiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TypeCastExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeCastExpression(AngularParser.TypeCastExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LiteralExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteralExpression(AngularParser.LiteralExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallingMethodExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallingMethodExpression(AngularParser.CallingMethodExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierExpression(AngularParser.IdentifierExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowMethodExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowMethodExpression(AngularParser.ArrowMethodExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThisExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThisExpression(AngularParser.ThisExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ComparisonExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComparisonExpression(AngularParser.ComparisonExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectNameExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectNameExpression(AngularParser.ObjectNameExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AssignmentExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpression(AngularParser.AssignmentExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OperatorExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOperatorExpression(AngularParser.OperatorExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GenericTypeExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGenericTypeExpression(AngularParser.GenericTypeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PostDecrementExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPostDecrementExpression(AngularParser.PostDecrementExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectDeclarationExpression}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectDeclarationExpression(AngularParser.ObjectDeclarationExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionList}
	 * labeled alternative in {@link AngularParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionList(AngularParser.ExpressionListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NormalIf}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalIf(AngularParser.NormalIfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShortIF}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortIF(AngularParser.ShortIFContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowIF}
	 * labeled alternative in {@link AngularParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowIF(AngularParser.ArrowIFContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ElseIfBlock}
	 * labeled alternative in {@link AngularParser#elseIfStatment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseIfBlock(AngularParser.ElseIfBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ElseBlock}
	 * labeled alternative in {@link AngularParser#elseStatment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElseBlock(AngularParser.ElseBlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShortIfFull}
	 * labeled alternative in {@link AngularParser#shortIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortIfFull(AngularParser.ShortIfFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShortElseIF}
	 * labeled alternative in {@link AngularParser#shortElseIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortElseIF(AngularParser.ShortElseIFContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShortElse}
	 * labeled alternative in {@link AngularParser#shortelse}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortElse(AngularParser.ShortElseContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowIfExpr}
	 * labeled alternative in {@link AngularParser#arrowIf}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowIfExpr(AngularParser.ArrowIfExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStmtFull}
	 * labeled alternative in {@link AngularParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmtFull(AngularParser.ForStmtFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStmtFull}
	 * labeled alternative in {@link AngularParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmtFull(AngularParser.WhileStmtFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionStAtement}
	 * labeled alternative in {@link AngularParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStAtement(AngularParser.ExpressionStAtementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStAtement}
	 * labeled alternative in {@link AngularParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStAtement(AngularParser.ReturnStAtementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CallMethodExpr}
	 * labeled alternative in {@link AngularParser#callingMethod}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCallMethodExpr(AngularParser.CallMethodExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListStructure}
	 * labeled alternative in {@link AngularParser#dataStructure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListStructure(AngularParser.ListStructureContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MapStructure}
	 * labeled alternative in {@link AngularParser#dataStructure}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMapStructure(AngularParser.MapStructureContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ItemsLiteral}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemsLiteral(AngularParser.ItemsLiteralContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ItemsIdentifier}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemsIdentifier(AngularParser.ItemsIdentifierContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ItemsList}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemsList(AngularParser.ItemsListContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ItemsMap}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemsMap(AngularParser.ItemsMapContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ItemsCallingMethod}
	 * labeled alternative in {@link AngularParser#itemsStructures}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitItemsCallingMethod(AngularParser.ItemsCallingMethodContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MapFull}
	 * labeled alternative in {@link AngularParser#map}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMapFull(AngularParser.MapFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ListFull}
	 * labeled alternative in {@link AngularParser#list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitListFull(AngularParser.ListFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualOp(AngularParser.EqualOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PlusOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlusOp(AngularParser.PlusOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MinusOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinusOp(AngularParser.MinusOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StarOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStarOp(AngularParser.StarOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DivideOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDivideOp(AngularParser.DivideOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PlusEqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlusEqualOp(AngularParser.PlusEqualOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MinusEqualOp}
	 * labeled alternative in {@link AngularParser#operator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMinusEqualOp(AngularParser.MinusEqualOpContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GreaterThanComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreaterThanComp(AngularParser.GreaterThanCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LessThanComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLessThanComp(AngularParser.LessThanCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GreaterEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGreaterEqualComp(AngularParser.GreaterEqualCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LessEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLessEqualComp(AngularParser.LessEqualCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NotEqualComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotEqualComp(AngularParser.NotEqualCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EqualToComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualToComp(AngularParser.EqualToCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AndComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAndComp(AngularParser.AndCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code OrComp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOrComp(AngularParser.OrCompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EqualTo3Comp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualTo3Comp(AngularParser.EqualTo3CompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NotEqual2Comp}
	 * labeled alternative in {@link AngularParser#compersion}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNotEqual2Comp(AngularParser.NotEqual2CompContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EndOfStatement}
	 * labeled alternative in {@link AngularParser#eos}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndOfStatement(AngularParser.EndOfStatementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlDOcument}
	 * labeled alternative in {@link AngularParser#htmlDocument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlDOcument(AngularParser.HtmlDOcumentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Scriptlet}
	 * labeled alternative in {@link AngularParser#scriptletOrSeaWs}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScriptlet(AngularParser.ScriptletContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SeaWs}
	 * labeled alternative in {@link AngularParser#scriptletOrSeaWs}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSeaWs(AngularParser.SeaWsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlElementsFull}
	 * labeled alternative in {@link AngularParser#htmlElements}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlElementsFull(AngularParser.HtmlElementsFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TagElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTagElement(AngularParser.TagElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ScriptletElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScriptletElement(AngularParser.ScriptletElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ScriptElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScriptElement(AngularParser.ScriptElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StyleElement}
	 * labeled alternative in {@link AngularParser#htmlElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleElement(AngularParser.StyleElementContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlContentFull}
	 * labeled alternative in {@link AngularParser#htmlContent}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlContentFull(AngularParser.HtmlContentFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlAttributeFull}
	 * labeled alternative in {@link AngularParser#htmlAttribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlAttributeFull(AngularParser.HtmlAttributeFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlText}
	 * labeled alternative in {@link AngularParser#htmlChardata}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlText(AngularParser.HtmlTextContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlWs}
	 * labeled alternative in {@link AngularParser#htmlChardata}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlWs(AngularParser.HtmlWsContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlCommentMisc}
	 * labeled alternative in {@link AngularParser#htmlMisc}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlCommentMisc(AngularParser.HtmlCommentMiscContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlWsMisc}
	 * labeled alternative in {@link AngularParser#htmlMisc}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlWsMisc(AngularParser.HtmlWsMiscContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlCommentNode}
	 * labeled alternative in {@link AngularParser#htmlComment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlCommentNode(AngularParser.HtmlCommentNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code HtmlConditionalComment}
	 * labeled alternative in {@link AngularParser#htmlComment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHtmlConditionalComment(AngularParser.HtmlConditionalCommentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ScriptFull}
	 * labeled alternative in {@link AngularParser#script}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScriptFull(AngularParser.ScriptFullContext ctx);
	/**
	 * Visit a parse tree produced by the {@code StyleFull}
	 * labeled alternative in {@link AngularParser#style}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStyleFull(AngularParser.StyleFullContext ctx);
}