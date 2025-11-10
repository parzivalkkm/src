// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Walker.java

package soot.jimple.parser;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.parser.analysis.DepthFirstAdapter;
import soot.jimple.parser.node.AAbstractModifier;
import soot.jimple.parser.node.AAndBinop;
import soot.jimple.parser.node.AAnnotationModifier;
import soot.jimple.parser.node.AArrayDescriptor;
import soot.jimple.parser.node.AArrayNewExpr;
import soot.jimple.parser.node.AArrayReference;
import soot.jimple.parser.node.AAssignStatement;
import soot.jimple.parser.node.ABaseNonvoidType;
import soot.jimple.parser.node.ABinopBoolExpr;
import soot.jimple.parser.node.ABinopExpr;
import soot.jimple.parser.node.ABooleanBaseType;
import soot.jimple.parser.node.ABooleanBaseTypeNoName;
import soot.jimple.parser.node.ABreakpointStatement;
import soot.jimple.parser.node.AByteBaseType;
import soot.jimple.parser.node.AByteBaseTypeNoName;
import soot.jimple.parser.node.ACaseStmt;
import soot.jimple.parser.node.ACastExpression;
import soot.jimple.parser.node.ACatchClause;
import soot.jimple.parser.node.ACharBaseType;
import soot.jimple.parser.node.ACharBaseTypeNoName;
import soot.jimple.parser.node.AClassFileType;
import soot.jimple.parser.node.AClassNameBaseType;
import soot.jimple.parser.node.AClassNameMultiClassNameList;
import soot.jimple.parser.node.AClassNameSingleClassNameList;
import soot.jimple.parser.node.AClzzConstant;
import soot.jimple.parser.node.ACmpBinop;
import soot.jimple.parser.node.ACmpeqBinop;
import soot.jimple.parser.node.ACmpgBinop;
import soot.jimple.parser.node.ACmpgeBinop;
import soot.jimple.parser.node.ACmpgtBinop;
import soot.jimple.parser.node.ACmplBinop;
import soot.jimple.parser.node.ACmpleBinop;
import soot.jimple.parser.node.ACmpltBinop;
import soot.jimple.parser.node.ACmpneBinop;
import soot.jimple.parser.node.AConstantCaseLabel;
import soot.jimple.parser.node.ADeclaration;
import soot.jimple.parser.node.ADivBinop;
import soot.jimple.parser.node.ADoubleBaseType;
import soot.jimple.parser.node.ADoubleBaseTypeNoName;
import soot.jimple.parser.node.ADynamicInvokeExpr;
import soot.jimple.parser.node.AEntermonitorStatement;
import soot.jimple.parser.node.AEnumModifier;
import soot.jimple.parser.node.AExitmonitorStatement;
import soot.jimple.parser.node.AFieldMember;
import soot.jimple.parser.node.AFieldSignature;
import soot.jimple.parser.node.AFile;
import soot.jimple.parser.node.AFinalModifier;
import soot.jimple.parser.node.AFloatBaseType;
import soot.jimple.parser.node.AFloatBaseTypeNoName;
import soot.jimple.parser.node.AFloatConstant;
import soot.jimple.parser.node.AFullIdentNonvoidType;
import soot.jimple.parser.node.AFullMethodBody;
import soot.jimple.parser.node.AGotoStatement;
import soot.jimple.parser.node.AIdentNonvoidType;
import soot.jimple.parser.node.AIdentityNoTypeStatement;
import soot.jimple.parser.node.AIdentityStatement;
import soot.jimple.parser.node.AIfStatement;
import soot.jimple.parser.node.AInstanceofExpression;
import soot.jimple.parser.node.AIntBaseType;
import soot.jimple.parser.node.AIntBaseTypeNoName;
import soot.jimple.parser.node.AIntegerConstant;
import soot.jimple.parser.node.AInterfaceFileType;
import soot.jimple.parser.node.AInterfaceNonstaticInvoke;
import soot.jimple.parser.node.AInvokeStatement;
import soot.jimple.parser.node.ALabelStatement;
import soot.jimple.parser.node.ALengthofUnop;
import soot.jimple.parser.node.ALocalFieldRef;
import soot.jimple.parser.node.ALocalImmediate;
import soot.jimple.parser.node.ALocalVariable;
import soot.jimple.parser.node.ALongBaseType;
import soot.jimple.parser.node.ALongBaseTypeNoName;
import soot.jimple.parser.node.ALookupswitchStatement;
import soot.jimple.parser.node.AMethodMember;
import soot.jimple.parser.node.AMethodSignature;
import soot.jimple.parser.node.AMinusBinop;
import soot.jimple.parser.node.AModBinop;
import soot.jimple.parser.node.AMultBinop;
import soot.jimple.parser.node.AMultiArgList;
import soot.jimple.parser.node.AMultiLocalNameList;
import soot.jimple.parser.node.AMultiNewExpr;
import soot.jimple.parser.node.AMultiParameterList;
import soot.jimple.parser.node.ANativeModifier;
import soot.jimple.parser.node.ANegUnop;
import soot.jimple.parser.node.ANonstaticInvokeExpr;
import soot.jimple.parser.node.ANopStatement;
import soot.jimple.parser.node.ANovoidType;
import soot.jimple.parser.node.ANullBaseType;
import soot.jimple.parser.node.ANullBaseTypeNoName;
import soot.jimple.parser.node.ANullConstant;
import soot.jimple.parser.node.AOrBinop;
import soot.jimple.parser.node.APlusBinop;
import soot.jimple.parser.node.APrivateModifier;
import soot.jimple.parser.node.AProtectedModifier;
import soot.jimple.parser.node.APublicModifier;
import soot.jimple.parser.node.AQuotedNonvoidType;
import soot.jimple.parser.node.ARetStatement;
import soot.jimple.parser.node.AReturnStatement;
import soot.jimple.parser.node.AShlBinop;
import soot.jimple.parser.node.AShortBaseType;
import soot.jimple.parser.node.AShortBaseTypeNoName;
import soot.jimple.parser.node.AShrBinop;
import soot.jimple.parser.node.ASigFieldRef;
import soot.jimple.parser.node.ASimpleNewExpr;
import soot.jimple.parser.node.ASingleArgList;
import soot.jimple.parser.node.ASingleLocalNameList;
import soot.jimple.parser.node.ASingleParameterList;
import soot.jimple.parser.node.ASpecialNonstaticInvoke;
import soot.jimple.parser.node.AStaticInvokeExpr;
import soot.jimple.parser.node.AStaticModifier;
import soot.jimple.parser.node.AStrictfpModifier;
import soot.jimple.parser.node.AStringConstant;
import soot.jimple.parser.node.ASynchronizedModifier;
import soot.jimple.parser.node.ATableswitchStatement;
import soot.jimple.parser.node.AThrowStatement;
import soot.jimple.parser.node.AThrowsClause;
import soot.jimple.parser.node.ATransientModifier;
import soot.jimple.parser.node.AUnknownJimpleType;
import soot.jimple.parser.node.AUnnamedMethodSignature;
import soot.jimple.parser.node.AUnopExpr;
import soot.jimple.parser.node.AUnopExpression;
import soot.jimple.parser.node.AUshrBinop;
import soot.jimple.parser.node.AVirtualNonstaticInvoke;
import soot.jimple.parser.node.AVoidType;
import soot.jimple.parser.node.AVolatileModifier;
import soot.jimple.parser.node.AXorBinop;
import soot.jimple.parser.node.Node;
import soot.jimple.parser.node.PClassName;
import soot.jimple.parser.node.PExtendsClause;
import soot.jimple.parser.node.PFileBody;
import soot.jimple.parser.node.PFileType;
import soot.jimple.parser.node.PImplementsClause;
import soot.jimple.parser.node.PModifier;
import soot.jimple.parser.node.Start;
import soot.jimple.parser.node.TAtIdentifier;
import soot.jimple.parser.node.TFloatConstant;
import soot.jimple.parser.node.TFullIdentifier;
import soot.jimple.parser.node.TIdentifier;
import soot.jimple.parser.node.TIntegerConstant;
import soot.jimple.parser.node.TQuotedName;
import soot.jimple.parser.node.TStringConstant;
import soot.jimple.parser.node.Token;
import soot.util.Chain;
import soot.util.StringTools;

