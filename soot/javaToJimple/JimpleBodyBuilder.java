// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JimpleBodyBuilder.java

package soot.javaToJimple;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import polyglot.ast.ArrayAccess;
import polyglot.ast.ArrayInit;
import polyglot.ast.Assert;
import polyglot.ast.Assign;
import polyglot.ast.Binary;
import polyglot.ast.Block;
import polyglot.ast.BooleanLit;
import polyglot.ast.Branch;
import polyglot.ast.Call;
import polyglot.ast.Case;
import polyglot.ast.Cast;
import polyglot.ast.Catch;
import polyglot.ast.CharLit;
import polyglot.ast.ClassDecl;
import polyglot.ast.ClassLit;
import polyglot.ast.Conditional;
import polyglot.ast.ConstructorCall;
import polyglot.ast.Do;
import polyglot.ast.Empty;
import polyglot.ast.Eval;
import polyglot.ast.Expr;
import polyglot.ast.Field;
import polyglot.ast.FieldDecl;
import polyglot.ast.FloatLit;
import polyglot.ast.For;
import polyglot.ast.Formal;
import polyglot.ast.If;
import polyglot.ast.Instanceof;
import polyglot.ast.IntLit;
import polyglot.ast.Labeled;
import polyglot.ast.Lit;
import polyglot.ast.LocalClassDecl;
import polyglot.ast.LocalDecl;
import polyglot.ast.New;
import polyglot.ast.NewArray;
import polyglot.ast.Node;
import polyglot.ast.NullLit;
import polyglot.ast.ProcedureCall;
import polyglot.ast.Receiver;
import polyglot.ast.Return;
import polyglot.ast.Special;
import polyglot.ast.Stmt;
import polyglot.ast.StringLit;
import polyglot.ast.Switch;
import polyglot.ast.SwitchBlock;
import polyglot.ast.Synchronized;
import polyglot.ast.Throw;
import polyglot.ast.Try;
import polyglot.ast.TypeNode;
import polyglot.ast.Unary;
import polyglot.ast.While;
import polyglot.types.ArrayType;
import polyglot.types.ClassType;
import polyglot.types.ConstructorInstance;
import polyglot.types.FieldInstance;
import polyglot.types.Flags;
import polyglot.types.LocalInstance;
import polyglot.types.MemberInstance;
import polyglot.types.MethodInstance;
import polyglot.types.NullType;
import polyglot.types.PrimitiveType;
import polyglot.types.ProcedureInstance;
import polyglot.types.Type;
import polyglot.util.IdentityKey;
import polyglot.util.Position;
import soot.BooleanType;
import soot.ByteType;
import soot.CharType;
import soot.DoubleType;
import soot.FastHierarchy;
import soot.FloatType;
import soot.IntType;
import soot.Local;
import soot.LocalGenerator;
import soot.LongType;
import soot.MethodSource;
import soot.Modifier;
import soot.PrimType;
import soot.RefType;
import soot.Scene;
import soot.ShortType;
import soot.SootClass;
import soot.SootField;
import soot.SootFieldRef;
import soot.SootMethod;
import soot.SootMethodRef;
import soot.Unit;
import soot.UnitPatchingChain;
import soot.Value;
import soot.ValueBox;
import soot.VoidType;
import soot.jimple.ArrayRef;
import soot.jimple.AssignStmt;
import soot.jimple.BinopExpr;
import soot.jimple.CastExpr;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.ConditionExpr;
import soot.jimple.Constant;
import soot.jimple.DoubleConstant;
import soot.jimple.EnterMonitorStmt;
import soot.jimple.EqExpr;
import soot.jimple.ExitMonitorStmt;
import soot.jimple.FieldRef;
import soot.jimple.FloatConstant;
import soot.jimple.GeExpr;
import soot.jimple.GtExpr;
import soot.jimple.IdentityStmt;
import soot.jimple.IfStmt;
import soot.jimple.InstanceFieldRef;
import soot.jimple.InstanceInvokeExpr;
import soot.jimple.InstanceOfExpr;
import soot.jimple.IntConstant;
import soot.jimple.InvokeExpr;
import soot.jimple.InvokeStmt;
import soot.jimple.Jimple;
import soot.jimple.JimpleBody;
import soot.jimple.LeExpr;
import soot.jimple.LengthExpr;
import soot.jimple.LongConstant;
import soot.jimple.LookupSwitchStmt;
import soot.jimple.LtExpr;
import soot.jimple.NeExpr;
import soot.jimple.NegExpr;
import soot.jimple.NewArrayExpr;
import soot.jimple.NewExpr;
import soot.jimple.NewMultiArrayExpr;
import soot.jimple.NopStmt;
import soot.jimple.NullConstant;
import soot.jimple.ReturnStmt;
import soot.jimple.SpecialInvokeExpr;
import soot.jimple.StaticFieldRef;
import soot.jimple.StringConstant;
import soot.jimple.TableSwitchStmt;
import soot.jimple.ThrowStmt;
import soot.jimple.VirtualInvokeExpr;
import soot.jimple.XorExpr;
import soot.tagkit.EnclosingTag;
import soot.tagkit.ParamNamesTag;
import soot.tagkit.SyntheticTag;
import soot.tagkit.ThrowCreatedByCompilerTag;
import soot.util.Chain;

// Referenced classes of package soot.javaToJimple:
//            AbstractJimpleBodyBuilder, PolyglotMethodSource, PrivateFieldAccMethodSource, PrivateFieldSetMethodSource, 
//            PrivateMethodAccMethodSource, AnonLocalClassInfo, BiMap, Util, 
//            InitialResolver

public class JimpleBodyBuilder extends AbstractJimpleBodyBuilder
{

    public JimpleBodyBuilder()
    {
        endControlNoop = new Stack();
        condControlNoop = new Stack();
        trueNoop = new Stack();
        falseNoop = new Stack();
        localsMap = new HashMap();
        getThisMap = new HashMap();
        paramRefCount = 0;
        inLeftOr = 0;
    }

