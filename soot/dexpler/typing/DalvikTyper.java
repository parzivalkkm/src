// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DalvikTyper.java

package soot.dexpler.typing;

import java.util.*;
import soot.*;
import soot.dexpler.IDalvikTyper;
import soot.dexpler.tags.*;
import soot.jimple.*;
import soot.tagkit.Tag;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.*;

// Referenced classes of package soot.dexpler.typing:
//            UntypedConstant, UntypedIntOrFloatConstant, UntypedLongOrDoubleConstant

public class DalvikTyper
    implements IDalvikTyper
{
    class Constraint
    {

        public String toString()
        {
            return (new StringBuilder()).append(l).append(" < ").append(r).toString();
        }

        ValueBox l;
        ValueBox r;
        final DalvikTyper this$0;

        public Constraint(ValueBox l, ValueBox r)
        {
            this.this$0 = DalvikTyper.this;
            super();
            this.l = l;
            this.r = r;
        }
    }

    class LocalObj
    {

        public Local getLocal()
        {
            return (Local)vb.getValue();
        }

        ValueBox vb;
        Type t;
        boolean isUse;
        final DalvikTyper this$0;

        public LocalObj(ValueBox vb, Type t, boolean isUse)
        {
            this.this$0 = DalvikTyper.this;
            super();
            this.vb = vb;
            this.t = t;
            this.isUse = isUse;
        }
    }


    private DalvikTyper()
    {
        constraints = new HashSet();
        typed = new HashMap();
        localTyped = new HashMap();
        localTemp = new HashSet();
        localObjList = new ArrayList();
        local2Obj = new HashMap();
    }

    public static DalvikTyper v()
    {
        if(dt == null)
            dt = new DalvikTyper();
        return dt;
    }

    public void clear()
    {
        constraints.clear();
        typed.clear();
        localTyped.clear();
        localTemp.clear();
        localObjList.clear();
        local2Obj.clear();
    }

    public void setType(ValueBox vb, Type t, boolean isUse)
    {
        if(vb.getValue() instanceof Local)
        {
            LocalObj lb = new LocalObj(vb, t, isUse);
            localObjList.add(lb);
            Local k = (Local)vb.getValue();
            if(!local2Obj.containsKey(k))
                local2Obj.put(k, new ArrayList());
            ((List)local2Obj.get(k)).add(lb);
        }
    }

    public void addConstraint(ValueBox valuebox, ValueBox valuebox1)
    {
    }

    public void assignType(final Body b)
    {
        final Set todoUnits;
        SimpleLocalUses slu;
        Iterator iterator3;
        constraints.clear();
        localObjList.clear();
        todoUnits = new HashSet();
        Unit u;
        StmtSwitch ss;
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext(); u.apply(ss))
        {
            u = (Unit)iterator.next();
            ss = new StmtSwitch() {

                public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
                {
                }

                public void caseInvokeStmt(InvokeStmt stmt)
                {
                    DalvikTyper.v().setInvokeType(stmt.getInvokeExpr());
                }

                public void caseAssignStmt(AssignStmt stmt)
                {
label0:
                    {
                        Type rightType;
label1:
                        {
                            Value l = stmt.getLeftOp();
                            Value r = stmt.getRightOp();
                            if(r instanceof NewArrayExpr)
                            {
                                NewArrayExpr nae = (NewArrayExpr)r;
                                ValueBox sb = nae.getSizeBox();
                                if(sb.getValue() instanceof Local)
                                    DalvikTyper.v().setType(sb, IntType.v(), true);
                            }
                            if(stmt.containsArrayRef())
                            {
                                ArrayRef ar = stmt.getArrayRef();
                                ValueBox sb = ar.getIndexBox();
                                if(sb.getValue() instanceof Local)
                                    DalvikTyper.v().setType(sb, IntType.v(), true);
                            }
                            if((l instanceof Local) && (r instanceof Local))
                            {
                                DalvikTyper.v().addConstraint(stmt.getLeftOpBox(), stmt.getRightOpBox());
                                return;
                            }
                            if(stmt.containsInvokeExpr())
                                DalvikTyper.v().setInvokeType(stmt.getInvokeExpr());
                            if(r instanceof Local)
                            {
                                Type leftType = stmt.getLeftOp().getType();
                                if((l instanceof ArrayRef) && (leftType instanceof UnknownType))
                                {
                                    todoUnits.add(stmt);
                                    return;
                                } else
                                {
                                    DalvikTyper.v().setType(stmt.getRightOpBox(), leftType, true);
                                    return;
                                }
                            }
                            if(!(l instanceof Local))
                                break label0;
                            if(r instanceof UntypedConstant)
                                return;
                            rightType = stmt.getTags().iterator();
                            do
                            {
                                if(!rightType.hasNext())
                                    break;
                                Tag t = (Tag)rightType.next();
                                if(r instanceof CastExpr)
                                    break;
                                if(t instanceof IntOpTag)
                                {
                                    checkExpr(r, IntType.v());
                                    DalvikTyper.v().setType(stmt.getLeftOpBox(), IntType.v(), false);
                                    return;
                                }
                                if(t instanceof FloatOpTag)
                                {
                                    checkExpr(r, FloatType.v());
                                    DalvikTyper.v().setType(stmt.getLeftOpBox(), FloatType.v(), false);
                                    return;
                                }
                                if(t instanceof DoubleOpTag)
                                {
                                    checkExpr(r, DoubleType.v());
                                    DalvikTyper.v().setType(stmt.getLeftOpBox(), DoubleType.v(), false);
                                    return;
                                }
                                if(t instanceof LongOpTag)
                                {
                                    checkExpr(r, LongType.v());
                                    DalvikTyper.v().setType(stmt.getLeftOpBox(), LongType.v(), false);
                                    return;
                                }
                            } while(true);
                            rightType = stmt.getRightOp().getType();
                            if((r instanceof ArrayRef) && (rightType instanceof UnknownType))
                            {
                                todoUnits.add(stmt);
                                return;
                            }
                            if(!(r instanceof CastExpr))
                                break label1;
                            CastExpr ce = (CastExpr)r;
                            Type castType = ce.getCastType();
                            if(castType instanceof PrimType)
                            {
                                Iterator iterator12 = stmt.getTags().iterator();
                                Tag t;
                                do
                                {
                                    if(!iterator12.hasNext())
                                        break label1;
                                    t = (Tag)iterator12.next();
                                    if(t instanceof IntOpTag)
                                    {
                                        DalvikTyper.v().setType(ce.getOpBox(), IntType.v(), false);
                                        return;
                                    }
                                    if(t instanceof FloatOpTag)
                                    {
                                        DalvikTyper.v().setType(ce.getOpBox(), FloatType.v(), false);
                                        return;
                                    }
                                    if(t instanceof DoubleOpTag)
                                    {
                                        DalvikTyper.v().setType(ce.getOpBox(), DoubleType.v(), false);
                                        return;
                                    }
                                } while(!(t instanceof LongOpTag));
                                DalvikTyper.v().setType(ce.getOpBox(), LongType.v(), false);
                                return;
                            }
                            DalvikTyper.v().setType(ce.getOpBox(), RefType.v("java.lang.Object"), false);
                        }
                        DalvikTyper.v().setType(stmt.getLeftOpBox(), rightType, false);
                        return;
                    }
                }

                public void caseIdentityStmt(IdentityStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getLeftOpBox(), stmt.getRightOp().getType(), false);
                }

                public void caseEnterMonitorStmt(EnterMonitorStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getOpBox(), RefType.v("java.lang.Object"), true);
                }

                public void caseExitMonitorStmt(ExitMonitorStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getOpBox(), RefType.v("java.lang.Object"), true);
                }

                public void caseGotoStmt(GotoStmt gotostmt)
                {
                }

                public void caseIfStmt(IfStmt stmt)
                {
                    Value c = stmt.getCondition();
                    if(c instanceof BinopExpr)
                    {
                        BinopExpr bo = (BinopExpr)c;
                        Value op1 = bo.getOp1();
                        Value op2 = bo.getOp2();
                        if((op1 instanceof Local) && (op2 instanceof Local))
                            DalvikTyper.v().addConstraint(bo.getOp1Box(), bo.getOp2Box());
                    }
                }

                public void caseLookupSwitchStmt(LookupSwitchStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getKeyBox(), IntType.v(), true);
                }

                public void caseNopStmt(NopStmt nopstmt)
                {
                }

                public void caseRetStmt(RetStmt retstmt)
                {
                }

                public void caseReturnStmt(ReturnStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getOpBox(), b.getMethod().getReturnType(), true);
                }

                public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
                {
                }

                public void caseTableSwitchStmt(TableSwitchStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getKeyBox(), IntType.v(), true);
                }

                public void caseThrowStmt(ThrowStmt stmt)
                {
                    DalvikTyper.v().setType(stmt.getOpBox(), RefType.v("java.lang.Object"), true);
                }

                public void defaultCase(Object obj)
                {
                    throw new RuntimeException((new StringBuilder()).append("error: unknown statement: ").append(obj).toString());
                }

                final Set val$todoUnits;
                final Body val$b;
                final DalvikTyper this$0;

            
            {
                this.this$0 = DalvikTyper.this;
                todoUnits = set;
                b = body;
                super();
            }
            }