public class Walker extends DepthFirstAdapter
{

    public Walker(SootResolver resolver)
    {
        debug = false;
        mProductions = new LinkedList();
        mSootClass = null;
        mLocals = null;
        mValue = IntConstant.v(1);
        mResolver = resolver;
        if(debug)
            mProductions = new LinkedList() {

                public Object removeLast()
                {
                    Object o = super.removeLast();
                    if(debug)
                        Walker.logger.debug((new StringBuilder()).append("popped: ").append(o).toString());
                    return o;
                }

                final Walker this$0;

            
            {
                this.this$0 = Walker.this;
                super();
            }
            }
;
    }

    public Walker(SootClass sc, SootResolver resolver)
    {
        debug = false;
        mProductions = new LinkedList();
        mSootClass = null;
        mLocals = null;
        mValue = IntConstant.v(1);
        mSootClass = sc;
        mResolver = resolver;
    }

    public void outStart(Start node)
    {
        SootClass c = (SootClass)mProductions.removeLast();
    }

    public SootClass getSootClass()
    {
        if(mSootClass == null)
            throw new RuntimeException("did not parse class yet....");
        else
            return mSootClass;
    }

    public void inAFile(AFile node)
    {
        if(debug)
            logger.debug((new StringBuilder()).append("reading class ").append(node.getClassName()).toString());
    }

    public void caseAFile(AFile node)
    {
        inAFile(node);
        Object temp[] = node.getModifier().toArray();
        Object aobj[] = temp;
        int i = aobj.length;
        for(int j = 0; j < i; j++)
        {
            Object element = aobj[j];
            ((PModifier)element).apply(this);
        }

        if(node.getFileType() != null)
            node.getFileType().apply(this);
        if(node.getClassName() != null)
            node.getClassName().apply(this);
        String className = (String)mProductions.removeLast();
        if(mSootClass == null)
        {
            mSootClass = new SootClass(className);
            mSootClass.setResolvingLevel(3);
        } else
        if(!mSootClass.getName().equals(className))
            throw new RuntimeException((new StringBuilder()).append("Invalid SootClass for this JimpleAST. The SootClass provided is of type: >").append(mSootClass.getName()).append("< whereas this parse tree is for type: >").append(className).append("<").toString());
        if(node.getExtendsClause() != null)
            node.getExtendsClause().apply(this);
        if(node.getImplementsClause() != null)
            node.getImplementsClause().apply(this);
        if(node.getFileBody() != null)
            node.getFileBody().apply(this);
        outAFile(node);
    }

    public void outAFile(AFile node)
    {
        List implementsList = null;
        String superClass = null;
        String classType = null;
        if(node.getImplementsClause() != null)
            implementsList = (List)mProductions.removeLast();
        if(node.getExtendsClause() != null)
            superClass = (String)mProductions.removeLast();
        classType = (String)mProductions.removeLast();
        int modifierCount = node.getModifier().size();
        int modifierFlags = processModifiers(node.getModifier());
        if(classType.equals("interface"))
            modifierFlags |= 0x200;
        mSootClass.setModifiers(modifierFlags);
        if(superClass != null)
            mSootClass.setSuperclass(mResolver.makeClassRef(superClass));
        if(implementsList != null)
        {
            SootClass interfaceClass;
            for(Iterator implIt = implementsList.iterator(); implIt.hasNext(); mSootClass.addInterface(interfaceClass))
                interfaceClass = mResolver.makeClassRef((String)implIt.next());

        }
        mProductions.addLast(mSootClass);
    }

