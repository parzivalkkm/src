// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UseChecker.java

package soot.jimple.toolkits.typing.fast;

import heros.solver.Pair;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Integer1Type, WeakObjectType, IUseVisitor, AugEvalFunction, 
//            Typing, TypeUtils

public class UseChecker extends AbstractStmtSwitch
{

    public UseChecker(JimpleBody jb)
    {
        defs = null;
        uses = null;
        this.jb = jb;
    }

    public void check(Typing tg, IUseVisitor uv)
    {
        if(tg == null)
            throw new RuntimeException("null typing passed to useChecker");
        this.tg = tg;
        this.uv = uv;
        for(Iterator i = jb.getUnits().snapshotIterator(); i.hasNext(); ((Unit)i.next()).apply(this))
            if(uv.finish())
                return;

    }

    private void handleInvokeExpr(InvokeExpr ie, Stmt stmt)
    {
        SootMethodRef m = ie.getMethodRef();
        if(ie instanceof InstanceInvokeExpr)
        {
            InstanceInvokeExpr iie = (InstanceInvokeExpr)ie;
            iie.setBase(uv.visit(iie.getBase(), m.getDeclaringClass().getType(), stmt));
        }
        int i = 0;
        for(int e = ie.getArgCount(); i < e; i++)
            ie.setArg(i, uv.visit(ie.getArg(i), m.getParameterType(i), stmt));

    }

    private void handleBinopExpr(BinopExpr be, Stmt stmt, Type tlhs)
    {
        Value opl = be.getOp1();
        Value opr = be.getOp2();
        Type tl = AugEvalFunction.eval_(tg, opl, stmt, jb);
        Type tr = AugEvalFunction.eval_(tg, opr, stmt, jb);
        if((be instanceof AddExpr) || (be instanceof SubExpr) || (be instanceof MulExpr) || (be instanceof DivExpr) || (be instanceof RemExpr) || (be instanceof GeExpr) || (be instanceof GtExpr) || (be instanceof LeExpr) || (be instanceof LtExpr) || (be instanceof ShlExpr) || (be instanceof ShrExpr) || (be instanceof UshrExpr))
        {
            if(tlhs instanceof IntegerType)
            {
                be.setOp1(uv.visit(opl, IntType.v(), stmt, true));
                be.setOp2(uv.visit(opr, IntType.v(), stmt, true));
            }
        } else
        if(!(be instanceof CmpExpr) && !(be instanceof CmpgExpr) && !(be instanceof CmplExpr))
            if((be instanceof AndExpr) || (be instanceof OrExpr) || (be instanceof XorExpr))
            {
                be.setOp1(uv.visit(opl, tlhs, stmt, true));
                be.setOp2(uv.visit(opr, tlhs, stmt, true));
            } else
            if(((be instanceof EqExpr) || (be instanceof NeExpr)) && (!(tl instanceof BooleanType) || !(tr instanceof BooleanType)) && !(tl instanceof Integer1Type) && !(tr instanceof Integer1Type) && (tl instanceof IntegerType))
            {
                be.setOp1(uv.visit(opl, IntType.v(), stmt, true));
                be.setOp2(uv.visit(opr, IntType.v(), stmt, true));
            }
    }

    private void handleArrayRef(ArrayRef ar, Stmt stmt)
    {
        ar.setIndex(uv.visit(ar.getIndex(), IntType.v(), stmt));
    }

    private void handleInstanceFieldRef(InstanceFieldRef ifr, Stmt stmt)
    {
        ifr.setBase(uv.visit(ifr.getBase(), ifr.getFieldRef().declaringClass().getType(), stmt));
    }

    public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
    {
    }

    public void caseInvokeStmt(InvokeStmt stmt)
    {
        handleInvokeExpr(stmt.getInvokeExpr(), stmt);
    }