;
        }

        if(todoUnits.isEmpty())
            break MISSING_BLOCK_LABEL_1259;
        UnitGraph ug = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b);
        SimpleLocalDefs sld = new SimpleLocalDefs(ug);
        slu = new SimpleLocalUses(b, sld);
        iterator3 = b.getUnits().iterator();
_L3:
        if(!iterator3.hasNext()) goto _L2; else goto _L1
_L1:
        Unit u = (Unit)iterator3.next();
        if(u instanceof DefinitionStmt)
        {
            DefinitionStmt ass = (DefinitionStmt)u;
            Value r = ass.getRightOp();
            if(!(r instanceof UntypedConstant))
            {
                Type rType = r.getType();
                if((rType instanceof ArrayType) && (ass.getLeftOp() instanceof Local))
                {
                    Set done = new HashSet();
                    Set toDo = new HashSet();
                    toDo.add(ass);
                    do
                    {
                        if(toDo.isEmpty())
                            continue;
                        DefinitionStmt currentUnit = (DefinitionStmt)toDo.iterator().next();
                        if(done.contains(currentUnit))
                        {
                            toDo.remove(currentUnit);
                        } else
                        {
                            done.add(currentUnit);
                            Iterator iterator9 = slu.getUsesOf(currentUnit).iterator();
                            do
                            {
                                if(!iterator9.hasNext())
                                    break;
                                UnitValueBoxPair uvbp = (UnitValueBoxPair)iterator9.next();
                                Unit use = uvbp.unit;
                                Value l2 = null;
                                Value r2 = null;
                                if(!(use instanceof AssignStmt))
                                    continue;
                                AssignStmt ass2 = (AssignStmt)use;
                                l2 = ass2.getLeftOp();
                                r2 = ass2.getRightOp();
                                if(!(l2 instanceof Local) || !(r2 instanceof Local) && !(r2 instanceof ArrayRef))
                                    continue;
                                Type newType = null;
                                if(r2 instanceof Local)
                                {
                                    List lobjs = (List)local2Obj.get(r2);
                                    newType = ((LocalObj)lobjs.get(0)).t;
                                } else
                                if(r2 instanceof ArrayRef)
                                {
                                    ArrayRef ar = (ArrayRef)r2;
                                    if(ar.getIndex() == currentUnit.getLeftOp())
                                        continue;
                                    Local arBase = (Local)ar.getBase();
                                    List lobjs = (List)local2Obj.get(arBase);
                                    Type baseT = ((LocalObj)lobjs.get(0)).t;
                                    if(baseT.toString().equals("java.lang.Object"))
                                    {
                                        ArrayType aTypeOtherThanObject = null;
                                        Iterator iterator11 = ((List)local2Obj.get(arBase)).iterator();
                                        do
                                        {
                                            if(!iterator11.hasNext())
                                                break;
                                            LocalObj lo = (LocalObj)iterator11.next();
                                            if(lo.t instanceof ArrayType)
                                                aTypeOtherThanObject = (ArrayType)lo.t;
                                        } while(true);
                                        if(aTypeOtherThanObject == null)
                                            throw new RuntimeException((new StringBuilder()).append("error: did not found array type for base ").append(arBase).append(" ").append(local2Obj.get(arBase)).append(" \n ").append(b).toString());
                                        baseT = aTypeOtherThanObject;
                                    }
                                    ArrayType at = (ArrayType)baseT;
                                    newType = at.getElementType();
                                } else
                                {
                                    throw new RuntimeException((new StringBuilder()).append("error: expected Local or ArrayRef. Got ").append(r2).toString());
                                }
                                toDo.add((DefinitionStmt)use);
                                v().setType(ass2.getLeftOpBox(), newType, true);
                            } while(true);
                        }
                    } while(true);
                }
            }
        }
        if(true) goto _L3; else goto _L2