    public void outAFieldMember(AFieldMember node)
    {
        int modifier = 0;
        Type type = null;
        String name = null;
        name = (String)mProductions.removeLast();
        type = (Type)mProductions.removeLast();
        modifier = processModifiers(node.getModifier());
        soot.SootField f = Scene.v().makeSootField(name, type, modifier);
        mSootClass.addField(f);
    }

    public void outAMethodMember(AMethodMember node)
    {
        int modifier = 0;
        List parameterList = null;
        List throwsClause = null;
        JimpleBody methodBody = null;
        if(node.getMethodBody() instanceof AFullMethodBody)
            methodBody = (JimpleBody)mProductions.removeLast();
        if(node.getThrowsClause() != null)
            throwsClause = (List)mProductions.removeLast();
        if(node.getParameterList() != null)
            parameterList = (List)mProductions.removeLast();
        else
            parameterList = new ArrayList();
        Object o = mProductions.removeLast();
        String name = (String)o;
        Type type = (Type)mProductions.removeLast();
        modifier = processModifiers(node.getModifier());
        SootMethod method;
        if(throwsClause != null)
            method = Scene.v().makeSootMethod(name, parameterList, type, modifier, throwsClause);
        else
            method = Scene.v().makeSootMethod(name, parameterList, type, modifier);
        mSootClass.addMethod(method);
        if(method.isConcrete())
        {
            methodBody.setMethod(method);
            method.setActiveBody(methodBody);
        } else
        if(node.getMethodBody() instanceof AFullMethodBody)
            throw new RuntimeException("Impossible: !concrete => ! instanceof");
    }

    public void outAVoidType(AVoidType node)
    {
        mProductions.addLast(VoidType.v());
    }

    public void outABaseNonvoidType(ABaseNonvoidType node)
    {
        Type t = (Type)mProductions.removeLast();
        int dim = node.getArrayBrackets().size();
        if(dim > 0)
            t = ArrayType.v(t, dim);
        mProductions.addLast(t);
    }

    public void outAQuotedNonvoidType(AQuotedNonvoidType node)
    {
        String typeName = (String)mProductions.removeLast();
        Type t = RefType.v(typeName);
        int dim = node.getArrayBrackets().size();
        if(dim > 0)
            t = ArrayType.v(t, dim);
        mProductions.addLast(t);
    }

    public void outAIdentNonvoidType(AIdentNonvoidType node)
    {
        String typeName = (String)mProductions.removeLast();
        Type t = RefType.v(typeName);
        int dim = node.getArrayBrackets().size();
        if(dim > 0)
            t = ArrayType.v(t, dim);
        mProductions.addLast(t);
    }

    public void outAFullIdentNonvoidType(AFullIdentNonvoidType node)
    {
        String typeName = (String)mProductions.removeLast();
        Type t = RefType.v(typeName);
        int dim = node.getArrayBrackets().size();
        if(dim > 0)
            t = ArrayType.v(t, dim);
        mProductions.addLast(t);
    }

    public void outABooleanBaseTypeNoName(ABooleanBaseTypeNoName node)
    {
        mProductions.addLast(BooleanType.v());
    }

    public void outAByteBaseTypeNoName(AByteBaseTypeNoName node)
    {
        mProductions.addLast(ByteType.v());
    }

    public void outACharBaseTypeNoName(ACharBaseTypeNoName node)
    {
        mProductions.addLast(CharType.v());
    }

    public void outAShortBaseTypeNoName(AShortBaseTypeNoName node)
    {
        mProductions.addLast(ShortType.v());
    }

    public void outAIntBaseTypeNoName(AIntBaseTypeNoName node)
    {
        mProductions.addLast(IntType.v());
    }

    public void outALongBaseTypeNoName(ALongBaseTypeNoName node)
    {
        mProductions.addLast(LongType.v());
    }

    public void outAFloatBaseTypeNoName(AFloatBaseTypeNoName node)
    {
        mProductions.addLast(FloatType.v());
    }

    public void outADoubleBaseTypeNoName(ADoubleBaseTypeNoName node)
    {
        mProductions.addLast(DoubleType.v());
    }

    public void outANullBaseTypeNoName(ANullBaseTypeNoName node)
    {
        mProductions.addLast(NullType.v());
    }

    public void outABooleanBaseType(ABooleanBaseType node)
    {
        mProductions.addLast(BooleanType.v());
    }

    public void outAByteBaseType(AByteBaseType node)
    {
        mProductions.addLast(ByteType.v());
    }

    public void outACharBaseType(ACharBaseType node)
    {
        mProductions.addLast(CharType.v());
    }

    public void outAShortBaseType(AShortBaseType node)
    {
        mProductions.addLast(ShortType.v());
    }

    public void outAIntBaseType(AIntBaseType node)
    {
        mProductions.addLast(IntType.v());
    }

    public void outALongBaseType(ALongBaseType node)
    {
        mProductions.addLast(LongType.v());
    }

    public void outAFloatBaseType(AFloatBaseType node)
    {
        mProductions.addLast(FloatType.v());
    }

    public void outADoubleBaseType(ADoubleBaseType node)
    {
        mProductions.addLast(DoubleType.v());
    }

    public void outANullBaseType(ANullBaseType node)
    {
        mProductions.addLast(NullType.v());
    }

    public void outAClassNameBaseType(AClassNameBaseType node)
    {
        String type = (String)mProductions.removeLast();
        if(type.equals("int"))
        {
            throw new RuntimeException();
        } else
        {
            mProductions.addLast(RefType.v(type));
            return;
        }
    }

    public void inAFullMethodBody(AFullMethodBody node)
    {
        mLocals = new HashMap();
        mLabelToStmtMap = new HashMap();
        mLabelToPatchList = new HashMap();
    }

