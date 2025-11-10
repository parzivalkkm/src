// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Body.java

package soot.JastAddJ;

import java.io.File;
import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.tagkit.*;
import soot.util.Chain;

// Referenced classes of package soot.JastAddJ:
//            TypeDecl, ASTNode

public class Body
{

    public Body(TypeDecl typeDecl, JimpleBody body, ASTNode container)
    {
        nextTempIndex = 0;
        list = null;
        tagMap = new HashMap();
        this.typeDecl = typeDecl;
        this.body = body;
        chains = new Stack();
        chains.push(body.getUnits());
        setLine(container);
        if(!body.getMethod().isStatic())
            emitThis(typeDecl);
    }

    public Local getParam(int i)
    {
        return body.getParameterLocal(i);
    }

    public Local newTemp(Type type)
    {
        Local local = Jimple.v().newLocal((new StringBuilder()).append("temp$").append(nextTempIndex++).toString(), type);
        body.getLocals().add(local);
        return local;
    }

    public Local newTemp(Value v)
    {
        if(v == NullConstant.v())
            throw new UnsupportedOperationException("Cannot create a temporary local for null literal");
        Local local = newTemp(v.getType());
        if(v instanceof ParameterRef)
            add(newIdentityStmt(local, (ParameterRef)v, null));
        else
            add(newAssignStmt(local, v, null));
        copyLocation(v, local);
        return local;
    }

    public Local newLocal(String name, Type type)
    {
        Local local = Jimple.v().newLocal(name, type);
        body.getLocals().add(local);
        if(name.equals("this") && thisName == null)
            thisName = local;
        return local;
    }

    public void setLine(ASTNode node)
    {
        if(node.getStart() != 0 && node.getEnd() != 0)
        {
            ASTNode _tmp = node;
            int line = ASTNode.getLine(node.getStart());
            ASTNode _tmp1 = node;
            int column = ASTNode.getColumn(node.getStart());
            ASTNode _tmp2 = node;
            int endLine = ASTNode.getLine(node.getEnd());
            ASTNode _tmp3 = node;
            int endColumn = ASTNode.getColumn(node.getEnd());
            String s = node.sourceFile();
            s = s == null ? "Unknown" : s.substring(s.lastIndexOf(File.separatorChar) + 1);
            lineTag = new SourceLnNamePosTag(s, line, endLine, column, endColumn);
        } else
        {
            lineTag = new LineNumberTag(node.lineNumber());
        }
    }

    private Tag currentSourceRangeTag()
    {
        return lineTag;
    }

    public Body add(Stmt stmt)
    {
        if(list != null)
        {
            list.add(stmt);
            list = null;
        }
        stmt.addTag(currentSourceRangeTag());
        PatchingChain chain = (PatchingChain)chains.peek();
        if((stmt instanceof IdentityStmt) && chain.size() != 0)
        {
            IdentityStmt idstmt = (IdentityStmt)stmt;
            if(!(idstmt.getRightOp() instanceof CaughtExceptionRef))
            {
                Unit s;
                for(s = chain.getFirst(); s instanceof IdentityStmt; s = chain.getSuccOf((Stmt)s));
                if(s != null)
                {
                    chain.insertBefore(stmt, (Stmt)s);
                    return this;
                }
            }
        }
        chain.add(stmt);
        return this;
    }

    public void pushBlock(PatchingChain c)
    {
        chains.push(c);
    }

    public void popBlock()
    {
        chains.pop();
    }

    public Stmt newLabel()
    {
        return Jimple.v().newNopStmt();
    }

    public Body addLabel(Stmt label)
    {
        add(label);
        return this;
    }

    public Local emitThis(TypeDecl typeDecl)
    {
        if(thisName == null)
        {
            thisName = newLocal("this", typeDecl.getSootType());
            if(body.getMethod().isStatic())
                add(Jimple.v().newIdentityStmt(thisName, Jimple.v().newParameterRef(typeDecl.getSootType(), 0)));
            else
                add(Jimple.v().newIdentityStmt(thisName, Jimple.v().newThisRef(typeDecl.sootRef())));
        }
        return thisName;
    }

    public Body addTrap(TypeDecl type, Stmt firstStmt, Stmt lastStmt, Stmt handler)
    {
        body.getTraps().add(Jimple.v().newTrap(type.getSootClassDecl(), firstStmt, lastStmt, handler));
        return this;
    }

    public Stmt previousStmt()
    {
        PatchingChain o = (PatchingChain)chains.lastElement();
        return (Stmt)o.getLast();
    }

    public void addNextStmt(ArrayList list)
    {
        this.list = list;
    }