_L2:
        Unit unit;
        for(Iterator iterator4 = todoUnits.iterator(); iterator4.hasNext();)
            unit = (Unit)iterator4.next();

        while(!todoUnits.isEmpty()) 
        {
            Unit u = (Unit)todoUnits.iterator().next();
            if(!(u instanceof AssignStmt))
                throw new RuntimeException((new StringBuilder()).append("error: expecting assign stmt. Got ").append(u).toString());
            AssignStmt ass = (AssignStmt)u;
            Value l = ass.getLeftOp();
            Value r = ass.getRightOp();
            ArrayRef ar = null;
            Local loc = null;
            if(l instanceof ArrayRef)
            {
                ar = (ArrayRef)l;
                loc = (Local)r;
            } else
            if(r instanceof ArrayRef)
            {
                ar = (ArrayRef)r;
                loc = (Local)l;
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("error: expecting an array ref. Got ").append(u).toString());
            }
            Local baselocal = (Local)ar.getBase();
            if(!local2Obj.containsKey(baselocal))
                throw new RuntimeException("oups");
            Type baseT = ((LocalObj)((List)local2Obj.get(baselocal)).get(0)).t;
            if(baseT.toString().equals("java.lang.Object"))
            {
                ArrayType aTypeOtherThanObject = null;
                Iterator iterator10 = ((List)local2Obj.get(baselocal)).iterator();
                do
                {
                    if(!iterator10.hasNext())
                        break;
                    LocalObj lo = (LocalObj)iterator10.next();
                    if(lo.t instanceof ArrayType)
                        aTypeOtherThanObject = (ArrayType)lo.t;
                } while(true);
                if(aTypeOtherThanObject == null)
                    throw new RuntimeException((new StringBuilder()).append("did not found array type for base ").append(baselocal).append(" ").append(local2Obj.get(baselocal)).append(" \n ").append(b).toString());
                baseT = aTypeOtherThanObject;
            }
            ArrayType basetype = (ArrayType)baseT;
            Type t = basetype.getElementType();
            if(t instanceof UnknownType)
            {
                todoUnits.add(u);
            } else
            {
                v().setType(ar != l ? ass.getLeftOpBox() : ass.getRightOpBox(), t, true);
                todoUnits.remove(u);
            }
        }
        List vbList = b.getUseAndDefBoxes();
        List toRemove = new ArrayList();
        Iterator iterator1 = constraints.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Constraint c = (Constraint)iterator1.next();
            if(!vbList.contains(c.l) || !vbList.contains(c.r))
                toRemove.add(c);
        } while(true);
        Constraint c;
        for(iterator1 = toRemove.iterator(); iterator1.hasNext(); constraints.remove(c))
            c = (Constraint)iterator1.next();

        iterator1 = localObjList.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            LocalObj lo = (LocalObj)iterator1.next();
            if(vbList.contains(lo.vb))
            {
                Local l = lo.getLocal();
                Type t = lo.t;
                if(!localTemp.contains(l) || !lo.isUse)
                {
                    localTemp.add(l);
                    typed.put(lo.vb, t);
                }
            }
        } while(true);
        iterator1 = typed.keySet().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator1.next();
            if(vb.getValue() instanceof Local)
            {
                Local l = (Local)vb.getValue();
                localTyped.put(l, typed.get(vb));
            }
        } while(true);
        for(iterator1 = constraints.iterator(); iterator1.hasNext();)
        {
            Constraint c = (Constraint)iterator1.next();
            Iterator iterator6 = typed.keySet().iterator();
            ValueBox valuebox;
            while(iterator6.hasNext()) 
                valuebox = (ValueBox)iterator6.next();
        }

        Local local;
        for(iterator1 = localTyped.keySet().iterator(); iterator1.hasNext();)
            local = (Local)iterator1.next();

        boolean update;