    public void outAFullMethodBody(AFullMethodBody node)
    {
        JimpleBody jBody = Jimple.v().newBody();
        if(node.getCatchClause() != null)
        {
            int size = node.getCatchClause().size();
            for(int i = 0; i < size; i++)
                jBody.getTraps().addFirst((Trap)mProductions.removeLast());

        }
        if(node.getStatement() != null)
        {
            int size = node.getStatement().size();
            Unit lastStmt = null;
            for(int i = 0; i < size; i++)
            {
                Object o = mProductions.removeLast();
                if(o instanceof Unit)
                {
                    jBody.getUnits().addFirst((Unit)o);
                    lastStmt = (Unit)o;
                    continue;
                }
                if(o instanceof String)
                {
                    if(lastStmt == null)
                        throw new RuntimeException("impossible");
                    mLabelToStmtMap.put(o, lastStmt);
                } else
                {
                    throw new RuntimeException("impossible");
                }
            }

        }
        if(node.getDeclaration() != null)
        {
            int size = node.getDeclaration().size();
            for(int i = 0; i < size; i++)
            {
                List localList = (List)mProductions.removeLast();
                jBody.getLocals().addAll(localList);
            }

        }
        for(Iterator it = mLabelToPatchList.keySet().iterator(); it.hasNext();)
        {
            String label = (String)it.next();
            Unit target = (Unit)mLabelToStmtMap.get(label);
            Iterator patchIt = ((List)mLabelToPatchList.get(label)).iterator();
            while(patchIt.hasNext()) 
            {
                UnitBox box = (UnitBox)patchIt.next();
                box.setUnit(target);
            }
        }

        mProductions.addLast(jBody);
    }

    public void outANovoidType(ANovoidType anovoidtype)
    {
    }

