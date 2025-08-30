package visitor;

import AST.*;

import AST.Expressions.*;

import HtmlAST.*;
import Symbol.*;
import antlr.AngularParser;
import antlr.AngularParserBaseVisitor;
import antlr.html.HtmlParser;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;


public class BaseVisitor extends AngularParserBaseVisitor <Object>{
    SymbolTable_SelectProduct symbolTableSelectProduct = new SymbolTable_SelectProduct();


    private final UndefinedVariableTable undefinedVars = new UndefinedVariableTable();
    private final TypeMismatchTable typeMismatches = new TypeMismatchTable();
    private final MissingImportTable missingImports = new MissingImportTable();
    private final IncorrectDecoratorUsageTable incorrectDecoratorUsage = new IncorrectDecoratorUsageTable();
    private final MissingReturnTable missingReturnTable = new MissingReturnTable();


    // لتعقب ما إذا كنا داخل دالة
    private boolean inMethod = false;
    private boolean currentMethodHasReturn = false;



    @Override
    public Program visitProgram(AngularParser.ProgramContext ctx) {
        // 🧹 بداية جديدة: مسح ملف الأخطاء قبل الفحص
        ErrorLogger.clear();

        Program program = new Program();

        for (int i = 0; i < ctx.children.size(); i++) {
            Object child = visit(ctx.getChild(i));
            if (child instanceof TreeNode) {
                program.addChild((TreeNode) child);
            }
        }

        // ✅ التحقق مما إذا كان تم تسجيل أي أخطاء في الملف
        if (ErrorLogger.hasErrors()) {
            System.err.println("❌ Semantic errors found. Halting AST generation.");
            ErrorLogger.printErrors();  // طباعة محتوى الملف قبل التوقف
            System.exit(1); // إيقاف التنفيذ
        }

        symbolTableSelectProduct.print();

        return program;
    }


    @Override
    public ImportStatement visitImportStatement(AngularParser.ImportStatementContext ctx) {
        ImportStatement importStatement = new ImportStatement();

        // Set the source module
        if (ctx.String() != null) {
            importStatement.setSource(ctx.String().getText().replace("\"", ""));
        }

        // Handle the different types of imports
        if (ctx.IDENTIFIER() != null) {
            // Default import
            String className = ctx.IDENTIFIER().getText();
            importStatement.setDefaultImport(className);
            missingImports.addImport(className); // ✅ سجل الاستيراد

        } else if (ctx.STAR() != null && ctx.AS() != null && ctx.IDENTIFIER() != null) {
            // Wildcard import
            ImportSpecifier.Specifier wildcardSpecifier = new ImportSpecifier.Specifier("*", ctx.IDENTIFIER().getText());
            importStatement.setWildcardImport(wildcardSpecifier);
            // في حالة * لا نعرف بالضبط أسماء الكلاسات — تجاهلها

        } else if (ctx.importSpecifier() != null) {
            // Named imports
            ImportSpecifier namedSpecifier = (ImportSpecifier) visit(ctx.importSpecifier());
            importStatement.getNamedImports().add(namedSpecifier);

            // أضف الكلاسات المسمّاة إلى المستوردات
            for (ImportSpecifier.Specifier spec : namedSpecifier.getSpecifiers()) {
                missingImports.addImport(spec.getName());
            }
        }

        return importStatement;
    }



    @Override
    public ImportSpecifier visitImportSpecifier(AngularParser.ImportSpecifierContext ctx) {
        ImportSpecifier importSpecifier = new ImportSpecifier();

        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            String id = ctx.IDENTIFIER(i).getText();
            String alias = null;

            // Check if the current identifier has an alias by inspecting the next token
            if (i + 1 < ctx.IDENTIFIER().size() && ctx.getChild(i * 2 + 1).getText().equals("as")) {
                alias = ctx.IDENTIFIER(i + 1).getText();
                i++; // Skip the alias identifier
            }
            // Add each specifier with its alias (if any)
            importSpecifier.addSpecifier(id, alias);
        }