label0:
        do
        {
            if(constraints.isEmpty())
                break;
            update = false;
            Iterator iterator5 = constraints.iterator();
            do
            {
                Constraint c;
                Value l;
                Value r;
                do
                {
                    do
                    {
                        do
                        {
                            if(!iterator5.hasNext())
                                continue label0;
                            c = (Constraint)iterator5.next();
                            l = c.l.getValue();
                            r = c.r.getValue();
                            if(!(l instanceof Local) || !(r instanceof Constant))
                                break;
                            Constant cst = (Constant)r;
                            if(localTyped.containsKey(l))
                            {
                                Type lt = (Type)localTyped.get(l);
                                Value newValue = null;
                                if((lt instanceof IntType) || (lt instanceof BooleanType) || (lt instanceof ShortType) || (lt instanceof CharType) || (lt instanceof ByteType))
                                {
                                    UntypedIntOrFloatConstant uf = (UntypedIntOrFloatConstant)cst;
                                    newValue = uf.toIntConstant();
                                } else
                                if(lt instanceof FloatType)
                                {
                                    UntypedIntOrFloatConstant uf = (UntypedIntOrFloatConstant)cst;
                                    newValue = uf.toFloatConstant();
                                } else
                                if(lt instanceof DoubleType)
                                {
                                    UntypedLongOrDoubleConstant ud = (UntypedLongOrDoubleConstant)cst;
                                    newValue = ud.toDoubleConstant();
                                } else
                                if(lt instanceof LongType)
                                {
                                    UntypedLongOrDoubleConstant ud = (UntypedLongOrDoubleConstant)cst;
                                    newValue = ud.toLongConstant();
                                } else
                                if((cst instanceof UntypedIntOrFloatConstant) && ((UntypedIntOrFloatConstant)cst).value == 0)
                                    newValue = NullConstant.v();
                                else
                                    throw new RuntimeException((new StringBuilder()).append("unknow type for constance: ").append(lt).toString());
                                c.r.setValue(newValue);
                                constraints.remove(c);
                                update = true;
                                continue label0;
                            }
                        } while(true);
                        if(!(l instanceof Local) || !(r instanceof Local))
                            break;
                        Local leftLocal = (Local)l;
                        Local rightLocal = (Local)r;
                        if(localTyped.containsKey(leftLocal))
                        {
                            Type leftLocalType = (Type)localTyped.get(leftLocal);
                            if(!localTyped.containsKey(rightLocal))
                            {
                                rightLocal.setType(leftLocalType);
                                setLocalTyped(rightLocal, leftLocalType);
                            }
                            constraints.remove(c);
                            update = true;
                            continue label0;
                        }
                        if(localTyped.containsKey(rightLocal))
                        {
                            Type rightLocalType = (Type)localTyped.get(rightLocal);
                            if(!localTyped.containsKey(leftLocal))
                            {
                                leftLocal.setType(rightLocalType);
                                setLocalTyped(leftLocal, rightLocalType);
                            }
                            constraints.remove(c);
                            update = true;
                            continue label0;
                        }
                    } while(true);
                    if(!(l instanceof ArrayRef) || !(r instanceof Local))
                        break;
                    Local rightLocal = (Local)r;
                    ArrayRef ar = (ArrayRef)l;
                    Local base = (Local)ar.getBase();
                    if(localTyped.containsKey(base))
                    {
                        Type t = (Type)localTyped.get(base);
                        Type elementType = null;
                        if(t instanceof ArrayType)
                        {
                            ArrayType at = (ArrayType)t;
                            elementType = at.getArrayElementType();
                            if(!localTyped.containsKey(rightLocal))
                            {
                                rightLocal.setType(elementType);
                                setLocalTyped(rightLocal, elementType);
                            }
                            constraints.remove(c);
                            update = true;
                            continue label0;
                        }
                    }
                } while(true);
                if((l instanceof Local) && (r instanceof ArrayRef))
                {
                    Local leftLocal = (Local)l;
                    ArrayRef ar = (ArrayRef)r;
                    Local base = (Local)ar.getBase();
                    if(localTyped.containsKey(base))
                    {
                        Type t = (Type)localTyped.get(base);
                        Type elementType = null;
                        if(t instanceof ArrayType)
                        {
                            ArrayType at = (ArrayType)t;
                            elementType = at.getArrayElementType();
                            if(!localTyped.containsKey(leftLocal))
                            {
                                leftLocal.setType(elementType);
                                setLocalTyped(leftLocal, elementType);
                            }
                            constraints.remove(c);
                            update = true;
                            continue label0;
                        }
                    }
                } else
                {
                    throw new RuntimeException((new StringBuilder()).append("error: do not handling this kind of constraint: ").append(c).toString());
                }
            } while(true);
        } while(update);
        update = b.getUnits().iterator();
        do
        {
            if(!update.hasNext())
                break;
            Unit u = (Unit)update.next();
            if(u instanceof AssignStmt)
            {
                AssignStmt ass = (AssignStmt)u;
                if((ass.getLeftOp() instanceof Local) && (ass.getRightOp() instanceof UntypedConstant))
                {
                    UntypedConstant uc = (UntypedConstant)ass.getRightOp();
                    ass.setRightOp(uc.defineType((Type)localTyped.get(ass.getLeftOp())));
                }
            }
        } while(true);
        update = constraints.iterator();
        do
        {
            if(!update.hasNext())
                break;
            Constraint c = (Constraint)update.next();
            Value l = c.l.getValue();
            Value r = c.r.getValue();
            if(!(l instanceof Local) || !(r instanceof Constant))
                continue;
            if(r instanceof UntypedIntOrFloatConstant)
            {
                UntypedIntOrFloatConstant cst = (UntypedIntOrFloatConstant)r;
                Value newValue = null;
                if(cst.value != 0)
                {
                    newValue = cst.toIntConstant();
                } else
                {
                    for(Iterator iterator7 = b.getUnits().iterator(); iterator7.hasNext();)
                    {
                        Unit u = (Unit)iterator7.next();
                        Iterator iterator8 = u.getUseBoxes().iterator();
                        while(iterator8.hasNext()) 
                        {
                            ValueBox vb1 = (ValueBox)iterator8.next();
                            Value v1 = vb1.getValue();
                            if(v1 == l)
                                if(u instanceof AssignStmt)
                                {
                                    AssignStmt a = (AssignStmt)u;
                                    Value right = a.getRightOp();
                                    if(right instanceof CastExpr)
                                        newValue = NullConstant.v();
                                    else
                                        newValue = cst.toIntConstant();
                                } else
                                if(u instanceof IfStmt)
                                    newValue = cst.toIntConstant();
                        }
                    }

                }
                if(newValue == null)
                    throw new RuntimeException((new StringBuilder()).append("error: no type found for local: ").append(l).toString());
                c.r.setValue(newValue);
                continue;
            }
            if(r instanceof UntypedLongOrDoubleConstant)
            {
                Value newValue = ((UntypedLongOrDoubleConstant)r).toLongConstant();
                c.r.setValue(newValue);
            }
        } while(true);
        Unit u;
        StmtSwitch sw;
        for(Iterator iterator2 = b.getUnits().iterator(); iterator2.hasNext(); u.apply(sw))
        {
            u = (Unit)iterator2.next();
            sw = new StmtSwitch() {

                public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
                {
                }

                public void caseInvokeStmt(InvokeStmt stmt)
                {
                    changeUntypedConstantsInInvoke(stmt.getInvokeExpr());
                }

                public void caseAssignStmt(AssignStmt stmt)
                {
                    if(stmt.getRightOp() instanceof NewArrayExpr)
                    {
                        NewArrayExpr nae = (NewArrayExpr)stmt.getRightOp();
                        if(nae.getSize() instanceof UntypedConstant)
                        {
                            UntypedIntOrFloatConstant uc = (UntypedIntOrFloatConstant)nae.getSize();
                            nae.setSize(uc.defineType(IntType.v()));
                        }
                    } else
                    if(stmt.getRightOp() instanceof UntypedConstant)
                    {
                        UntypedConstant uc = (UntypedConstant)stmt.getRightOp();
                        Value l = stmt.getLeftOp();
                        Type lType = null;
                        if(l instanceof ArrayRef)
                        {
                            ArrayRef ar = (ArrayRef)l;
                            Local baseLocal = (Local)ar.getBase();
                            ArrayType arrayType = (ArrayType)localTyped.get(baseLocal);
                            lType = arrayType.getElementType();
                        } else
                        {
                            lType = l.getType();
                        }
                        stmt.setRightOp(uc.defineType(lType));
                    } else
                    if(stmt.getRightOp() instanceof InvokeExpr)
                        changeUntypedConstantsInInvoke((InvokeExpr)stmt.getRightOp());
                    if(!stmt.containsArrayRef())
                        return;
                    ArrayRef ar = stmt.getArrayRef();
                    if(ar.getIndex() instanceof UntypedConstant)
                    {
                        UntypedIntOrFloatConstant uc = (UntypedIntOrFloatConstant)ar.getIndex();
                        ar.setIndex(uc.toIntConstant());
                    }
                    if((stmt.getLeftOp() instanceof ArrayRef) && (stmt.getRightOp() instanceof UntypedConstant))
                    {
                        UntypedConstant uc = (UntypedConstant)stmt.getRightOp();
                        Local baseLocal = (Local)stmt.getArrayRef().getBase();
                        ArrayType lType = (ArrayType)localTyped.get(baseLocal);
                        Type elemType = lType.getElementType();
                        stmt.setRightOp(uc.defineType(elemType));
                    }
                }

                public void caseIdentityStmt(IdentityStmt identitystmt)
                {
                }

                public void caseEnterMonitorStmt(EnterMonitorStmt entermonitorstmt)
                {
                }

                public void caseExitMonitorStmt(ExitMonitorStmt exitmonitorstmt)
                {
                }

                public void caseGotoStmt(GotoStmt gotostmt)
                {
                }

                public void caseIfStmt(IfStmt stmt)
                {
                    Value c = stmt.getCondition();
                    if(c instanceof BinopExpr)
                    {
                        BinopExpr be = (BinopExpr)c;
                        Value op1 = be.getOp1();
                        Value op2 = be.getOp2();
                        if((op1 instanceof UntypedConstant) || (op2 instanceof UntypedConstant))
                            if(op1 instanceof Local)
                            {
                                Type t = (Type)localTyped.get(op1);
                                UntypedConstant uc = (UntypedConstant)op2;
                                be.setOp2(uc.defineType(t));
                            } else
                            if(op2 instanceof Local)
                            {
                                Type t = (Type)localTyped.get(op2);
                                UntypedConstant uc = (UntypedConstant)op1;
                                be.setOp1(uc.defineType(t));
                            } else
                            if((op1 instanceof UntypedConstant) && (op2 instanceof UntypedConstant))
                            {
                                if((op1 instanceof UntypedIntOrFloatConstant) && (op2 instanceof UntypedIntOrFloatConstant))
                                {
                                    UntypedIntOrFloatConstant uc1 = (UntypedIntOrFloatConstant)op1;
                                    UntypedIntOrFloatConstant uc2 = (UntypedIntOrFloatConstant)op2;
                                    be.setOp1(uc1.toIntConstant());
                                    be.setOp2(uc2.toIntConstant());
                                } else
                                if((op1 instanceof UntypedLongOrDoubleConstant) && (op2 instanceof UntypedLongOrDoubleConstant))
                                {
                                    UntypedLongOrDoubleConstant uc1 = (UntypedLongOrDoubleConstant)op1;
                                    UntypedLongOrDoubleConstant uc2 = (UntypedLongOrDoubleConstant)op2;
                                    be.setOp1(uc1.toLongConstant());
                                    be.setOp2(uc2.toLongConstant());
                                } else
                                {
                                    throw new RuntimeException((new StringBuilder()).append("error: expected same type of untyped constants. Got ").append(stmt).toString());
                                }
                            } else
                            if((op1 instanceof UntypedConstant) || (op2 instanceof UntypedConstant))
                            {
                                if(op1 instanceof UntypedConstant)
                                {
                                    UntypedConstant uc = (UntypedConstant)op1;
                                    be.setOp1(uc.defineType(op2.getType()));
                                } else
                                if(op2 instanceof UntypedConstant)
                                {
                                    UntypedConstant uc = (UntypedConstant)op2;
                                    be.setOp2(uc.defineType(op1.getType()));
                                }
                            } else
                            {
                                throw new RuntimeException((new StringBuilder()).append("error: expected local/untyped untyped/local or untyped/untyped. Got ").append(stmt).toString());
                            }
                    } else
                    if(!(c instanceof UnopExpr))
                        throw new RuntimeException((new StringBuilder()).append("error: expected binop or unop. Got ").append(stmt).toString());
                }

                public void caseLookupSwitchStmt(LookupSwitchStmt lookupswitchstmt)
                {
                }

                public void caseNopStmt(NopStmt nopstmt)
                {
                }

                public void caseRetStmt(RetStmt retstmt)
                {
                }

                public void caseReturnStmt(ReturnStmt stmt)
                {
                    if(stmt.getOp() instanceof UntypedConstant)
                    {
                        UntypedConstant uc = (UntypedConstant)stmt.getOp();
                        Type type = b.getMethod().getReturnType();
                        stmt.setOp(uc.defineType(type));
                    }
                }

                public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
                {
                }

                public void caseTableSwitchStmt(TableSwitchStmt tableswitchstmt)
                {
                }

                public void caseThrowStmt(ThrowStmt throwstmt)
                {
                }

                public void defaultCase(Object obj1)
                {
                }

                final Body val$b;
                final DalvikTyper this$0;

            
            {
                this.this$0 = DalvikTyper.this;
                b = body;
                super();
            }
            }
;
        }

        return;
    }

    private void changeUntypedConstantsInInvoke(InvokeExpr invokeExpr)
    {
        for(int i = 0; i < invokeExpr.getArgCount(); i++)
        {
            Value v = invokeExpr.getArg(i);
            if(v instanceof UntypedConstant)
            {
                Type t = invokeExpr.getMethodRef().parameterType(i);
                UntypedConstant uc = (UntypedConstant)v;
                invokeExpr.setArg(i, uc.defineType(t));
            }
        }

    }

    protected void checkExpr(Value v, Type t)
    {
        Iterator iterator = v.getUseBoxes().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            ValueBox vb = (ValueBox)iterator.next();
            Value value = vb.getValue();
            if(value instanceof Local)
            {
                if(((v instanceof ShrExpr) || (v instanceof ShlExpr) || (v instanceof UshrExpr)) && ((BinopExpr)v).getOp2() == value)
                    v().setType(vb, IntType.v(), true);
                else
                    v().setType(vb, t, true);
            } else
            if(value instanceof UntypedConstant)
            {
                UntypedConstant uc = (UntypedConstant)value;
                if(((v instanceof ShrExpr) || (v instanceof ShlExpr) || (v instanceof UshrExpr)) && ((BinopExpr)v).getOp2() == value)
                {
                    UntypedIntOrFloatConstant ui = (UntypedIntOrFloatConstant)uc;
                    vb.setValue(ui.toIntConstant());
                } else
                {
                    vb.setValue(uc.defineType(t));
                }
            }
        } while(true);
    }

    protected void setInvokeType(InvokeExpr invokeExpr)
    {
        for(int i = 0; i < invokeExpr.getArgCount(); i++)
        {
            Value v = invokeExpr.getArg(i);
            if(v instanceof Local)
            {
                Type t = invokeExpr.getMethodRef().parameterType(i);
                v().setType(invokeExpr.getArgBox(i), t, true);
            }
        }

        DynamicInvokeExpr dynamicinvokeexpr;
        if(!(invokeExpr instanceof StaticInvokeExpr))
            if(invokeExpr instanceof InstanceInvokeExpr)
            {
                InstanceInvokeExpr iie = (InstanceInvokeExpr)invokeExpr;
                v().setType(iie.getBaseBox(), RefType.v("java.lang.Object"), true);
            } else
            if(invokeExpr instanceof DynamicInvokeExpr)
                dynamicinvokeexpr = (DynamicInvokeExpr)invokeExpr;
            else
                throw new RuntimeException((new StringBuilder()).append("error: unhandled invoke expression: ").append(invokeExpr).append(" ").append(invokeExpr.getClass()).toString());
    }

    private void setLocalTyped(Local l, Type t)
    {
        localTyped.put(l, t);
    }

    public void typeUntypedConstrantInDiv(final Body b)
    {
        Unit u;
        StmtSwitch sw;
        for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext(); u.apply(sw))
        {
            u = (Unit)iterator.next();
            sw = new StmtSwitch() {

                public void caseBreakpointStmt(BreakpointStmt breakpointstmt)
                {
                }

                public void caseInvokeStmt(InvokeStmt stmt)
                {
                    changeUntypedConstantsInInvoke(stmt.getInvokeExpr());
                }

                public void caseAssignStmt(AssignStmt stmt)
                {
label0:
                    {
                        if(stmt.getRightOp() instanceof NewArrayExpr)
                        {
                            NewArrayExpr nae = (NewArrayExpr)stmt.getRightOp();
                            if(nae.getSize() instanceof UntypedConstant)
                            {
                                UntypedIntOrFloatConstant uc = (UntypedIntOrFloatConstant)nae.getSize();
                                nae.setSize(uc.defineType(IntType.v()));
                            }
                        } else
                        if(stmt.getRightOp() instanceof InvokeExpr)
                            changeUntypedConstantsInInvoke((InvokeExpr)stmt.getRightOp());
                        else
                        if(stmt.getRightOp() instanceof CastExpr)
                        {
                            CastExpr ce = (CastExpr)stmt.getRightOp();
                            if(ce.getOp() instanceof UntypedConstant)
                            {
                                UntypedConstant uc = (UntypedConstant)ce.getOp();
                                for(Iterator iterator2 = stmt.getTags().iterator(); iterator2.hasNext();)
                                {
                                    Tag t = (Tag)iterator2.next();
                                    if(t instanceof IntOpTag)
                                    {
                                        ce.setOp(uc.defineType(IntType.v()));
                                        return;
                                    }
                                    if(t instanceof FloatOpTag)
                                    {
                                        ce.setOp(uc.defineType(FloatType.v()));
                                        return;
                                    }
                                    if(t instanceof DoubleOpTag)
                                    {
                                        ce.setOp(uc.defineType(DoubleType.v()));
                                        return;
                                    }
                                    if(t instanceof LongOpTag)
                                    {
                                        ce.setOp(uc.defineType(LongType.v()));
                                        return;
                                    }
                                }

                                ce.setOp(uc.defineType(RefType.v("java.lang.Object")));
                            }
                        }
                        if(stmt.containsArrayRef())
                        {
                            ArrayRef ar = stmt.getArrayRef();
                            if(ar.getIndex() instanceof UntypedConstant)
                            {
                                UntypedIntOrFloatConstant uc = (UntypedIntOrFloatConstant)ar.getIndex();
                                ar.setIndex(uc.toIntConstant());
                            }
                        }
                        Value r = stmt.getRightOp();
                        if(!(r instanceof DivExpr) && !(r instanceof RemExpr))
                            break label0;
                        Iterator iterator1 = stmt.getTags().iterator();
                        Tag t;
                        do
                        {
                            if(!iterator1.hasNext())
                                break label0;
                            t = (Tag)iterator1.next();
                            if(t instanceof IntOpTag)
                            {
                                checkExpr(r, IntType.v());
                                return;
                            }
                            if(t instanceof FloatOpTag)
                            {
                                checkExpr(r, FloatType.v());
                                return;
                            }
                            if(t instanceof DoubleOpTag)
                            {
                                checkExpr(r, DoubleType.v());
                                return;
                            }
                        } while(!(t instanceof LongOpTag));
                        checkExpr(r, LongType.v());
                        return;
                    }
                }

                public void caseIdentityStmt(IdentityStmt identitystmt)
                {
                }

                public void caseEnterMonitorStmt(EnterMonitorStmt entermonitorstmt)
                {
                }

                public void caseExitMonitorStmt(ExitMonitorStmt exitmonitorstmt)
                {
                }

                public void caseGotoStmt(GotoStmt gotostmt)
                {
                }

                public void caseIfStmt(IfStmt ifstmt)
                {
                }

                public void caseLookupSwitchStmt(LookupSwitchStmt lookupswitchstmt)
                {
                }

                public void caseNopStmt(NopStmt nopstmt)
                {
                }

                public void caseRetStmt(RetStmt retstmt)
                {
                }

                public void caseReturnStmt(ReturnStmt stmt)
                {
                    if(stmt.getOp() instanceof UntypedConstant)
                    {
                        UntypedConstant uc = (UntypedConstant)stmt.getOp();
                        Type type = b.getMethod().getReturnType();
                        stmt.setOp(uc.defineType(type));
                    }
                }

                public void caseReturnVoidStmt(ReturnVoidStmt returnvoidstmt)
                {
                }

                public void caseTableSwitchStmt(TableSwitchStmt tableswitchstmt)
                {
                }

                public void caseThrowStmt(ThrowStmt stmt)
                {
                    if(stmt.getOp() instanceof UntypedConstant)
                    {
                        UntypedConstant uc = (UntypedConstant)stmt.getOp();
                        stmt.setOp(uc.defineType(RefType.v("java.lang.Object")));
                    }
                }

                public void defaultCase(Object obj1)
                {
                }

                final Body val$b;
                final DalvikTyper this$0;

            
            {
                this.this$0 = DalvikTyper.this;
                b = body;
                super();
            }
            }
;
        }

    }

    private static DalvikTyper dt = null;
    private Set constraints;
    private Map typed;
    private Map localTyped;
    private Set localTemp;
    private List localObjList;
    private Map local2Obj;



}