    public void caseAssignStmt(AssignStmt stmt)
    {
        Value lhs = stmt.getLeftOp();
        Value rhs = stmt.getRightOp();
        Type tlhs = null;
        if(lhs instanceof Local)
            tlhs = tg.get((Local)lhs);
        else
        if(lhs instanceof ArrayRef)
        {
            ArrayRef aref = (ArrayRef)lhs;
            Local base = (Local)aref.getBase();
            ArrayType at = null;
            Type tgType = tg.get(base);
            if(tgType instanceof ArrayType)
            {
                at = (ArrayType)tgType;
            } else
            {
                if(rhs instanceof Local)
                {
                    Type rhsType = tg.get((Local)rhs);
                    if(tgType == Scene.v().getObjectType() && (rhsType instanceof PrimType) || (tgType instanceof WeakObjectType))
                    {
                        if(defs == null)
                        {
                            defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(jb);
                            uses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(jb, defs);
                        }
                        boolean hasDefs = false;
                        Iterator iterator = defs.getDefsOfAt(base, stmt).iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            Unit defU = (Unit)iterator.next();
                            if(!(defU instanceof AssignStmt))
                                continue;
                            AssignStmt defUas = (AssignStmt)defU;
                            if(!(defUas.getRightOp() instanceof NewArrayExpr))
                                continue;
                            at = (ArrayType)defUas.getRightOp().getType();
                            hasDefs = true;
                            break;
                        } while(true);
                        if(!hasDefs)
                            at = ArrayType.v(rhsType, 1);
                    }
                }
                if(at == null)
                    at = tgType.makeArrayType();
            }
            tlhs = at.getElementType();
            handleArrayRef(aref, stmt);
            aref.setBase((Local)uv.visit(aref.getBase(), at, stmt));
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
            stmt.setLeftOp(uv.visit(lhs, tlhs, stmt));
        } else
        if(lhs instanceof FieldRef)
        {
            tlhs = ((FieldRef)lhs).getFieldRef().type();
            if(lhs instanceof InstanceFieldRef)
                handleInstanceFieldRef((InstanceFieldRef)lhs, stmt);
        }
        lhs = stmt.getLeftOp();
        rhs = stmt.getRightOp();
        if(rhs instanceof Local)
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        else
        if(rhs instanceof ArrayRef)
        {
            ArrayRef aref = (ArrayRef)rhs;
            Local base = (Local)aref.getBase();
            Type bt = tg.get(base);
            ArrayType at;
            if(bt instanceof ArrayType)
            {
                at = (ArrayType)bt;
            } else
            {
                Type et = null;
                if((bt instanceof RefType) || (bt instanceof NullType))
                {
                    String btName = (bt instanceof NullType) ? null : ((RefType)bt).getSootClass().getName();
                    if(btName == null || Scene.v().getObjectType().toString().equals(btName) || "java.io.Serializable".equals(btName) || "java.lang.Cloneable".equals(btName))
                    {
                        if(defs == null)
                        {
                            defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(jb);
                            uses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(jb, defs);
                        }
                        ArrayDeque worklist = new ArrayDeque();
                        Set seen = new HashSet();
                        worklist.add(new Pair(stmt, (Local)((ArrayRef)rhs).getBase()));
                        while(!worklist.isEmpty()) 
                        {
                            Pair r = (Pair)worklist.removeFirst();
                            if(seen.add(r))
                            {
                                List d = defs.getDefsOfAt((Local)r.getO2(), (Unit)r.getO1());
                                if(d.isEmpty())
                                {
                                    defs = G.v().soot_toolkits_scalar_LocalDefsFactory().newLocalDefs(jb);
                                    uses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(jb, defs);
                                    d = defs.getDefsOfAt((Local)r.getO2(), (Unit)r.getO1());
                                }
                                Iterator iterator2 = d.iterator();
                                while(iterator2.hasNext()) 
                                {
                                    Unit u = (Unit)iterator2.next();
                                    if(u instanceof AssignStmt)
                                    {
                                        AssignStmt assign = (AssignStmt)u;
                                        Value rop = assign.getRightOp();
                                        if(rop instanceof NewArrayExpr)
                                            et = merge(stmt, et, ((NewArrayExpr)assign.getRightOp()).getBaseType());
                                        else
                                        if(rop instanceof Local)
                                            worklist.add(new Pair(u, (Local)rop));
                                        else
                                        if(rop instanceof CastExpr)
                                            worklist.add(new Pair(u, (Local)((CastExpr)rop).getOp()));
                                    }
                                }
                            }
                        }
                        if(et == null)
                        {
                            Iterator iterator1 = uses.getUsesOf(stmt).iterator();
label0:
                            do
                            {
                                if(!iterator1.hasNext())
                                    break;
                                UnitValueBoxPair usePair = (UnitValueBoxPair)iterator1.next();
                                Stmt useStmt = (Stmt)usePair.getUnit();
                                if(useStmt.containsInvokeExpr())
                                {
                                    InvokeExpr invokeExpr = useStmt.getInvokeExpr();
                                    int i = 0;
                                    int e = invokeExpr.getArgCount();
                                    do
                                    {
                                        if(i >= e)
                                            continue label0;
                                        if(invokeExpr.getArg(i) == usePair.getValueBox().getValue())
                                        {
                                            et = merge(stmt, et, invokeExpr.getMethod().getParameterType(i));
                                            break;
                                        }
                                        i++;
                                    } while(true);
                                    break;
                                }
                                if(useStmt instanceof IfStmt)
                                {
                                    Value condition = ((IfStmt)useStmt).getCondition();
                                    if(condition instanceof EqExpr)
                                    {
                                        EqExpr expr = (EqExpr)condition;
                                        Value other;
                                        if(expr.getOp1() == usePair.getValueBox().getValue())
                                            other = expr.getOp2();
                                        else
                                            other = expr.getOp1();
                                        Type newEt = getTargetType(other);
                                        if(newEt != null)
                                            et = merge(stmt, et, newEt);
                                    }
                                } else
                                if(useStmt instanceof AssignStmt)
                                {
                                    AssignStmt useAssignStmt = (AssignStmt)useStmt;
                                    Value rop = useAssignStmt.getRightOp();
                                    if(rop instanceof BinopExpr)
                                    {
                                        BinopExpr binOp = (BinopExpr)rop;
                                        Value other;
                                        if(binOp.getOp1() == usePair.getValueBox().getValue())
                                            other = binOp.getOp2();
                                        else
                                            other = binOp.getOp1();
                                        Type newEt = getTargetType(other);
                                        if(newEt != null)
                                            et = merge(stmt, et, newEt);
                                    } else
                                    if(rop instanceof CastExpr)
                                        et = merge(stmt, et, ((CastExpr)rop).getCastType());
                                } else
                                if(useStmt instanceof ReturnStmt)
                                    et = merge(stmt, et, jb.getMethod().getReturnType());
                            } while(true);
                        }
                    }
                }
                if(et == null)
                {
                    et = bt;
                    logger.warn((new StringBuilder()).append("Could not find any indication on the array type of ").append(stmt).append(" in ").append(jb.getMethod().getSignature()).toString(), (new StringBuilder()).append(", assuming its base type is ").append(bt).toString());
                }
                at = et.makeArrayType();
            }
            Type trhs = at.getElementType();
            handleArrayRef(aref, stmt);
            aref.setBase((Local)uv.visit(aref.getBase(), at, stmt));
            stmt.setRightOp(uv.visit(rhs, trhs, stmt));
        } else
        if(rhs instanceof InstanceFieldRef)
        {
            handleInstanceFieldRef((InstanceFieldRef)rhs, stmt);
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        } else
        if(rhs instanceof BinopExpr)
            handleBinopExpr((BinopExpr)rhs, stmt, tlhs);
        else
        if(rhs instanceof InvokeExpr)
        {
            handleInvokeExpr((InvokeExpr)rhs, stmt);
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        } else
        if(rhs instanceof CastExpr)
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        else
        if(rhs instanceof InstanceOfExpr)
        {
            InstanceOfExpr ioe = (InstanceOfExpr)rhs;
            ioe.setOp(uv.visit(ioe.getOp(), Scene.v().getObjectType(), stmt));
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        } else
        if(rhs instanceof NewArrayExpr)
        {
            NewArrayExpr nae = (NewArrayExpr)rhs;
            nae.setSize(uv.visit(nae.getSize(), IntType.v(), stmt));
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        } else
        if(rhs instanceof NewMultiArrayExpr)
        {
            NewMultiArrayExpr nmae = (NewMultiArrayExpr)rhs;
            int i = 0;
            for(int e = nmae.getSizeCount(); i < e; i++)
                nmae.setSize(i, uv.visit(nmae.getSize(i), IntType.v(), stmt));

            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        } else
        if(rhs instanceof LengthExpr)
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
        else
        if(rhs instanceof NegExpr)
            ((NegExpr)rhs).setOp(uv.visit(((NegExpr)rhs).getOp(), tlhs, stmt));
        else
        if((rhs instanceof Constant) && !(rhs instanceof NullConstant))
            stmt.setRightOp(uv.visit(rhs, tlhs, stmt));
    }

    protected Type merge(Stmt stmt, Type previousType, Type newType)
    {
        if(previousType == null)
            return newType;
        if(newType == previousType)
            return previousType;
        Type choose;
        if(TypeUtils.getValueBitSize(previousType) > TypeUtils.getValueBitSize(newType))
            choose = previousType;
        else
            choose = newType;
        logger.warn((new StringBuilder()).append("Conflicting array types at ").append(stmt).append(" in ").append(jb.getMethod().getSignature()).toString(), (new StringBuilder()).append(", its base type may be ").append(previousType).append(" or ").append(newType).append(". Choosing ").append(choose).append(".").toString());
        return newType;
    }

    private Type getTargetType(Value other)
    {
        if(other instanceof Constant)
        {
            if(other.getType() != NullType.v())
                return other.getType();
        } else
        if(other instanceof Local)
        {
            Type tgTp = tg.get((Local)other);
            if(tgTp instanceof PrimType)
                return tgTp;
        }
        return null;
    }

    public void caseIdentityStmt(IdentityStmt identitystmt)
    {
    }

    public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
    {
        stmt.setOp(uv.visit(stmt.getOp(), RefType.v("java.lang.Object"), stmt));
    }

    public void caseExitMonitorStmt(ExitMonitorStmt stmt)
    {
        stmt.setOp(uv.visit(stmt.getOp(), RefType.v("java.lang.Object"), stmt));
    }

    public void caseGotoStmt(GotoStmt gotostmt)
    {
    }

    public void caseIfStmt(IfStmt stmt)
    {
        handleBinopExpr((BinopExpr)stmt.getCondition(), stmt, BooleanType.v());
    }

    public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
    {
        stmt.setKey(uv.visit(stmt.getKey(), IntType.v(), stmt));
    }

    public void caseNopStmt(NopStmt nopstmt)
    {
    }

    public void caseReturnStmt(ReturnStmt stmt)
    {
        stmt.setOp(uv.visit(stmt.getOp(), jb.getMethod().getReturnType(), stmt));
    }

    public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
    {
    }

    public void caseTableSwitchStmt(TableSwitchStmt stmt)
    {
        stmt.setKey(uv.visit(stmt.getKey(), IntType.v(), stmt));
    }

    public void caseThrowStmt(ThrowStmt stmt)
    {
        stmt.setOp(uv.visit(stmt.getOp(), Scene.v().getBaseExceptionType(), stmt));
    }

    public void defaultCase(Object stmt)
    {
        throw new RuntimeException((new StringBuilder()).append("Unhandled type: ").append(stmt.getClass()).toString());
    }

    private final JimpleBody jb;
    private Typing tg;
    private IUseVisitor uv;
    private LocalDefs defs;
    private LocalUses uses;
    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/fast/UseChecker);

}