    public BinopExpr newXorExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newXorExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newUshrExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newUshrExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newSubExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newSubExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newShrExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newShrExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newShlExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newShlExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newRemExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newRemExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newOrExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newOrExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newNeExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newNeExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newMulExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newMulExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newLeExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newLeExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newGeExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newGeExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newEqExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newEqExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newDivExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newDivExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newCmplExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newCmplExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newCmpgExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newCmpgExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newCmpExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newCmpExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newGtExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newGtExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newLtExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newLtExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newAddExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newAddExpr(op1, op2), location, op1, op2);
    }

    public BinopExpr newAndExpr(Value op1, Value op2, ASTNode location)
    {
        return updateTags(Jimple.v().newAndExpr(op1, op2), location, op1, op2);
    }

    public UnopExpr newNegExpr(Value op, ASTNode location)
    {
        return updateTags(Jimple.v().newNegExpr(op), location, op);
    }

    public UnopExpr newLengthExpr(Value op, ASTNode location)
    {
        return updateTags(Jimple.v().newLengthExpr(op), location, op);
    }

    public CastExpr newCastExpr(Value op1, Type t, ASTNode location)
    {
        CastExpr expr = Jimple.v().newCastExpr(op1, t);
        createTag(expr, location);
        Tag op1tag = getTag(op1);
        if(op1tag != null)
            expr.getOpBox().addTag(op1tag);
        return expr;
    }

    public InstanceOfExpr newInstanceOfExpr(Value op1, Type t, ASTNode location)
    {
        InstanceOfExpr expr = Jimple.v().newInstanceOfExpr(op1, t);
        createTag(expr, location);
        Tag op1tag = getTag(op1);
        if(op1tag != null)
            expr.getOpBox().addTag(op1tag);
        return expr;
    }

    public NewExpr newNewExpr(RefType type, ASTNode location)
    {
        NewExpr expr = Jimple.v().newNewExpr(type);
        createTag(expr, location);
        return expr;
    }

    public NewArrayExpr newNewArrayExpr(Type type, Value size, ASTNode location)
    {
        NewArrayExpr expr = Jimple.v().newNewArrayExpr(type, size);
        createTag(expr, location);
        Tag tag = getTag(size);
        if(tag != null)
            expr.getSizeBox().addTag(tag);
        return expr;
    }

    public NewMultiArrayExpr newNewMultiArrayExpr(ArrayType type, List sizes, ASTNode location)
    {
        NewMultiArrayExpr expr = Jimple.v().newNewMultiArrayExpr(type, sizes);
        createTag(expr, location);
        for(int i = 0; i < sizes.size(); i++)
        {
            Tag tag = getTag((Value)sizes.get(i));
            if(tag != null)
                expr.getSizeBox(i).addTag(tag);
        }

        return expr;
    }

    public StaticInvokeExpr newStaticInvokeExpr(SootMethodRef method, List args, ASTNode location)
    {
        StaticInvokeExpr expr = Jimple.v().newStaticInvokeExpr(method, args);
        createTag(expr, location);
        for(int i = 0; i < args.size(); i++)
        {
            Tag tag = getTag((Value)args.get(i));
            if(tag != null)
                expr.getArgBox(i).addTag(tag);
        }

        return expr;
    }

    public SpecialInvokeExpr newSpecialInvokeExpr(Local base, SootMethodRef method, List args, ASTNode location)
    {
        SpecialInvokeExpr expr = Jimple.v().newSpecialInvokeExpr(base, method, args);
        createTag(expr, location);
        for(int i = 0; i < args.size(); i++)
        {
            Tag tag = getTag((Value)args.get(i));
            if(tag != null)
                expr.getArgBox(i).addTag(tag);
        }

        return expr;
    }

    public VirtualInvokeExpr newVirtualInvokeExpr(Local base, SootMethodRef method, List args, ASTNode location)
    {
        VirtualInvokeExpr expr = Jimple.v().newVirtualInvokeExpr(base, method, args);
        createTag(expr, location);
        for(int i = 0; i < args.size(); i++)
        {
            Tag tag = getTag((Value)args.get(i));
            if(tag != null)
                expr.getArgBox(i).addTag(tag);
        }

        return expr;
    }

    public InterfaceInvokeExpr newInterfaceInvokeExpr(Local base, SootMethodRef method, List args, ASTNode location)
    {
        InterfaceInvokeExpr expr = Jimple.v().newInterfaceInvokeExpr(base, method, args);
        createTag(expr, location);
        for(int i = 0; i < args.size(); i++)
        {
            Tag tag = getTag((Value)args.get(i));
            if(tag != null)
                expr.getArgBox(i).addTag(tag);
        }

        return expr;
    }

    public StaticInvokeExpr newStaticInvokeExpr(SootMethodRef method, ASTNode location)
    {
        return newStaticInvokeExpr(method, ((List) (new ArrayList())), location);
    }

    public SpecialInvokeExpr newSpecialInvokeExpr(Local base, SootMethodRef method, ASTNode location)
    {
        return newSpecialInvokeExpr(base, method, ((List) (new ArrayList())), location);
    }

    public VirtualInvokeExpr newVirtualInvokeExpr(Local base, SootMethodRef method, ASTNode location)
    {
        return newVirtualInvokeExpr(base, method, ((List) (new ArrayList())), location);
    }

    public InterfaceInvokeExpr newInterfaceInvokeExpr(Local base, SootMethodRef method, ASTNode location)
    {
        return newInterfaceInvokeExpr(base, method, ((List) (new ArrayList())), location);
    }

    public StaticInvokeExpr newStaticInvokeExpr(SootMethodRef method, Value arg, ASTNode location)
    {
        return newStaticInvokeExpr(method, Arrays.asList(new Value[] {
            arg
        }), location);
    }

    public SpecialInvokeExpr newSpecialInvokeExpr(Local base, SootMethodRef method, Value arg, ASTNode location)
    {
        return newSpecialInvokeExpr(base, method, Arrays.asList(new Value[] {
            arg
        }), location);
    }

    public VirtualInvokeExpr newVirtualInvokeExpr(Local base, SootMethodRef method, Value arg, ASTNode location)
    {
        return newVirtualInvokeExpr(base, method, Arrays.asList(new Value[] {
            arg
        }), location);
    }

    public InterfaceInvokeExpr newInterfaceInvokeExpr(Local base, SootMethodRef method, Value arg, ASTNode location)
    {
        return newInterfaceInvokeExpr(base, method, Arrays.asList(new Value[] {
            arg
        }), location);
    }

    public ThrowStmt newThrowStmt(Value op, ASTNode location)
    {
        ThrowStmt stmt = Jimple.v().newThrowStmt(op);
        Tag tag = getTag(op);
        if(tag != null)
            stmt.getOpBox().addTag(tag);
        return stmt;
    }

    public ExitMonitorStmt newExitMonitorStmt(Value op, ASTNode location)
    {
        ExitMonitorStmt stmt = Jimple.v().newExitMonitorStmt(op);
        Tag tag = getTag(op);
        if(tag != null)
            stmt.getOpBox().addTag(tag);
        return stmt;
    }

    public EnterMonitorStmt newEnterMonitorStmt(Value op, ASTNode location)
    {
        EnterMonitorStmt stmt = Jimple.v().newEnterMonitorStmt(op);
        Tag tag = getTag(op);
        if(tag != null)
            stmt.getOpBox().addTag(tag);
        return stmt;
    }

    public GotoStmt newGotoStmt(Unit target, ASTNode location)
    {
        GotoStmt stmt = Jimple.v().newGotoStmt(target);
        return stmt;
    }

    public ReturnVoidStmt newReturnVoidStmt(ASTNode location)
    {
        return Jimple.v().newReturnVoidStmt();
    }

    public ReturnStmt newReturnStmt(Value op, ASTNode location)
    {
        ReturnStmt stmt = Jimple.v().newReturnStmt(op);
        Tag tag = getTag(op);
        if(tag != null)
            stmt.getOpBox().addTag(tag);
        return stmt;
    }

    public IfStmt newIfStmt(Value op, Unit target, ASTNode location)
    {
        IfStmt stmt = Jimple.v().newIfStmt(op, target);
        Tag tag = getTag(op);
        if(tag != null)
            stmt.getConditionBox().addTag(tag);
        return stmt;
    }

    public IdentityStmt newIdentityStmt(Value local, Value identityRef, ASTNode location)
    {
        IdentityStmt stmt = Jimple.v().newIdentityStmt(local, identityRef);
        Tag left = getTag(local);
        if(left != null)
            stmt.getLeftOpBox().addTag(left);
        Tag right = getTag(identityRef);
        if(right != null)
            stmt.getRightOpBox().addTag(right);
        return stmt;
    }

    public AssignStmt newAssignStmt(Value variable, Value rvalue, ASTNode location)
    {
        AssignStmt stmt = Jimple.v().newAssignStmt(variable, rvalue);
        Tag left = getTag(variable);
        if(left != null)
            stmt.getLeftOpBox().addTag(left);
        Tag right = getTag(rvalue);
        if(right != null)
            stmt.getRightOpBox().addTag(right);
        return stmt;
    }

    public InvokeStmt newInvokeStmt(Value op, ASTNode location)
    {
        InvokeStmt stmt = Jimple.v().newInvokeStmt(op);
        Tag tag = getTag(op);
        if(tag != null)
            stmt.getInvokeExprBox().addTag(tag);
        return stmt;
    }

    public TableSwitchStmt newTableSwitchStmt(Value key, int lowIndex, int highIndex, List targets, Unit defaultTarget, ASTNode location)
    {
        TableSwitchStmt stmt = Jimple.v().newTableSwitchStmt(key, lowIndex, highIndex, targets, defaultTarget);
        Tag tag = getTag(key);
        if(tag != null)
            stmt.getKeyBox().addTag(tag);
        return stmt;
    }

    public LookupSwitchStmt newLookupSwitchStmt(Value key, List lookupValues, List targets, Unit defaultTarget, ASTNode location)
    {
        LookupSwitchStmt stmt = Jimple.v().newLookupSwitchStmt(key, lookupValues, targets, defaultTarget);
        Tag tag = getTag(key);
        if(tag != null)
            stmt.getKeyBox().addTag(tag);
        return stmt;
    }

    public StaticFieldRef newStaticFieldRef(SootFieldRef f, ASTNode location)
    {
        StaticFieldRef ref = Jimple.v().newStaticFieldRef(f);
        createTag(ref, location);
        return ref;
    }

    public ThisRef newThisRef(RefType t, ASTNode location)
    {
        ThisRef ref = Jimple.v().newThisRef(t);
        createTag(ref, location);
        return ref;
    }

    public ParameterRef newParameterRef(Type paramType, int number, ASTNode location)
    {
        ParameterRef ref = Jimple.v().newParameterRef(paramType, number);
        createTag(ref, location);
        return ref;
    }

    public InstanceFieldRef newInstanceFieldRef(Value base, SootFieldRef f, ASTNode location)
    {
        InstanceFieldRef ref = Jimple.v().newInstanceFieldRef(base, f);
        createTag(ref, location);
        Tag tag = getTag(base);
        if(tag != null)
            ref.getBaseBox().addTag(tag);
        return ref;
    }

    public CaughtExceptionRef newCaughtExceptionRef(ASTNode location)
    {
        CaughtExceptionRef ref = Jimple.v().newCaughtExceptionRef();
        createTag(ref, location);
        return ref;
    }

    public ArrayRef newArrayRef(Value base, Value index, ASTNode location)
    {
        ArrayRef ref = Jimple.v().newArrayRef(base, index);
        createTag(ref, location);
        Tag baseTag = getTag(base);
        if(baseTag != null)
            ref.getBaseBox().addTag(baseTag);
        Tag indexTag = getTag(index);
        if(indexTag != null)
            ref.getIndexBox().addTag(indexTag);
        return ref;
    }

    private BinopExpr updateTags(BinopExpr binary, ASTNode binaryLocation, Value op1, Value op2)
    {
        createTag(binary, binaryLocation);
        Tag op1tag = getTag(op1);
        if(op1tag != null)
            binary.getOp1Box().addTag(op1tag);
        Tag op2tag = getTag(op2);
        if(op2tag != null)
            binary.getOp2Box().addTag(op2tag);
        return binary;
    }

    private UnopExpr updateTags(UnopExpr unary, ASTNode unaryLocation, Value op)
    {
        createTag(unary, unaryLocation);
        Tag optag = getTag(op);
        if(optag != null)
            unary.getOpBox().addTag(optag);
        return unary;
    }

    private Tag getTag(Value value)
    {
        return (Tag)tagMap.get(value);
    }

    private void createTag(Value value, ASTNode node)
    {
        if(node == null || tagMap.containsKey(value))
            return;
        if(node.getStart() != 0 && node.getEnd() != 0)
        {
            ASTNode _tmp = node;
            int line = ASTNode.getLine(node.getStart());
            ASTNode _tmp1 = node;
            int column = ASTNode.getColumn(node.getStart());
            ASTNode _tmp2 = node;
            int endLine = ASTNode.getLine(node.getEnd());
            ASTNode _tmp3 = node;
            int endColumn = ASTNode.getColumn(node.getEnd());
            String s = node.sourceFile();
            s = s == null ? "Unknown" : s.substring(s.lastIndexOf(File.separatorChar) + 1);
            tagMap.put(value, new SourceLnNamePosTag(s, line, endLine, column, endColumn));
        } else
        {
            tagMap.put(value, new LineNumberTag(node.lineNumber()));
        }
    }

    public void copyLocation(Value fromValue, Value toValue)
    {
        Tag tag = (Tag)tagMap.get(fromValue);
        if(tag != null)
            tagMap.put(toValue, tag);
    }

    int nextTempIndex;
    JimpleBody body;
    Stack chains;
    TypeDecl typeDecl;
    private Tag lineTag;
    Local thisName;
    ArrayList list;
    private HashMap tagMap;
}