    public void outASingleParameterList(ASingleParameterList node)
    {
        List l = new ArrayList();
        l.add((Type)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outAMultiParameterList(AMultiParameterList node)
    {
        List l = (List)mProductions.removeLast();
        l.add(0, (Type)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outASingleArgList(ASingleArgList node)
    {
        List l = new ArrayList();
        l.add((Value)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outAMultiArgList(AMultiArgList node)
    {
        List l = (List)mProductions.removeLast();
        l.add(0, (Value)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outAClassNameSingleClassNameList(AClassNameSingleClassNameList node)
    {
        List l = new ArrayList();
        l.add((String)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outAClassNameMultiClassNameList(AClassNameMultiClassNameList node)
    {
        List l = (List)mProductions.removeLast();
        l.add(0, (String)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outAClassFileType(AClassFileType node)
    {
        mProductions.addLast("class");
    }

    public void outAInterfaceFileType(AInterfaceFileType node)
    {
        mProductions.addLast("interface");
    }

    public void outACatchClause(ACatchClause node)
    {
        UnitBox withUnit = Jimple.v().newStmtBox(null);
        addBoxToPatch((String)mProductions.removeLast(), withUnit);
        UnitBox toUnit = Jimple.v().newStmtBox(null);
        addBoxToPatch((String)mProductions.removeLast(), toUnit);
        UnitBox fromUnit = Jimple.v().newStmtBox(null);
        addBoxToPatch((String)mProductions.removeLast(), fromUnit);
        String exceptionName = (String)mProductions.removeLast();
        Trap trap = Jimple.v().newTrap(mResolver.makeClassRef(exceptionName), fromUnit, toUnit, withUnit);
        mProductions.addLast(trap);
    }

    public void outADeclaration(ADeclaration node)
    {
        List localNameList = (List)mProductions.removeLast();
        Type type = (Type)mProductions.removeLast();
        Iterator it = localNameList.iterator();
        List localList = new ArrayList();
        Local l;
        for(; it.hasNext(); localList.add(l))
        {
            l = Jimple.v().newLocal((String)it.next(), type);
            mLocals.put(l.getName(), l);
        }

        mProductions.addLast(localList);
    }

    public void outAUnknownJimpleType(AUnknownJimpleType node)
    {
        mProductions.addLast(UnknownType.v());
    }

    public void outASingleLocalNameList(ASingleLocalNameList node)
    {
        List l = new ArrayList();
        l.add((String)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outAMultiLocalNameList(AMultiLocalNameList node)
    {
        List l = (List)mProductions.removeLast();
        l.add(0, (String)mProductions.removeLast());
        mProductions.addLast(l);
    }

    public void outALabelStatement(ALabelStatement alabelstatement)
    {
    }

    public void outABreakpointStatement(ABreakpointStatement node)
    {
        Unit u = Jimple.v().newBreakpointStmt();
        mProductions.addLast(u);
    }

    public void outAEntermonitorStatement(AEntermonitorStatement node)
    {
        Value op = (Value)mProductions.removeLast();
        Unit u = Jimple.v().newEnterMonitorStmt(op);
        mProductions.addLast(u);
    }

    public void outAExitmonitorStatement(AExitmonitorStatement node)
    {
        Value op = (Value)mProductions.removeLast();
        Unit u = Jimple.v().newExitMonitorStmt(op);
        mProductions.addLast(u);
    }

    public void outACaseStmt(ACaseStmt node)
    {
        String labelName = (String)mProductions.removeLast();
        UnitBox box = Jimple.v().newStmtBox(null);
        addBoxToPatch(labelName, box);
        Value labelValue = null;
        if(node.getCaseLabel() instanceof AConstantCaseLabel)
            labelValue = (Value)mProductions.removeLast();
        if(labelValue == null)
        {
            mProductions.addLast(box);
        } else
        {
            Object valueTargetPair[] = new Object[2];
            valueTargetPair[0] = labelValue;
            valueTargetPair[1] = box;
            mProductions.addLast(((Object) (valueTargetPair)));
        }
    }

    public void outATableswitchStatement(ATableswitchStatement node)
    {
        List targets = new ArrayList();
        UnitBox defaultTarget = null;
        int lowIndex = 0;
        int highIndex = 0;
        if(node.getCaseStmt() != null)
        {
            int size = node.getCaseStmt().size();
            for(int i = 0; i < size; i++)
            {
                Object valueTargetPair = mProductions.removeLast();
                if(valueTargetPair instanceof UnitBox)
                {
                    if(defaultTarget != null)
                        throw new RuntimeException("error: can't ;have more than 1 default stmt");
                    defaultTarget = (UnitBox)valueTargetPair;
                } else
                {
                    Object pair[] = (Object[])(Object[])valueTargetPair;
                    if(i == 0 && defaultTarget == null || i == 1 && defaultTarget != null)
                        highIndex = ((IntConstant)pair[0]).value;
                    if(i == size - 1)
                        lowIndex = ((IntConstant)pair[0]).value;
                    targets.add(0, (UnitBox)pair[1]);
                }
            }

        } else
        {
            throw new RuntimeException("error: switch stmt has no case stmts");
        }
        Value key = (Value)mProductions.removeLast();
        Unit switchStmt = Jimple.v().newTableSwitchStmt(key, lowIndex, highIndex, targets, defaultTarget);
        mProductions.addLast(switchStmt);
    }

    public void outALookupswitchStatement(ALookupswitchStatement node)
    {
        List lookupValues = new ArrayList();
        List targets = new ArrayList();
        UnitBox defaultTarget = null;
        if(node.getCaseStmt() != null)
        {
            int size = node.getCaseStmt().size();
            for(int i = 0; i < size; i++)
            {
                Object valueTargetPair = mProductions.removeLast();
                if(valueTargetPair instanceof UnitBox)
                {
                    if(defaultTarget != null)
                        throw new RuntimeException("error: can't ;have more than 1 default stmt");
                    defaultTarget = (UnitBox)valueTargetPair;
                } else
                {
                    Object pair[] = (Object[])(Object[])valueTargetPair;
                    lookupValues.add(0, (IntConstant)pair[0]);
                    targets.add(0, (UnitBox)pair[1]);
                }
            }

        } else
        {
            throw new RuntimeException("error: switch stmt has no case stmts");
        }
        Value key = (Value)mProductions.removeLast();
        Unit switchStmt = Jimple.v().newLookupSwitchStmt(key, lookupValues, targets, defaultTarget);
        mProductions.addLast(switchStmt);
    }

    public void outAIdentityStatement(AIdentityStatement node)
    {
        Type identityRefType = (Type)mProductions.removeLast();
        String atClause = (String)mProductions.removeLast();
        Value local = (Value)mLocals.get(mProductions.removeLast());
        Value ref = null;
        if(atClause.startsWith("@this"))
            ref = Jimple.v().newThisRef((RefType)identityRefType);
        else
        if(atClause.startsWith("@parameter"))
        {
            int index = Integer.parseInt(atClause.substring(10, atClause.length() - 1));
            ref = Jimple.v().newParameterRef(identityRefType, index);
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("shouldn't @caughtexception be handled by outAIdentityNoTypeStatement: got").append(atClause).toString());
        }
        Unit u = Jimple.v().newIdentityStmt(local, ref);
        mProductions.addLast(u);
    }

    public void outAIdentityNoTypeStatement(AIdentityNoTypeStatement node)
    {
        mProductions.removeLast();
        Value local = (Value)mLocals.get(mProductions.removeLast());
        Unit u = Jimple.v().newIdentityStmt(local, Jimple.v().newCaughtExceptionRef());
        mProductions.addLast(u);
    }

    public void outAAssignStatement(AAssignStatement node)
    {
        Object removeLast = mProductions.removeLast();
        Value rvalue = (Value)removeLast;
        Value variable = (Value)mProductions.removeLast();
        Unit u = Jimple.v().newAssignStmt(variable, rvalue);
        mProductions.addLast(u);
    }

    public void outAIfStatement(AIfStatement node)
    {
        String targetLabel = (String)mProductions.removeLast();
        Value condition = (Value)mProductions.removeLast();
        UnitBox box = Jimple.v().newStmtBox(null);
        Unit u = Jimple.v().newIfStmt(condition, box);
        addBoxToPatch(targetLabel, box);
        mProductions.addLast(u);
    }

    public void outAReturnStatement(AReturnStatement node)
    {
        Stmt s = null;
        if(node.getImmediate() != null)
        {
            Immediate v = (Immediate)mProductions.removeLast();
            s = Jimple.v().newReturnStmt(v);
        } else
        {
            s = Jimple.v().newReturnVoidStmt();
        }
        mProductions.addLast(s);
    }

    public void outAGotoStatement(AGotoStatement node)
    {
        String targetLabel = (String)mProductions.removeLast();
        UnitBox box = Jimple.v().newStmtBox(null);
        Unit branch = Jimple.v().newGotoStmt(box);
        addBoxToPatch(targetLabel, box);
        mProductions.addLast(branch);
    }

    public void outANopStatement(ANopStatement node)
    {
        Unit u = Jimple.v().newNopStmt();
        mProductions.addLast(u);
    }

    public void outARetStatement(ARetStatement node)
    {
        throw new RuntimeException("ret not yet implemented.");
    }

    public void outAThrowStatement(AThrowStatement node)
    {
        Value op = (Value)mProductions.removeLast();
        Unit u = Jimple.v().newThrowStmt(op);
        mProductions.addLast(u);
    }

    public void outAInvokeStatement(AInvokeStatement node)
    {
        Value op = (Value)mProductions.removeLast();
        Unit u = Jimple.v().newInvokeStmt(op);
        mProductions.addLast(u);
    }

    public void outAConstantCaseLabel(AConstantCaseLabel node)
    {
        String s = (String)mProductions.removeLast();
        int sign = 1;
        if(node.getMinus() != null)
            sign = -1;
        if(s.endsWith("L"))
            mProductions.addLast(LongConstant.v((long)sign * Long.parseLong(s.substring(0, s.length() - 1))));
        else
        if(s.equals("2147483648"))
            mProductions.addLast(IntConstant.v(sign * 0x80000000));
        else
            mProductions.addLast(IntConstant.v(sign * Integer.parseInt(s)));
    }

    public void outALocalImmediate(ALocalImmediate node)
    {
        String local = (String)mProductions.removeLast();
        Local l = (Local)mLocals.get(local);
        if(l == null)
        {
            throw new RuntimeException((new StringBuilder()).append("did not find local: ").append(local).toString());
        } else
        {
            mProductions.addLast(l);
            return;
        }
    }

    public void outANullConstant(ANullConstant node)
    {
        mProductions.addLast(NullConstant.v());
    }

    public void outAIntegerConstant(AIntegerConstant node)
    {
        String s = (String)mProductions.removeLast();
        StringBuffer buf = new StringBuffer();
        if(node.getMinus() != null)
            buf.append('-');
        buf.append(s);
        s = buf.toString();
        if(s.endsWith("L"))
            mProductions.addLast(LongConstant.v(Long.parseLong(s.substring(0, s.length() - 1))));
        else
        if(s.equals("2147483648"))
            mProductions.addLast(IntConstant.v(0x80000000));
        else
            mProductions.addLast(IntConstant.v(Integer.parseInt(s)));
    }

    public void outAStringConstant(AStringConstant node)
    {
        String s = (String)mProductions.removeLast();
        mProductions.addLast(StringConstant.v(s));
    }

    public void outAClzzConstant(AClzzConstant node)
    {
        String s = (String)mProductions.removeLast();
        mProductions.addLast(ClassConstant.v(s));
    }

    public void outAFloatConstant(AFloatConstant node)
    {
        String s = (String)mProductions.removeLast();
        boolean isDouble = true;
        float value = 0.0F;
        double dvalue = 0.0D;
        if(s.endsWith("f") || s.endsWith("F"))
            isDouble = false;
        if(s.charAt(0) == '#')
        {
            if(s.charAt(1) == '-')
            {
                if(isDouble)
                    dvalue = (-1.0D / 0.0D);
                else
                    value = (-1.0F / 0.0F);
            } else
            if(s.charAt(1) == 'I')
            {
                if(isDouble)
                    dvalue = (1.0D / 0.0D);
                else
                    value = (1.0F / 0.0F);
            } else
            if(isDouble)
                dvalue = (0.0D / 0.0D);
            else
                value = (0.0F / 0.0F);
        } else
        {
            StringBuffer buf = new StringBuffer();
            if(node.getMinus() != null)
                buf.append('-');
            buf.append(s);
            s = buf.toString();
            if(isDouble)
                dvalue = Double.parseDouble(s);
            else
                value = Float.parseFloat(s);
        }
        Object res;
        if(isDouble)
            res = DoubleConstant.v(dvalue);
        else
            res = FloatConstant.v(value);
        mProductions.addLast(res);
    }

    public void outABinopExpr(ABinopExpr node)
    {
        Value right = (Value)mProductions.removeLast();
        BinopExpr expr = (BinopExpr)mProductions.removeLast();
        Value left = (Value)mProductions.removeLast();
        expr.setOp1(left);
        expr.setOp2(right);
        mProductions.addLast(expr);
    }

    public void outABinopBoolExpr(ABinopBoolExpr abinopboolexpr)
    {
    }

    public void outAUnopExpression(AUnopExpression aunopexpression)
    {
    }

    public void outAAndBinop(AAndBinop node)
    {
        mProductions.addLast(Jimple.v().newAndExpr(mValue, mValue));
    }

    public void outAOrBinop(AOrBinop node)
    {
        mProductions.addLast(Jimple.v().newOrExpr(mValue, mValue));
    }

    public void outAXorBinop(AXorBinop node)
    {
        mProductions.addLast(Jimple.v().newXorExpr(mValue, mValue));
    }

    public void outAModBinop(AModBinop node)
    {
        mProductions.addLast(Jimple.v().newRemExpr(mValue, mValue));
    }

    public void outACmpBinop(ACmpBinop node)
    {
        mProductions.addLast(Jimple.v().newCmpExpr(mValue, mValue));
    }

    public void outACmpgBinop(ACmpgBinop node)
    {
        mProductions.addLast(Jimple.v().newCmpgExpr(mValue, mValue));
    }

    public void outACmplBinop(ACmplBinop node)
    {
        mProductions.addLast(Jimple.v().newCmplExpr(mValue, mValue));
    }

    public void outACmpeqBinop(ACmpeqBinop node)
    {
        mProductions.addLast(Jimple.v().newEqExpr(mValue, mValue));
    }

    public void outACmpneBinop(ACmpneBinop node)
    {
        mProductions.addLast(Jimple.v().newNeExpr(mValue, mValue));
    }

    public void outACmpgtBinop(ACmpgtBinop node)
    {
        mProductions.addLast(Jimple.v().newGtExpr(mValue, mValue));
    }

    public void outACmpgeBinop(ACmpgeBinop node)
    {
        mProductions.addLast(Jimple.v().newGeExpr(mValue, mValue));
    }

    public void outACmpltBinop(ACmpltBinop node)
    {
        mProductions.addLast(Jimple.v().newLtExpr(mValue, mValue));
    }

    public void outACmpleBinop(ACmpleBinop node)
    {
        mProductions.addLast(Jimple.v().newLeExpr(mValue, mValue));
    }

    public void outAShlBinop(AShlBinop node)
    {
        mProductions.addLast(Jimple.v().newShlExpr(mValue, mValue));
    }

    public void outAShrBinop(AShrBinop node)
    {
        mProductions.addLast(Jimple.v().newShrExpr(mValue, mValue));
    }

    public void outAUshrBinop(AUshrBinop node)
    {
        mProductions.addLast(Jimple.v().newUshrExpr(mValue, mValue));
    }

    public void outAPlusBinop(APlusBinop node)
    {
        mProductions.addLast(Jimple.v().newAddExpr(mValue, mValue));
    }

    public void outAMinusBinop(AMinusBinop node)
    {
        mProductions.addLast(Jimple.v().newSubExpr(mValue, mValue));
    }

    public void outAMultBinop(AMultBinop node)
    {
        mProductions.addLast(Jimple.v().newMulExpr(mValue, mValue));
    }

    public void outADivBinop(ADivBinop node)
    {
        mProductions.addLast(Jimple.v().newDivExpr(mValue, mValue));
    }

    public void outAThrowsClause(AThrowsClause node)
    {
        List l = (List)mProductions.removeLast();
        Iterator it = l.iterator();
        List exceptionClasses = new ArrayList(l.size());
        String className;
        for(; it.hasNext(); exceptionClasses.add(mResolver.makeClassRef(className)))
            className = (String)it.next();

        mProductions.addLast(exceptionClasses);
    }

    public void outALocalVariable(ALocalVariable node)
    {
        String local = (String)mProductions.removeLast();
        Local l = (Local)mLocals.get(local);
        if(l == null)
        {
            throw new RuntimeException((new StringBuilder()).append("did not find local: ").append(local).toString());
        } else
        {
            mProductions.addLast(l);
            return;
        }
    }

    public void outAArrayReference(AArrayReference node)
    {
        Value immediate = (Value)mProductions.removeLast();
        String identifier = (String)mProductions.removeLast();
        Local l = (Local)mLocals.get(identifier);
        if(l == null)
        {
            throw new RuntimeException((new StringBuilder()).append("did not find local: ").append(identifier).toString());
        } else
        {
            mProductions.addLast(Jimple.v().newArrayRef(l, immediate));
            return;
        }
    }

    public void outALocalFieldRef(ALocalFieldRef node)
    {
        SootFieldRef field = (SootFieldRef)mProductions.removeLast();
        String local = (String)mProductions.removeLast();
        Local l = (Local)mLocals.get(local);
        if(l == null)
        {
            throw new RuntimeException((new StringBuilder()).append("did not find local: ").append(local).toString());
        } else
        {
            mProductions.addLast(Jimple.v().newInstanceFieldRef(l, field));
            return;
        }
    }

    public void outASigFieldRef(ASigFieldRef node)
    {
        SootFieldRef field = (SootFieldRef)mProductions.removeLast();
        field = Scene.v().makeFieldRef(field.declaringClass(), field.name(), field.type(), true);
        mProductions.addLast(Jimple.v().newStaticFieldRef(field));
    }

    public void outAFieldSignature(AFieldSignature node)
    {
        String fieldName = (String)mProductions.removeLast();
        Type t = (Type)mProductions.removeLast();
        String className = (String)mProductions.removeLast();
        SootClass cl = mResolver.makeClassRef(className);
        SootFieldRef field = Scene.v().makeFieldRef(cl, fieldName, t, false);
        mProductions.addLast(field);
    }

    public void outACastExpression(ACastExpression node)
    {
        Value val = (Value)mProductions.removeLast();
        Type type = (Type)mProductions.removeLast();
        mProductions.addLast(Jimple.v().newCastExpr(val, type));
    }

    public void outAInstanceofExpression(AInstanceofExpression node)
    {
        Type nonvoidType = (Type)mProductions.removeLast();
        Value immediate = (Value)mProductions.removeLast();
        mProductions.addLast(Jimple.v().newInstanceOfExpr(immediate, nonvoidType));
    }

    public void outAUnopExpr(AUnopExpr node)
    {
        Value v = (Value)mProductions.removeLast();
        UnopExpr expr = (UnopExpr)mProductions.removeLast();
        expr.setOp(v);
        mProductions.addLast(expr);
    }

    public void outALengthofUnop(ALengthofUnop node)
    {
        mProductions.addLast(Jimple.v().newLengthExpr(mValue));
    }

    public void outANegUnop(ANegUnop node)
    {
        mProductions.addLast(Jimple.v().newNegExpr(mValue));
    }

    public void outANonstaticInvokeExpr(ANonstaticInvokeExpr node)
    {
        List args;
        if(node.getArgList() != null)
            args = (List)mProductions.removeLast();
        else
            args = new ArrayList();
        SootMethodRef method = (SootMethodRef)mProductions.removeLast();
        String local = (String)mProductions.removeLast();
        Local l = (Local)mLocals.get(local);
        if(l == null)
            throw new RuntimeException((new StringBuilder()).append("did not find local: ").append(local).toString());
        Node invokeType = node.getNonstaticInvoke();
        Expr invokeExpr;
        if(invokeType instanceof ASpecialNonstaticInvoke)
            invokeExpr = Jimple.v().newSpecialInvokeExpr(l, method, args);
        else
        if(invokeType instanceof AVirtualNonstaticInvoke)
        {
            invokeExpr = Jimple.v().newVirtualInvokeExpr(l, method, args);
        } else
        {
            if(debug && !(invokeType instanceof AInterfaceNonstaticInvoke))
                throw new RuntimeException("expected interface invoke.");
            invokeExpr = Jimple.v().newInterfaceInvokeExpr(l, method, args);
        }
        mProductions.addLast(invokeExpr);
    }

    public void outAStaticInvokeExpr(AStaticInvokeExpr node)
    {
        List args;
        if(node.getArgList() != null)
            args = (List)mProductions.removeLast();
        else
            args = new ArrayList();
        SootMethodRef method = (SootMethodRef)mProductions.removeLast();
        method = Scene.v().makeMethodRef(method.declaringClass(), method.name(), method.parameterTypes(), method.returnType(), true);
        mProductions.addLast(Jimple.v().newStaticInvokeExpr(method, args));
    }

    public void outADynamicInvokeExpr(ADynamicInvokeExpr node)
    {
        List bsmArgs;
        if(node.getStaticargs() != null)
            bsmArgs = (List)mProductions.removeLast();
        else
            bsmArgs = Collections.emptyList();
        SootMethodRef bsmMethodRef = (SootMethodRef)mProductions.removeLast();
        List dynArgs;
        if(node.getDynargs() != null)
            dynArgs = (List)mProductions.removeLast();
        else
            dynArgs = Collections.emptyList();
        SootMethodRef dynMethodRef = (SootMethodRef)mProductions.removeLast();
        mProductions.addLast(Jimple.v().newDynamicInvokeExpr(bsmMethodRef, bsmArgs, dynMethodRef, dynArgs));
    }

    public void outAUnnamedMethodSignature(AUnnamedMethodSignature node)
    {
        List parameterList = new ArrayList();
        if(node.getParameterList() != null)
            parameterList = (List)mProductions.removeLast();
        Type type = (Type)mProductions.removeLast();
        String name = (String)mProductions.removeLast();
        SootClass sootClass = mResolver.makeClassRef("soot.dummy.InvokeDynamic");
        SootMethodRef sootMethod = Scene.v().makeMethodRef(sootClass, name, parameterList, type, false);
        mProductions.addLast(sootMethod);
    }

    public void outAMethodSignature(AMethodSignature node)
    {
        List parameterList = new ArrayList();
        if(node.getParameterList() != null)
            parameterList = (List)mProductions.removeLast();
        String methodName = (String)mProductions.removeLast();
        Type type = (Type)mProductions.removeLast();
        String className = (String)mProductions.removeLast();
        SootClass sootClass = mResolver.makeClassRef(className);
        SootMethodRef sootMethod = Scene.v().makeMethodRef(sootClass, methodName, parameterList, type, false);
        mProductions.addLast(sootMethod);
    }

    public void outASimpleNewExpr(ASimpleNewExpr node)
    {
        mProductions.addLast(Jimple.v().newNewExpr((RefType)mProductions.removeLast()));
    }

    public void outAArrayNewExpr(AArrayNewExpr node)
    {
        Value size = (Value)mProductions.removeLast();
        Type type = (Type)mProductions.removeLast();
        mProductions.addLast(Jimple.v().newNewArrayExpr(type, size));
    }

    public void outAMultiNewExpr(AMultiNewExpr node)
    {
        LinkedList arrayDesc = node.getArrayDescriptor();
        int descCnt = arrayDesc.size();
        List sizes = new LinkedList();
        Iterator it = arrayDesc.iterator();
        do
        {
            if(!it.hasNext())
                break;
            AArrayDescriptor o = (AArrayDescriptor)it.next();
            if(o.getImmediate() == null)
                break;
            sizes.add(0, mProductions.removeLast());
        } while(true);
        Type type = (Type)mProductions.removeLast();
        ArrayType arrayType = ArrayType.v(type, descCnt);
        mProductions.addLast(Jimple.v().newNewMultiArrayExpr(arrayType, sizes));
    }

    public void defaultCase(Node node)
    {
        if((node instanceof TQuotedName) || (node instanceof TFullIdentifier) || (node instanceof TIdentifier) || (node instanceof TStringConstant) || (node instanceof TIntegerConstant) || (node instanceof TFloatConstant) || (node instanceof TAtIdentifier))
        {
            if(debug)
                logger.debug((new StringBuilder()).append("Default case -pushing token:").append(((Token)node).getText()).toString());
            String tokenString = ((Token)node).getText();
            if((node instanceof TStringConstant) || (node instanceof TQuotedName))
                tokenString = tokenString.substring(1, tokenString.length() - 1);
            else
            if(node instanceof TFullIdentifier)
            {
                Scene.v();
                tokenString = Scene.unescapeName(tokenString);
            }
            if((node instanceof TIdentifier) || (node instanceof TFullIdentifier) || (node instanceof TQuotedName) || (node instanceof TStringConstant))
                try
                {
                    tokenString = StringTools.getUnEscapedStringOf(tokenString);
                }
                catch(RuntimeException e)
                {
                    logger.debug((new StringBuilder()).append("Invalid escaped string: ").append(tokenString).toString());
                }
            mProductions.addLast(tokenString);
        }
    }

    protected int processModifiers(List l)
    {
        int modifier = 0;
        for(Iterator it = l.iterator(); it.hasNext();)
        {
            Object t = it.next();
            if(t instanceof AAbstractModifier)
                modifier |= 0x400;
            else
            if(t instanceof AFinalModifier)
                modifier |= 0x10;
            else
            if(t instanceof ANativeModifier)
                modifier |= 0x100;
            else
            if(t instanceof APublicModifier)
                modifier |= 1;
            else
            if(t instanceof AProtectedModifier)
                modifier |= 4;
            else
            if(t instanceof APrivateModifier)
                modifier |= 2;
            else
            if(t instanceof AStaticModifier)
                modifier |= 8;
            else
            if(t instanceof ASynchronizedModifier)
                modifier |= 0x20;
            else
            if(t instanceof ATransientModifier)
                modifier |= 0x80;
            else
            if(t instanceof AVolatileModifier)
                modifier |= 0x40;
            else
            if(t instanceof AStrictfpModifier)
                modifier |= 0x800;
            else
            if(t instanceof AEnumModifier)
                modifier |= 0x4000;
            else
            if(t instanceof AAnnotationModifier)
                modifier |= 0x2000;
            else
                throw new RuntimeException("Impossible: modifier unknown - Have you added a new modifier and not updated this file?");
        }

        return modifier;
    }

    private void addBoxToPatch(String aLabelName, UnitBox aUnitBox)
    {
        List patchList = (List)mLabelToPatchList.get(aLabelName);
        if(patchList == null)
        {
            patchList = new ArrayList();
            mLabelToPatchList.put(aLabelName, patchList);
        }
        patchList.add(aUnitBox);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/parser/Walker);
    boolean debug;
    LinkedList mProductions;
    SootClass mSootClass;
    Map mLocals;
    Value mValue;
    Map mLabelToStmtMap;
    Map mLabelToPatchList;
    protected final SootResolver mResolver;


}