        return importSpecifier;
    }

    @Override
    public ComponentDeclaration visitComponentDeclaration(AngularParser.ComponentDeclarationContext ctx) {
        ComponentDeclaration component = new ComponentDeclaration();

        // ✅ تحقق من صلاحية استخدام @Component على كلاس
        incorrectDecoratorUsage.checkDecoratorUsage("@Component", "class", "unknown", ctx.start.getLine());

        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);

            if (child instanceof AngularParser.SelectorContext) {
                component.setSelector((Selector) visit(child));
            } else if (child instanceof AngularParser.StandaloneContext) {
                component.setStandalone((Standalone) visit(child));
            } else if (child instanceof AngularParser.ImportsContext) {
                component.setImports((Imports) visit(child));
            } else if (child instanceof AngularParser.UrlContext) {
                if (child.getText().startsWith("templateUrl")) {
                    component.setTemplateUrl((Url) visit(child));
                } else if (child.getText().startsWith("styleUrl")) {
                    component.setStyleUrl((Url) visit(child));
                }
            }
        }

        return component;
    }



    @Override
    public Selector visitSelector(AngularParser.SelectorContext ctx) {
        return new Selector(ctx.String().getText().replace("\"", ""));
    }

    @Override
    public Standalone visitStandalone(AngularParser.StandaloneContext ctx) {
        return new Standalone(Boolean.parseBoolean(ctx.Boolean().getText()));
    }

    @Override
    public Imports visitImports(AngularParser.ImportsContext ctx) {
       Imports imports= new Imports();

        for (TerminalNode identifier : ctx.IDENTIFIER()) {
            imports.addChild(identifier.getText());
        }
        return imports;
    }

    @Override
    public Url visitUrl(AngularParser.UrlContext ctx) {
        return new Url(ctx.String().getText().replace("\"", ""));
    }




    @Override
    public Block visitBlock(AngularParser.BlockContext ctx) {
        Block block = new Block();

        // Iterate through each child in the block context
        for (ParseTree child : ctx.children) {
            // Visit each child and cast to TreeNode
            TreeNode statement = (TreeNode) visit(child);
            if (statement != null && statement instanceof Statement) {
                block.addStatment((Statement) statement);
            } else if (statement != null && statement instanceof ReturnStatement) {
                block.setReturnStatement((ReturnStatement) statement);
            }
        }

        return block;
    }

    @Override
    public ParameterList visitParameterList(AngularParser.ParameterListContext ctx) {
        // Create a new ParameterList instance
        ParameterList parameterList = new ParameterList();

        // Visit each parameter and add to the parameter list
        if (ctx.parameter() != null) {
            for (AngularParser.ParameterContext paramCtx : ctx.parameter()) {
                Parameter parameter = (Parameter) visit(paramCtx); // Visit each parameter
                parameterList.addParameter(parameter); // Add to the list
            }
        }

        return parameterList;
    }


    @Override
    public Parameter visitParameter(AngularParser.ParameterContext ctx) {
        String paramName = ctx.IDENTIFIER(0).getText();
        int line = ctx.start.getLine();
        // إذا المعامل بدون تعريف نوع (قانونياً ctx.IDENTIFIER().size()==1 فقط)
        if (ctx.getChildCount() == 1) {
            System.err.println("Line " + line + ": parameter '" + paramName + "' missing type annotation");
        }
        symbolTableSelectProduct.addRow("parameter", paramName);
        return new Parameter(paramName);
    }



    @Override
    public Object visitMethodDeclaration(AngularParser.MethodDeclarationContext ctx) {
        if (ctx.arrowMethod() != null) {
            return visit(ctx.arrowMethod());
        }

        String name = ctx.IDENTIFIER().get(0).getText();
        int line = ctx.start.getLine();

        if (ctx.modifier() != null) {
            String modifierText = ctx.modifier().getText();
            if (modifierText.contains("@Output")) {
                incorrectDecoratorUsage.checkDecoratorUsage("@Output", "method", name, line);
            }
            if (modifierText.contains("@Input")) {
                incorrectDecoratorUsage.checkDecoratorUsage("@Input", "method", name, line);
            }
        }

        undefinedVars.define(name, line);

        ParameterList params = (ParameterList) visit(ctx.parameterList());
        for (Parameter p : params.getParameters()) {
            undefinedVars.define(p.getName(), line);
        }

        // === هنا تعيد تعيين علم وجود return ===
        currentMethodHasReturn = false;

        boolean prevInMethod = inMethod;
        inMethod = true;
        Block block = (Block) visit(ctx.block());
        inMethod = prevInMethod;

        // === التحقق من وجود return ===
        String returnType = (ctx.COLON() != null && ctx.IDENTIFIER(1) != null)
                ? ctx.IDENTIFIER(1).getText()
                : null;

        // استدعاء تحقق MissingReturnTable (تحتاج تكتب هذه الدالة في الكلاس الخاص بك)
        missingReturnTable.checkMethodReturn(name, returnType, currentMethodHasReturn, line);

        return new MethodDeclaration(name, (Modifier) visit(ctx.modifier()), params, returnType, block);
    }



    @Override
    public Object visitArrowMethod(AngularParser.ArrowMethodContext ctx) {
        String name = ctx.IDENTIFIER(0) != null ? ctx.IDENTIFIER(0).getText() : null;
        int line = ctx.start.getLine();
        if (name != null) {

            undefinedVars.define(name, line);
        }

        ParameterList params = (ParameterList) visit(ctx.parameterList());

        boolean prevInMethod = inMethod;
        inMethod = true;
        ArrowMethod arrow = new ArrowMethod(
                ctx.modifier() != null ? (Modifier) visit(ctx.modifier()) : null,
                name,
                params,
                ctx.IDENTIFIER(1) != null ? ctx.IDENTIFIER(1).getText() : null
        );
        if (ctx.statement() != null) {
            ctx.statement().forEach(s -> arrow.addStatement((Statement) visit(s)));
        }
        inMethod = prevInMethod;
        return arrow;
    }

    @Override
    public Modifier visitModifier(AngularParser.ModifierContext ctx) {
        if (ctx.PUBLIC() != null) {
            return new Modifier("PUBLIC");
        } else if (ctx.PRIVATE() != null) {
            return new Modifier("PRIVATE");
        } else if (ctx.PROTECTED() != null) {
            return new Modifier("PROTECTED");
        } else if (ctx.READONLY() != null) {
            return new Modifier("READONLY");
        } else if (ctx.STATIC() != null) {
            return new Modifier("STATIC");
        } else if (ctx.ABSTRACT() != null) {
            return new Modifier("ABSTRACT");
        } else if (ctx.FINAL() != null) {
            return new Modifier("FINAL");
        } else if (ctx.ASYNC() != null) {
            return new Modifier("async");
        } else if (ctx.EXPORT() != null) {
            return new Modifier("EXPORT");
        }
        return null; // In case no match is found
    }

    @Override
    public ClassDeclaration visitClassDeclaration(AngularParser.ClassDeclarationContext ctx) {
        TreeNode modifier = ctx.modifier() != null ? (TreeNode) visit( ctx.modifier()) : null;
        String name = ctx.IDENTIFIER(0).getText();
        String parentOrInterface = null;

        if (ctx.EXTENDS() != null || ctx.IMPLEMENTS() != null) {
            parentOrInterface = ctx.IDENTIFIER(1).getText();
        }

        ClassDeclaration classDeclaration = new ClassDeclaration(modifier, name, parentOrInterface);

        if (ctx.classMember() != null) {
            for (AngularParser.ClassMemberContext memberCtx : ctx.classMember()) {
                classDeclaration.addMember((ClassMember) visit(memberCtx));
            }
        }
        symbolTableSelectProduct.addRow("class",name);

        return classDeclaration;
    }


    @Override
    public TreeNode visitClassMember(AngularParser.ClassMemberContext ctx) {
        if (ctx.inputDeclaration() != null) {
            return new ClassMember((TreeNode)visit(ctx.inputDeclaration()));
        } else if (ctx.outputDeclaration() != null) {
            return new ClassMember((TreeNode)visit(ctx.outputDeclaration()));
        } else if (ctx.methodDeclaration() != null) {
            return new ClassMember((TreeNode)visit(ctx.methodDeclaration()));
        } else if (ctx.propertyDeclaration() != null) {
            return new ClassMember((TreeNode)visit(ctx.propertyDeclaration()));
        } else if (ctx.variableDeclaration() != null) {
            return new ClassMember((TreeNode)visit(ctx.variableDeclaration()));
        } else if (ctx.objectDecleration() != null) {
            return new ClassMember((TreeNode)visit(ctx.objectDecleration()));
        } else if (ctx.constructorDecleration() != null) {
            return new ClassMember((TreeNode)visit(ctx.constructorDecleration()));
        } else if (ctx.ngOn() != null) {
            return new ClassMember((TreeNode)visit(ctx.ngOn()));
        }
        return null;
    }


    @Override
    public NgOn visitNgOn(AngularParser.NgOnContext ctx) {
        // Determine the type (NGONINIT or NGONCHANGES)
        String type = ctx.NGONINIT() != null ? ctx.NGONINIT().getText() : ctx.NGONCHANGES().getText();

        // Extract and process parameters
        ParameterList parameters = (ParameterList) visit(ctx.parameterList());

        // Determine the return type if specified
        String returnType = ctx.COLON() != null && ctx.IDENTIFIER() != null ? ctx.IDENTIFIER().getText() : null;

        // Visit the block
        Block block = ctx.block() != null ? (Block) visit(ctx.block()) : null;

        // Create and populate the NgOn node
        NgOn ngOn = new NgOn(type,parameters, returnType, block);



        return ngOn;
    }


    @Override
    public Object visitConstructorDecleration(AngularParser.ConstructorDeclerationContext ctx) {

        ParameterList parameters = (ParameterList) visit(ctx.parameterList());
            // Visit the block
            Block block = ctx.block() != null ? (Block) visit(ctx.block()) : null;

            // Create and populate the ConstructorDeclaration node
            ConstructorDeclaration constructorDeclaration = new ConstructorDeclaration(parameters,block);


            return constructorDeclaration;


    }

    @Override
    public InputDeclaration visitInputDeclaration(AngularParser.InputDeclarationContext ctx) {
        Literal literal = null;
        if (ctx.literal() != null) {
            literal = (Literal) visit(ctx.literal());
        }

        Property property = null;
        if (ctx.property() != null) {
            property = (Property) visit(ctx.property());

            // ✅ تحقق من صلاحية استخدام @Input على property
            incorrectDecoratorUsage.checkDecoratorUsage("@Input", "property", property.getName(), ctx.start.getLine());
        }

        return new InputDeclaration(literal, property);
    }



    @Override
    public OutputDeclaration visitOutputDeclaration(AngularParser.OutputDeclarationContext ctx) {
        Literal literal = ctx.literal() != null ? (Literal) visit(ctx.literal()) : null;
        ObjectDeclaration objDecl = (ObjectDeclaration) visit(ctx.objectDecleration());

        String propName = null;
        if (objDecl.getPropertyOrObjectName() instanceof Property) {
            propName = ((Property) objDecl.getPropertyOrObjectName()).getName();

            // ✅ تحقق من صلاحية استخدام @Output على property
            incorrectDecoratorUsage.checkDecoratorUsage("@Output", "property", propName, ctx.start.getLine());

            // ✅ سجل المتغير
            undefinedVars.define(propName, ctx.start.getLine());
        }

        // ✅ تحقق من أن ObjectInit يستخدم EventEmitter وليس نوعًا آخر
        ObjectInit init = objDecl.getObjectInit();
        if (init != null) {
            String className = init.getClassName();
            if (!"EventEmitter".equals(className)) {
                incorrectDecoratorUsage.addError("Line " + ctx.start.getLine() +
                        ": @Output can only be used with EventEmitter, but found: " + className);
            }
        }

        return new OutputDeclaration(literal, objDecl);
    }


    @Override
    public VariableDeclaration visitVariableDeclaration(AngularParser.VariableDeclarationContext ctx) {
        String name = ctx.IDENTIFIER(0).getText();
        int line = ctx.start.getLine();
        undefinedVars.define(name, line);

        VariableDeclaration vd = (VariableDeclaration) super.visitVariableDeclaration(ctx);

        // إذا وُجِد تهيئة مع قيمة
        if (!ctx.expression().isEmpty() && ctx.type() != null) {
            String declaredType = ctx.type().getText();
            TreeNode init = (TreeNode) visit(ctx.expression(0));
            String assignedType = init.getClass().getSimpleName();

            // فحص التوافق بين النوعين
            typeMismatches.checkAssignment(name, declaredType, assignedType, line);

            // فحص ما إذا كان نوع المتغير قد تم استيراده
            missingImports.checkTypeUsed(declaredType, line);
        }

        return vd;
    }






    @Override
    public Type visitType(AngularParser.TypeContext ctx) {

        String typeText = ctx.getText();
        return new Type(typeText);
    }

    @Override
    public PropertyDeclaration visitPropertyDeclaration(AngularParser.PropertyDeclarationContext ctx) {
        // Parse the modifier if present
        Modifier modifier = ctx.modifier() != null ? (Modifier) visit(ctx.modifier()) : null;

        // Visit the property
        Property property = (Property) visit(ctx.property());

        // ——————————————— Semantic checks ———————————————
        // سجل التعريف الدلالي للمتحوّر في جداول DuplicateDefinition و UndefinedVariable
        String name = property.getName();
        int line = ctx.start.getLine();
        undefinedVars.define(name, line);
        // —————————————————————————————————————————————————————————

        // Visit the assigned value if present
        TreeNode value = ctx.expression() != null ? (TreeNode) visit(ctx.expression()) : null;

        // Create and return the PropertyDeclaration AST node
        return new PropertyDeclaration(modifier, property, value);
    }


    @Override
    public Property visitProperty(AngularParser.PropertyContext ctx) {
        if (ctx.imports() != null) {
            Imports imports = (Imports) visit(ctx.imports());
            return new Property("imports", imports);
        }

        String name = ctx.IDENTIFIER().getText();
        TreeNode value =(TreeNode) visit(ctx.expression());
        symbolTableSelectProduct.addRow("property",name);

        return new Property(name, value);
    }




    @Override
    public ObjectDeclaration visitObjectDecleration(AngularParser.ObjectDeclerationContext ctx) {
        // Visit either a property or an objectName
        TreeNode propertyOrObjectName = (TreeNode) visit(ctx.property() != null
                ? ctx.property()
                : ctx.objectName());
        // Visit the object initializer (new ...)
        ObjectInit objectInit = (ObjectInit) visit(ctx.objectInit());

        // ——————————————— Semantic checks ———————————————
        // إذا كان الجانب الأيسر IdentifierExpression، تحقق من undefined و type-mismatch
        if (propertyOrObjectName instanceof IdentifierExpression) {
            String varName = ((IdentifierExpression) propertyOrObjectName).getName();
            int line = ctx.start.getLine();
            // متغيّر غير معرف؟
            undefinedVars.checkUsage(varName, line);
            // تعارض نوع (نفترض declaredType = "any")
            String assignedType = objectInit.getArguments().isEmpty()
                    ? "ObjectInit"
                    : objectInit.getArguments().get(0).getClass().getSimpleName();
            typeMismatches.checkAssignment(varName, "any", assignedType, line);
        }
        // —————————————————————————————————————————————————————————

        return new ObjectDeclaration(propertyOrObjectName, objectInit);
    }

    @Override
    public ObjectName visitObjectName(AngularParser.ObjectNameContext ctx) {
        String name = ctx.IDENTIFIER().getText(); // Get the IDENTIFIER
        ObjectType type = null;

        // If objectType exists, visit it
        if (ctx.objectType() != null) {
            type = (ObjectType) visit(ctx.objectType());
        }


        return new ObjectName(name, type);
    }

    @Override
    public ObjectInit visitObjectInit(AngularParser.ObjectInitContext ctx) {
        String className = ctx.IDENTIFIER().getText(); // اسم الكلاس المُنشأ
        ObjectType objectType = null;

        if (ctx.objectType() != null) {
            objectType = (ObjectType) visit(ctx.objectType());
        }

        // ✅ فحص استيراد الكلاسات المستخدمة في ObjectInit فقط
        int line = ctx.start.getLine();
        missingImports.checkTypeUsed(className, line);

        ObjectInit objectInit = new ObjectInit(className, objectType);

        if (ctx.expression() != null) {
            for (AngularParser.ExpressionContext exprCtx : ctx.expression()) {
                objectInit.addArgument((TreeNode) visit(exprCtx));
            }
        }

        return objectInit;
    }



    @Override
    public ObjectType visitObjectType(AngularParser.ObjectTypeContext ctx) {
        ObjectType objectType = new ObjectType();

        // Iterate through each IDENTIFIER and optional list
        for (int i = 0; i < ctx.IDENTIFIER().size(); i++) {
            String identifier = ctx.IDENTIFIER(i).getText();

            // Check if a list is present for this identifier
            TreeNode list = null;
            if (ctx.list(i) != null) {
                list = (TreeNode) visit(ctx.list(i));
            }

            objectType.addType(identifier, list);
        }

        return objectType;
    }


    @Override
    public ObjectLiteral visitObjectLiteral(AngularParser.ObjectLiteralContext ctx) {
        ObjectLiteral objectLiteral = new ObjectLiteral();

        // Visit each property in the object literal
        for (AngularParser.PropertyContext propertyCtx : ctx.property()) {
            Property property = (Property) visit(propertyCtx);
            objectLiteral.addProperty(property);
        }

        return objectLiteral;
    }


    @Override
    public Literal visitLiteral(AngularParser.LiteralContext ctx) {
        // Handle signed integers
        if (ctx.Integer() != null) {
            String sign = ctx.PLUS() != null ? "+" : ctx.MINUS() != null ? "-" : "";
            return new Literal(sign + ctx.Integer().getText(), "Integer");
        }

        // Handle signed floats
        if (ctx.Float() != null) {
            String sign = ctx.PLUS() != null ? "+" : ctx.MINUS() != null ? "-" : "";
            return new Literal(sign + ctx.Float().getText(), "Float");
        }

        // Handle strings
        if (ctx.String() != null) {
            return new Literal(ctx.String().getText(), "String");
        }

        // Handle booleans
        if (ctx.Boolean() != null) {
            return new Literal(Boolean.valueOf(ctx.Boolean().getText()), "Boolean");
        }

        // Handle null
        if (ctx.Null() != null) {
            return new Literal(null, "Null");
        }

        // Handle undefined
        if (ctx.Undefined() != null) {
            return new Literal("undefined", "Undefined");
        }

        // Handle 'this'
        if (ctx.THIS() != null) {
            return new Literal("this", "This");
        }

        return null; // Default case (should not be reached)
    }

    @Override
    public Statement visitStatement(AngularParser.StatementContext ctx) {
        if (ctx.variableDeclaration() != null) {
            return new Statement((TreeNode) visit(ctx.variableDeclaration()));
        } else if (ctx.objectDecleration() != null) {
            return new Statement((TreeNode)visit(ctx.objectDecleration()));
        } else if (ctx.ifStatement() != null) {
            return new Statement((TreeNode)visit(ctx.ifStatement()));
        } else if (ctx.forStatement() != null) {
            return new Statement((TreeNode)visit(ctx.forStatement()));
        } else if (ctx.whileStatement() != null) {
            return new Statement((TreeNode)visit(ctx.whileStatement()));
        } else if (ctx.expressionStatement() != null) {
            return new Statement((TreeNode)visit(ctx.expressionStatement()));
        }
        return null; // In case no match is found
    }

    @Override
    public ExpressionList visitExpressionList(AngularParser.ExpressionListContext ctx) {
        TreeNode expression = (TreeNode) visit(ctx.expression());
        ListStructure list = (ListStructure) visit(ctx.list());
        return new ExpressionList(expression, list);
    }

    @Override
    public TreeNode visitObjectLiteralExpression(AngularParser.ObjectLiteralExpressionContext ctx) {
        return new ExistingExpression((TreeNode) visit(ctx.objectLiteral())).expression;
    }

    @Override
    public TreeNode visitObjectDeclarationExpression(AngularParser.ObjectDeclarationExpressionContext ctx) {
        return new ExistingExpression((TreeNode) visit(ctx.objectDecleration())).expression;
    }

    @Override
    public Object visitObjectNameExpression(AngularParser.ObjectNameExpressionContext ctx) {
        String name = ctx.objectName().IDENTIFIER().getText();
        int line = ctx.start.getLine();

        // تجاهل الكلمات المحجوزة مثل let, const, var
        if (name.equals("let") || name.equals("const") || name.equals("var")) {
            return new ObjectName(name, null);
        }

        // فحص المتغيرات غير المعرفة فقط (لا يوجد import هنا لأن هذا ليس new ClassName())
        undefinedVars.checkUsage(name, line);

        return new ObjectName(name, null);
    }





    @Override
    public TreeNode visitArrowMethodExpression(AngularParser.ArrowMethodExpressionContext ctx) {
        return new ExistingExpression((TreeNode) visit(ctx.arrowMethod())).expression;
    }



    @Override
    public Object visitAssignmentExpression(AngularParser.AssignmentExpressionContext ctx) {
        TreeNode left = (TreeNode) visit(ctx.expression(0));
        TreeNode right;

        if (ctx.literal() != null) {
            right = (TreeNode) visit(ctx.literal());
        } else {
            right = (TreeNode) visit(ctx.dataStructure());
        }

        int line = ctx.start.getLine();

        // ✅ فحص DotExpression (مثل this.var = ...)
        if (left instanceof DotExpression) {
            DotExpression dot = (DotExpression) left;

            TreeNode dotLeft = dot.getLeft();
            TreeNode dotRight = dot.getRight();

            String varName = null;

            if (dotRight instanceof IdentifierExpression) {
                varName = ((IdentifierExpression) dotRight).getName();
            } else if (dotRight instanceof ObjectName) {
                varName = ((ObjectName) dotRight).getName();
            }

            if (dotLeft instanceof ThisExpression && varName != null) {
                undefinedVars.checkUsage(varName, line);
                typeMismatches.checkAssignment(varName, "any", right.getClass().getSimpleName(), line);
                missingImports.checkTypeUsed(right.getClass().getSimpleName(), line);
            }
        }

        // ✅ في حالة التعويض المباشر مثل: var = ...
        else if (left instanceof IdentifierExpression) {
            String varName = ((IdentifierExpression) left).getName();
            undefinedVars.checkUsage(varName, line);
            typeMismatches.checkAssignment(varName, "any", right.getClass().getSimpleName(), line);
            missingImports.checkTypeUsed(right.getClass().getSimpleName(), line);
        }

        return new AssignmentExpression(left, right);
    }







    @Override
    public Object visitThisExpression(AngularParser.ThisExpressionContext ctx) {
        return new ThisExpression();
    }

    @Override
    public TreeNode visitIdentifierExpression(AngularParser.IdentifierExpressionContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        int line = ctx.start.getLine();
        undefinedVars.checkUsage(name, line);
        return new IdentifierExpression(name);
    }


    @Override
    public Object visitPostIncrementExpression(AngularParser.PostIncrementExpressionContext ctx) {
        return new PostIncrementExpression(ctx.IDENTIFIER().getText());
    }

    @Override
    public Object visitPostDecrementExpression(AngularParser.PostDecrementExpressionContext ctx) {
        return new PostDecrementExpression(ctx.IDENTIFIER().getText());
    }

    @Override
    public TreeNode visitLiteralExpression(AngularParser.LiteralExpressionContext ctx) {

        return new ExistingExpression((TreeNode) visit(ctx.literal())).expression;
    }



    @Override
    public TreeNode visitCallingMethodExpression(AngularParser.CallingMethodExpressionContext ctx) {
        AngularParser.CallingMethodContext cm = ctx.callingMethod();
        String methodName = cm.IDENTIFIER(0).getText();
        int line = cm.start.getLine();

        // ✅ نفترض أن methodName هو متغير مستخدم (قد يكون function أو instance)، فنفحصه:
        undefinedVars.checkUsage(methodName, line);
        missingImports.checkTypeUsed(methodName, line);

        // ✅ زيارة الحجج لاستكمال شجرة AST وفحص الاستخدام
        if (cm.expression() != null) {
            cm.expression().forEach(expr -> visit(expr));
        }

        // ✅ زيارة أي chained calls بعد النقطة
        if (cm.DOT() != null) {
            for (int i = 0; i < cm.DOT().size(); i++) {
                if (cm.callingMethod(i) != null) {
                    visit(cm.callingMethod(i));
                } else if (cm.IDENTIFIER(i + 1) != null) {
                    // نحاول فحص المعرف التالي أيضاً
                    String chainedName = cm.IDENTIFIER(i + 1).getText();
                    undefinedVars.checkUsage(chainedName, line);
                    missingImports.checkTypeUsed(chainedName, line);
                } else if (cm.dataStructure(i) != null) {
                    visit(cm.dataStructure(i));
                }
            }
        }

        // ✅ بناء عقدة AST
        CallingMethod callingMethod = new CallingMethod(methodName);
        if (cm.expression() != null) {
            cm.expression().forEach(expr -> callingMethod.addArgument((TreeNode) visit(expr)));
        }
        if (cm.DOT() != null) {
            for (int i = 0; i < cm.DOT().size(); i++) {
                if (cm.callingMethod(i) != null) {
                    callingMethod.addChainedCall((TreeNode) visit(cm.callingMethod(i)));
                } else if (cm.IDENTIFIER(i + 1) != null) {
                    callingMethod.addChainedCall(cm.IDENTIFIER(i + 1).getText());
                } else if (cm.dataStructure(i) != null) {
                    callingMethod.addChainedCall((TreeNode) visit(cm.dataStructure(i)));
                }
            }
        }

        return callingMethod;
    }




    @Override
    public Object visitDotExpression(AngularParser.DotExpressionContext ctx) {
        TreeNode left = (TreeNode) visit(ctx.expression(0));
        TreeNode right = (TreeNode) visit(ctx.expression(1));

        int line = ctx.start.getLine();

        // ✅ نضيف هذا: التحقق من IdentifierExpression و ObjectName
        if (left instanceof ThisExpression) {
            String name = null;

            if (right instanceof IdentifierExpression) {
                name = ((IdentifierExpression) right).getName();
            } else if (right instanceof ObjectName) {
                name = ((ObjectName) right).getName();
            }

            if (name != null) {
                undefinedVars.checkUsage(name, line);
            }
        }

        return new DotExpression(left, right);
    }




    @Override
    public Object visitComparisonExpression(AngularParser.ComparisonExpressionContext ctx) {
        TreeNode left = (TreeNode) visit(ctx.expression(0));
        String operator = ctx.compersion().getText();
        TreeNode right = (TreeNode) visit(ctx.expression(1));
        return new ComparisonExpression(left, operator, right);
    }

    @Override
    public Object visitOperatorExpression(AngularParser.OperatorExpressionContext ctx) {
        TreeNode left = (TreeNode) visit(ctx.expression(0));
        String operator = ctx.operator().getText();
        TreeNode right = (TreeNode) visit(ctx.expression(1));
        return new OperatorExpression(left, operator, right);
    }

    @Override
    public Object visitGenericTypeExpression(AngularParser.GenericTypeExpressionContext ctx) {
        TreeNode innerExpression = (TreeNode) visit(ctx.expression());
        String identifier = ctx.IDENTIFIER().getText();
        return new GenericTypeExpression(innerExpression, identifier);
    }

    @Override
    public Object visitTypeCastExpression(AngularParser.TypeCastExpressionContext ctx) {
        TreeNode innerExpression = (TreeNode) visit(ctx.expression());
        String typeIdentifier = ctx.IDENTIFIER().getText();
        return new TypeCastExpression(innerExpression, typeIdentifier);
    }

    @Override
    public TreeNode visitDataStructureExpression(AngularParser.DataStructureExpressionContext ctx) {
        return new ExistingExpression((TreeNode) visit(ctx.dataStructure())).expression;
    }


    @Override
    public TreeNode visitIfStatement(AngularParser.IfStatementContext ctx) {
        if (ctx.shortIf() != null) {
            // Handle arrow method
            return (TreeNode) visit(ctx.shortIf());
        }
        if (ctx.arrowIf() != null) {
            // Handle arrow method
            return (TreeNode) visit(ctx.arrowIf());
        }
        // Visit the expression (condition) and block
        TreeNode condition = (TreeNode) visit(ctx.expression());
        Block block = (Block) visit(ctx.block());

        // Create the IfStatement with condition and block
        IfStatement ifStatement = new IfStatement(condition, block);

        // Visit any else-if statements and add them
        for (AngularParser.ElseIfStatmentContext elseIfCtx : ctx.elseIfStatment()) {
            ElseIfStatement elseIfStatement = (ElseIfStatement) visit(elseIfCtx);
            ifStatement.addElseIfStatement(elseIfStatement);
        }

        // Visit the else statement if it exists
        if (ctx.elseStatment() != null) {
            ElseStatement elseStatement = (ElseStatement) visit(ctx.elseStatment());
            ifStatement.setElseStatement(elseStatement);
        }

        return ifStatement;
    }


    @Override
    public TreeNode visitElseIfStatment(AngularParser.ElseIfStatmentContext ctx) {
        // Visit the expression and block inside the elseif statement
        TreeNode condition = (TreeNode) visit(ctx.expression());
        Block block = (Block) visit(ctx.block());

        // Return a new ElseIfStatement with the condition and block
        return new ElseIfStatement(condition, block);
    }


    @Override
    public TreeNode visitElseStatment(AngularParser.ElseStatmentContext ctx) {
        Block block = (Block) visit(ctx.block());

        // Return a new ElseStatement with the block
        return new ElseStatement(block);
    }

    @Override
    public TreeNode visitShortIf(AngularParser.ShortIfContext ctx) {
        // Visit the expression and statement parts of the short if
        TreeNode expression = (TreeNode) visit(ctx.expression());
        Statement statement = (Statement) visit(ctx.statement());

        // Create the ShortIf AST node
        ShortIf shortIf = new ShortIf(expression, statement);

        // Visit any short else if blocks
        for (AngularParser.ShortElseIfContext shortElseIfCtx : ctx.shortElseIf()) {
            ShortElseIf shortElseIf = (ShortElseIf) visit(shortElseIfCtx);
            shortIf.addShortElseIf(shortElseIf);
        }

        // Visit the short else block
        ShortElse shortElse = (ShortElse) visit(ctx.shortelse());
        shortIf.setShortElse(shortElse);

        return shortIf;
    }


    @Override
    public TreeNode visitShortElseIf(AngularParser.ShortElseIfContext ctx) {
        // Visit the expression and statement parts of short else if
        Expression expression = (Expression) visit(ctx.expression());
        Statement statement = (Statement) visit(ctx.statement());
        return new ShortElseIf(expression, statement);
    }

    @Override
    public TreeNode visitShortelse(AngularParser.ShortelseContext ctx) {

            // Visit the statement inside the short else and return it
            Statement statement = (Statement) visit(ctx.statement());
            return new ShortElse(statement);


    }

    @Override
    public TreeNode visitArrowIf(AngularParser.ArrowIfContext ctx) {
        // Visit the expression before the ARROW (condition)
        Expression condition = (Expression) visit(ctx.expression(0));

        // Visit the expression after the ARROW (result)
        Expression result = (Expression) visit(ctx.expression(1));

        // Create and return an ArrowIf object with the condition and result
        return new ArrowIf(condition, result);
    }


    @Override
    public TreeNode visitForStatement(AngularParser.ForStatementContext ctx) {
        // Visit the components of the for-statement
        TreeNode initializer = ctx.variableDeclaration() != null
                ? (TreeNode) visit(ctx.variableDeclaration())
                : ctx.expression(0) != null
                ? (TreeNode) visit(ctx.expression(0))
                : null;

        TreeNode condition = ctx.expression(1) != null ? (TreeNode) visit(ctx.expression(1)) : null;
        TreeNode increment = ctx.expression(2) != null ? (TreeNode) visit(ctx.expression(2)) : null;
        Block block = (Block) visit(ctx.block());

        // Create and return a ForStatement node
        return new ForStatement(initializer, condition, increment, block);
    }


    @Override
    public TreeNode visitWhileStatement(AngularParser.WhileStatementContext ctx) {
        // Visit the condition (expression) and the block
        TreeNode condition = (TreeNode) visit(ctx.expression());
        Block block = (Block) visit(ctx.block());

        // Create and return a WhileStatement node
        return new WhileStatement(condition, block);
    }


    @Override
    public Object visitExpressionStatement(AngularParser.ExpressionStatementContext ctx) {
        int line = ctx.start.getLine();

        // زيارة التعبير بداخل الـ statement
        TreeNode expr = (TreeNode) super.visit(ctx.expression());

        // نحاول استخراج اسم المتغير أو الكلاس المستخدم إن أمكن
        if (ctx.expression() instanceof AngularParser.IdentifierExpressionContext identifierExpr) {
            String name = identifierExpr.IDENTIFIER().getText();
            undefinedVars.checkUsage(name, line);
            missingImports.checkTypeUsed(name, line);
        }

        return new ExpressionStatement(expr);
    }



    @Override
    public TreeNode visitReturnStatement(AngularParser.ReturnStatementContext ctx) {
        currentMethodHasReturn = true;
        TreeNode expr = ctx.expression() != null
                ? (TreeNode) visit(ctx.expression())
                : null;
        return new ReturnStatement(expr);
    }



    @Override
    public TreeNode visitCallingMethod(AngularParser.CallingMethodContext ctx) {
        String methodName = ctx.IDENTIFIER(0) != null
                ? ctx.IDENTIFIER(0).getText()
                : ctx.CATCH().getText();
        int line = ctx.start.getLine();
        int actualArgs = ctx.expression() != null ? ctx.expression().size() : 0;



        CallingMethod callingMethod = new CallingMethod(methodName);
        if (ctx.expression() != null) {
            ctx.expression().forEach(expr ->
                    callingMethod.addArgument((TreeNode) visit(expr))
            );
        }
        return callingMethod;
    }



    @Override
    public TreeNode visitDataStructure(AngularParser.DataStructureContext ctx) {
        if (ctx.list() != null) {
            return new DataStructure((TreeNode) visit(ctx.list()));
        }
        if (ctx.map() != null) {
            return new DataStructure((TreeNode) visit(ctx.map()));
        }
        return null; // Shouldn't occur if the grammar is correctly enforced
    }

    @Override
    public TreeNode visitItemsStructures(AngularParser.ItemsStructuresContext ctx) {
        if (ctx.literal() != null) {
            return new ItemsStructures((TreeNode) visit(ctx.literal()));
        }
        if (ctx.IDENTIFIER() != null) {
            return new ItemsStructures(ctx.IDENTIFIER().getText());
        }
        if (ctx.list() != null) {
            return new ItemsStructures((TreeNode) visit(ctx.list()));
        }
        if (ctx.map() != null) {
            return new ItemsStructures((TreeNode) visit(ctx.map()));
        }
        if (ctx.callingMethod() != null) {
            return new ItemsStructures((TreeNode) visit(ctx.callingMethod()));
        }
        return null;
    }


    @Override
    public TreeNode visitMap(AngularParser.MapContext ctx) {
        MapStructure map = new MapStructure();

        if (ctx.itemsStructures().size() % 2 == 0) {
            for (int i = 0; i < ctx.itemsStructures().size(); i += 2) {
                ItemsStructures key = (ItemsStructures) visit(ctx.itemsStructures(i));
                ItemsStructures value = (ItemsStructures) visit(ctx.itemsStructures(i + 1));
                map.addEntry(key, value);
            }
        }

        return map;
    }

    @Override
    public TreeNode visitList(AngularParser.ListContext ctx) {
        ListStructure list = new ListStructure();

        if (ctx.itemsStructures() != null) {
            for (AngularParser.ItemsStructuresContext itemCtx : ctx.itemsStructures()) {
                list.addItem((ItemsStructures) visit(itemCtx));
            }
        }

        return list;
    }

    @Override
    public TreeNode visitOperator(AngularParser.OperatorContext ctx) {
        if (ctx.EQUAL() != null) return new Operator("=");
        if (ctx.getChild(0) != ctx.PLUS()&&ctx.getChild(1) == ctx.EQUAL()) return new Operator("+=");
        if (ctx.getChild(0) != ctx.MINUS()&&ctx.getChild(1) == ctx.EQUAL()) return new Operator("-=");
        if (ctx.MINUS() != null) return new Operator("-");
        if (ctx.STAR() != null) return new Operator("*");
        if (ctx.DIVIDE() != null) return new Operator("/");
        if (ctx.PLUS() != null) return new Operator("+");
        if (ctx.MINUS() != null) return new Operator("-");
        return null;
    }

    @Override
    public TreeNode visitCompersion(AngularParser.CompersionContext ctx) {
        if (ctx.GREATER_THAN() != null) return new Comparison(">");
        if (ctx.LESS_THAN() != null) return new Comparison("<");
        if (ctx.GREATER_THAN_OR_EQUAL() != null) return new Comparison(">=");
        if (ctx.LESS_THAN_OR_EQUAL() != null) return new Comparison("<=");
        if (ctx.NOT_EQUAL() != null) return new Comparison("!=");
        if (ctx.EQUAL_TO() != null) return new Comparison("==");
        if (ctx.AND() != null) return new Comparison("&&");
        if (ctx.OR() != null) return new Comparison("||");
        if (ctx.EQUAL_TO3() != null) return new Comparison("===");
        if (ctx.NOT_EQUAL2() != null) return new Comparison("!==");
        return null;
    }



    @Override
    public HtmlDocument visitHtmlDocument(AngularParser.HtmlDocumentContext ctx) {
        HtmlDocument htmlDocument = new HtmlDocument();

        // Pre-XML scriptletOrSeaWs
        for (AngularParser.ScriptletOrSeaWsContext scriptletCtx : ctx.scriptletOrSeaWs()) {

            htmlDocument.addPreXmlScriptlets(visitScriptletOrSeaWs(scriptletCtx));
        }

        // XML Declaration
        if (ctx.XML() != null) {
            htmlDocument.setXmlDeclaration(ctx.XML().getText());
        }

        // Pre-DTD scriptletOrSeaWs
        for (AngularParser.ScriptletOrSeaWsContext scriptletCtx : ctx.scriptletOrSeaWs()) {
            htmlDocument.setPreDtdScriptlets(visitScriptletOrSeaWs(scriptletCtx));
        }

        // DTD Declaration
        if (ctx.DTD() != null) {
            htmlDocument.setDtdDeclaration(ctx.DTD().getText());
        }

        // Post-DTD scriptletOrSeaWs
        for (AngularParser.ScriptletOrSeaWsContext scriptletCtx : ctx.scriptletOrSeaWs()) {
            htmlDocument.setPostDtdScriptlets(visitScriptletOrSeaWs(scriptletCtx));
        }

        System.out.println(ctx);
        // HtmlElements
        for (AngularParser.HtmlElementsContext htmlElementsCtx : ctx.htmlElements()) {
            HtmlElements htmlElements=(HtmlElements) visitHtmlElements(htmlElementsCtx);
            System.out.println("nommm");
            htmlDocument.setHtmlElements(htmlElements);
        }

        return htmlDocument;
    }


    @Override
    public ScriptletOrSeaWs visitScriptletOrSeaWs(AngularParser.ScriptletOrSeaWsContext ctx) {
        // Extract content based on the type of match
        if (ctx.SCRIPTLET() != null) {
            return new ScriptletOrSeaWs(ctx.SCRIPTLET().getText());
        } else if (ctx.SEA_WS() != null) {
            return new ScriptletOrSeaWs(ctx.SEA_WS().getText());
        } else {
            return null; // Handle unexpected case
        }
    }

    @Override
    public HtmlElements visitHtmlElements(AngularParser.HtmlElementsContext ctx) {
        HtmlElements htmlElements = new HtmlElements();

        boolean hasHtmlElement = ctx.htmlElement() != null;

        // Process preMisc (before htmlElement)
        if (hasHtmlElement) {
            for (int i = 0; i < ctx.htmlMisc().size(); i++) {
                if (ctx.htmlMisc(i) == ctx.htmlElement().getParent()) {
                    break; // Stop adding to preMisc when we reach htmlElement
                }
                TreeNode preMisc = (TreeNode) visit(ctx.htmlMisc(i));
                htmlElements.addPreMisc(preMisc);
            }
        }

        // Process the main htmlElement
        if (hasHtmlElement) {
            HtmlElement htmlElement = (HtmlElement) visit(ctx.htmlElement());
            htmlElements.setHtmlElement(htmlElement);
        }

        // Process postMisc (after htmlElement)
        if (hasHtmlElement) {
            boolean startPostMisc = false;
            for (AngularParser.HtmlMiscContext miscContext : ctx.htmlMisc()) {
                if (startPostMisc) {
                    HtmlMisc postMisc = (HtmlMisc) visit(miscContext);
                    htmlElements.addPostMisc(postMisc);
                }
                if (miscContext == ctx.htmlElement().getParent()) {
                    startPostMisc = true;
                }
            }
        }

        return htmlElements;
    }
    @Override
    public HtmlElement visitHtmlElement(AngularParser.HtmlElementContext ctx) {
        HtmlElement htmlElement = new HtmlElement();

        // Handle opening tag name
        if (ctx.TAG_NAME(0) != null) {
            htmlElement.setTagName(ctx.TAG_NAME(0).getText());
        } else {
            System.err.println("Warning: Missing opening TAG_NAME in HtmlElement.");
            htmlElement.setTagName("unknown");
        }

        // Handle attributes
        if (ctx.htmlAttribute() != null) {
            for (AngularParser.HtmlAttributeContext attrCtx : ctx.htmlAttribute()) {
                htmlElement.getAttributes().add(visitHtmlAttribute(attrCtx));
            }
        }

        // Handle closing tag name
        if (ctx.TAG_NAME(1) != null) {
            htmlElement.setClosingTagName(ctx.TAG_NAME(1).getText());
        } else {
            System.err.println("Warning: Missing closing TAG_NAME in HtmlElement.");
        }

        return htmlElement;
    }


    @Override
    public TreeNode visitHtmlContent(AngularParser.HtmlContentContext ctx) {
        HtmlContent content = new HtmlContent();

        // Process htmlChardata (text and whitespace)
        if (ctx.htmlChardata() != null) {
            for (AngularParser.HtmlChardataContext chardataCtx : ctx.htmlChardata()) {
                HtmlChardata chardata = (HtmlChardata) visit(chardataCtx);
                content.addChardata(chardata);
            }
        }

        // Process htmlElements and comments
        for (int i = 0; i < ctx.children.size(); i++) {
            if (ctx.getChild(i) instanceof HtmlParser.HtmlElementContext) {
                HtmlElement htmlElement = (HtmlElement) visit(ctx.getChild(i));
                content.addHtmlElement(htmlElement);
            } else if (ctx.getChild(i) instanceof HtmlParser.HtmlCommentContext) {
                HtmlComment comment = (HtmlComment) visit(ctx.getChild(i));
                content.addHtmlComment(comment);
            } else {
                // Check for CDATA-like content manually in the text
                String nodeText = ctx.getChild(i).getText();
                if (nodeText.startsWith("<![CDATA[") && nodeText.endsWith("]]>")) {
                    String cdataText = nodeText.substring(9, nodeText.length() - 3); // Remove <![CDATA[ and ]]>
                    CDATA cdata = new CDATA(cdataText);
                    content.addCdata(cdata);
                }
            }
        }

        return content;
    }

    @Override
    public TreeNode visitHtmlAttribute(AngularParser.HtmlAttributeContext ctx) {
        // Extract the attribute name
        String name = ctx.TAG_NAME().getText();

        // Check if the attribute has a value (TAG_EQUALS followed by ATTVALUE_VALUE)
        if (ctx.ATTVALUE_VALUE() != null) {
            String value = ctx.ATTVALUE_VALUE().getText();
            return new HtmlAttribute(name, value);
        }

        // If no value is present, return an attribute with only the name (e.g., "checked")
        return new HtmlAttribute(name);
    }
    @Override
    public TreeNode visitHtmlChardata(AngularParser.HtmlChardataContext ctx) {
        // Check if it's whitespace (SEA_WS)
        if (ctx.SEA_WS() != null) {
            String whitespaceContent = ctx.SEA_WS().getText();
            return new HtmlChardata(whitespaceContent, true);
        }

        // Otherwise, it must be HTML text (HTML_TEXT)
        String htmlTextContent = ctx.HTML_TEXT().getText();
        return new HtmlChardata(htmlTextContent);
    }
    @Override
    public TreeNode visitHtmlMisc(AngularParser.HtmlMiscContext ctx) {
        // Check if it's a comment
        if (ctx.htmlComment() != null) {
            // Visit the htmlComment and return it
            return visitHtmlComment(ctx.htmlComment());
        }

        // Otherwise, it must be whitespace (SEA_WS)
        String whitespaceContent = ctx.SEA_WS().getText();
        return new HtmlMisc(whitespaceContent, true);
    }
    @Override
    public TreeNode visitHtmlComment(AngularParser.HtmlCommentContext ctx) {
        // Check if it's a conditional comment (e.g., <!--[if IE]> comment <![endif]-->)
        boolean isConditional = ctx.HTML_CONDITIONAL_COMMENT() != null;

        // Get the comment content
        String commentContent = isConditional
                ? ctx.HTML_CONDITIONAL_COMMENT().getText()
                : ctx.HTML_COMMENT().getText();

        // Return a new HtmlComment AST node
        return new HtmlComment(commentContent, isConditional);
    }

    @Override
    public TreeNode visitScript(AngularParser.ScriptContext ctx) {
        // Check if the body is short or full
        boolean isShortBody = ctx.getText().contains("</>"); // Just an example, adjust accordingly
        String scriptContent = ctx.SCRIPT_BODY() != null ? ctx.SCRIPT_BODY().getText() : ctx.SCRIPT_SHORT_BODY().getText();

        // Return a new Script AST node
        return new Script(scriptContent, isShortBody);
    }

    @Override
    public TreeNode visitStyle(AngularParser.StyleContext ctx) {
        // Check if the body is short or full
        boolean isShortBody = ctx.getText().contains("</>"); // Just an example, adjust accordingly
        String styleContent = ctx.STYLE_BODY() != null ? ctx.STYLE_BODY().getText() : ctx.STYLE_SHORT_BODY().getText();

        // Return a new Style AST node
        return new Style(styleContent, isShortBody);
    }
}