    public JimpleBody createJimpleBody(Block block, List formals, SootMethod sootMethod)
    {
        createBody(sootMethod);
        lg = Scene.v().createLocalGenerator(body);
        if(!Modifier.isStatic(sootMethod.getModifiers()))
        {
            RefType type = sootMethod.getDeclaringClass().getType();
            specialThisLocal = Jimple.v().newLocal("this", type);
            body.getLocals().add(specialThisLocal);
            soot.jimple.ThisRef thisRef = Jimple.v().newThisRef(type);
            soot.jimple.Stmt thisStmt = Jimple.v().newIdentityStmt(specialThisLocal, thisRef);
            body.getUnits().add(thisStmt);
        }
        int formalsCounter = 0;
        int outerIndex = sootMethod.getDeclaringClass().getName().lastIndexOf("$");
        if(outerIndex != -1 && sootMethod.getName().equals("<init>"))
        {
            SootField this0Field = sootMethod.getDeclaringClass().getFieldByNameUnsafe("this$0");
            if(this0Field != null)
            {
                SootClass outerClass = ((RefType)this0Field.getType()).getSootClass();
                Local outerLocal = lg.generateLocal(outerClass.getType());
                soot.jimple.ParameterRef paramRef = Jimple.v().newParameterRef(outerClass.getType(), formalsCounter);
                paramRefCount++;
                soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(outerLocal, paramRef);
                stmt.addTag(new EnclosingTag());
                body.getUnits().add(stmt);
                ((PolyglotMethodSource)sootMethod.getSource()).setOuterClassThisInit(outerLocal);
                outerClassParamLocal = outerLocal;
                formalsCounter++;
            }
        }
        if(formals != null)
        {
            String formalNames[] = new String[formals.size()];
            for(Iterator formalsIt = formals.iterator(); formalsIt.hasNext();)
            {
                Formal formal = (Formal)formalsIt.next();
                createFormal(formal, formalsCounter);
                formalNames[formalsCounter] = formal.name();
                formalsCounter++;
            }

            body.getMethod().addTag(new ParamNamesTag(formalNames));
        }
        ArrayList finalsList = ((PolyglotMethodSource)body.getMethod().getSource()).getFinalsList();
        if(finalsList != null)
        {
            for(Iterator finalsIt = finalsList.iterator(); finalsIt.hasNext();)
            {
                SootField sf = (SootField)finalsIt.next();
                soot.jimple.ParameterRef paramRef = Jimple.v().newParameterRef(sf.getType(), formalsCounter);
                paramRefCount++;
                soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(lg.generateLocal(sf.getType()), paramRef);
                body.getUnits().add(stmt);
                formalsCounter++;
            }

        }
        createBlock(block);
        if(sootMethod.getName().equals("<clinit>"))
        {
            handleAssert(sootMethod);
            handleStaticFieldInits(sootMethod);
            handleStaticInitializerBlocks(sootMethod);
        }
        boolean hasReturn = false;
        if(block != null)
        {
            Iterator it = block.statements().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Object next = it.next();
                if(next instanceof Return)
                    hasReturn = true;
            } while(true);
        }
        soot.Type retType = body.getMethod().getReturnType();
        if(!hasReturn && (retType instanceof VoidType))
        {
            soot.jimple.Stmt retStmt = Jimple.v().newReturnVoidStmt();
            body.getUnits().add(retStmt);
        }
        if(exceptionTable != null)
        {
            for(Iterator trapsIt = exceptionTable.iterator(); trapsIt.hasNext(); body.getTraps().add(trapsIt.next()));
        }
        return body;
    }

    private void handleAssert(SootMethod sootMethod)
    {
        if(!((PolyglotMethodSource)sootMethod.getSource()).hasAssert())
        {
            return;
        } else
        {
            ((PolyglotMethodSource)sootMethod.getSource()).addAssertInits(body);
            return;
        }
    }

    private void handleFieldInits(SootMethod sootMethod)
    {
        ArrayList fieldInits = ((PolyglotMethodSource)sootMethod.getSource()).getFieldInits();
        if(fieldInits != null)
            handleFieldInits(fieldInits);
    }

    protected void handleFieldInits(ArrayList fieldInits)
    {
        Expr initExpr;
        AssignStmt assign;
        for(Iterator fieldInitsIt = fieldInits.iterator(); fieldInitsIt.hasNext(); Util.addLnPosTags(assign.getRightOpBox(), initExpr.position()))
        {
            FieldDecl field = (FieldDecl)fieldInitsIt.next();
            String fieldName = field.name();
            initExpr = field.init();
            SootClass currentClass = body.getMethod().getDeclaringClass();
            SootFieldRef sootField = Scene.v().makeFieldRef(currentClass, fieldName, Util.getSootType(field.type().type()), field.flags().isStatic());
            Local base = specialThisLocal;
            FieldRef fieldRef = Jimple.v().newInstanceFieldRef(base, sootField);
            Value sootExpr;
            if(initExpr instanceof ArrayInit)
                sootExpr = getArrayInitLocal((ArrayInit)initExpr, field.type().type());
            else
                sootExpr = base().createAggressiveExpr(initExpr, false, false);
            if(sootExpr instanceof ConditionExpr)
                sootExpr = handleCondBinExpr((ConditionExpr)sootExpr);
            if(sootExpr instanceof Local)
                assign = Jimple.v().newAssignStmt(fieldRef, sootExpr);
            else
            if(sootExpr instanceof Constant)
                assign = Jimple.v().newAssignStmt(fieldRef, sootExpr);
            else
                throw new RuntimeException("fields must assign to local or constant only");
            body.getUnits().add(assign);
            Util.addLnPosTags(assign, initExpr.position());
        }

    }

    private void handleOuterClassThisInit(SootMethod sootMethod)
    {
        SootField this0Field = body.getMethod().getDeclaringClass().getFieldByNameUnsafe("this$0");
        if(this0Field != null)
        {
            FieldRef fieldRef = Jimple.v().newInstanceFieldRef(specialThisLocal, this0Field.makeRef());
            AssignStmt stmt = Jimple.v().newAssignStmt(fieldRef, outerClassParamLocal);
            body.getUnits().add(stmt);
        }
    }

    private void handleStaticFieldInits(SootMethod sootMethod)
    {
        ArrayList staticFieldInits = ((PolyglotMethodSource)sootMethod.getSource()).getStaticFieldInits();
        if(staticFieldInits != null)
        {
            Expr initExpr;
            soot.jimple.Stmt assign;
            for(Iterator staticFieldInitsIt = staticFieldInits.iterator(); staticFieldInitsIt.hasNext(); Util.addLnPosTags(assign, initExpr.position()))
            {
                FieldDecl field = (FieldDecl)staticFieldInitsIt.next();
                String fieldName = field.name();
                initExpr = field.init();
                SootClass currentClass = body.getMethod().getDeclaringClass();
                SootFieldRef sootField = Scene.v().makeFieldRef(currentClass, fieldName, Util.getSootType(field.type().type()), field.flags().isStatic());
                FieldRef fieldRef = Jimple.v().newStaticFieldRef(sootField);
                Value sootExpr;
                if(initExpr instanceof ArrayInit)
                {
                    sootExpr = getArrayInitLocal((ArrayInit)initExpr, field.type().type());
                } else
                {
                    sootExpr = base().createAggressiveExpr(initExpr, false, false);
                    if(sootExpr instanceof ConditionExpr)
                        sootExpr = handleCondBinExpr((ConditionExpr)sootExpr);
                }
                assign = Jimple.v().newAssignStmt(fieldRef, sootExpr);
                body.getUnits().add(assign);
            }

        }
    }

    private void handleInitializerBlocks(SootMethod sootMethod)
    {
        ArrayList initializerBlocks = ((PolyglotMethodSource)sootMethod.getSource()).getInitializerBlocks();
        if(initializerBlocks != null)
            handleStaticBlocks(initializerBlocks);
    }

    protected void handleStaticBlocks(ArrayList initializerBlocks)
    {
        for(Iterator initBlocksIt = initializerBlocks.iterator(); initBlocksIt.hasNext(); createBlock((Block)initBlocksIt.next()));
    }

    private void handleStaticInitializerBlocks(SootMethod sootMethod)
    {
        ArrayList staticInitializerBlocks = ((PolyglotMethodSource)sootMethod.getSource()).getStaticInitializerBlocks();
        if(staticInitializerBlocks != null)
        {
            for(Iterator staticInitBlocksIt = staticInitializerBlocks.iterator(); staticInitBlocksIt.hasNext(); createBlock((Block)staticInitBlocksIt.next()));
        }
    }

    private void createBody(SootMethod sootMethod)
    {
        body = Jimple.v().newBody(sootMethod);
        sootMethod.setActiveBody(body);
    }

    private void createBlock(Block block)
    {
        if(block == null)
            return;
        for(Iterator it = block.statements().iterator(); it.hasNext();)
        {
            Object next = it.next();
            if(next instanceof Stmt)
                createStmt((Stmt)next);
            else
                throw new RuntimeException("Unexpected - Unhandled Node");
        }

    }

    private Local createCatchFormal(Formal formal)
    {
        soot.Type sootType = Util.getSootType(formal.type().type());
        Local formalLocal = createLocal(formal.localInstance());
        CaughtExceptionRef exceptRef = Jimple.v().newCaughtExceptionRef();
        soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(formalLocal, exceptRef);
        body.getUnits().add(stmt);
        Util.addLnPosTags(stmt, formal.position());
        Util.addLnPosTags(((IdentityStmt)stmt).getRightOpBox(), formal.position());
        String names[] = {
            formal.name()
        };
        stmt.addTag(new ParamNamesTag(names));
        return formalLocal;
    }

    private void createFormal(Formal formal, int counter)
    {
        soot.Type sootType = Util.getSootType(formal.type().type());
        Local formalLocal = createLocal(formal.localInstance());
        soot.jimple.ParameterRef paramRef = Jimple.v().newParameterRef(sootType, counter);
        paramRefCount++;
        soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(formalLocal, paramRef);
        body.getUnits().add(stmt);
        Util.addLnPosTags(((IdentityStmt)stmt).getRightOpBox(), formal.position());
        Util.addLnPosTags(stmt, formal.position());
    }

    private Value createLiteral(Lit lit)
    {
        if(lit instanceof IntLit)
        {
            IntLit intLit = (IntLit)lit;
            long litValue = intLit.value();
            if(intLit.kind() == IntLit.INT)
                return IntConstant.v((int)litValue);
            else
                return LongConstant.v(litValue);
        }
        if(lit instanceof StringLit)
        {
            String litValue = ((StringLit)lit).value();
            return StringConstant.v(litValue);
        }
        if(lit instanceof NullLit)
            return NullConstant.v();
        if(lit instanceof FloatLit)
        {
            FloatLit floatLit = (FloatLit)lit;
            double litValue = floatLit.value();
            if(floatLit.kind() == FloatLit.DOUBLE)
                return DoubleConstant.v(floatLit.value());
            else
                return FloatConstant.v((float)floatLit.value());
        }
        if(lit instanceof CharLit)
        {
            char litValue = ((CharLit)lit).value();
            return IntConstant.v(litValue);
        }
        if(lit instanceof BooleanLit)
        {
            boolean litValue = ((BooleanLit)lit).value();
            if(litValue)
                return IntConstant.v(1);
            else
                return IntConstant.v(0);
        }
        if(lit instanceof ClassLit)
            return getSpecialClassLitLocal((ClassLit)lit);
        else
            throw new RuntimeException((new StringBuilder()).append("Unknown Literal - Unhandled: ").append(lit.getClass()).toString());
    }

    private Local createLocal(LocalInstance localInst)
    {
        soot.Type sootType = Util.getSootType(localInst.type());
        String name = localInst.name();
        Local sootLocal = createLocal(name, sootType);
        localsMap.put(new IdentityKey(localInst), sootLocal);
        return sootLocal;
    }

    private Local createLocal(String name, soot.Type sootType)
    {
        Local sootLocal = Jimple.v().newLocal(name, sootType);
        body.getLocals().add(sootLocal);
        return sootLocal;
    }

    private Local getLocal(polyglot.ast.Local local)
    {
        return getLocal(local.localInstance());
    }

    private Local getLocal(LocalInstance li)
    {
        if(localsMap.containsKey(new IdentityKey(li)))
        {
            Local sootLocal = (Local)localsMap.get(new IdentityKey(li));
            return sootLocal;
        }
        if(body.getMethod().getDeclaringClass().declaresField((new StringBuilder()).append("val$").append(li.name()).toString(), Util.getSootType(li.type())))
        {
            Local fieldLocal = generateLocal(li.type());
            SootFieldRef field = Scene.v().makeFieldRef(body.getMethod().getDeclaringClass(), (new StringBuilder()).append("val$").append(li.name()).toString(), Util.getSootType(li.type()), false);
            FieldRef fieldRef = Jimple.v().newInstanceFieldRef(specialThisLocal, field);
            AssignStmt assign = Jimple.v().newAssignStmt(fieldLocal, fieldRef);
            body.getUnits().add(assign);
            return fieldLocal;
        }
        SootClass currentClass = body.getMethod().getDeclaringClass();
        boolean fieldFound = false;
        while(!fieldFound) 
        {
            if(!currentClass.declaresFieldByName("this$0"))
                throw new RuntimeException((new StringBuilder()).append("Trying to get field val$").append(li.name()).append(" from some outer class but can't access the outer class of: ").append(currentClass.getName()).append("! current class contains fields: ").append(currentClass.getFields()).toString());
            SootClass outerClass = ((RefType)currentClass.getFieldByName("this$0").getType()).getSootClass();
            if(outerClass.declaresField((new StringBuilder()).append("val$").append(li.name()).toString(), Util.getSootType(li.type())))
                fieldFound = true;
            currentClass = outerClass;
        }
        SootMethod methToInvoke = makeLiFieldAccessMethod(currentClass, li);
        ArrayList methParams = new ArrayList();
        methParams.add(getThis(currentClass.getType()));
        Local res = Util.getPrivateAccessFieldInvoke(methToInvoke.makeRef(), methParams, body, lg);
        return res;
    }

    private SootMethod makeLiFieldAccessMethod(SootClass classToInvoke, LocalInstance li)
    {
        String name = (new StringBuilder()).append("access$").append(InitialResolver.v().getNextPrivateAccessCounter()).append("00").toString();
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(classToInvoke.getType());
        SootMethod meth = Scene.v().makeSootMethod(name, paramTypes, Util.getSootType(li.type()), 8);
        classToInvoke.addMethod(meth);
        PrivateFieldAccMethodSource src = new PrivateFieldAccMethodSource(Util.getSootType(li.type()), (new StringBuilder()).append("val$").append(li.name()).toString(), false, classToInvoke);
        meth.setActiveBody(src.getBody(meth, null));
        meth.addTag(new SyntheticTag());
        return meth;
    }

    protected void createStmt(Stmt stmt)
    {
        if(stmt instanceof Eval)
            base().createAggressiveExpr(((Eval)stmt).expr(), false, false);
        else
        if(stmt instanceof If)
            createIf2((If)stmt);
        else
        if(stmt instanceof LocalDecl)
            createLocalDecl((LocalDecl)stmt);
        else
        if(stmt instanceof Block)
            createBlock((Block)stmt);
        else
        if(stmt instanceof While)
            createWhile2((While)stmt);
        else
        if(stmt instanceof Do)
            createDo2((Do)stmt);
        else
        if(stmt instanceof For)
            createForLoop2((For)stmt);
        else
        if(stmt instanceof Switch)
            createSwitch((Switch)stmt);
        else
        if(stmt instanceof Return)
            createReturn((Return)stmt);
        else
        if(stmt instanceof Branch)
            createBranch((Branch)stmt);
        else
        if(stmt instanceof ConstructorCall)
            createConstructorCall((ConstructorCall)stmt);
        else
        if(!(stmt instanceof Empty))
            if(stmt instanceof Throw)
                createThrow((Throw)stmt);
            else
            if(stmt instanceof Try)
                createTry((Try)stmt);
            else
            if(stmt instanceof Labeled)
                createLabeled((Labeled)stmt);
            else
            if(stmt instanceof Synchronized)
                createSynchronized((Synchronized)stmt);
            else
            if(stmt instanceof Assert)
                createAssert((Assert)stmt);
            else
            if(stmt instanceof LocalClassDecl)
                createLocalClassDecl((LocalClassDecl)stmt);
            else
                throw new RuntimeException((new StringBuilder()).append("Unhandled Stmt: ").append(stmt.getClass()).toString());
    }

    private boolean needSootIf(Value sootCond)
    {
        return !(sootCond instanceof IntConstant) || ((IntConstant)sootCond).value != 1;
    }

    private void createIf2(If ifExpr)
    {
        NopStmt endTgt = Jimple.v().newNopStmt();
        NopStmt brchTgt = Jimple.v().newNopStmt();
        Expr condition = ifExpr.cond();
        createBranchingExpr(condition, brchTgt, false);
        Stmt consequence = ifExpr.consequent();
        createStmt(consequence);
        soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(endTgt);
        body.getUnits().add(goto1);
        body.getUnits().add(brchTgt);
        Stmt alternative = ifExpr.alternative();
        if(alternative != null)
            createStmt(alternative);
        body.getUnits().add(endTgt);
    }

    private void createBranchingExpr(Expr expr, soot.jimple.Stmt tgt, boolean boto)
    {
        if((expr instanceof Binary) && ((Binary)expr).operator() == Binary.COND_AND)
        {
            Binary cond_and = (Binary)expr;
            if(boto)
            {
                soot.jimple.Stmt t1 = Jimple.v().newNopStmt();
                createBranchingExpr(cond_and.left(), t1, false);
                createBranchingExpr(cond_and.right(), tgt, true);
                body.getUnits().add(t1);
            } else
            {
                createBranchingExpr(cond_and.left(), tgt, false);
                createBranchingExpr(cond_and.right(), tgt, false);
            }
        } else
        if((expr instanceof Binary) && ((Binary)expr).operator() == Binary.COND_OR)
        {
            Binary cond_or = (Binary)expr;
            if(boto)
            {
                createBranchingExpr(cond_or.left(), tgt, true);
                createBranchingExpr(cond_or.right(), tgt, true);
            } else
            {
                soot.jimple.Stmt t1 = Jimple.v().newNopStmt();
                createBranchingExpr(cond_or.left(), t1, true);
                createBranchingExpr(cond_or.right(), tgt, false);
                body.getUnits().add(t1);
            }
        } else
        if((expr instanceof Unary) && ((Unary)expr).operator() == Unary.NOT)
        {
            Unary not = (Unary)expr;
            createBranchingExpr(not.expr(), tgt, !boto);
        } else
        {
            Value sootCond = base().createAggressiveExpr(expr, false, false);
            boolean needIf = needSootIf(sootCond);
            if(needIf)
            {
                if(!(sootCond instanceof ConditionExpr))
                {
                    if(!boto)
                        sootCond = Jimple.v().newEqExpr(sootCond, IntConstant.v(0));
                    else
                        sootCond = Jimple.v().newNeExpr(sootCond, IntConstant.v(0));
                } else
                {
                    sootCond = handleDFLCond((ConditionExpr)sootCond);
                    if(!boto)
                        sootCond = reverseCondition((ConditionExpr)sootCond);
                }
                IfStmt ifStmt = Jimple.v().newIfStmt(sootCond, tgt);
                body.getUnits().add(ifStmt);
                Util.addLnPosTags(ifStmt.getConditionBox(), expr.position());
                Util.addLnPosTags(ifStmt, expr.position());
            } else
            if((sootCond instanceof IntConstant) && (((IntConstant)sootCond).value == 1) == boto)
            {
                soot.jimple.GotoStmt gotoStmt = Jimple.v().newGotoStmt(tgt);
                body.getUnits().add(gotoStmt);
                Util.addLnPosTags(gotoStmt, expr.position());
            }
        }
    }

    private void createWhile2(While whileStmt)
    {
        soot.jimple.Stmt brchTgt = Jimple.v().newNopStmt();
        soot.jimple.Stmt beginTgt = Jimple.v().newNopStmt();
        body.getUnits().add(beginTgt);
        endControlNoop.push(Jimple.v().newNopStmt());
        condControlNoop.push(Jimple.v().newNopStmt());
        soot.jimple.Stmt continueStmt = (soot.jimple.Stmt)condControlNoop.pop();
        body.getUnits().add(continueStmt);
        condControlNoop.push(continueStmt);
        Expr condition = whileStmt.cond();
        createBranchingExpr(condition, brchTgt, false);
        createStmt(whileStmt.body());
        soot.jimple.GotoStmt gotoLoop = Jimple.v().newGotoStmt(beginTgt);
        body.getUnits().add(gotoLoop);
        body.getUnits().add((Unit)endControlNoop.pop());
        body.getUnits().add(brchTgt);
        condControlNoop.pop();
    }

    private void createDo2(Do doStmt)
    {
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        body.getUnits().add(noop1);
        endControlNoop.push(Jimple.v().newNopStmt());
        condControlNoop.push(Jimple.v().newNopStmt());
        createStmt(doStmt.body());
        soot.jimple.Stmt continueStmt = (soot.jimple.Stmt)condControlNoop.pop();
        body.getUnits().add(continueStmt);
        condControlNoop.push(continueStmt);
        if(labelMap != null && labelMap.containsKey(doStmt))
            body.getUnits().add((Unit)labelMap.get(doStmt));
        Expr condition = doStmt.cond();
        createBranchingExpr(condition, noop1, true);
        body.getUnits().add((Unit)endControlNoop.pop());
        condControlNoop.pop();
    }

    private void createForLoop2(For forStmt)
    {
        endControlNoop.push(Jimple.v().newNopStmt());
        condControlNoop.push(Jimple.v().newNopStmt());
        for(Iterator initsIt = forStmt.inits().iterator(); initsIt.hasNext(); createStmt((Stmt)initsIt.next()));
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        body.getUnits().add(noop2);
        Expr condition = forStmt.cond();
        if(condition != null)
            createBranchingExpr(condition, noop1, false);
        createStmt(forStmt.body());
        body.getUnits().add((Unit)condControlNoop.pop());
        if(labelMap != null && labelMap.containsKey(forStmt))
            body.getUnits().add((Unit)labelMap.get(forStmt));
        for(Iterator itersIt = forStmt.iters().iterator(); itersIt.hasNext(); createStmt((Stmt)itersIt.next()));
        soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(noop2);
        body.getUnits().add(goto1);
        body.getUnits().add(noop1);
        body.getUnits().add((Unit)endControlNoop.pop());
    }

    private void createLocalDecl(LocalDecl localDecl)
    {
        String name = localDecl.name();
        LocalInstance localInst = localDecl.localInstance();
        Value lhs = createLocal(localInst);
        Expr expr = localDecl.init();
        if(expr != null)
        {
            Value rhs;
            if(expr instanceof ArrayInit)
                rhs = getArrayInitLocal((ArrayInit)expr, localInst.type());
            else
                rhs = base().createAggressiveExpr(expr, false, false);
            if(rhs instanceof ConditionExpr)
                rhs = handleCondBinExpr((ConditionExpr)rhs);
            AssignStmt stmt = Jimple.v().newAssignStmt(lhs, rhs);
            body.getUnits().add(stmt);
            Util.addLnPosTags(stmt, localDecl.position());
            if(localDecl.position() != null)
            {
                Util.addLnPosTags(stmt.getLeftOpBox(), localDecl.position().line(), localDecl.position().endLine(), localDecl.position().endColumn() - name.length(), localDecl.position().endColumn());
                if(expr != null)
                    Util.addLnPosTags(stmt, localDecl.position().line(), expr.position().endLine(), localDecl.position().column(), expr.position().endColumn());
                else
                    Util.addLnPosTags(stmt, localDecl.position().line(), localDecl.position().endLine(), localDecl.position().column(), localDecl.position().endColumn());
            }
            if(expr != null)
                Util.addLnPosTags(stmt.getRightOpBox(), expr.position());
        }
    }

    private void createSwitch(Switch switchStmt)
    {
        Expr value = switchStmt.expr();
        Value sootValue = base().createAggressiveExpr(value, false, false);
        if(switchStmt.elements().size() == 0)
            return;
        soot.jimple.Stmt defaultTarget = null;
        Case caseArray[] = new Case[switchStmt.elements().size()];
        soot.jimple.Stmt targetsArray[] = new soot.jimple.Stmt[switchStmt.elements().size()];
        ArrayList targets = new ArrayList();
        HashMap targetsMap = new HashMap();
        int counter = 0;
        Iterator it = switchStmt.elements().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object next = it.next();
            if(next instanceof Case)
            {
                soot.jimple.Stmt noop = Jimple.v().newNopStmt();
                if(!((Case)next).isDefault())
                {
                    targets.add(noop);
                    caseArray[counter] = (Case)next;
                    targetsArray[counter] = noop;
                    counter++;
                    targetsMap.put(next, noop);
                } else
                {
                    defaultTarget = noop;
                }
            }
        } while(true);
        int lowIndex = 0;
        int highIndex = 0;
        for(int i = 0; i < counter; i++)
        {
            for(int j = i + 1; j < counter; j++)
                if(caseArray[j].value() < caseArray[i].value())
                {
                    Case tempCase = caseArray[i];
                    soot.jimple.Stmt tempTarget = targetsArray[i];
                    caseArray[i] = caseArray[j];
                    targetsArray[i] = targetsArray[j];
                    caseArray[j] = tempCase;
                    targetsArray[j] = tempTarget;
                }

        }

        ArrayList sortedTargets = new ArrayList();
        for(int i = 0; i < counter; i++)
            sortedTargets.add(targetsArray[i]);

        boolean hasDefaultTarget = true;
        if(defaultTarget == null)
        {
            soot.jimple.Stmt noop = Jimple.v().newNopStmt();
            defaultTarget = noop;
            hasDefaultTarget = false;
        }
        soot.jimple.Stmt sootSwitchStmt;
        if(isLookupSwitch(switchStmt))
        {
            ArrayList values = new ArrayList();
            for(int i = 0; i < counter; i++)
                if(!caseArray[i].isDefault())
                    values.add(IntConstant.v((int)caseArray[i].value()));

            LookupSwitchStmt lookupStmt = Jimple.v().newLookupSwitchStmt(sootValue, values, sortedTargets, defaultTarget);
            Util.addLnPosTags(lookupStmt.getKeyBox(), value.position());
            sootSwitchStmt = lookupStmt;
        } else
        {
            long lowVal = 0L;
            long highVal = 0L;
            boolean unknown = true;
            it = switchStmt.elements().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                Object next = it.next();
                if((next instanceof Case) && !((Case)next).isDefault())
                {
                    long temp = ((Case)next).value();
                    if(unknown)
                    {
                        highVal = temp;
                        lowVal = temp;
                        unknown = false;
                    }
                    if(temp > highVal)
                        highVal = temp;
                    if(temp < lowVal)
                        lowVal = temp;
                }
            } while(true);
            TableSwitchStmt tableStmt = Jimple.v().newTableSwitchStmt(sootValue, (int)lowVal, (int)highVal, sortedTargets, defaultTarget);
            Util.addLnPosTags(tableStmt.getKeyBox(), value.position());
            sootSwitchStmt = tableStmt;
        }
        body.getUnits().add(sootSwitchStmt);
        Util.addLnPosTags(sootSwitchStmt, switchStmt.position());
        endControlNoop.push(Jimple.v().newNopStmt());
        it = switchStmt.elements().iterator();
        Iterator targetsIt = targets.iterator();
        while(it.hasNext()) 
        {
            Object next = it.next();
            if(next instanceof Case)
            {
                if(!((Case)next).isDefault())
                    body.getUnits().add((Unit)targetsMap.get(next));
                else
                    body.getUnits().add(defaultTarget);
            } else
            {
                SwitchBlock blockStmt = (SwitchBlock)next;
                createBlock(blockStmt);
            }
        }
        if(!hasDefaultTarget)
            body.getUnits().add(defaultTarget);
        body.getUnits().add((Unit)endControlNoop.pop());
    }

    private boolean isLookupSwitch(Switch switchStmt)
    {
        int lowest = 0;
        int highest = 0;
        int counter = 0;
        Iterator it = switchStmt.elements().iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object next = it.next();
            if(next instanceof Case)
            {
                Case caseStmt = (Case)next;
                if(!caseStmt.isDefault())
                {
                    int caseValue = (int)caseStmt.value();
                    if(caseValue <= lowest || counter == 0)
                        lowest = caseValue;
                    if(caseValue >= highest || counter == 0)
                        highest = caseValue;
                    counter++;
                }
            }
        } while(true);
        return counter - 1 != highest - lowest;
    }

    private void createBranch(Branch branchStmt)
    {
        if(tryStack != null && !tryStack.isEmpty())
        {
            Try currentTry = (Try)tryStack.pop();
            if(currentTry.finallyBlock() != null)
            {
                createBlock(currentTry.finallyBlock());
                tryStack.push(currentTry);
            } else
            {
                tryStack.push(currentTry);
            }
        }
        if(catchStack != null && !catchStack.isEmpty())
        {
            Try currentTry = (Try)catchStack.pop();
            if(currentTry.finallyBlock() != null)
            {
                createBlock(currentTry.finallyBlock());
                catchStack.push(currentTry);
            } else
            {
                catchStack.push(currentTry);
            }
        }
        body.getUnits().add(Jimple.v().newNopStmt());
        if(branchStmt.kind() == Branch.BREAK)
        {
            if(branchStmt.label() == null)
            {
                soot.jimple.Stmt gotoEndNoop = (soot.jimple.Stmt)endControlNoop.pop();
                if(monitorStack != null)
                {
                    Stack putBack = new Stack();
                    ExitMonitorStmt emStmt;
                    for(; !monitorStack.isEmpty(); body.getUnits().add(emStmt))
                    {
                        Local exitVal = (Local)monitorStack.pop();
                        putBack.push(exitVal);
                        emStmt = Jimple.v().newExitMonitorStmt(exitVal);
                    }

                    for(; !putBack.isEmpty(); monitorStack.push(putBack.pop()));
                }
                soot.jimple.Stmt gotoEnd = Jimple.v().newGotoStmt(gotoEndNoop);
                endControlNoop.push(gotoEndNoop);
                body.getUnits().add(gotoEnd);
                Util.addLnPosTags(gotoEnd, branchStmt.position());
            } else
            {
                soot.jimple.Stmt gotoLabel = Jimple.v().newGotoStmt((Unit)labelBreakMap.get(branchStmt.label()));
                body.getUnits().add(gotoLabel);
                Util.addLnPosTags(gotoLabel, branchStmt.position());
            }
        } else
        if(branchStmt.kind() == Branch.CONTINUE)
            if(branchStmt.label() == null)
            {
                soot.jimple.Stmt gotoCondNoop = (soot.jimple.Stmt)condControlNoop.pop();
                if(monitorStack != null)
                {
                    Stack putBack = new Stack();
                    ExitMonitorStmt emStmt;
                    for(; !monitorStack.isEmpty(); body.getUnits().add(emStmt))
                    {
                        Local exitVal = (Local)monitorStack.pop();
                        putBack.push(exitVal);
                        emStmt = Jimple.v().newExitMonitorStmt(exitVal);
                    }

                    for(; !putBack.isEmpty(); monitorStack.push(putBack.pop()));
                }
                soot.jimple.Stmt gotoCond = Jimple.v().newGotoStmt(gotoCondNoop);
                condControlNoop.push(gotoCondNoop);
                body.getUnits().add(gotoCond);
                Util.addLnPosTags(gotoCond, branchStmt.position());
            } else
            {
                soot.jimple.Stmt gotoLabel = Jimple.v().newGotoStmt((Unit)labelContinueMap.get(branchStmt.label()));
                body.getUnits().add(gotoLabel);
                Util.addLnPosTags(gotoLabel, branchStmt.position());
            }
    }

    private void createLabeled(Labeled labeledStmt)
    {
        String label = labeledStmt.label();
        Stmt stmt = labeledStmt.statement();
        soot.jimple.Stmt noop = Jimple.v().newNopStmt();
        if(!(stmt instanceof For) && !(stmt instanceof Do))
            body.getUnits().add(noop);
        if(labelMap == null)
            labelMap = new HashMap();
        labelMap.put(stmt, noop);
        if(labelBreakMap == null)
            labelBreakMap = new HashMap();
        if(labelContinueMap == null)
            labelContinueMap = new HashMap();
        labelContinueMap.put(label, noop);
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        labelBreakMap.put(label, noop2);
        createStmt(stmt);
        body.getUnits().add(noop2);
    }

    private void createAssert(Assert assertStmt)
    {
        Local testLocal = lg.generateLocal(BooleanType.v());
        SootFieldRef assertField = Scene.v().makeFieldRef(body.getMethod().getDeclaringClass(), "$assertionsDisabled", BooleanType.v(), true);
        FieldRef assertFieldRef = Jimple.v().newStaticFieldRef(assertField);
        AssignStmt fieldAssign = Jimple.v().newAssignStmt(testLocal, assertFieldRef);
        body.getUnits().add(fieldAssign);
        NopStmt nop1 = Jimple.v().newNopStmt();
        ConditionExpr cond1 = Jimple.v().newNeExpr(testLocal, IntConstant.v(0));
        IfStmt testIf = Jimple.v().newIfStmt(cond1, nop1);
        body.getUnits().add(testIf);
        if(!(assertStmt.cond() instanceof BooleanLit) || ((BooleanLit)assertStmt.cond()).value())
        {
            Value sootCond = base().createAggressiveExpr(assertStmt.cond(), false, false);
            boolean needIf = needSootIf(sootCond);
            if(!(sootCond instanceof ConditionExpr))
                sootCond = Jimple.v().newEqExpr(sootCond, IntConstant.v(1));
            else
                sootCond = handleDFLCond((ConditionExpr)sootCond);
            if(needIf)
            {
                IfStmt ifStmt = Jimple.v().newIfStmt(sootCond, nop1);
                body.getUnits().add(ifStmt);
                Util.addLnPosTags(ifStmt.getConditionBox(), assertStmt.cond().position());
                Util.addLnPosTags(ifStmt, assertStmt.position());
            }
        }
        Local failureLocal = lg.generateLocal(RefType.v("java.lang.AssertionError"));
        NewExpr newExpr = Jimple.v().newNewExpr(RefType.v("java.lang.AssertionError"));
        AssignStmt newAssign = Jimple.v().newAssignStmt(failureLocal, newExpr);
        body.getUnits().add(newAssign);
        ArrayList paramTypes = new ArrayList();
        ArrayList params = new ArrayList();
        if(assertStmt.errorMessage() != null)
        {
            Value errorExpr = base().createAggressiveExpr(assertStmt.errorMessage(), false, false);
            if(errorExpr instanceof ConditionExpr)
                errorExpr = handleCondBinExpr((ConditionExpr)errorExpr);
            soot.Type errorType = errorExpr.getType();
            if(assertStmt.errorMessage().type().isChar())
                errorType = CharType.v();
            if(errorType instanceof IntType)
                paramTypes.add(IntType.v());
            else
            if(errorType instanceof LongType)
                paramTypes.add(LongType.v());
            else
            if(errorType instanceof FloatType)
                paramTypes.add(FloatType.v());
            else
            if(errorType instanceof DoubleType)
                paramTypes.add(DoubleType.v());
            else
            if(errorType instanceof CharType)
                paramTypes.add(CharType.v());
            else
            if(errorType instanceof BooleanType)
                paramTypes.add(BooleanType.v());
            else
            if(errorType instanceof ShortType)
                paramTypes.add(IntType.v());
            else
            if(errorType instanceof ByteType)
                paramTypes.add(IntType.v());
            else
                paramTypes.add(Scene.v().getSootClass(Scene.v().getObjectType().toString()).getType());
            params.add(errorExpr);
        }
        SootMethodRef methToInvoke = Scene.v().makeMethodRef(Scene.v().getSootClass("java.lang.AssertionError"), "<init>", paramTypes, VoidType.v(), false);
        SpecialInvokeExpr invokeExpr = Jimple.v().newSpecialInvokeExpr(failureLocal, methToInvoke, params);
        InvokeStmt invokeStmt = Jimple.v().newInvokeStmt(invokeExpr);
        body.getUnits().add(invokeStmt);
        if(assertStmt.errorMessage() != null)
            Util.addLnPosTags(invokeExpr.getArgBox(0), assertStmt.errorMessage().position());
        ThrowStmt throwStmt = Jimple.v().newThrowStmt(failureLocal);
        body.getUnits().add(throwStmt);
        body.getUnits().add(nop1);
    }

    private void createSynchronized(Synchronized synchStmt)
    {
        Value sootExpr = base().createAggressiveExpr(synchStmt.expr(), false, false);
        EnterMonitorStmt enterMon = Jimple.v().newEnterMonitorStmt(sootExpr);
        body.getUnits().add(enterMon);
        if(beforeReturn == null)
            beforeReturn = new ArrayList();
        if(afterReturn == null)
            afterReturn = new ArrayList();
        beforeReturn.add(new ArrayList());
        afterReturn.add(new ArrayList());
        if(monitorStack == null)
            monitorStack = new Stack();
        monitorStack.push(sootExpr);
        Util.addLnPosTags(enterMon.getOpBox(), synchStmt.expr().position());
        Util.addLnPosTags(enterMon, synchStmt.expr().position());
        soot.jimple.Stmt startNoop = Jimple.v().newNopStmt();
        body.getUnits().add(startNoop);
        createBlock(synchStmt.body());
        ExitMonitorStmt exitMon = Jimple.v().newExitMonitorStmt(sootExpr);
        body.getUnits().add(exitMon);
        monitorStack.pop();
        Util.addLnPosTags(exitMon.getOpBox(), synchStmt.expr().position());
        Util.addLnPosTags(exitMon, synchStmt.expr().position());
        soot.jimple.Stmt endSynchNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt gotoEnd = Jimple.v().newGotoStmt(endSynchNoop);
        soot.jimple.Stmt endNoop = Jimple.v().newNopStmt();
        body.getUnits().add(endNoop);
        body.getUnits().add(gotoEnd);
        soot.jimple.Stmt catchAllBeforeNoop = Jimple.v().newNopStmt();
        body.getUnits().add(catchAllBeforeNoop);
        Local formalLocal = lg.generateLocal(RefType.v("java.lang.Throwable"));
        CaughtExceptionRef exceptRef = Jimple.v().newCaughtExceptionRef();
        soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(formalLocal, exceptRef);
        body.getUnits().add(stmt);
        soot.jimple.Stmt catchBeforeNoop = Jimple.v().newNopStmt();
        body.getUnits().add(catchBeforeNoop);
        Local local = lg.generateLocal(RefType.v("java.lang.Throwable"));
        soot.jimple.Stmt assign = Jimple.v().newAssignStmt(local, formalLocal);
        body.getUnits().add(assign);
        ExitMonitorStmt catchExitMon = Jimple.v().newExitMonitorStmt(sootExpr);
        body.getUnits().add(catchExitMon);
        Util.addLnPosTags(catchExitMon.getOpBox(), synchStmt.expr().position());
        soot.jimple.Stmt catchAfterNoop = Jimple.v().newNopStmt();
        body.getUnits().add(catchAfterNoop);
        soot.jimple.Stmt throwStmt = Jimple.v().newThrowStmt(local);
        body.getUnits().add(throwStmt);
        body.getUnits().add(endSynchNoop);
        List before = (List)beforeReturn.get(beforeReturn.size() - 1);
        List after = (List)afterReturn.get(afterReturn.size() - 1);
        if(before.size() > 0)
        {
            addToExceptionList(startNoop, (soot.jimple.Stmt)before.get(0), catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));
            for(int i = 1; i < before.size(); i++)
                addToExceptionList((soot.jimple.Stmt)after.get(i - 1), (soot.jimple.Stmt)before.get(i), catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));

            addToExceptionList((soot.jimple.Stmt)after.get(after.size() - 1), endNoop, catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));
        } else
        {
            addToExceptionList(startNoop, endNoop, catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));
        }
        beforeReturn.remove(before);
        afterReturn.remove(after);
        addToExceptionList(catchBeforeNoop, catchAfterNoop, catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));
    }

    private void createReturn(Return retStmt)
    {
        Expr expr = retStmt.expr();
        Value sootLocal = null;
        if(expr != null)
            sootLocal = base().createAggressiveExpr(expr, false, false);
        if(monitorStack != null)
        {
            Stack putBack = new Stack();
            ExitMonitorStmt emStmt;
            for(; !monitorStack.isEmpty(); body.getUnits().add(emStmt))
            {
                Local exitVal = (Local)monitorStack.pop();
                putBack.push(exitVal);
                emStmt = Jimple.v().newExitMonitorStmt(exitVal);
            }

            for(; !putBack.isEmpty(); monitorStack.push(putBack.pop()));
            soot.jimple.Stmt stopNoop = Jimple.v().newNopStmt();
            body.getUnits().add(stopNoop);
            if(beforeReturn != null)
            {
                List v;
                for(Iterator iterator1 = beforeReturn.iterator(); iterator1.hasNext(); v.add(stopNoop))
                    v = (List)iterator1.next();

            }
        }
        if(tryStack != null && !tryStack.isEmpty())
        {
            Try currentTry = (Try)tryStack.pop();
            if(currentTry.finallyBlock() != null)
            {
                createBlock(currentTry.finallyBlock());
                tryStack.push(currentTry);
            } else
            {
                tryStack.push(currentTry);
            }
        }
        if(catchStack != null && !catchStack.isEmpty())
        {
            Try currentTry = (Try)catchStack.pop();
            if(currentTry.finallyBlock() != null)
            {
                createBlock(currentTry.finallyBlock());
                catchStack.push(currentTry);
            } else
            {
                catchStack.push(currentTry);
            }
        }
        if(expr == null)
        {
            soot.jimple.Stmt retStmtVoid = Jimple.v().newReturnVoidStmt();
            body.getUnits().add(retStmtVoid);
            Util.addLnPosTags(retStmtVoid, retStmt.position());
        } else
        {
            if(sootLocal instanceof ConditionExpr)
                sootLocal = handleCondBinExpr((ConditionExpr)sootLocal);
            ReturnStmt retStmtLocal = Jimple.v().newReturnStmt(sootLocal);
            body.getUnits().add(retStmtLocal);
            Util.addLnPosTags(retStmtLocal.getOpBox(), expr.position());
            Util.addLnPosTags(retStmtLocal, retStmt.position());
        }
        soot.jimple.Stmt startNoop = Jimple.v().newNopStmt();
        body.getUnits().add(startNoop);
        if(afterReturn != null)
        {
            List v;
            for(Iterator iterator = afterReturn.iterator(); iterator.hasNext(); v.add(startNoop))
                v = (List)iterator.next();

        }
    }

    private void createThrow(Throw throwStmt)
    {
        Value toThrow = base().createAggressiveExpr(throwStmt.expr(), false, false);
        ThrowStmt throwSt = Jimple.v().newThrowStmt(toThrow);
        body.getUnits().add(throwSt);
        Util.addLnPosTags(throwSt, throwStmt.position());
        Util.addLnPosTags(throwSt.getOpBox(), throwStmt.expr().position());
    }

    private void createTry(Try tryStmt)
    {
        Block finallyBlock = tryStmt.finallyBlock();
        if(finallyBlock == null)
            createTryCatch(tryStmt);
        else
            createTryCatchFinally(tryStmt);
    }

    private void createTryCatch(Try tryStmt)
    {
        Block tryBlock = tryStmt.tryBlock();
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        body.getUnits().add(noop1);
        if(tryStack == null)
            tryStack = new Stack();
        tryStack.push(tryStmt);
        createBlock(tryBlock);
        tryStack.pop();
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        body.getUnits().add(noop2);
        soot.jimple.Stmt endNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt tryEndGoto = Jimple.v().newGotoStmt(endNoop);
        body.getUnits().add(tryEndGoto);
        soot.jimple.Stmt noop3;
        soot.Type sootType;
        for(Iterator it = tryStmt.catchBlocks().iterator(); it.hasNext(); addToExceptionList(noop1, noop2, noop3, Scene.v().getSootClass(sootType.toString())))
        {
            noop3 = Jimple.v().newNopStmt();
            body.getUnits().add(noop3);
            Catch catchBlock = (Catch)it.next();
            createCatchFormal(catchBlock.formal());
            if(catchStack == null)
                catchStack = new Stack();
            catchStack.push(tryStmt);
            createBlock(catchBlock.body());
            catchStack.pop();
            soot.jimple.Stmt catchEndGoto = Jimple.v().newGotoStmt(endNoop);
            body.getUnits().add(catchEndGoto);
            sootType = Util.getSootType(catchBlock.catchType());
        }

        body.getUnits().add(endNoop);
    }

    private void createTryCatchFinally(Try tryStmt)
    {
        HashMap gotoMap = new HashMap();
        Block tryBlock = tryStmt.tryBlock();
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        body.getUnits().add(noop1);
        if(tryStack == null)
            tryStack = new Stack();
        tryStack.push(tryStmt);
        createBlock(tryBlock);
        tryStack.pop();
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        body.getUnits().add(noop2);
        soot.jimple.Stmt endNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt tryGotoFinallyNoop = Jimple.v().newNopStmt();
        body.getUnits().add(tryGotoFinallyNoop);
        soot.jimple.Stmt tryFinallyNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt tryGotoFinally = Jimple.v().newGotoStmt(tryFinallyNoop);
        body.getUnits().add(tryGotoFinally);
        soot.jimple.Stmt beforeEndGotoNoop = Jimple.v().newNopStmt();
        body.getUnits().add(beforeEndGotoNoop);
        soot.jimple.Stmt tryEndGoto = Jimple.v().newGotoStmt(endNoop);
        body.getUnits().add(tryEndGoto);
        gotoMap.put(tryFinallyNoop, beforeEndGotoNoop);
        soot.jimple.Stmt catchAllBeforeNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt catchStmtsNoop;
        soot.jimple.Stmt beforeCatchEndGotoNoop;
        for(Iterator it = tryStmt.catchBlocks().iterator(); it.hasNext(); addToExceptionList(catchStmtsNoop, beforeCatchEndGotoNoop, catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable")))
        {
            soot.jimple.Stmt noop3 = Jimple.v().newNopStmt();
            body.getUnits().add(noop3);
            Catch catchBlock = (Catch)it.next();
            soot.jimple.Stmt catchRefNoop = Jimple.v().newNopStmt();
            body.getUnits().add(catchRefNoop);
            createCatchFormal(catchBlock.formal());
            catchStmtsNoop = Jimple.v().newNopStmt();
            body.getUnits().add(catchStmtsNoop);
            if(catchStack == null)
                catchStack = new Stack();
            catchStack.push(tryStmt);
            createBlock(catchBlock.body());
            catchStack.pop();
            soot.jimple.Stmt catchGotoFinallyNoop = Jimple.v().newNopStmt();
            body.getUnits().add(catchGotoFinallyNoop);
            soot.jimple.Stmt catchFinallyNoop = Jimple.v().newNopStmt();
            soot.jimple.Stmt catchGotoFinally = Jimple.v().newGotoStmt(catchFinallyNoop);
            body.getUnits().add(catchGotoFinally);
            beforeCatchEndGotoNoop = Jimple.v().newNopStmt();
            body.getUnits().add(beforeCatchEndGotoNoop);
            soot.jimple.Stmt catchEndGoto = Jimple.v().newGotoStmt(endNoop);
            body.getUnits().add(catchEndGoto);
            gotoMap.put(catchFinallyNoop, beforeCatchEndGotoNoop);
            soot.Type sootType = Util.getSootType(catchBlock.catchType());
            addToExceptionList(noop1, noop2, noop3, Scene.v().getSootClass(sootType.toString()));
        }

        Local formalLocal = lg.generateLocal(RefType.v("java.lang.Throwable"));
        body.getUnits().add(catchAllBeforeNoop);
        CaughtExceptionRef exceptRef = Jimple.v().newCaughtExceptionRef();
        soot.jimple.Stmt stmt = Jimple.v().newIdentityStmt(formalLocal, exceptRef);
        body.getUnits().add(stmt);
        soot.jimple.Stmt beforeCatchAllAssignNoop = Jimple.v().newNopStmt();
        body.getUnits().add(beforeCatchAllAssignNoop);
        Local catchAllAssignLocal = lg.generateLocal(RefType.v("java.lang.Throwable"));
        soot.jimple.Stmt catchAllAssign = Jimple.v().newAssignStmt(catchAllAssignLocal, formalLocal);
        body.getUnits().add(catchAllAssign);
        soot.jimple.Stmt catchAllFinallyNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt catchAllGotoFinally = Jimple.v().newGotoStmt(catchAllFinallyNoop);
        body.getUnits().add(catchAllGotoFinally);
        soot.jimple.Stmt catchAllBeforeThrowNoop = Jimple.v().newNopStmt();
        body.getUnits().add(catchAllBeforeThrowNoop);
        soot.jimple.Stmt throwStmt = Jimple.v().newThrowStmt(catchAllAssignLocal);
        throwStmt.addTag(new ThrowCreatedByCompilerTag());
        body.getUnits().add(throwStmt);
        gotoMap.put(catchAllFinallyNoop, catchAllBeforeThrowNoop);
        soot.jimple.Stmt catchAllGotoEnd = Jimple.v().newGotoStmt(endNoop);
        body.getUnits().add(catchAllGotoEnd);
        addToExceptionList(beforeCatchAllAssignNoop, catchAllBeforeThrowNoop, catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));
        soot.jimple.Stmt backToGoto;
        for(Iterator finallyIt = gotoMap.keySet().iterator(); finallyIt.hasNext(); body.getUnits().add(backToGoto))
        {
            soot.jimple.Stmt noopStmt = (soot.jimple.Stmt)finallyIt.next();
            body.getUnits().add(noopStmt);
            createBlock(tryStmt.finallyBlock());
            soot.jimple.Stmt backToStmt = (soot.jimple.Stmt)gotoMap.get(noopStmt);
            backToGoto = Jimple.v().newGotoStmt(backToStmt);
        }

        body.getUnits().add(endNoop);
        addToExceptionList(noop1, beforeEndGotoNoop, catchAllBeforeNoop, Scene.v().getSootClass("java.lang.Throwable"));
    }

    private void addToExceptionList(soot.jimple.Stmt from, soot.jimple.Stmt to, soot.jimple.Stmt with, SootClass exceptionClass)
    {
        if(exceptionTable == null)
            exceptionTable = new ArrayList();
        soot.Trap trap = Jimple.v().newTrap(exceptionClass, from, to, with);
        exceptionTable.add(trap);
    }

    public Constant createConstant(Expr expr)
    {
        Object constantVal = expr.constantValue();
        return getConstant(constantVal, expr.type());
    }

    protected Value createAggressiveExpr(Expr expr, boolean reduceAggressively, boolean reverseCondIfNec)
    {
        if(expr.isConstant() && expr.constantValue() != null && expr.type() != null && (!(expr instanceof Binary) || !expr.type().toString().equals("java.lang.String")))
            return createConstant(expr);
        if(expr instanceof Assign)
            return getAssignLocal((Assign)expr);
        if(expr instanceof Lit)
            return createLiteral((Lit)expr);
        if(expr instanceof polyglot.ast.Local)
            return getLocal((polyglot.ast.Local)expr);
        if(expr instanceof Binary)
            return getBinaryLocal2((Binary)expr, reduceAggressively);
        if(expr instanceof Unary)
            return getUnaryLocal((Unary)expr);
        if(expr instanceof Cast)
            return getCastLocal((Cast)expr);
        if(expr instanceof ArrayAccess)
            return getArrayRefLocal((ArrayAccess)expr);
        if(expr instanceof NewArray)
            return getNewArrayLocal((NewArray)expr);
        if(expr instanceof Call)
            return getCallLocal((Call)expr);
        if(expr instanceof New)
            return getNewLocal((New)expr);
        if(expr instanceof Special)
            return getSpecialLocal((Special)expr);
        if(expr instanceof Instanceof)
            return getInstanceOfLocal((Instanceof)expr);
        if(expr instanceof Conditional)
            return getConditionalLocal((Conditional)expr);
        if(expr instanceof Field)
            return getFieldLocal((Field)expr);
        else
            throw new RuntimeException((new StringBuilder()).append("Unhandled Expression: ").append(expr).toString());
    }

    protected Local handlePrivateFieldUnarySet(Unary unary)
    {
        Field fLeft = (Field)unary.expr();
        Value base = base().getBaseLocal(fLeft.target());
        Value fieldGetLocal = getPrivateAccessFieldLocal(fLeft, base);
        Local tmp = generateLocal(fLeft.type());
        AssignStmt stmt1 = Jimple.v().newAssignStmt(tmp, fieldGetLocal);
        body.getUnits().add(stmt1);
        Util.addLnPosTags(stmt1, unary.position());
        Value incVal = base().getConstant(Util.getSootType(fLeft.type()), 1);
        BinopExpr binExpr;
        if(unary.operator() == Unary.PRE_INC || unary.operator() == Unary.POST_INC)
            binExpr = Jimple.v().newAddExpr(tmp, incVal);
        else
            binExpr = Jimple.v().newSubExpr(tmp, incVal);
        Local tmp2 = generateLocal(fLeft.type());
        AssignStmt assign = Jimple.v().newAssignStmt(tmp2, binExpr);
        body.getUnits().add(assign);
        if(unary.operator() == Unary.PRE_INC || unary.operator() == Unary.PRE_DEC)
        {
            return base().handlePrivateFieldSet(fLeft, tmp2, base);
        } else
        {
            base().handlePrivateFieldSet(fLeft, tmp2, base);
            return tmp;
        }
    }

    protected Local handlePrivateFieldAssignSet(Assign assign)
    {
        Field fLeft = (Field)assign.left();
        Value fieldBase = base().getBaseLocal(fLeft.target());
        Value right;
        if(assign.operator() == Assign.ASSIGN)
            right = base().getSimpleAssignRightLocal(assign);
        else
        if(assign.operator() == Assign.ADD_ASSIGN && assign.type().toString().equals("java.lang.String"))
        {
            right = getStringConcatAssignRightLocal(assign);
        } else
        {
            Local leftLocal = getPrivateAccessFieldLocal(fLeft, fieldBase);
            right = base().getAssignRightLocal(assign, leftLocal);
        }
        return handlePrivateFieldSet(fLeft, right, fieldBase);
    }

    protected Local handlePrivateFieldSet(Expr expr, Value right, Value base)
    {
        Field fLeft = (Field)expr;
        SootClass containClass = ((RefType)Util.getSootType(fLeft.target().type())).getSootClass();
        SootMethod methToUse = addSetAccessMeth(containClass, fLeft, right);
        ArrayList params = new ArrayList();
        if(!fLeft.flags().isStatic())
            params.add(base);
        params.add(right);
        InvokeExpr invoke = Jimple.v().newStaticInvokeExpr(methToUse.makeRef(), params);
        Local retLocal = lg.generateLocal(right.getType());
        AssignStmt assignStmt = Jimple.v().newAssignStmt(retLocal, invoke);
        body.getUnits().add(assignStmt);
        return retLocal;
    }

    private SootMethod addSetAccessMeth(SootClass conClass, Field field, Value param)
    {
        if(InitialResolver.v().getPrivateFieldSetAccessMap() != null && InitialResolver.v().getPrivateFieldSetAccessMap().containsKey(new IdentityKey(field.fieldInstance())))
            return (SootMethod)InitialResolver.v().getPrivateFieldSetAccessMap().get(new IdentityKey(field.fieldInstance()));
        String name = (new StringBuilder()).append("access$").append(InitialResolver.v().getNextPrivateAccessCounter()).append("00").toString();
        ArrayList paramTypes = new ArrayList();
        if(!field.flags().isStatic())
            paramTypes.add(conClass.getType());
        paramTypes.add(Util.getSootType(field.type()));
        soot.Type retType = Util.getSootType(field.type());
        SootMethod meth = Scene.v().makeSootMethod(name, paramTypes, retType, 8);
        PrivateFieldSetMethodSource pfsms = new PrivateFieldSetMethodSource(Util.getSootType(field.type()), field.name(), field.flags().isStatic());
        conClass.addMethod(meth);
        meth.setActiveBody(pfsms.getBody(meth, null));
        InitialResolver.v().addToPrivateFieldSetAccessMap(field, meth);
        meth.addTag(new SyntheticTag());
        return meth;
    }

    private SootMethod addGetFieldAccessMeth(SootClass conClass, Field field)
    {
        if(InitialResolver.v().getPrivateFieldGetAccessMap() != null && InitialResolver.v().getPrivateFieldGetAccessMap().containsKey(new IdentityKey(field.fieldInstance())))
            return (SootMethod)InitialResolver.v().getPrivateFieldGetAccessMap().get(new IdentityKey(field.fieldInstance()));
        String name = (new StringBuilder()).append("access$").append(InitialResolver.v().getNextPrivateAccessCounter()).append("00").toString();
        ArrayList paramTypes = new ArrayList();
        if(!field.flags().isStatic())
            paramTypes.add(conClass.getType());
        SootMethod meth = Scene.v().makeSootMethod(name, paramTypes, Util.getSootType(field.type()), 8);
        PrivateFieldAccMethodSource pfams = new PrivateFieldAccMethodSource(Util.getSootType(field.type()), field.name(), field.flags().isStatic(), conClass);
        conClass.addMethod(meth);
        meth.setActiveBody(pfams.getBody(meth, null));
        InitialResolver.v().addToPrivateFieldGetAccessMap(field, meth);
        meth.addTag(new SyntheticTag());
        return meth;
    }

    private SootMethod addGetMethodAccessMeth(SootClass conClass, Call call)
    {
        if(InitialResolver.v().getPrivateMethodGetAccessMap() != null && InitialResolver.v().getPrivateMethodGetAccessMap().containsKey(new IdentityKey(call.methodInstance())))
            return (SootMethod)InitialResolver.v().getPrivateMethodGetAccessMap().get(new IdentityKey(call.methodInstance()));
        String name = (new StringBuilder()).append("access$").append(InitialResolver.v().getNextPrivateAccessCounter()).append("00").toString();
        ArrayList paramTypes = new ArrayList();
        if(!call.methodInstance().flags().isStatic())
            paramTypes.add(conClass.getType());
        ArrayList sootParamsTypes = getSootParamsTypes(call);
        paramTypes.addAll(sootParamsTypes);
        SootMethod meth = Scene.v().makeSootMethod(name, paramTypes, Util.getSootType(call.methodInstance().returnType()), 8);
        PrivateMethodAccMethodSource pmams = new PrivateMethodAccMethodSource(call.methodInstance());
        conClass.addMethod(meth);
        meth.setActiveBody(pmams.getBody(meth, null));
        InitialResolver.v().addToPrivateMethodGetAccessMap(call, meth);
        meth.addTag(new SyntheticTag());
        return meth;
    }

    protected Value getAssignRightLocal(Assign assign, Local leftLocal)
    {
        if(assign.operator() == Assign.ASSIGN)
            return base().getSimpleAssignRightLocal(assign);
        if(assign.operator() == Assign.ADD_ASSIGN && assign.type().toString().equals("java.lang.String"))
            return getStringConcatAssignRightLocal(assign);
        else
            return getComplexAssignRightLocal(assign, leftLocal);
    }

    protected Value getSimpleAssignRightLocal(Assign assign)
    {
        boolean repush = false;
        soot.jimple.Stmt tNoop = null;
        soot.jimple.Stmt fNoop = null;
        if(!trueNoop.empty() && !falseNoop.empty())
        {
            tNoop = (soot.jimple.Stmt)trueNoop.pop();
            fNoop = (soot.jimple.Stmt)falseNoop.pop();
            repush = true;
        }
        Value right = base().createAggressiveExpr(assign.right(), false, false);
        if(repush)
        {
            trueNoop.push(tNoop);
            falseNoop.push(fNoop);
        }
        if(right instanceof ConditionExpr)
            right = handleCondBinExpr((ConditionExpr)right);
        return right;
    }

    private Local getStringConcatAssignRightLocal(Assign assign)
    {
        Local sb = createStringBuffer(assign);
        sb = generateAppends(assign.left(), sb);
        sb = generateAppends(assign.right(), sb);
        Local rLocal = createToString(sb, assign);
        return rLocal;
    }

    private Local getComplexAssignRightLocal(Assign assign, Local leftLocal)
    {
        Value right = base().createAggressiveExpr(assign.right(), false, false);
        if(right instanceof ConditionExpr)
            right = handleCondBinExpr((ConditionExpr)right);
        BinopExpr binop = null;
        if(assign.operator() == Assign.ADD_ASSIGN)
            binop = Jimple.v().newAddExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.SUB_ASSIGN)
            binop = Jimple.v().newSubExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.MUL_ASSIGN)
            binop = Jimple.v().newMulExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.DIV_ASSIGN)
            binop = Jimple.v().newDivExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.MOD_ASSIGN)
            binop = Jimple.v().newRemExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.SHL_ASSIGN)
            binop = Jimple.v().newShlExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.SHR_ASSIGN)
            binop = Jimple.v().newShrExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.USHR_ASSIGN)
            binop = Jimple.v().newUshrExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.BIT_AND_ASSIGN)
            binop = Jimple.v().newAndExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.BIT_OR_ASSIGN)
            binop = Jimple.v().newOrExpr(leftLocal, right);
        else
        if(assign.operator() == Assign.BIT_XOR_ASSIGN)
            binop = Jimple.v().newXorExpr(leftLocal, right);
        Local retLocal = lg.generateLocal(leftLocal.getType());
        AssignStmt assignStmt = Jimple.v().newAssignStmt(retLocal, binop);
        body.getUnits().add(assignStmt);
        Util.addLnPosTags(binop.getOp1Box(), assign.left().position());
        Util.addLnPosTags(binop.getOp2Box(), assign.right().position());
        return retLocal;
    }

    private Value getSimpleAssignLocal(Assign assign)
    {
        Value left = base().createLHS(assign.left());
        Value right = base().getSimpleAssignRightLocal(assign);
        AssignStmt stmt = Jimple.v().newAssignStmt(left, right);
        body.getUnits().add(stmt);
        Util.addLnPosTags(stmt, assign.position());
        Util.addLnPosTags(stmt.getRightOpBox(), assign.right().position());
        Util.addLnPosTags(stmt.getLeftOpBox(), assign.left().position());
        if(left instanceof Local)
            return left;
        else
            return right;
    }

    private Value getStrConAssignLocal(Assign assign)
    {
        Value left = base().createLHS(assign.left());
        Value right = getStringConcatAssignRightLocal(assign);
        AssignStmt stmt = Jimple.v().newAssignStmt(left, right);
        body.getUnits().add(stmt);
        Util.addLnPosTags(stmt, assign.position());
        Util.addLnPosTags(stmt.getRightOpBox(), assign.right().position());
        Util.addLnPosTags(stmt.getLeftOpBox(), assign.left().position());
        if(left instanceof Local)
            return left;
        else
            return right;
    }

    protected Value getAssignLocal(Assign assign)
    {
        if(base().needsAccessor(assign.left()))
            return base().handlePrivateFieldAssignSet(assign);
        if(assign.operator() == Assign.ASSIGN)
            return getSimpleAssignLocal(assign);
        if(assign.operator() == Assign.ADD_ASSIGN && assign.type().toString().equals("java.lang.String"))
            return getStrConAssignLocal(assign);
        Value left = base().createLHS(assign.left());
        Value left2 = (Value)left.clone();
        Local leftLocal;
        if(left instanceof Local)
        {
            leftLocal = (Local)left;
        } else
        {
            leftLocal = lg.generateLocal(left.getType());
            AssignStmt stmt1 = Jimple.v().newAssignStmt(leftLocal, left);
            body.getUnits().add(stmt1);
            Util.addLnPosTags(stmt1, assign.position());
        }
        Value right = base().getAssignRightLocal(assign, leftLocal);
        AssignStmt stmt2 = Jimple.v().newAssignStmt(leftLocal, right);
        body.getUnits().add(stmt2);
        Util.addLnPosTags(stmt2, assign.position());
        Util.addLnPosTags(stmt2.getRightOpBox(), assign.right().position());
        Util.addLnPosTags(stmt2.getLeftOpBox(), assign.left().position());
        if(!(left instanceof Local))
        {
            AssignStmt stmt3 = Jimple.v().newAssignStmt(left2, leftLocal);
            body.getUnits().add(stmt3);
            Util.addLnPosTags(stmt3, assign.position());
            Util.addLnPosTags(stmt3.getRightOpBox(), assign.right().position());
            Util.addLnPosTags(stmt3.getLeftOpBox(), assign.left().position());
        }
        return leftLocal;
    }

    private Value getFieldLocalLeft(Field field)
    {
        Receiver receiver = field.target();
        if(field.name().equals("length") && (receiver.type() instanceof ArrayType))
            return getSpecialArrayLengthLocal(field);
        else
            return getFieldRef(field);
    }

    private Value getFieldLocal(Field field)
    {
        Receiver receiver = field.target();
        PolyglotMethodSource ms = (PolyglotMethodSource)body.getMethod().getSource();
        if(field.name().equals("length") && (receiver.type() instanceof ArrayType))
            return getSpecialArrayLengthLocal(field);
        if(field.name().equals("class"))
            throw new RuntimeException("Should go through ClassLit");
        if(base().needsAccessor(field))
        {
            Value base = base().getBaseLocal(field.target());
            return getPrivateAccessFieldLocal(field, base);
        }
        if((field.target() instanceof Special) && ((Special)field.target()).kind() == Special.SUPER && ((Special)field.target()).qualifier() != null)
            return getSpecialSuperQualifierLocal(field);
        if(shouldReturnConstant(field))
        {
            return getReturnConstant(field);
        } else
        {
            FieldRef fieldRef = getFieldRef(field);
            Local baseLocal = generateLocal(field.type());
            AssignStmt fieldAssignStmt = Jimple.v().newAssignStmt(baseLocal, fieldRef);
            body.getUnits().add(fieldAssignStmt);
            Util.addLnPosTags(fieldAssignStmt, field.position());
            Util.addLnPosTags(fieldAssignStmt.getRightOpBox(), field.position());
            return baseLocal;
        }
    }

    protected boolean needsAccessor(Expr expr)
    {
        if(!(expr instanceof Field) && !(expr instanceof Call))
            return false;
        if(expr instanceof Field)
            return needsAccessor(((MemberInstance) (((Field)expr).fieldInstance())));
        else
            return needsAccessor(((MemberInstance) (((Call)expr).methodInstance())));
    }

    protected boolean needsAccessor(MemberInstance inst)
    {
        if(inst.flags().isPrivate())
        {
            if(!Util.getSootType(inst.container()).equals(body.getMethod().getDeclaringClass().getType()))
                return true;
        } else
        if(inst.flags().isProtected())
        {
            if(Util.getSootType(inst.container()).equals(body.getMethod().getDeclaringClass().getType()))
                return false;
            SootClass currentClass = body.getMethod().getDeclaringClass();
            if(currentClass.getSuperclass().getType().equals(Util.getSootType(inst.container())))
                return false;
            while(currentClass.hasOuterClass()) 
            {
                currentClass = currentClass.getOuterClass();
                if(Util.getSootType(inst.container()).equals(currentClass.getType()))
                    return false;
                if(Util.getSootType(inst.container()).equals(currentClass.getSuperclass().getType()))
                    return true;
            }
            return false;
        }
        return false;
    }

    private Constant getReturnConstant(Field field)
    {
        return getConstant(field.constantValue(), field.type());
    }

    private Constant getConstant(Object constVal, Type type)
    {
        if(constVal instanceof String)
            return StringConstant.v((String)constVal);
        if(constVal instanceof Boolean)
        {
            boolean val = ((Boolean)constVal).booleanValue();
            return IntConstant.v(val ? 1 : 0);
        }
        if(type.isChar())
        {
            char val;
            if(constVal instanceof Integer)
                val = (char)((Integer)constVal).intValue();
            else
                val = ((Character)constVal).charValue();
            return IntConstant.v(val);
        }
        Number num = (Number)constVal;
        num = createConstantCast(type, num);
        if(num instanceof Long)
            return LongConstant.v(((Long)num).longValue());
        if(num instanceof Double)
            return DoubleConstant.v(((Double)num).doubleValue());
        if(num instanceof Float)
            return FloatConstant.v(((Float)num).floatValue());
        if(num instanceof Byte)
            return IntConstant.v(((Byte)num).byteValue());
        if(num instanceof Short)
            return IntConstant.v(((Short)num).shortValue());
        else
            return IntConstant.v(((Integer)num).intValue());
    }

    private Number createConstantCast(Type fieldType, Number constant)
    {
        if(constant instanceof Integer)
        {
            if(fieldType.isDouble())
                return new Double(((Integer)constant).intValue());
            if(fieldType.isFloat())
                return new Float(((Integer)constant).intValue());
            if(fieldType.isLong())
                return new Long(((Integer)constant).intValue());
        }
        return constant;
    }

    private boolean shouldReturnConstant(Field field)
    {
        return field.isConstant() && field.constantValue() != null;
    }

    protected FieldRef getFieldRef(Field field)
    {
        SootClass receiverClass = ((RefType)Util.getSootType(field.target().type())).getSootClass();
        SootFieldRef receiverField = Scene.v().makeFieldRef(receiverClass, field.name(), Util.getSootType(field.type()), field.flags().isStatic());
        FieldRef fieldRef;
        if(field.fieldInstance().flags().isStatic())
        {
            fieldRef = Jimple.v().newStaticFieldRef(receiverField);
        } else
        {
            Local base = (Local)base().getBaseLocal(field.target());
            fieldRef = Jimple.v().newInstanceFieldRef(base, receiverField);
        }
        if((field.target() instanceof polyglot.ast.Local) && (fieldRef instanceof InstanceFieldRef))
            Util.addLnPosTags(((InstanceFieldRef)fieldRef).getBaseBox(), field.target().position());
        return fieldRef;
    }

    private Local getPrivateAccessFieldLocal(Field field, Value base)
    {
        SootMethod toInvoke;
        if(field.fieldInstance().flags().isPrivate())
        {
            toInvoke = addGetFieldAccessMeth(((RefType)Util.getSootType(field.fieldInstance().container())).getSootClass(), field);
            SootClass invokeClass = ((RefType)Util.getSootType(field.fieldInstance().container())).getSootClass();
        } else
        {
            if(InitialResolver.v().hierarchy() == null)
                InitialResolver.v().hierarchy(new FastHierarchy());
            SootClass containingClass = ((RefType)Util.getSootType(field.fieldInstance().container())).getSootClass();
            SootClass addToClass;
            if(body.getMethod().getDeclaringClass().hasOuterClass())
                for(addToClass = body.getMethod().getDeclaringClass().getOuterClass(); !InitialResolver.v().hierarchy().canStoreType(containingClass.getType(), addToClass.getType()) && addToClass.hasOuterClass(); addToClass = addToClass.getOuterClass());
            else
                addToClass = containingClass;
            SootClass invokeClass = addToClass;
            toInvoke = addGetFieldAccessMeth(addToClass, field);
        }
        ArrayList params = new ArrayList();
        if(!field.fieldInstance().flags().isStatic())
            params.add(base);
        return Util.getPrivateAccessFieldInvoke(toInvoke.makeRef(), params, body, lg);
    }

    private Local getSpecialClassLitLocal(ClassLit lit)
    {
        if(lit.typeNode().type().isPrimitive())
        {
            PrimitiveType primType = (PrimitiveType)lit.typeNode().type();
            Local retLocal = lg.generateLocal(RefType.v("java.lang.Class"));
            SootFieldRef primField = null;
            if(primType.isBoolean())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Boolean"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isByte())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Byte"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isChar())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Character"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isDouble())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Double"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isFloat())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Float"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isInt())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Integer"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isLong())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Long"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isShort())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Short"), "TYPE", RefType.v("java.lang.Class"), true);
            else
            if(primType.isVoid())
                primField = Scene.v().makeFieldRef(Scene.v().getSootClass("java.lang.Void"), "TYPE", RefType.v("java.lang.Class"), true);
            StaticFieldRef fieldRef = Jimple.v().newStaticFieldRef(primField);
            AssignStmt assignStmt = Jimple.v().newAssignStmt(retLocal, fieldRef);
            body.getUnits().add(assignStmt);
            return retLocal;
        }
        SootClass thisClass = body.getMethod().getDeclaringClass();
        String fieldName = Util.getFieldNameForClassLit(lit.typeNode().type());
        soot.Type fieldType = RefType.v("java.lang.Class");
        Local fieldLocal = lg.generateLocal(RefType.v("java.lang.Class"));
        SootFieldRef sootField = null;
        if(thisClass.isInterface())
        {
            HashMap specialAnonMap = InitialResolver.v().specialAnonMap();
            if(specialAnonMap != null && specialAnonMap.containsKey(thisClass))
            {
                SootClass specialClass = (SootClass)specialAnonMap.get(thisClass);
                sootField = Scene.v().makeFieldRef(specialClass, fieldName, fieldType, true);
            } else
            {
                throw new RuntimeException("Class is interface so it must have an anon class to handle class lits but its anon class cannot be found.");
            }
        } else
        {
            sootField = Scene.v().makeFieldRef(thisClass, fieldName, fieldType, true);
        }
        StaticFieldRef fieldRef = Jimple.v().newStaticFieldRef(sootField);
        soot.jimple.Stmt fieldAssign = Jimple.v().newAssignStmt(fieldLocal, fieldRef);
        body.getUnits().add(fieldAssign);
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        soot.jimple.Expr neExpr = Jimple.v().newNeExpr(fieldLocal, NullConstant.v());
        soot.jimple.Stmt ifStmt = Jimple.v().newIfStmt(neExpr, noop1);
        body.getUnits().add(ifStmt);
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(RefType.v("java.lang.String"));
        SootMethodRef invokeMeth = null;
        if(thisClass.isInterface())
        {
            HashMap specialAnonMap = InitialResolver.v().specialAnonMap();
            if(specialAnonMap != null && specialAnonMap.containsKey(thisClass))
            {
                SootClass specialClass = (SootClass)specialAnonMap.get(thisClass);
                invokeMeth = Scene.v().makeMethodRef(specialClass, "class$", paramTypes, RefType.v("java.lang.Class"), true);
            } else
            {
                throw new RuntimeException("Class is interface so it must have an anon class to handle class lits but its anon class cannot be found.");
            }
        } else
        {
            invokeMeth = Scene.v().makeMethodRef(thisClass, "class$", paramTypes, RefType.v("java.lang.Class"), true);
        }
        ArrayList params = new ArrayList();
        params.add(StringConstant.v(Util.getParamNameForClassLit(lit.typeNode().type())));
        soot.jimple.Expr classInvoke = Jimple.v().newStaticInvokeExpr(invokeMeth, params);
        Local methLocal = lg.generateLocal(RefType.v("java.lang.Class"));
        soot.jimple.Stmt invokeAssign = Jimple.v().newAssignStmt(methLocal, classInvoke);
        body.getUnits().add(invokeAssign);
        soot.jimple.Stmt assignField = Jimple.v().newAssignStmt(fieldRef, methLocal);
        body.getUnits().add(assignField);
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(noop2);
        body.getUnits().add(goto1);
        body.getUnits().add(noop1);
        fieldAssign = Jimple.v().newAssignStmt(methLocal, fieldRef);
        body.getUnits().add(fieldAssign);
        body.getUnits().add(noop2);
        return methLocal;
    }

    private Local getSpecialArrayLengthLocal(Field field)
    {
        Receiver receiver = field.target();
        Local localField;
        if(receiver instanceof polyglot.ast.Local)
            localField = getLocal((polyglot.ast.Local)receiver);
        else
        if(receiver instanceof Expr)
            localField = (Local)base().createAggressiveExpr((Expr)receiver, false, false);
        else
            localField = generateLocal(receiver.type());
        LengthExpr lengthExpr = Jimple.v().newLengthExpr(localField);
        Local retLocal = lg.generateLocal(IntType.v());
        soot.jimple.Stmt assign = Jimple.v().newAssignStmt(retLocal, lengthExpr);
        body.getUnits().add(assign);
        Util.addLnPosTags(assign, field.position());
        Util.addLnPosTags(lengthExpr.getOpBox(), field.target().position());
        return retLocal;
    }

    private Value getBinaryLocal2(Binary binary, boolean reduceAggressively)
    {
        if(binary.operator() == Binary.COND_AND)
            return createCondAnd(binary);
        if(binary.operator() == Binary.COND_OR)
            return createCondOr(binary);
        if(binary.type().toString().equals("java.lang.String"))
            if(areAllStringLits(binary))
            {
                String result = createStringConstant(binary);
                return StringConstant.v(result);
            } else
            {
                Local sb = createStringBuffer(binary);
                sb = generateAppends(binary.left(), sb);
                sb = generateAppends(binary.right(), sb);
                return createToString(sb, binary);
            }
        Value lVal = base().createAggressiveExpr(binary.left(), true, false);
        Value rVal = base().createAggressiveExpr(binary.right(), true, false);
        Value rhs;
        if(isComparisonBinary(binary.operator()))
            rhs = getBinaryComparisonExpr(lVal, rVal, binary.operator());
        else
            rhs = getBinaryExpr(lVal, rVal, binary.operator());
        if(rhs instanceof BinopExpr)
        {
            Util.addLnPosTags(((BinopExpr)rhs).getOp1Box(), binary.left().position());
            Util.addLnPosTags(((BinopExpr)rhs).getOp2Box(), binary.right().position());
        }
        if((rhs instanceof ConditionExpr) && !reduceAggressively)
            return rhs;
        if(rhs instanceof ConditionExpr)
            rhs = handleCondBinExpr((ConditionExpr)rhs, true);
        Local lhs = generateLocal(binary.type());
        AssignStmt assignStmt = Jimple.v().newAssignStmt(lhs, rhs);
        body.getUnits().add(assignStmt);
        Util.addLnPosTags(assignStmt.getRightOpBox(), binary.position());
        Util.addLnPosTags(assignStmt, binary.position());
        return lhs;
    }

    private boolean areAllStringLits(Node node)
    {
        if(node instanceof StringLit)
            return true;
        if(node instanceof Field)
            return shouldReturnConstant((Field)node);
        if(node instanceof Binary)
            return areAllStringLitsBinary((Binary)node);
        if(node instanceof Unary)
        {
            Unary unary = (Unary)node;
            return unary.isConstant();
        }
        if(node instanceof Cast)
        {
            Cast cast = (Cast)node;
            return cast.isConstant();
        }
        if(node instanceof Lit)
        {
            Lit lit = (Lit)node;
            return lit.isConstant();
        } else
        {
            return false;
        }
    }

    private boolean areAllStringLitsBinary(Binary binary)
    {
        return areAllStringLits(binary.left()) && areAllStringLits(binary.right());
    }

    private String createStringConstant(Node node)
    {
        String s = null;
        if(node instanceof StringLit)
            s = ((StringLit)node).value();
        else
        if(node instanceof Cast)
        {
            Cast cast = (Cast)node;
            if(cast.type().isChar())
                s = (new StringBuilder()).append("").append(((Character)cast.constantValue()).charValue()).toString();
            else
                s = (new StringBuilder()).append("").append(cast.constantValue()).toString();
        } else
        if(node instanceof Unary)
        {
            Unary unary = (Unary)node;
            s = (new StringBuilder()).append("").append(unary.constantValue()).toString();
        } else
        if(node instanceof CharLit)
            s = (new StringBuilder()).append("").append(((CharLit)node).value()).toString();
        else
        if(node instanceof BooleanLit)
            s = (new StringBuilder()).append("").append(((BooleanLit)node).value()).toString();
        else
        if(node instanceof IntLit)
            s = (new StringBuilder()).append("").append(((IntLit)node).value()).toString();
        else
        if(node instanceof FloatLit)
            s = (new StringBuilder()).append("").append(((FloatLit)node).value()).toString();
        else
        if(node instanceof NullLit)
            s = "null";
        else
        if(node instanceof Field)
        {
            Field field = (Field)node;
            if(field.fieldInstance().constantValue() instanceof String)
                s = (String)field.constantValue();
            else
            if(field.fieldInstance().constantValue() instanceof Boolean)
            {
                boolean val = ((Boolean)field.constantValue()).booleanValue();
                int temp = val ? 1 : 0;
                s = (new StringBuilder()).append("").append(temp).toString();
            } else
            if(field.type().isChar())
            {
                char val = (char)((Integer)field.constantValue()).intValue();
                s = (new StringBuilder()).append("").append(val).toString();
            } else
            {
                Number num = (Number)field.fieldInstance().constantValue();
                num = createConstantCast(field.type(), num);
                if(num instanceof Long)
                    s = (new StringBuilder()).append("").append(((Long)num).longValue()).toString();
                else
                if(num instanceof Double)
                    s = (new StringBuilder()).append("").append(((Double)num).doubleValue()).toString();
                else
                if(num instanceof Float)
                    s = (new StringBuilder()).append("").append(((Float)num).floatValue()).toString();
                else
                if(num instanceof Byte)
                    s = (new StringBuilder()).append("").append(((Byte)num).byteValue()).toString();
                else
                if(num instanceof Short)
                    s = (new StringBuilder()).append("").append(((Short)num).shortValue()).toString();
                else
                    s = (new StringBuilder()).append("").append(((Integer)num).intValue()).toString();
            }
        } else
        if(node instanceof Binary)
            s = createStringConstantBinary((Binary)node);
        else
            throw new RuntimeException("No other string constant folding done");
        return s;
    }

    private String createStringConstantBinary(Binary binary)
    {
        String s = null;
        if(Util.getSootType(binary.type()).toString().equals("java.lang.String"))
            s = (new StringBuilder()).append(createStringConstant(binary.left())).append(createStringConstant(binary.right())).toString();
        else
            s = binary.constantValue().toString();
        return s;
    }

    private boolean isComparisonBinary(polyglot.ast.Binary.Operator op)
    {
        return op == Binary.EQ || op == Binary.NE || op == Binary.GE || op == Binary.GT || op == Binary.LE || op == Binary.LT;
    }

    private Value getBinaryExpr(Value lVal, Value rVal, polyglot.ast.Binary.Operator operator)
    {
        Value rValue = null;
        if(lVal instanceof ConditionExpr)
            lVal = handleCondBinExpr((ConditionExpr)lVal);
        if(rVal instanceof ConditionExpr)
            rVal = handleCondBinExpr((ConditionExpr)rVal);
        if(operator == Binary.ADD)
            rValue = Jimple.v().newAddExpr(lVal, rVal);
        else
        if(operator == Binary.SUB)
            rValue = Jimple.v().newSubExpr(lVal, rVal);
        else
        if(operator == Binary.MUL)
            rValue = Jimple.v().newMulExpr(lVal, rVal);
        else
        if(operator == Binary.DIV)
            rValue = Jimple.v().newDivExpr(lVal, rVal);
        else
        if(operator == Binary.SHR)
        {
            if(rVal.getType().equals(LongType.v()))
            {
                Local intVal = lg.generateLocal(IntType.v());
                CastExpr castExpr = Jimple.v().newCastExpr(rVal, IntType.v());
                AssignStmt assignStmt = Jimple.v().newAssignStmt(intVal, castExpr);
                body.getUnits().add(assignStmt);
                rValue = Jimple.v().newShrExpr(lVal, intVal);
            } else
            {
                rValue = Jimple.v().newShrExpr(lVal, rVal);
            }
        } else
        if(operator == Binary.USHR)
        {
            if(rVal.getType().equals(LongType.v()))
            {
                Local intVal = lg.generateLocal(IntType.v());
                CastExpr castExpr = Jimple.v().newCastExpr(rVal, IntType.v());
                AssignStmt assignStmt = Jimple.v().newAssignStmt(intVal, castExpr);
                body.getUnits().add(assignStmt);
                rValue = Jimple.v().newUshrExpr(lVal, intVal);
            } else
            {
                rValue = Jimple.v().newUshrExpr(lVal, rVal);
            }
        } else
        if(operator == Binary.SHL)
        {
            if(rVal.getType().equals(LongType.v()))
            {
                Local intVal = lg.generateLocal(IntType.v());
                CastExpr castExpr = Jimple.v().newCastExpr(rVal, IntType.v());
                AssignStmt assignStmt = Jimple.v().newAssignStmt(intVal, castExpr);
                body.getUnits().add(assignStmt);
                rValue = Jimple.v().newShlExpr(lVal, intVal);
            } else
            {
                rValue = Jimple.v().newShlExpr(lVal, rVal);
            }
        } else
        if(operator == Binary.BIT_AND)
            rValue = Jimple.v().newAndExpr(lVal, rVal);
        else
        if(operator == Binary.BIT_OR)
            rValue = Jimple.v().newOrExpr(lVal, rVal);
        else
        if(operator == Binary.BIT_XOR)
            rValue = Jimple.v().newXorExpr(lVal, rVal);
        else
        if(operator == Binary.MOD)
            rValue = Jimple.v().newRemExpr(lVal, rVal);
        else
            throw new RuntimeException("Binary not yet handled!");
        return rValue;
    }

    private Value getBinaryComparisonExpr(Value lVal, Value rVal, polyglot.ast.Binary.Operator operator)
    {
        Value rValue;
        if(operator == Binary.EQ)
            rValue = Jimple.v().newEqExpr(lVal, rVal);
        else
        if(operator == Binary.GE)
            rValue = Jimple.v().newGeExpr(lVal, rVal);
        else
        if(operator == Binary.GT)
            rValue = Jimple.v().newGtExpr(lVal, rVal);
        else
        if(operator == Binary.LE)
            rValue = Jimple.v().newLeExpr(lVal, rVal);
        else
        if(operator == Binary.LT)
            rValue = Jimple.v().newLtExpr(lVal, rVal);
        else
        if(operator == Binary.NE)
            rValue = Jimple.v().newNeExpr(lVal, rVal);
        else
            throw new RuntimeException("Unknown Comparison Expr");
        return rValue;
    }

    private Value reverseCondition(ConditionExpr cond)
    {
        ConditionExpr newExpr;
        if(cond instanceof EqExpr)
            newExpr = Jimple.v().newNeExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof NeExpr)
            newExpr = Jimple.v().newEqExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof GtExpr)
            newExpr = Jimple.v().newLeExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof GeExpr)
            newExpr = Jimple.v().newLtExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof LtExpr)
            newExpr = Jimple.v().newGeExpr(cond.getOp1(), cond.getOp2());
        else
        if(cond instanceof LeExpr)
            newExpr = Jimple.v().newGtExpr(cond.getOp1(), cond.getOp2());
        else
            throw new RuntimeException("Unknown Condition Expr");
        newExpr.getOp1Box().addAllTagsOf(cond.getOp1Box());
        newExpr.getOp2Box().addAllTagsOf(cond.getOp2Box());
        return newExpr;
    }

    private Value handleDFLCond(ConditionExpr cond)
    {
        Local result = lg.generateLocal(ByteType.v());
        soot.jimple.Expr cmExpr = null;
        if(isDouble(cond.getOp1()) || isDouble(cond.getOp2()) || isFloat(cond.getOp1()) || isFloat(cond.getOp2()))
        {
            if((cond instanceof GeExpr) || (cond instanceof GtExpr))
                cmExpr = Jimple.v().newCmpgExpr(cond.getOp1(), cond.getOp2());
            else
                cmExpr = Jimple.v().newCmplExpr(cond.getOp1(), cond.getOp2());
        } else
        if(isLong(cond.getOp1()) || isLong(cond.getOp2()))
            cmExpr = Jimple.v().newCmpExpr(cond.getOp1(), cond.getOp2());
        else
            return cond;
        soot.jimple.Stmt assign = Jimple.v().newAssignStmt(result, cmExpr);
        body.getUnits().add(assign);
        if(cond instanceof EqExpr)
            cond = Jimple.v().newEqExpr(result, IntConstant.v(0));
        else
        if(cond instanceof GeExpr)
            cond = Jimple.v().newGeExpr(result, IntConstant.v(0));
        else
        if(cond instanceof GtExpr)
            cond = Jimple.v().newGtExpr(result, IntConstant.v(0));
        else
        if(cond instanceof LeExpr)
            cond = Jimple.v().newLeExpr(result, IntConstant.v(0));
        else
        if(cond instanceof LtExpr)
            cond = Jimple.v().newLtExpr(result, IntConstant.v(0));
        else
        if(cond instanceof NeExpr)
            cond = Jimple.v().newNeExpr(result, IntConstant.v(0));
        else
            throw new RuntimeException("Unknown Comparison Expr");
        return cond;
    }

    private boolean isDouble(Value val)
    {
        return val.getType() instanceof DoubleType;
    }

    private boolean isFloat(Value val)
    {
        return val.getType() instanceof FloatType;
    }

    private boolean isLong(Value val)
    {
        return val.getType() instanceof LongType;
    }

    private Value createCondAnd(Binary binary)
    {
        Local retLocal = lg.generateLocal(BooleanType.v());
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        Value lVal = base().createAggressiveExpr(binary.left(), false, false);
        boolean leftNeedIf = needSootIf(lVal);
        if(!(lVal instanceof ConditionExpr))
        {
            lVal = Jimple.v().newEqExpr(lVal, IntConstant.v(0));
        } else
        {
            lVal = reverseCondition((ConditionExpr)lVal);
            lVal = handleDFLCond((ConditionExpr)lVal);
        }
        if(leftNeedIf)
        {
            IfStmt ifLeft = Jimple.v().newIfStmt(lVal, noop1);
            body.getUnits().add(ifLeft);
            Util.addLnPosTags(ifLeft.getConditionBox(), binary.left().position());
            Util.addLnPosTags(ifLeft, binary.left().position());
        }
        soot.jimple.Stmt endNoop = Jimple.v().newNopStmt();
        Value rVal = base().createAggressiveExpr(binary.right(), false, false);
        boolean rightNeedIf = needSootIf(rVal);
        if(!(rVal instanceof ConditionExpr))
        {
            rVal = Jimple.v().newEqExpr(rVal, IntConstant.v(0));
        } else
        {
            rVal = reverseCondition((ConditionExpr)rVal);
            rVal = handleDFLCond((ConditionExpr)rVal);
        }
        if(rightNeedIf)
        {
            IfStmt ifRight = Jimple.v().newIfStmt(rVal, noop1);
            body.getUnits().add(ifRight);
            Util.addLnPosTags(ifRight.getConditionBox(), binary.right().position());
            Util.addLnPosTags(ifRight, binary.right().position());
        }
        soot.jimple.Stmt assign1 = Jimple.v().newAssignStmt(retLocal, IntConstant.v(1));
        body.getUnits().add(assign1);
        soot.jimple.Stmt gotoEnd1 = Jimple.v().newGotoStmt(endNoop);
        body.getUnits().add(gotoEnd1);
        body.getUnits().add(noop1);
        soot.jimple.Stmt assign2 = Jimple.v().newAssignStmt(retLocal, IntConstant.v(0));
        body.getUnits().add(assign2);
        body.getUnits().add(endNoop);
        Util.addLnPosTags(assign1, binary.position());
        Util.addLnPosTags(assign2, binary.position());
        return retLocal;
    }

    private Value createCondOr(Binary binary)
    {
        Local retLocal = lg.generateLocal(BooleanType.v());
        soot.jimple.Stmt endNoop = Jimple.v().newNopStmt();
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        Value lVal = base().createAggressiveExpr(binary.left(), false, false);
        boolean leftNeedIf = needSootIf(lVal);
        if(!(lVal instanceof ConditionExpr))
            lVal = Jimple.v().newNeExpr(lVal, IntConstant.v(0));
        else
            lVal = handleDFLCond((ConditionExpr)lVal);
        if(leftNeedIf)
        {
            IfStmt ifLeft = Jimple.v().newIfStmt(lVal, noop1);
            body.getUnits().add(ifLeft);
            Util.addLnPosTags(ifLeft, binary.left().position());
            Util.addLnPosTags(ifLeft.getConditionBox(), binary.left().position());
        }
        Value rVal = base().createAggressiveExpr(binary.right(), false, false);
        boolean rightNeedIf = needSootIf(rVal);
        if(!(rVal instanceof ConditionExpr))
        {
            rVal = Jimple.v().newEqExpr(rVal, IntConstant.v(0));
        } else
        {
            if(inLeftOr == 0)
                rVal = reverseCondition((ConditionExpr)rVal);
            rVal = handleDFLCond((ConditionExpr)rVal);
        }
        if(rightNeedIf)
        {
            IfStmt ifRight = Jimple.v().newIfStmt(rVal, noop2);
            body.getUnits().add(ifRight);
            Util.addLnPosTags(ifRight, binary.right().position());
            Util.addLnPosTags(ifRight.getConditionBox(), binary.right().position());
        }
        body.getUnits().add(noop1);
        soot.jimple.Stmt assign2 = Jimple.v().newAssignStmt(retLocal, IntConstant.v(1));
        body.getUnits().add(assign2);
        Util.addLnPosTags(assign2, binary.position());
        soot.jimple.Stmt gotoEnd2 = Jimple.v().newGotoStmt(endNoop);
        body.getUnits().add(gotoEnd2);
        body.getUnits().add(noop2);
        soot.jimple.Stmt assign3 = Jimple.v().newAssignStmt(retLocal, IntConstant.v(0));
        body.getUnits().add(assign3);
        Util.addLnPosTags(assign3, binary.position());
        body.getUnits().add(endNoop);
        Util.addLnPosTags(assign2, binary.position());
        Util.addLnPosTags(assign3, binary.position());
        return retLocal;
    }

    private Local handleCondBinExpr(ConditionExpr condExpr)
    {
        Local boolLocal = lg.generateLocal(BooleanType.v());
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        Value newVal = reverseCondition(condExpr);
        newVal = handleDFLCond((ConditionExpr)newVal);
        soot.jimple.Stmt ifStmt = Jimple.v().newIfStmt(newVal, noop1);
        body.getUnits().add(ifStmt);
        body.getUnits().add(Jimple.v().newAssignStmt(boolLocal, IntConstant.v(1)));
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(noop2);
        body.getUnits().add(goto1);
        body.getUnits().add(noop1);
        body.getUnits().add(Jimple.v().newAssignStmt(boolLocal, IntConstant.v(0)));
        body.getUnits().add(noop2);
        return boolLocal;
    }

    private Local handleCondBinExpr(ConditionExpr condExpr, boolean reverse)
    {
        Local boolLocal = lg.generateLocal(BooleanType.v());
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        Value newVal = condExpr;
        if(reverse)
            newVal = reverseCondition(condExpr);
        newVal = handleDFLCond((ConditionExpr)newVal);
        soot.jimple.Stmt ifStmt = Jimple.v().newIfStmt(newVal, noop1);
        body.getUnits().add(ifStmt);
        body.getUnits().add(Jimple.v().newAssignStmt(boolLocal, IntConstant.v(1)));
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(noop2);
        body.getUnits().add(goto1);
        body.getUnits().add(noop1);
        body.getUnits().add(Jimple.v().newAssignStmt(boolLocal, IntConstant.v(0)));
        body.getUnits().add(noop2);
        return boolLocal;
    }

    private Local createStringBuffer(Expr expr)
    {
        Local local = lg.generateLocal(RefType.v("java.lang.StringBuffer"));
        NewExpr newExpr = Jimple.v().newNewExpr(RefType.v("java.lang.StringBuffer"));
        soot.jimple.Stmt assign = Jimple.v().newAssignStmt(local, newExpr);
        body.getUnits().add(assign);
        Util.addLnPosTags(assign, expr.position());
        SootClass classToInvoke1 = Scene.v().getSootClass("java.lang.StringBuffer");
        SootMethodRef methodToInvoke1 = Scene.v().makeMethodRef(classToInvoke1, "<init>", new ArrayList(), VoidType.v(), false);
        SpecialInvokeExpr invoke = Jimple.v().newSpecialInvokeExpr(local, methodToInvoke1);
        soot.jimple.Stmt invokeStmt = Jimple.v().newInvokeStmt(invoke);
        body.getUnits().add(invokeStmt);
        Util.addLnPosTags(invokeStmt, expr.position());
        return local;
    }

    private Local createToString(Local sb, Expr expr)
    {
        Local newString = lg.generateLocal(RefType.v("java.lang.String"));
        SootClass classToInvoke2 = Scene.v().getSootClass("java.lang.StringBuffer");
        SootMethodRef methodToInvoke2 = Scene.v().makeMethodRef(classToInvoke2, "toString", new ArrayList(), RefType.v("java.lang.String"), false);
        VirtualInvokeExpr toStringInvoke = Jimple.v().newVirtualInvokeExpr(sb, methodToInvoke2);
        soot.jimple.Stmt lastAssign = Jimple.v().newAssignStmt(newString, toStringInvoke);
        body.getUnits().add(lastAssign);
        Util.addLnPosTags(lastAssign, expr.position());
        return newString;
    }

    private boolean isStringConcat(Expr expr)
    {
        if(expr instanceof Binary)
        {
            Binary bin = (Binary)expr;
            if(bin.operator() == Binary.ADD)
                return bin.type().toString().equals("java.lang.String");
            else
                return false;
        }
        if(expr instanceof Assign)
        {
            Assign assign = (Assign)expr;
            if(assign.operator() == Assign.ADD_ASSIGN)
                return assign.type().toString().equals("java.lang.String");
            else
                return false;
        } else
        {
            return false;
        }
    }

    private Local generateAppends(Expr expr, Local sb)
    {
        if(isStringConcat(expr))
        {
            if(expr instanceof Binary)
            {
                sb = generateAppends(((Binary)expr).left(), sb);
                sb = generateAppends(((Binary)expr).right(), sb);
            } else
            {
                sb = generateAppends(((Assign)expr).left(), sb);
                sb = generateAppends(((Assign)expr).right(), sb);
            }
        } else
        {
            Value toApp = base().createAggressiveExpr(expr, false, false);
            soot.Type appendType = null;
            if(toApp instanceof StringConstant)
                appendType = RefType.v("java.lang.String");
            else
            if(toApp instanceof NullConstant)
                appendType = Scene.v().getObjectType();
            else
            if(toApp instanceof Constant)
                appendType = toApp.getType();
            else
            if(toApp instanceof Local)
            {
                if(((Local)toApp).getType() instanceof PrimType)
                    appendType = ((Local)toApp).getType();
                else
                if(((Local)toApp).getType() instanceof RefType)
                {
                    if(((Local)toApp).getType().toString().equals("java.lang.String"))
                        appendType = RefType.v("java.lang.String");
                    else
                    if(((Local)toApp).getType().toString().equals("java.lang.StringBuffer"))
                        appendType = RefType.v("java.lang.StringBuffer");
                    else
                        appendType = Scene.v().getObjectType();
                } else
                {
                    appendType = Scene.v().getObjectType();
                }
            } else
            if(toApp instanceof ConditionExpr)
            {
                toApp = handleCondBinExpr((ConditionExpr)toApp);
                appendType = BooleanType.v();
            }
            if((appendType instanceof ShortType) || (appendType instanceof ByteType))
            {
                Local intLocal = lg.generateLocal(IntType.v());
                soot.jimple.Expr cast = Jimple.v().newCastExpr(toApp, IntType.v());
                soot.jimple.Stmt castAssign = Jimple.v().newAssignStmt(intLocal, cast);
                body.getUnits().add(castAssign);
                toApp = intLocal;
                appendType = IntType.v();
            }
            ArrayList paramsTypes = new ArrayList();
            paramsTypes.add(appendType);
            ArrayList params = new ArrayList();
            params.add(toApp);
            SootClass classToInvoke = Scene.v().getSootClass("java.lang.StringBuffer");
            SootMethodRef methodToInvoke = Scene.v().makeMethodRef(classToInvoke, "append", paramsTypes, RefType.v("java.lang.StringBuffer"), false);
            VirtualInvokeExpr appendInvoke = Jimple.v().newVirtualInvokeExpr(sb, methodToInvoke, params);
            Util.addLnPosTags(appendInvoke.getArgBox(0), expr.position());
            Local tmp = lg.generateLocal(RefType.v("java.lang.StringBuffer"));
            soot.jimple.Stmt appendStmt = Jimple.v().newAssignStmt(tmp, appendInvoke);
            sb = tmp;
            body.getUnits().add(appendStmt);
            Util.addLnPosTags(appendStmt, expr.position());
        }
        return sb;
    }

    private Value getUnaryLocal(Unary unary)
    {
        Expr expr = unary.expr();
        polyglot.ast.Unary.Operator op = unary.operator();
        if(op == Unary.POST_INC || op == Unary.PRE_INC || op == Unary.POST_DEC || op == Unary.PRE_DEC)
        {
            if(base().needsAccessor(unary.expr()))
                return base().handlePrivateFieldUnarySet(unary);
            Value left = base().createLHS(unary.expr());
            Value leftClone = Jimple.cloneIfNecessary(left);
            Local tmp = lg.generateLocal(left.getType());
            AssignStmt stmt1 = Jimple.v().newAssignStmt(tmp, left);
            body.getUnits().add(stmt1);
            Util.addLnPosTags(stmt1, unary.position());
            Value incVal = base().getConstant(left.getType(), 1);
            BinopExpr binExpr;
            if(unary.operator() == Unary.PRE_INC || unary.operator() == Unary.POST_INC)
                binExpr = Jimple.v().newAddExpr(tmp, incVal);
            else
                binExpr = Jimple.v().newSubExpr(tmp, incVal);
            Local tmp2 = lg.generateLocal(left.getType());
            AssignStmt assign = Jimple.v().newAssignStmt(tmp2, binExpr);
            body.getUnits().add(assign);
            AssignStmt stmt3 = Jimple.v().newAssignStmt(leftClone, tmp2);
            body.getUnits().add(stmt3);
            if(unary.operator() == Unary.POST_DEC || unary.operator() == Unary.POST_INC)
                return tmp;
            else
                return tmp2;
        }
        if(op == Unary.BIT_NOT)
        {
            IntConstant int1 = IntConstant.v(-1);
            Local retLocal = generateLocal(expr.type());
            Value sootExpr = base().createAggressiveExpr(expr, false, false);
            XorExpr xor = Jimple.v().newXorExpr(sootExpr, base().getConstant(sootExpr.getType(), -1));
            Util.addLnPosTags(xor.getOp1Box(), expr.position());
            soot.jimple.Stmt assign1 = Jimple.v().newAssignStmt(retLocal, xor);
            body.getUnits().add(assign1);
            Util.addLnPosTags(assign1, unary.position());
            return retLocal;
        }
        if(op == Unary.NEG)
        {
            Value sootExpr;
            if(expr instanceof IntLit)
            {
                long longVal = ((IntLit)expr).value();
                if(((IntLit)expr).kind() == IntLit.LONG)
                    sootExpr = LongConstant.v(-longVal);
                else
                    sootExpr = IntConstant.v(-(int)longVal);
            } else
            if(expr instanceof FloatLit)
            {
                double doubleVal = ((FloatLit)expr).value();
                if(((FloatLit)expr).kind() == FloatLit.DOUBLE)
                    sootExpr = DoubleConstant.v(-doubleVal);
                else
                    sootExpr = FloatConstant.v(-(float)doubleVal);
            } else
            {
                Value local = base().createAggressiveExpr(expr, false, false);
                NegExpr negExpr = Jimple.v().newNegExpr(local);
                sootExpr = negExpr;
                Util.addLnPosTags(negExpr.getOpBox(), expr.position());
            }
            Local retLocal = generateLocal(expr.type());
            soot.jimple.Stmt assign = Jimple.v().newAssignStmt(retLocal, sootExpr);
            body.getUnits().add(assign);
            Util.addLnPosTags(assign, expr.position());
            return retLocal;
        }
        if(op == Unary.POS)
        {
            Local retLocal = generateLocal(expr.type());
            Value sootExpr = base().createAggressiveExpr(expr, false, false);
            soot.jimple.Stmt assign = Jimple.v().newAssignStmt(retLocal, sootExpr);
            body.getUnits().add(assign);
            Util.addLnPosTags(assign, expr.position());
            return retLocal;
        }
        if(op == Unary.NOT)
        {
            boolean repush = false;
            soot.jimple.Stmt tNoop = null;
            soot.jimple.Stmt fNoop = null;
            if(!trueNoop.empty() && !falseNoop.empty())
            {
                tNoop = (soot.jimple.Stmt)trueNoop.pop();
                fNoop = (soot.jimple.Stmt)falseNoop.pop();
                repush = true;
            }
            Value local = base().createAggressiveExpr(expr, false, false);
            if(repush)
            {
                trueNoop.push(tNoop);
                falseNoop.push(fNoop);
            }
            if(local instanceof ConditionExpr)
                local = handleCondBinExpr((ConditionExpr)local);
            NeExpr neExpr = Jimple.v().newNeExpr(local, base().getConstant(local.getType(), 0));
            soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
            IfStmt ifStmt;
            if(!falseNoop.empty())
                ifStmt = Jimple.v().newIfStmt(neExpr, (Unit)falseNoop.peek());
            else
                ifStmt = Jimple.v().newIfStmt(neExpr, noop1);
            body.getUnits().add(ifStmt);
            Util.addLnPosTags(ifStmt, expr.position());
            Util.addLnPosTags(ifStmt.getConditionBox(), expr.position());
            if(!falseNoop.empty())
            {
                return IntConstant.v(1);
            } else
            {
                Local retLocal = lg.generateLocal(local.getType());
                soot.jimple.Stmt assign1 = Jimple.v().newAssignStmt(retLocal, base().getConstant(retLocal.getType(), 1));
                body.getUnits().add(assign1);
                Util.addLnPosTags(assign1, expr.position());
                soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
                soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(noop2);
                body.getUnits().add(goto1);
                body.getUnits().add(noop1);
                soot.jimple.Stmt assign2 = Jimple.v().newAssignStmt(retLocal, base().getConstant(retLocal.getType(), 0));
                body.getUnits().add(assign2);
                Util.addLnPosTags(assign2, expr.position());
                body.getUnits().add(noop2);
                return retLocal;
            }
        } else
        {
            throw new RuntimeException("Unhandled Unary Expr");
        }
    }

    protected Constant getConstant(soot.Type type, int val)
    {
        if(type instanceof DoubleType)
            return DoubleConstant.v(val);
        if(type instanceof FloatType)
            return FloatConstant.v(val);
        if(type instanceof LongType)
            return LongConstant.v(val);
        else
            return IntConstant.v(val);
    }

    private Value getCastLocal(Cast castExpr)
    {
        if(castExpr.expr().type().equals(castExpr.type()) || castExpr.type().isClass() && Util.getSootType(castExpr.type()).toString().equals(Scene.v().getObjectType().toString()))
        {
            return base().createAggressiveExpr(castExpr.expr(), false, false);
        } else
        {
            Value val = base().createAggressiveExpr(castExpr.expr(), false, false);
            soot.Type type = Util.getSootType(castExpr.type());
            CastExpr cast = Jimple.v().newCastExpr(val, type);
            Util.addLnPosTags(cast.getOpBox(), castExpr.expr().position());
            Local retLocal = lg.generateLocal(cast.getCastType());
            soot.jimple.Stmt castAssign = Jimple.v().newAssignStmt(retLocal, cast);
            body.getUnits().add(castAssign);
            Util.addLnPosTags(castAssign, castExpr.position());
            return retLocal;
        }
    }

    private ArrayList getSootParams(ProcedureCall call)
    {
        ArrayList sootParams = new ArrayList();
        Value nextExpr;
        for(Iterator it = call.arguments().iterator(); it.hasNext(); sootParams.add(nextExpr))
        {
            Expr next = (Expr)it.next();
            nextExpr = base().createAggressiveExpr(next, false, false);
            if(nextExpr instanceof ConditionExpr)
                nextExpr = handleCondBinExpr((ConditionExpr)nextExpr);
        }

        return sootParams;
    }

    private ArrayList getSootParamsTypes(ProcedureCall call)
    {
        ArrayList sootParamsTypes = new ArrayList();
        Object next;
        for(Iterator it = call.procedureInstance().formalTypes().iterator(); it.hasNext(); sootParamsTypes.add(Util.getSootType((Type)next)))
            next = it.next();

        return sootParamsTypes;
    }

    private SootMethodRef getMethodFromClass(SootClass sootClass, String name, ArrayList paramTypes, soot.Type returnType, boolean isStatic)
    {
        SootMethodRef ref = Scene.v().makeMethodRef(sootClass, name, paramTypes, returnType, isStatic);
        return ref;
    }

    private void handleFinalLocalParams(ArrayList sootParams, ArrayList sootParamTypes, ClassType keyType)
    {
        HashMap finalLocalInfo = InitialResolver.v().finalLocalInfo();
        if(finalLocalInfo != null && finalLocalInfo.containsKey(new IdentityKey(keyType)))
        {
            AnonLocalClassInfo alci = (AnonLocalClassInfo)finalLocalInfo.get(new IdentityKey(keyType));
            ArrayList finalLocals = alci.finalLocalsUsed();
            if(finalLocals != null)
            {
                LocalInstance li;
                for(Iterator it = finalLocals.iterator(); it.hasNext(); sootParams.add(getLocal(li)))
                {
                    Object next = it.next();
                    li = (LocalInstance)((IdentityKey)next).object();
                    sootParamTypes.add(Util.getSootType(li.type()));
                }

            }
        }
    }

    protected Local getThis(soot.Type sootType)
    {
        return Util.getThis(sootType, body, getThisMap, lg);
    }

    protected boolean needsOuterClassRef(ClassType typeToInvoke)
    {
        AnonLocalClassInfo info = (AnonLocalClassInfo)InitialResolver.v().finalLocalInfo().get(new IdentityKey(typeToInvoke));
        if(InitialResolver.v().isAnonInCCall(typeToInvoke))
            return false;
        if(info != null && !info.inStaticMethod())
            return true;
        return typeToInvoke.isNested() && !typeToInvoke.flags().isStatic() && !typeToInvoke.isAnonymous() && !typeToInvoke.isLocal();
    }

    private void handleOuterClassParams(ArrayList sootParams, Value qVal, ArrayList sootParamsTypes, ClassType typeToInvoke)
    {
        ArrayList needsRef = InitialResolver.v().getHasOuterRefInInit();
        boolean addRef = needsOuterClassRef(typeToInvoke);
        if(addRef)
        {
            SootClass outerClass = ((RefType)Util.getSootType(typeToInvoke.outer())).getSootClass();
            sootParamsTypes.add(outerClass.getType());
        }
        if(addRef && !typeToInvoke.isAnonymous() && qVal != null)
            sootParams.add(qVal);
        else
        if(addRef && !typeToInvoke.isAnonymous())
        {
            SootClass outerClass = ((RefType)Util.getSootType(typeToInvoke.outer())).getSootClass();
            sootParams.add(getThis(outerClass.getType()));
        } else
        if(addRef && typeToInvoke.isAnonymous())
        {
            SootClass outerClass = ((RefType)Util.getSootType(typeToInvoke.outer())).getSootClass();
            sootParams.add(getThis(outerClass.getType()));
        }
        if(typeToInvoke.isAnonymous() && qVal != null)
        {
            sootParamsTypes.add(qVal.getType());
            sootParams.add(qVal);
        }
    }

    private void createConstructorCall(ConstructorCall cCall)
    {
        ArrayList sootParams = new ArrayList();
        ArrayList sootParamsTypes = new ArrayList();
        ConstructorInstance cInst = cCall.constructorInstance();
        String containerName = null;
        if(cInst.container() instanceof ClassType)
            containerName = ((ClassType)cInst.container()).fullName();
        SootClass classToInvoke;
        if(cCall.kind() == ConstructorCall.SUPER)
            classToInvoke = ((RefType)Util.getSootType(cInst.container())).getSootClass();
        else
        if(cCall.kind() == ConstructorCall.THIS)
            classToInvoke = body.getMethod().getDeclaringClass();
        else
            throw new RuntimeException("Unknown kind of Constructor Call");
        Local base = specialThisLocal;
        ClassType objType = (ClassType)cInst.container();
        Local qVal = null;
        if(cCall.qualifier() != null)
            qVal = (Local)base().createAggressiveExpr(cCall.qualifier(), false, false);
        handleOuterClassParams(sootParams, qVal, sootParamsTypes, objType);
        sootParams.addAll(getSootParams(cCall));
        sootParamsTypes.addAll(getSootParamsTypes(cCall));
        handleFinalLocalParams(sootParams, sootParamsTypes, (ClassType)cCall.constructorInstance().container());
        SootMethodRef methodToInvoke = getMethodFromClass(classToInvoke, "<init>", sootParamsTypes, VoidType.v(), false);
        SpecialInvokeExpr specialInvokeExpr = Jimple.v().newSpecialInvokeExpr(base, methodToInvoke, sootParams);
        soot.jimple.Stmt invokeStmt = Jimple.v().newInvokeStmt(specialInvokeExpr);
        body.getUnits().add(invokeStmt);
        Util.addLnPosTags(invokeStmt, cCall.position());
        int numParams = 0;
        for(Iterator invokeParamsIt = cCall.arguments().iterator(); invokeParamsIt.hasNext();)
        {
            Util.addLnPosTags(specialInvokeExpr.getArgBox(numParams), ((Expr)invokeParamsIt.next()).position());
            numParams++;
        }

        if(body.getMethod().getName().equals("<init>") && cCall.kind() == ConstructorCall.SUPER)
        {
            handleOuterClassThisInit(body.getMethod());
            handleFinalLocalInits();
            handleFieldInits(body.getMethod());
            handleInitializerBlocks(body.getMethod());
        }
    }

    private void handleFinalLocalInits()
    {
        ArrayList finalsList = ((PolyglotMethodSource)body.getMethod().getSource()).getFinalsList();
        if(finalsList == null)
            return;
        int paramCount = paramRefCount - finalsList.size();
        for(Iterator it = finalsList.iterator(); it.hasNext();)
        {
            SootField sf = (SootField)it.next();
            FieldRef fieldRef = Jimple.v().newInstanceFieldRef(specialThisLocal, sf.makeRef());
            AssignStmt stmt = Jimple.v().newAssignStmt(fieldRef, body.getParameterLocal(paramCount));
            body.getUnits().add(stmt);
            paramCount++;
        }

    }

    private void createLocalClassDecl(LocalClassDecl cDecl)
    {
        BiMap lcMap = InitialResolver.v().getLocalClassMap();
        String name = Util.getSootType(cDecl.decl().type()).toString();
        if(!InitialResolver.v().hasClassInnerTag(body.getMethod().getDeclaringClass(), name))
            Util.addInnerClassTag(body.getMethod().getDeclaringClass(), name, null, cDecl.decl().name(), Util.getModifier(cDecl.decl().flags()));
    }

    private Local getNewLocal(New newExpr)
    {
        ArrayList sootParams = new ArrayList();
        ArrayList sootParamsTypes = new ArrayList();
        ClassType objType = (ClassType)newExpr.objectType().type();
        if(newExpr.anonType() != null)
        {
            objType = newExpr.anonType();
            String name = Util.getSootType(objType).toString();
            ClassType outerType = objType.outer();
            if(!InitialResolver.v().hasClassInnerTag(body.getMethod().getDeclaringClass(), name))
                Util.addInnerClassTag(body.getMethod().getDeclaringClass(), name, null, null, outerType.flags().isInterface() ? 9 : Util.getModifier(objType.flags()));
        } else
        if(!objType.isTopLevel())
        {
            String name = Util.getSootType(objType).toString();
            ClassType outerType = objType.outer();
            if(!InitialResolver.v().hasClassInnerTag(body.getMethod().getDeclaringClass(), name))
                Util.addInnerClassTag(body.getMethod().getDeclaringClass(), name, Util.getSootType(outerType).toString(), objType.name(), outerType.flags().isInterface() ? 9 : Util.getModifier(objType.flags()));
        }
        RefType sootType = (RefType)Util.getSootType(objType);
        Local retLocal = lg.generateLocal(sootType);
        NewExpr sootNew = Jimple.v().newNewExpr(sootType);
        AssignStmt stmt = Jimple.v().newAssignStmt(retLocal, sootNew);
        body.getUnits().add(stmt);
        Util.addLnPosTags(stmt, newExpr.position());
        Util.addLnPosTags(stmt.getRightOpBox(), newExpr.position());
        SootClass classToInvoke = sootType.getSootClass();
        Value qVal = null;
        if(newExpr.qualifier() != null)
            qVal = base().createAggressiveExpr(newExpr.qualifier(), false, false);
        handleOuterClassParams(sootParams, qVal, sootParamsTypes, objType);
        boolean repush = false;
        soot.jimple.Stmt tNoop = null;
        soot.jimple.Stmt fNoop = null;
        if(!trueNoop.empty() && !falseNoop.empty())
        {
            tNoop = (soot.jimple.Stmt)trueNoop.pop();
            fNoop = (soot.jimple.Stmt)falseNoop.pop();
            repush = true;
        }
        sootParams.addAll(getSootParams(newExpr));
        if(repush)
        {
            trueNoop.push(tNoop);
            falseNoop.push(fNoop);
        }
        sootParamsTypes.addAll(getSootParamsTypes(newExpr));
        handleFinalLocalParams(sootParams, sootParamsTypes, objType);
        SootMethodRef methodToInvoke = getMethodFromClass(classToInvoke, "<init>", sootParamsTypes, VoidType.v(), false);
        SpecialInvokeExpr specialInvokeExpr = Jimple.v().newSpecialInvokeExpr(retLocal, methodToInvoke, sootParams);
        soot.jimple.Stmt invokeStmt = Jimple.v().newInvokeStmt(specialInvokeExpr);
        body.getUnits().add(invokeStmt);
        Util.addLnPosTags(invokeStmt, newExpr.position());
        int numParams = 0;
        for(Iterator invokeParamsIt = newExpr.arguments().iterator(); invokeParamsIt.hasNext();)
        {
            Util.addLnPosTags(specialInvokeExpr.getArgBox(numParams), ((Expr)invokeParamsIt.next()).position());
            numParams++;
        }

        return retLocal;
    }

    protected SootMethodRef getSootMethodRef(Call call)
    {
        SootClass receiverTypeClass;
        if(Util.getSootType(call.methodInstance().container()).equals(Scene.v().getObjectType()))
        {
            soot.Type sootRecType = Scene.v().getObjectType();
            receiverTypeClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
        } else
        {
            soot.Type sootRecType;
            if(call.target().type() == null)
                sootRecType = Util.getSootType(call.methodInstance().container());
            else
                sootRecType = Util.getSootType(call.target().type());
            if(sootRecType instanceof RefType)
                receiverTypeClass = ((RefType)sootRecType).getSootClass();
            else
            if(sootRecType instanceof soot.ArrayType)
                receiverTypeClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
            else
                throw new RuntimeException((new StringBuilder()).append("call target problem: ").append(call).toString());
        }
        MethodInstance methodInstance = call.methodInstance();
        soot.Type sootRetType = Util.getSootType(methodInstance.returnType());
        ArrayList sootParamsTypes = getSootParamsTypes(call);
        SootMethodRef callMethod = Scene.v().makeMethodRef(receiverTypeClass, methodInstance.name(), sootParamsTypes, sootRetType, methodInstance.flags().isStatic());
        return callMethod;
    }

    private Local getCallLocal(Call call)
    {
        String name = call.name();
        Receiver receiver = call.target();
        Local baseLocal;
        if((receiver instanceof Special) && ((Special)receiver).kind() == Special.SUPER && ((Special)receiver).qualifier() != null)
        {
            baseLocal = getSpecialSuperQualifierLocal(call);
            return baseLocal;
        }
        baseLocal = (Local)base().getBaseLocal(receiver);
        boolean repush = false;
        soot.jimple.Stmt tNoop = null;
        soot.jimple.Stmt fNoop = null;
        if(!trueNoop.empty() && !falseNoop.empty())
        {
            tNoop = (soot.jimple.Stmt)trueNoop.pop();
            fNoop = (soot.jimple.Stmt)falseNoop.pop();
            repush = true;
        }
        ArrayList sootParams = getSootParams(call);
        if(repush)
        {
            trueNoop.push(tNoop);
            falseNoop.push(fNoop);
        }
        SootMethodRef callMethod = base().getSootMethodRef(call);
        SootClass receiverTypeClass;
        if(Util.getSootType(call.methodInstance().container()).equals(Scene.v().getObjectType()))
        {
            soot.Type sootRecType = Scene.v().getObjectType();
            receiverTypeClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
        } else
        {
            soot.Type sootRecType;
            if(call.target().type() == null)
                sootRecType = Util.getSootType(call.methodInstance().container());
            else
                sootRecType = Util.getSootType(call.target().type());
            if(sootRecType instanceof RefType)
                receiverTypeClass = ((RefType)sootRecType).getSootClass();
            else
            if(sootRecType instanceof soot.ArrayType)
                receiverTypeClass = Scene.v().getSootClass(Scene.v().getObjectType().toString());
            else
                throw new RuntimeException((new StringBuilder()).append("call target problem: ").append(call).toString());
        }
        MethodInstance methodInstance = call.methodInstance();
        boolean isPrivateAccess = false;
        if(needsAccessor(call))
        {
            SootClass containingClass = ((RefType)Util.getSootType(call.methodInstance().container())).getSootClass();
            SootClass classToAddMethTo = containingClass;
            if(call.methodInstance().flags().isProtected())
            {
                if(InitialResolver.v().hierarchy() == null)
                    InitialResolver.v().hierarchy(new FastHierarchy());
                SootClass addToClass;
                if(body.getMethod().getDeclaringClass().hasOuterClass())
                    for(addToClass = body.getMethod().getDeclaringClass().getOuterClass(); !InitialResolver.v().hierarchy().canStoreType(containingClass.getType(), addToClass.getType()) && addToClass.hasOuterClass(); addToClass = addToClass.getOuterClass());
                else
                    addToClass = containingClass;
                classToAddMethTo = addToClass;
            }
            callMethod = addGetMethodAccessMeth(classToAddMethTo, call).makeRef();
            if(!call.methodInstance().flags().isStatic())
                if(call.target() instanceof Expr)
                    sootParams.add(0, baseLocal);
                else
                if(body.getMethod().getDeclaringClass().declaresFieldByName("this$0"))
                    sootParams.add(0, getThis(Util.getSootType(call.methodInstance().container())));
                else
                    sootParams.add(0, baseLocal);
            isPrivateAccess = true;
        }
        InvokeExpr invokeExpr;
        if(isPrivateAccess)
            invokeExpr = Jimple.v().newStaticInvokeExpr(callMethod, sootParams);
        else
        if(Modifier.isInterface(receiverTypeClass.getModifiers()) && methodInstance.flags().isAbstract())
            invokeExpr = Jimple.v().newInterfaceInvokeExpr(baseLocal, callMethod, sootParams);
        else
        if(methodInstance.flags().isStatic())
            invokeExpr = Jimple.v().newStaticInvokeExpr(callMethod, sootParams);
        else
        if(methodInstance.flags().isPrivate())
            invokeExpr = Jimple.v().newSpecialInvokeExpr(baseLocal, callMethod, sootParams);
        else
        if((receiver instanceof Special) && ((Special)receiver).kind() == Special.SUPER)
            invokeExpr = Jimple.v().newSpecialInvokeExpr(baseLocal, callMethod, sootParams);
        else
            invokeExpr = Jimple.v().newVirtualInvokeExpr(baseLocal, callMethod, sootParams);
        int numParams = 0;
        for(Iterator callParamsIt = call.arguments().iterator(); callParamsIt.hasNext();)
        {
            Util.addLnPosTags(invokeExpr.getArgBox(numParams), ((Expr)callParamsIt.next()).position());
            numParams++;
        }

        if(invokeExpr instanceof InstanceInvokeExpr)
            Util.addLnPosTags(((InstanceInvokeExpr)invokeExpr).getBaseBox(), call.target().position());
        if(invokeExpr.getMethodRef().returnType().equals(VoidType.v()))
        {
            soot.jimple.Stmt invoke = Jimple.v().newInvokeStmt(invokeExpr);
            body.getUnits().add(invoke);
            Util.addLnPosTags(invoke, call.position());
            return null;
        } else
        {
            Local retLocal = lg.generateLocal(invokeExpr.getMethodRef().returnType());
            soot.jimple.Stmt assignStmt = Jimple.v().newAssignStmt(retLocal, invokeExpr);
            body.getUnits().add(assignStmt);
            Util.addLnPosTags(assignStmt, call.position());
            return retLocal;
        }
    }

    protected Value getBaseLocal(Receiver receiver)
    {
        if(receiver instanceof TypeNode)
            return generateLocal(((TypeNode)receiver).type());
        Value val = base().createAggressiveExpr((Expr)receiver, false, false);
        if(val instanceof Constant)
        {
            Local retLocal = lg.generateLocal(val.getType());
            AssignStmt stmt = Jimple.v().newAssignStmt(retLocal, val);
            body.getUnits().add(stmt);
            return retLocal;
        } else
        {
            return val;
        }
    }

    private Local getNewArrayLocal(NewArray newArrExpr)
    {
        soot.Type sootType = Util.getSootType(newArrExpr.type());
        soot.jimple.Expr expr;
        if(newArrExpr.numDims() == 1)
        {
            Value dimLocal;
            if(newArrExpr.additionalDims() == 1)
                dimLocal = IntConstant.v(1);
            else
                dimLocal = base().createAggressiveExpr((Expr)newArrExpr.dims().get(0), false, false);
            NewArrayExpr newArrayExpr = Jimple.v().newNewArrayExpr(((soot.ArrayType)sootType).getElementType(), dimLocal);
            expr = newArrayExpr;
            if(newArrExpr.additionalDims() != 1)
                Util.addLnPosTags(newArrayExpr.getSizeBox(), ((Expr)newArrExpr.dims().get(0)).position());
        } else
        {
            ArrayList valuesList = new ArrayList();
            for(Iterator it = newArrExpr.dims().iterator(); it.hasNext(); valuesList.add(base().createAggressiveExpr((Expr)it.next(), false, false)));
            if(newArrExpr.additionalDims() != 0)
                valuesList.add(IntConstant.v(newArrExpr.additionalDims()));
            NewMultiArrayExpr newMultiArrayExpr = Jimple.v().newNewMultiArrayExpr((soot.ArrayType)sootType, valuesList);
            expr = newMultiArrayExpr;
            Iterator sizeBoxIt = newArrExpr.dims().iterator();
            for(int counter = 0; sizeBoxIt.hasNext(); counter++)
                Util.addLnPosTags(newMultiArrayExpr.getSizeBox(counter), ((Expr)sizeBoxIt.next()).position());

        }
        Local retLocal = lg.generateLocal(sootType);
        AssignStmt stmt = Jimple.v().newAssignStmt(retLocal, expr);
        body.getUnits().add(stmt);
        Util.addLnPosTags(stmt, newArrExpr.position());
        Util.addLnPosTags(stmt.getRightOpBox(), newArrExpr.position());
        if(newArrExpr.init() != null)
        {
            Value initVal = getArrayInitLocal(newArrExpr.init(), newArrExpr.type());
            AssignStmt initStmt = Jimple.v().newAssignStmt(retLocal, initVal);
            body.getUnits().add(initStmt);
        }
        return retLocal;
    }

    private Local getArrayInitLocal(ArrayInit arrInit, Type lhsType)
    {
        Local local = generateLocal(lhsType);
        NewArrayExpr arrExpr = Jimple.v().newNewArrayExpr(((soot.ArrayType)local.getType()).getElementType(), IntConstant.v(arrInit.elements().size()));
        soot.jimple.Stmt assign = Jimple.v().newAssignStmt(local, arrExpr);
        body.getUnits().add(assign);
        Util.addLnPosTags(assign, arrInit.position());
        Iterator it = arrInit.elements().iterator();
        for(int index = 0; it.hasNext(); index++)
        {
            Expr elemExpr = (Expr)it.next();
            Value elem;
            if(elemExpr instanceof ArrayInit)
            {
                if(((ArrayInit)elemExpr).type() instanceof NullType)
                {
                    if(lhsType instanceof ArrayType)
                        elem = getArrayInitLocal((ArrayInit)elemExpr, ((ArrayType)lhsType).base());
                    else
                        elem = getArrayInitLocal((ArrayInit)elemExpr, lhsType);
                } else
                {
                    elem = getArrayInitLocal((ArrayInit)elemExpr, ((ArrayType)lhsType).base());
                }
            } else
            {
                elem = base().createAggressiveExpr(elemExpr, false, false);
            }
            ArrayRef arrRef = Jimple.v().newArrayRef(local, IntConstant.v(index));
            AssignStmt elemAssign = Jimple.v().newAssignStmt(arrRef, elem);
            body.getUnits().add(elemAssign);
            Util.addLnPosTags(elemAssign, elemExpr.position());
            Util.addLnPosTags(elemAssign.getRightOpBox(), elemExpr.position());
        }

        return local;
    }

    protected Value createLHS(Expr expr)
    {
        if(expr instanceof polyglot.ast.Local)
            return getLocal((polyglot.ast.Local)expr);
        if(expr instanceof ArrayAccess)
            return getArrayRefLocalLeft((ArrayAccess)expr);
        if(expr instanceof Field)
            return getFieldLocalLeft((Field)expr);
        else
            throw new RuntimeException("Unhandled LHS");
    }

    private Value getArrayRefLocalLeft(ArrayAccess arrayRefExpr)
    {
        Expr array = arrayRefExpr.array();
        Expr access = arrayRefExpr.index();
        Local arrLocal = (Local)base().createAggressiveExpr(array, false, false);
        Value arrAccess = base().createAggressiveExpr(access, false, false);
        Local retLocal = generateLocal(arrayRefExpr.type());
        ArrayRef ref = Jimple.v().newArrayRef(arrLocal, arrAccess);
        Util.addLnPosTags(ref.getBaseBox(), arrayRefExpr.array().position());
        Util.addLnPosTags(ref.getIndexBox(), arrayRefExpr.index().position());
        return ref;
    }

    private Value getArrayRefLocal(ArrayAccess arrayRefExpr)
    {
        Expr array = arrayRefExpr.array();
        Expr access = arrayRefExpr.index();
        Local arrLocal = (Local)base().createAggressiveExpr(array, false, false);
        Value arrAccess = base().createAggressiveExpr(access, false, false);
        Local retLocal = generateLocal(arrayRefExpr.type());
        ArrayRef ref = Jimple.v().newArrayRef(arrLocal, arrAccess);
        Util.addLnPosTags(ref.getBaseBox(), arrayRefExpr.array().position());
        Util.addLnPosTags(ref.getIndexBox(), arrayRefExpr.index().position());
        soot.jimple.Stmt stmt = Jimple.v().newAssignStmt(retLocal, ref);
        body.getUnits().add(stmt);
        Util.addLnPosTags(stmt, arrayRefExpr.position());
        return retLocal;
    }

    private Local getSpecialSuperQualifierLocal(Expr expr)
    {
        ArrayList methodParams = new ArrayList();
        SootClass classToInvoke;
        if(expr instanceof Call)
        {
            Special target = (Special)((Call)expr).target();
            classToInvoke = ((RefType)Util.getSootType(target.qualifier().type())).getSootClass();
            methodParams = getSootParams((Call)expr);
        } else
        if(expr instanceof Field)
        {
            Special target = (Special)((Field)expr).target();
            classToInvoke = ((RefType)Util.getSootType(target.qualifier().type())).getSootClass();
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Trying to create special super qualifier for: ").append(expr).append(" which is not a field or call").toString());
        }
        SootMethod methToInvoke = makeSuperAccessMethod(classToInvoke, expr);
        Local classToInvokeLocal = Util.getThis(classToInvoke.getType(), body, getThisMap, lg);
        methodParams.add(0, classToInvokeLocal);
        InvokeExpr invokeExpr = Jimple.v().newStaticInvokeExpr(methToInvoke.makeRef(), methodParams);
        if(!methToInvoke.getReturnType().equals(VoidType.v()))
        {
            Local retLocal = lg.generateLocal(methToInvoke.getReturnType());
            AssignStmt stmt = Jimple.v().newAssignStmt(retLocal, invokeExpr);
            body.getUnits().add(stmt);
            return retLocal;
        } else
        {
            body.getUnits().add(Jimple.v().newInvokeStmt(invokeExpr));
            return null;
        }
    }

    private Local getSpecialLocal(Special specialExpr)
    {
        if(specialExpr.kind() == Special.SUPER)
            if(specialExpr.qualifier() == null)
                return specialThisLocal;
            else
                return getThis(Util.getSootType(specialExpr.qualifier().type()));
        if(specialExpr.kind() == Special.THIS)
        {
            if(specialExpr.qualifier() == null)
                return specialThisLocal;
            else
                return getThis(Util.getSootType(specialExpr.qualifier().type()));
        } else
        {
            throw new RuntimeException("Unknown Special");
        }
    }

    private SootMethod makeSuperAccessMethod(SootClass classToInvoke, Object memberToAccess)
    {
        String name = (new StringBuilder()).append("access$").append(InitialResolver.v().getNextPrivateAccessCounter()).append("00").toString();
        ArrayList paramTypes = new ArrayList();
        paramTypes.add(classToInvoke.getType());
        SootMethod meth;
        MethodSource src;
        if(memberToAccess instanceof Field)
        {
            Field fieldToAccess = (Field)memberToAccess;
            meth = Scene.v().makeSootMethod(name, paramTypes, Util.getSootType(fieldToAccess.type()), 8);
            PrivateFieldAccMethodSource fSrc = new PrivateFieldAccMethodSource(Util.getSootType(fieldToAccess.type()), fieldToAccess.name(), fieldToAccess.flags().isStatic(), ((RefType)Util.getSootType(fieldToAccess.target().type())).getSootClass());
            src = fSrc;
        } else
        if(memberToAccess instanceof Call)
        {
            Call methToAccess = (Call)memberToAccess;
            paramTypes.addAll(getSootParamsTypes(methToAccess));
            meth = Scene.v().makeSootMethod(name, paramTypes, Util.getSootType(methToAccess.methodInstance().returnType()), 8);
            PrivateMethodAccMethodSource mSrc = new PrivateMethodAccMethodSource(methToAccess.methodInstance());
            src = mSrc;
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("trying to access unhandled member type: ").append(memberToAccess).toString());
        }
        classToInvoke.addMethod(meth);
        meth.setActiveBody(src.getBody(meth, null));
        meth.addTag(new SyntheticTag());
        return meth;
    }

    private Local getInstanceOfLocal(Instanceof instExpr)
    {
        soot.Type sootType = Util.getSootType(instExpr.compareType().type());
        Value local = base().createAggressiveExpr(instExpr.expr(), false, false);
        InstanceOfExpr instOfExpr = Jimple.v().newInstanceOfExpr(local, sootType);
        Local lhs = lg.generateLocal(BooleanType.v());
        AssignStmt instAssign = Jimple.v().newAssignStmt(lhs, instOfExpr);
        body.getUnits().add(instAssign);
        Util.addLnPosTags(instAssign, instExpr.position());
        Util.addLnPosTags(instAssign.getRightOpBox(), instExpr.position());
        Util.addLnPosTags(instOfExpr.getOpBox(), instExpr.expr().position());
        return lhs;
    }

    private Local getConditionalLocal(Conditional condExpr)
    {
        soot.jimple.Stmt noop1 = Jimple.v().newNopStmt();
        Expr condition = condExpr.cond();
        createBranchingExpr(condition, noop1, false);
        Local retLocal = generateLocal(condExpr.type());
        Expr consequence = condExpr.consequent();
        Value conseqVal = base().createAggressiveExpr(consequence, false, false);
        if(conseqVal instanceof ConditionExpr)
            conseqVal = handleCondBinExpr((ConditionExpr)conseqVal);
        AssignStmt conseqAssignStmt = Jimple.v().newAssignStmt(retLocal, conseqVal);
        body.getUnits().add(conseqAssignStmt);
        Util.addLnPosTags(conseqAssignStmt, condExpr.position());
        Util.addLnPosTags(conseqAssignStmt.getRightOpBox(), consequence.position());
        soot.jimple.Stmt noop2 = Jimple.v().newNopStmt();
        soot.jimple.Stmt goto1 = Jimple.v().newGotoStmt(noop2);
        body.getUnits().add(goto1);
        body.getUnits().add(noop1);
        Expr alternative = condExpr.alternative();
        if(alternative != null)
        {
            Value altVal = base().createAggressiveExpr(alternative, false, false);
            if(altVal instanceof ConditionExpr)
                altVal = handleCondBinExpr((ConditionExpr)altVal);
            AssignStmt altAssignStmt = Jimple.v().newAssignStmt(retLocal, altVal);
            body.getUnits().add(altAssignStmt);
            Util.addLnPosTags(altAssignStmt, condExpr.position());
            Util.addLnPosTags(altAssignStmt, alternative.position());
            Util.addLnPosTags(altAssignStmt.getRightOpBox(), alternative.position());
        }
        body.getUnits().add(noop2);
        return retLocal;
    }

    protected Local generateLocal(Type polyglotType)
    {
        soot.Type type = Util.getSootType(polyglotType);
        return lg.generateLocal(type);
    }

    protected Local generateLocal(soot.Type sootType)
    {
        return lg.generateLocal(sootType);
    }

    protected List beforeReturn;
    protected List afterReturn;
    protected ArrayList exceptionTable;
    protected Stack endControlNoop;
    protected Stack condControlNoop;
    protected Stack monitorStack;
    protected Stack tryStack;
    protected Stack catchStack;
    protected Stack trueNoop;
    protected Stack falseNoop;
    protected HashMap labelBreakMap;
    protected HashMap labelContinueMap;
    protected HashMap labelMap;
    protected HashMap localsMap;
    protected HashMap getThisMap;
    protected Local specialThisLocal;
    protected Local outerClassParamLocal;
    protected int paramRefCount;
    protected LocalGenerator lg;
    int inLeftOr;
}
