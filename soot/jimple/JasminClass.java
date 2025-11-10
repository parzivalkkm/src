// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JasminClass.java

package soot.jimple;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.grimp.AbstractGrimpValueSwitch;
import soot.grimp.NewInvokeExpr;
import soot.jimple.internal.StmtBox;
import soot.options.Options;
import soot.tagkit.LineNumberTag;
import soot.toolkits.graph.ExceptionalUnitGraph;
import soot.toolkits.scalar.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple:
//            StmtBody, IdentityStmt, IdentityRef, ThisRef, 
//            ParameterRef, GroupIntPair, Stmt, AssignStmt, 
//            AddExpr, SubExpr, BinopExpr, IntConstant, 
//            NullConstant, EqExpr, NeExpr, IfStmt, 
//            DoubleConstant, FloatConstant, AndExpr, ArrayRef, 
//            CastExpr, CmpExpr, CmpgExpr, CmplExpr, 
//            DivExpr, InstanceFieldRef, InstanceOfExpr, InterfaceInvokeExpr, 
//            LengthExpr, LongConstant, MulExpr, LtExpr, 
//            LeExpr, GtExpr, GeExpr, NegExpr, 
//            NewArrayExpr, NewMultiArrayExpr, NewExpr, OrExpr, 
//            RemExpr, ShlExpr, ShrExpr, SpecialInvokeExpr, 
//            StaticInvokeExpr, StaticFieldRef, StringConstant, ClassConstant, 
//            UshrExpr, VirtualInvokeExpr, XorExpr, AbstractStmtSwitch, 
//            CaughtExceptionRef, InvokeStmt, InvokeExpr, EnterMonitorStmt, 
//            ExitMonitorStmt, GotoStmt, LookupSwitchStmt, RetStmt, 
//            ReturnStmt, TableSwitchStmt, ThrowStmt, BreakpointStmt, 
//            NopStmt, ReturnVoidStmt, AbstractJimpleValueSwitch

public class JasminClass extends AbstractJasminClass
{

    void emit(String s, int stackChange)
    {
        modifyStackHeight(stackChange);
        okayEmit(s);
    }

    void modifyStackHeight(int stackChange)
    {
        if(currentStackHeight > maxStackHeight)
            maxStackHeight = currentStackHeight;
        currentStackHeight += stackChange;
        if(currentStackHeight < 0)
            throw new RuntimeException("Stack height is negative!");
        if(currentStackHeight > maxStackHeight)
            maxStackHeight = currentStackHeight;
    }

    public JasminClass(SootClass sootClass)
    {
        super(sootClass);
    }

    protected void assignColorsToLocals(Body body)
    {
        super.assignColorsToLocals(body);
        FastColorer.assignColorsToLocals(body, localToGroup, localToColor, groupToColorCount);
        if(Options.v().time())
            Timers.v().packTimer.end();
    }

    protected void emitMethodBody(SootMethod method)
    {
        if(Options.v().time())
            Timers.v().buildJasminTimer.end();
        Body activeBody = method.getActiveBody();
        if(!(activeBody instanceof StmtBody))
            throw new RuntimeException((new StringBuilder()).append("method: ").append(method.getName()).append(" has an invalid active body!").toString());
        StmtBody body = (StmtBody)activeBody;
        body.validate();
        if(Options.v().time())
            Timers.v().buildJasminTimer.start();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Performing peephole optimizations...").toString());
        subroutineToReturnAddressSlot = new HashMap(10, 0.7F);
        Chain units = body.getUnits();
        unitToLabel = new HashMap(units.size() * 2 + 1, 0.7F);
        labelCount = 0;
        Iterator iterator = body.getUnitBoxes(true).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            UnitBox ubox = (UnitBox)iterator.next();
            StmtBox box = (StmtBox)ubox;
            if(!unitToLabel.containsKey(box.getUnit()))
                unitToLabel.put(box.getUnit(), (new StringBuilder()).append("label").append(labelCount++).toString());
        } while(true);
        iterator = body.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            if(trap.getBeginUnit() != trap.getEndUnit())
                emit((new StringBuilder()).append(".catch ").append(slashify(trap.getException().getName())).append(" from ").append((String)unitToLabel.get(trap.getBeginUnit())).append(" to ").append((String)unitToLabel.get(trap.getEndUnit())).append(" using ").append((String)unitToLabel.get(trap.getHandlerUnit())).toString());
        } while(true);
        int stackLimitIndex = -1;
        int localCount = 0;
        int paramSlots[] = new int[method.getParameterCount()];
        int thisSlot = 0;
        Set assignedLocals = new HashSet();
        Map groupColorPairToSlot = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
        localToSlot = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
        assignColorsToLocals(body);
        if(!method.isStatic())
        {
            thisSlot = 0;
            localCount++;
        }
        List paramTypes = method.getParameterTypes();
        for(int i = 0; i < paramTypes.size(); i++)
        {
            paramSlots[i] = localCount;
            localCount += sizeOfType((Type)paramTypes.get(i));
        }

        paramTypes = units.iterator();
        do
        {
            if(!paramTypes.hasNext())
                break;
            Unit u = (Unit)paramTypes.next();
            if(!(u instanceof IdentityStmt))
                continue;
            IdentityStmt is = (IdentityStmt)u;
            Value leftOp = is.getLeftOp();
            if(!(leftOp instanceof Local))
                continue;
            int slot = 0;
            IdentityRef identity = (IdentityRef)is.getRightOp();
            if(identity instanceof ThisRef)
            {
                if(method.isStatic())
                    throw new RuntimeException("Attempting to use 'this' in static method");
                slot = thisSlot;
            } else
            {
                if(!(identity instanceof ParameterRef))
                    continue;
                slot = paramSlots[((ParameterRef)identity).getIndex()];
            }
            Local l = (Local)leftOp;
            groupColorPairToSlot.put(new GroupIntPair(localToGroup.get(l), ((Integer)localToColor.get(l)).intValue()), Integer.valueOf(slot));
            localToSlot.put(l, Integer.valueOf(slot));
            assignedLocals.add(l);
        } while(true);
        paramTypes = body.getLocals().iterator();
        do
        {
            if(!paramTypes.hasNext())
                break;
            Local local = (Local)paramTypes.next();
            if(!assignedLocals.contains(local))
            {
                GroupIntPair pair = new GroupIntPair(localToGroup.get(local), ((Integer)localToColor.get(local)).intValue());
                int slot;
                if(groupColorPairToSlot.containsKey(pair))
                {
                    slot = ((Integer)groupColorPairToSlot.get(pair)).intValue();
                } else
                {
                    slot = localCount;
                    localCount += sizeOfType(local.getType());
                    groupColorPairToSlot.put(pair, Integer.valueOf(slot));
                }
                localToSlot.put(local, Integer.valueOf(slot));
                assignedLocals.add(local);
            }
        } while(true);
        int modifiers = method.getModifiers();
        if(!Modifier.isNative(modifiers) && !Modifier.isAbstract(modifiers))
        {
            emit("    .limit stack ?");
            stackLimitIndex = code.size() - 1;
            emit((new StringBuilder()).append("    .limit locals ").append(localCount).toString());
        }
        ExceptionalUnitGraph stmtGraph = null;
        LocalDefs ld = null;
        LocalUses lu = null;
        boolean enablePeephole = false;
        isEmittingMethodCode = true;
        maxStackHeight = 0;
        isNextGotoAJsr = false;
        for(Iterator codeIt = units.iterator(); codeIt.hasNext();)
        {
            Stmt s = (Stmt)codeIt.next();
            if(unitToLabel.containsKey(s))
                emit((new StringBuilder()).append((String)unitToLabel.get(s)).append(":").toString());
            if(subroutineToReturnAddressSlot.containsKey(s))
            {
                AssignStmt assignStmt = (AssignStmt)s;
                modifyStackHeight(1);
                int slot = ((Integer)localToSlot.get(assignStmt.getLeftOp())).intValue();
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("astore_").append(slot).toString(), -1);
                else
                    emit((new StringBuilder()).append("astore ").append(slot).toString(), -1);
            }
            currentStackHeight = 0;
            emitStmt(s);
            if(currentStackHeight != 0)
                throw new RuntimeException((new StringBuilder()).append("Stack has height ").append(currentStackHeight).append(" after execution of stmt: ").append(s).toString());
        }

        isEmittingMethodCode = false;
        int modifiers = method.getModifiers();
        if(!Modifier.isNative(modifiers) && !Modifier.isAbstract(modifiers))
            code.set(stackLimitIndex, (new StringBuilder()).append("    .limit stack ").append(maxStackHeight).toString());
    }

    void emitAssignStmt(AssignStmt stmt)
    {
        Value lvalue = stmt.getLeftOp();
        final Value rvalue = stmt.getRightOp();
        if((lvalue instanceof Local) && ((rvalue instanceof AddExpr) || (rvalue instanceof SubExpr)))
        {
            Local l = (Local)lvalue;
            BinopExpr expr = (BinopExpr)rvalue;
            Value op1 = expr.getOp1();
            Value op2 = expr.getOp2();
            if(lvalue == plusPlusHolder)
            {
                emitValue(lvalue);
                plusPlusHolder = null;
                plusPlusState = 0;
            }
            if(IntType.v().equals(l.getType()))
            {
                boolean isValidCase = false;
                int x = 0;
                if(op1 == l && (op2 instanceof IntConstant))
                {
                    x = ((IntConstant)op2).value;
                    isValidCase = true;
                } else
                if((expr instanceof AddExpr) && op2 == l && (op1 instanceof IntConstant))
                {
                    x = ((IntConstant)op1).value;
                    isValidCase = true;
                }
                if(isValidCase && x >= -32768 && x <= 32767)
                {
                    emit((new StringBuilder()).append("iinc ").append(localToSlot.get(l)).append(" ").append((expr instanceof AddExpr) ? x : -x).toString(), 0);
                    return;
                }
            }
        }
        lvalue.apply(new AbstractJimpleValueSwitch() {

            public void caseArrayRef(ArrayRef v)
            {
                emitValue(v.getBase());
                emitValue(v.getIndex());
                emitValue(rvalue);
                v.getType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        emit("aastore", -3);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dastore", -4);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fastore", -3);
                    }

                    public void caseIntType(IntType t)
                    {
                        emit("iastore", -3);
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lastore", -4);
                    }

                    public void caseRefType(RefType t)
                    {
                        emit("aastore", -3);
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit("bastore", -3);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit("bastore", -3);
                    }

                    public void caseCharType(CharType t)
                    {
                        emit("castore", -3);
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit("sastore", -3);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Invalid type: ").append(t).toString());
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseInstanceFieldRef(InstanceFieldRef v)
            {
                emitValue(v.getBase());
                emitValue(rvalue);
                emit((new StringBuilder()).append("putfield ").append(AbstractJasminClass.slashify(v.getFieldRef().declaringClass().getName())).append('/').append(v.getFieldRef().name()).append(' ').append(AbstractJasminClass.jasminDescriptorOf(v.getFieldRef().type())).toString(), -1 + -AbstractJasminClass.sizeOfType(v.getFieldRef().type()));
            }

            public void caseLocal(Local v)
            {
                final int slot = ((Integer)getType.get(v)).intValue();
                v.getType().apply(new TypeSwitch() {

                    private void handleIntegerType(IntegerType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("istore_").append(slot).toString(), -1);
                        else
                            emit((new StringBuilder()).append("istore ").append(slot).toString(), -1);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntegerType(t);
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntegerType(t);
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntegerType(t);
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntegerType(t);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntegerType(t);
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString(), -1);
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString(), -1);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("dstore_").append(slot).toString(), -2);
                        else
                            emit((new StringBuilder()).append("dstore ").append(slot).toString(), -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("fstore_").append(slot).toString(), -1);
                        else
                            emit((new StringBuilder()).append("fstore ").append(slot).toString(), -1);
                    }

                    public void caseLongType(LongType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("lstore_").append(slot).toString(), -2);
                        else
                            emit((new StringBuilder()).append("lstore ").append(slot).toString(), -2);
                    }

                    public void caseRefType(RefType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString(), -1);
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString(), -1);
                    }

                    public void caseStmtAddressType(StmtAddressType t)
                    {
                        true.append = t;
                        slot._22_istore__22_ = t;
                    }

                    public void caseNullType(NullType t)
                    {
                        emitValue(rvalue);
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString(), -1);
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString(), -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Invalid local type: ").append(t).toString());
                    }

                    final int val$slot;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        slot = i;
                        super();
                    }
                }
);
            }

            public void caseStaticFieldRef(StaticFieldRef v)
            {
                SootFieldRef field = v.getFieldRef();
                emitValue(rvalue);
                emit((new StringBuilder()).append("putstatic ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append('/').append(field.name()).append(' ').append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString(), -AbstractJasminClass.sizeOfType(v.getFieldRef().type()));
            }

            final Value val$rvalue;
            final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                rvalue = value;
                super();
            }
        }
);
    }

    void emitIfStmt(IfStmt stmt)
    {
        Value cond = stmt.getCondition();
        final Value op1 = ((BinopExpr)cond).getOp1();
        Value op2 = ((BinopExpr)cond).getOp2();
        final String label = (String)unitToLabel.get(stmt.getTarget());
        if((op2 instanceof NullConstant) || (op1 instanceof NullConstant))
        {
            if(op2 instanceof NullConstant)
                emitValue(op1);
            else
                emitValue(op2);
            if(cond instanceof EqExpr)
                emit((new StringBuilder()).append("ifnull ").append(label).toString(), -1);
            else
            if(cond instanceof NeExpr)
                emit((new StringBuilder()).append("ifnonnull ").append(label).toString(), -1);
            else
                throw new RuntimeException("invalid condition");
            return;
        }
        if((op2 instanceof IntConstant) && ((IntConstant)op2).value == 0)
        {
            emitValue(op1);
            cond.apply(new AbstractJimpleValueSwitch() {

                public void caseEqExpr(EqExpr expr)
                {
                    emit((new StringBuilder()).append("ifeq ").append(label).toString(), -1);
                }

                public void caseNeExpr(NeExpr expr)
                {
                    emit((new StringBuilder()).append("ifne ").append(label).toString(), -1);
                }

                public void caseLtExpr(LtExpr expr)
                {
                    emit((new StringBuilder()).append("iflt ").append(label).toString(), -1);
                }

                public void caseLeExpr(LeExpr expr)
                {
                    emit((new StringBuilder()).append("ifle ").append(label).toString(), -1);
                }

                public void caseGtExpr(GtExpr expr)
                {
                    emit((new StringBuilder()).append("ifgt ").append(label).toString(), -1);
                }

                public void caseGeExpr(GeExpr expr)
                {
                    emit((new StringBuilder()).append("ifge ").append(label).toString(), -1);
                }

                final String val$label;
                final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                label = s;
                super();
            }
            }
);
            return;
        }
        if((op1 instanceof IntConstant) && ((IntConstant)op1).value == 0)
        {
            emitValue(op2);
            cond.apply(new AbstractJimpleValueSwitch() {

                public void caseEqExpr(EqExpr expr)
                {
                    emit((new StringBuilder()).append("ifeq ").append(label).toString(), -1);
                }

                public void caseNeExpr(NeExpr expr)
                {
                    emit((new StringBuilder()).append("ifne ").append(label).toString(), -1);
                }

                public void caseLtExpr(LtExpr expr)
                {
                    emit((new StringBuilder()).append("ifgt ").append(label).toString(), -1);
                }

                public void caseLeExpr(LeExpr expr)
                {
                    emit((new StringBuilder()).append("ifge ").append(label).toString(), -1);
                }

                public void caseGtExpr(GtExpr expr)
                {
                    emit((new StringBuilder()).append("iflt ").append(label).toString(), -1);
                }

                public void caseGeExpr(GeExpr expr)
                {
                    emit((new StringBuilder()).append("ifle ").append(label).toString(), -1);
                }

                final String val$label;
                final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                label = s;
                super();
            }
            }
);
            return;
        } else
        {
            emitValue(op1);
            emitValue(op2);
            cond.apply(new AbstractJimpleValueSwitch() {

                public void caseEqExpr(EqExpr expr)
                {
                    op1.getType().apply(new TypeSwitch() {

                        public void caseIntType(IntType t)
                        {
                            emit((new StringBuilder()).append("if_icmpeq ").append(label).toString(), -2);
                        }

                        public void caseBooleanType(BooleanType t)
                        {
                            emit((new StringBuilder()).append("if_icmpeq ").append(label).toString(), -2);
                        }

                        public void caseShortType(ShortType t)
                        {
                            emit((new StringBuilder()).append("if_icmpeq ").append(label).toString(), -2);
                        }

                        public void caseCharType(CharType t)
                        {
                            emit((new StringBuilder()).append("if_icmpeq ").append(label).toString(), -2);
                        }

                        public void caseByteType(ByteType t)
                        {
                            emit((new StringBuilder()).append("if_icmpeq ").append(label).toString(), -2);
                        }

                        public void caseDoubleType(DoubleType t)
                        {
                            emit("dcmpg", -3);
                            emit((new StringBuilder()).append("ifeq ").append(label).toString(), -1);
                        }

                        public void caseLongType(LongType t)
                        {
                            emit("lcmp", -3);
                            emit((new StringBuilder()).append("ifeq ").append(label).toString(), -1);
                        }

                        public void caseFloatType(FloatType t)
                        {
                            emit("fcmpg", -1);
                            emit((new StringBuilder()).append("ifeq ").append(label).toString(), -1);
                        }

                        public void caseArrayType(ArrayType t)
                        {
                            emit((new StringBuilder()).append("if_acmpeq ").append(label).toString(), -2);
                        }

                        public void caseRefType(RefType t)
                        {
                            emit((new StringBuilder()).append("if_acmpeq ").append(label).toString(), -2);
                        }

                        public void caseNullType(NullType t)
                        {
                            emit((new StringBuilder()).append("if_acmpeq ").append(label).toString(), -2);
                        }

                        public void defaultCase(Type t)
                        {
                            throw new RuntimeException("invalid type");
                        }

                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                    }
);
                }

                public void caseNeExpr(NeExpr expr)
                {
                    op1.getType().apply(new TypeSwitch() {

                        public void caseIntType(IntType t)
                        {
                            emit((new StringBuilder()).append("if_icmpne ").append(label).toString(), -2);
                        }

                        public void caseBooleanType(BooleanType t)
                        {
                            emit((new StringBuilder()).append("if_icmpne ").append(label).toString(), -2);
                        }

                        public void caseShortType(ShortType t)
                        {
                            emit((new StringBuilder()).append("if_icmpne ").append(label).toString(), -2);
                        }

                        public void caseCharType(CharType t)
                        {
                            emit((new StringBuilder()).append("if_icmpne ").append(label).toString(), -2);
                        }

                        public void caseByteType(ByteType t)
                        {
                            emit((new StringBuilder()).append("if_icmpne ").append(label).toString(), -2);
                        }

                        public void caseDoubleType(DoubleType t)
                        {
                            emit("dcmpg", -3);
                            emit((new StringBuilder()).append("ifne ").append(label).toString(), -1);
                        }

                        public void caseLongType(LongType t)
                        {
                            emit("lcmp", -3);
                            emit((new StringBuilder()).append("ifne ").append(label).toString(), -1);
                        }

                        public void caseFloatType(FloatType t)
                        {
                            emit("fcmpg", -1);
                            emit((new StringBuilder()).append("ifne ").append(label).toString(), -1);
                        }

                        public void caseArrayType(ArrayType t)
                        {
                            emit((new StringBuilder()).append("if_acmpne ").append(label).toString(), -2);
                        }

                        public void caseRefType(RefType t)
                        {
                            emit((new StringBuilder()).append("if_acmpne ").append(label).toString(), -2);
                        }

                        public void caseNullType(NullType t)
                        {
                            emit((new StringBuilder()).append("if_acmpne ").append(label).toString(), -2);
                        }

                        public void defaultCase(Type t)
                        {
                            throw new RuntimeException((new StringBuilder()).append("invalid type for NeExpr: ").append(t).toString());
                        }

                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                    }
);
                }

                public void caseLtExpr(LtExpr expr)
                {
                    op1.getType().apply(new TypeSwitch() {

                        public void caseIntType(IntType t)
                        {
                            emit((new StringBuilder()).append("if_icmplt ").append(label).toString(), -2);
                        }

                        public void caseBooleanType(BooleanType t)
                        {
                            emit((new StringBuilder()).append("if_icmplt ").append(label).toString(), -2);
                        }

                        public void caseShortType(ShortType t)
                        {
                            emit((new StringBuilder()).append("if_icmplt ").append(label).toString(), -2);
                        }

                        public void caseCharType(CharType t)
                        {
                            emit((new StringBuilder()).append("if_icmplt ").append(label).toString(), -2);
                        }

                        public void caseByteType(ByteType t)
                        {
                            emit((new StringBuilder()).append("if_icmplt ").append(label).toString(), -2);
                        }

                        public void caseDoubleType(DoubleType t)
                        {
                            emit("dcmpg", -3);
                            emit((new StringBuilder()).append("iflt ").append(label).toString(), -1);
                        }

                        public void caseLongType(LongType t)
                        {
                            emit("lcmp", -3);
                            emit((new StringBuilder()).append("iflt ").append(label).toString(), -1);
                        }

                        public void caseFloatType(FloatType t)
                        {
                            emit("fcmpg", -1);
                            emit((new StringBuilder()).append("iflt ").append(label).toString(), -1);
                        }

                        public void defaultCase(Type t)
                        {
                            throw new RuntimeException("invalid type");
                        }

                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                    }
);
                }

                public void caseLeExpr(LeExpr expr)
                {
                    op1.getType().apply(new TypeSwitch() {

                        public void caseIntType(IntType t)
                        {
                            emit((new StringBuilder()).append("if_icmple ").append(label).toString(), -2);
                        }

                        public void caseBooleanType(BooleanType t)
                        {
                            emit((new StringBuilder()).append("if_icmple ").append(label).toString(), -2);
                        }

                        public void caseShortType(ShortType t)
                        {
                            emit((new StringBuilder()).append("if_icmple ").append(label).toString(), -2);
                        }

                        public void caseCharType(CharType t)
                        {
                            emit((new StringBuilder()).append("if_icmple ").append(label).toString(), -2);
                        }

                        public void caseByteType(ByteType t)
                        {
                            emit((new StringBuilder()).append("if_icmple ").append(label).toString(), -2);
                        }

                        public void caseDoubleType(DoubleType t)
                        {
                            emit("dcmpg", -3);
                            emit((new StringBuilder()).append("ifle ").append(label).toString(), -1);
                        }

                        public void caseLongType(LongType t)
                        {
                            emit("lcmp", -3);
                            emit((new StringBuilder()).append("ifle ").append(label).toString(), -1);
                        }

                        public void caseFloatType(FloatType t)
                        {
                            emit("fcmpg", -1);
                            emit((new StringBuilder()).append("ifle ").append(label).toString(), -1);
                        }

                        public void defaultCase(Type t)
                        {
                            throw new RuntimeException("invalid type");
                        }

                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                    }
);
                }

                public void caseGtExpr(GtExpr expr)
                {
                    op1.getType().apply(new TypeSwitch() {

                        public void caseIntType(IntType t)
                        {
                            emit((new StringBuilder()).append("if_icmpgt ").append(label).toString(), -2);
                        }

                        public void caseBooleanType(BooleanType t)
                        {
                            emit((new StringBuilder()).append("if_icmpgt ").append(label).toString(), -2);
                        }

                        public void caseShortType(ShortType t)
                        {
                            emit((new StringBuilder()).append("if_icmpgt ").append(label).toString(), -2);
                        }

                        public void caseCharType(CharType t)
                        {
                            emit((new StringBuilder()).append("if_icmpgt ").append(label).toString(), -2);
                        }

                        public void caseByteType(ByteType t)
                        {
                            emit((new StringBuilder()).append("if_icmpgt ").append(label).toString(), -2);
                        }

                        public void caseDoubleType(DoubleType t)
                        {
                            emit("dcmpg", -3);
                            emit((new StringBuilder()).append("ifgt ").append(label).toString(), -1);
                        }

                        public void caseLongType(LongType t)
                        {
                            emit("lcmp", -3);
                            emit((new StringBuilder()).append("ifgt ").append(label).toString(), -1);
                        }

                        public void caseFloatType(FloatType t)
                        {
                            emit("fcmpg", -1);
                            emit((new StringBuilder()).append("ifgt ").append(label).toString(), -1);
                        }

                        public void defaultCase(Type t)
                        {
                            throw new RuntimeException("invalid type");
                        }

                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                    }
);
                }

                public void caseGeExpr(GeExpr expr)
                {
                    op1.getType().apply(new TypeSwitch() {

                        public void caseIntType(IntType t)
                        {
                            emit((new StringBuilder()).append("if_icmpge ").append(label).toString(), -2);
                        }

                        public void caseBooleanType(BooleanType t)
                        {
                            emit((new StringBuilder()).append("if_icmpge ").append(label).toString(), -2);
                        }

                        public void caseShortType(ShortType t)
                        {
                            emit((new StringBuilder()).append("if_icmpge ").append(label).toString(), -2);
                        }

                        public void caseCharType(CharType t)
                        {
                            emit((new StringBuilder()).append("if_icmpge ").append(label).toString(), -2);
                        }

                        public void caseByteType(ByteType t)
                        {
                            emit((new StringBuilder()).append("if_icmpge ").append(label).toString(), -2);
                        }

                        public void caseDoubleType(DoubleType t)
                        {
                            emit("dcmpg", -3);
                            emit((new StringBuilder()).append("ifge ").append(label).toString(), -1);
                        }

                        public void caseLongType(LongType t)
                        {
                            emit("lcmp", -3);
                            emit((new StringBuilder()).append("ifge ").append(label).toString(), -1);
                        }

                        public void caseFloatType(FloatType t)
                        {
                            emit("fcmpg", -1);
                            emit((new StringBuilder()).append("ifge ").append(label).toString(), -1);
                        }

                        public void defaultCase(Type t)
                        {
                            throw new RuntimeException("invalid type");
                        }

                        final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        super();
                    }
                    }
);
                }

                final Value val$op1;
                final String val$label;
                final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                op1 = value;
                label = s;
                super();
            }
            }
);
            return;
        }
    }

    void emitStmt(Stmt stmt)
    {
        LineNumberTag lnTag = (LineNumberTag)stmt.getTag("LineNumberTag");
        if(lnTag != null)
            emit((new StringBuilder()).append(".line ").append(lnTag.getLineNumber()).toString());
        stmt.apply(new AbstractStmtSwitch() {

            public void caseAssignStmt(AssignStmt s)
            {
                emitAssignStmt(s);
            }

            public void caseIdentityStmt(IdentityStmt s)
            {
                if(s.getRightOp() instanceof CaughtExceptionRef)
                {
                    Value leftOp = s.getLeftOp();
                    if(leftOp instanceof Local)
                    {
                        modifyStackHeight(1);
                        int slot = ((Integer).get((Local)leftOp)).intValue();
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString(), -1);
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString(), -1);
                    }
                }
            }

            public void caseBreakpointStmt(BreakpointStmt s)
            {
                emit("breakpoint", 0);
            }

            public void caseInvokeStmt(InvokeStmt s)
            {
                emitValue(s.getInvokeExpr());
                Type returnType = s.getInvokeExpr().getMethodRef().returnType();
                if(!VoidType.v().equals(returnType))
                    if(AbstractJasminClass.sizeOfType(returnType) == 1)
                        emit("pop", -1);
                    else
                        emit("pop2", -2);
            }

            public void caseEnterMonitorStmt(EnterMonitorStmt s)
            {
                emitValue(s.getOp());
                emit("monitorenter", -1);
            }

            public void caseExitMonitorStmt(ExitMonitorStmt s)
            {
                emitValue(s.getOp());
                emit("monitorexit", -1);
            }

            public void caseGotoStmt(GotoStmt s)
            {
                if(get)
                {
                    emit((new StringBuilder()).append("jsr ").append((String)getLeftOp.get(s.getTarget())).toString());
                    false.get = s;
                    modifyStackHeight.put(s.getTarget(), Integer.valueOf(access$300));
                } else
                {
                    emit((new StringBuilder()).append("goto ").append((String)getLeftOp.get(s.getTarget())).toString());
                }
            }

            public void caseIfStmt(IfStmt s)
            {
                emitIfStmt(s);
            }

            public void caseLookupSwitchStmt(LookupSwitchStmt s)
            {
                emitValue(s.getKey());
                emit("lookupswitch", -1);
                List targets = s.getTargets();
                List lookupValues = s.getLookupValues();
                for(int i = 0; i < lookupValues.size(); i++)
                    emit((new StringBuilder()).append("  ").append(lookupValues.get(i)).append(" : ").append((String)getLeftOp.get(targets.get(i))).toString());

                emit((new StringBuilder()).append("  default : ").append((String)getLeftOp.get(s.getDefaultTarget())).toString());
            }

            public void caseNopStmt(NopStmt s)
            {
                emit("nop", 0);
            }

            public void caseRetStmt(RetStmt s)
            {
                emit((new StringBuilder()).append("ret ").append(.get(s.getStmtAddress())).toString(), 0);
            }

            public void caseReturnStmt(ReturnStmt s)
            {
                Value returnValue = s.getOp();
                emitValue(returnValue);
                returnValue.getType().apply(new TypeSwitch() {

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("invalid return type ").append(t.toString()).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dreturn", -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("freturn", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        emit("ireturn", -1);
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit("ireturn", -1);
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit("ireturn", -1);
                    }

                    public void caseCharType(CharType t)
                    {
                        emit("ireturn", -1);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit("ireturn", -1);
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lreturn", -2);
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit("areturn", -1);
                    }

                    public void caseRefType(RefType t)
                    {
                        emit("areturn", -1);
                    }

                    public void caseNullType(NullType t)
                    {
                        emit("areturn", -1);
                    }

                    final _cls5 this$1;

                    
                    {
                        this.this$1 = _cls5.this;
                        super();
                    }
                }
);
            }

            public void caseReturnVoidStmt(ReturnVoidStmt s)
            {
                emit("return", 0);
            }

            public void caseTableSwitchStmt(TableSwitchStmt s)
            {
                emitValue(s.getKey());
                emit((new StringBuilder()).append("tableswitch ").append(s.getLowIndex()).append(" ; high = ").append(s.getHighIndex()).toString(), -1);
                Unit t;
                for(Iterator iterator = s.getTargets().iterator(); iterator.hasNext(); emit((new StringBuilder()).append("  ").append((String)getLeftOp.get(t)).toString()))
                    t = (Unit)iterator.next();

                emit((new StringBuilder()).append("default : ").append((String)getLeftOp.get(s.getDefaultTarget())).toString());
            }

            public void caseThrowStmt(ThrowStmt s)
            {
                emitValue(s.getOp());
                emit("athrow", -1);
            }

            final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                super();
            }
        }
);
    }

    void emitLocal(final Local v)
    {
        final int slot = ((Integer)localToSlot.get(v)).intValue();
        v.getType().apply(new TypeSwitch() {

            public void caseArrayType(ArrayType t)
            {
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("aload_").append(slot).toString(), 1);
                else
                    emit((new StringBuilder()).append("aload ").append(slot).toString(), 1);
            }

            public void defaultCase(Type t)
            {
                throw new RuntimeException((new StringBuilder()).append("invalid local type to load").append(t).toString());
            }

            public void caseDoubleType(DoubleType t)
            {
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("dload_").append(slot).toString(), 2);
                else
                    emit((new StringBuilder()).append("dload ").append(slot).toString(), 2);
            }

            public void caseFloatType(FloatType t)
            {
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("fload_").append(slot).toString(), 1);
                else
                    emit((new StringBuilder()).append("fload ").append(slot).toString(), 1);
            }

            public void caseBooleanType(BooleanType t)
            {
                handleIntegerType(t);
            }

            public void caseByteType(ByteType t)
            {
                handleIntegerType(t);
            }

            public void caseShortType(ShortType t)
            {
                handleIntegerType(t);
            }

            public void caseCharType(CharType t)
            {
                handleIntegerType(t);
            }

            public void caseIntType(IntType t)
            {
                handleIntegerType(t);
            }

            public void handleIntegerType(IntegerType t)
            {
                if(v.equals(plusPlusHolder))
                    switch(plusPlusState)
                    {
                    case 0: // '\0'
                    {
                        plusPlusState = 1;
                        emitStmt(plusPlusIncrementer);
                        int diff = (plusPlusHeight - JasminClass.this.TypeSwitch) + 1;
                        if(diff > 0)
                            JasminClass.this.v.set(plusPlusPlace, (new StringBuilder()).append("    dup_x").append(diff).toString());
                        plusPlusHolder = null;
                        return;
                    }

                    case 1: // '\001'
                    {
                        plusPlusHeight = JasminClass.this.TypeSwitch;
                        plusPlusHolder = null;
                        emitValue(plusPlusValue);
                        plusPlusPlace = JasminClass.this.v.size();
                        emit("dup", 1);
                        return;
                    }

                    case 10: // '\n'
                    {
                        plusPlusState = 11;
                        plusPlusHolder = (Local)plusPlusValue;
                        emitStmt(plusPlusIncrementer);
                        int diff = (plusPlusHeight - JasminClass.this.TypeSwitch) + 1;
                        if(diff > 0 && plusPlusState == 11)
                            JasminClass.this.v.set(plusPlusPlace, (new StringBuilder()).append("    dup_x").append(diff).toString());
                        plusPlusHolder = null;
                        return;
                    }

                    case 11: // '\013'
                    {
                        plusPlusHeight = JasminClass.this.TypeSwitch;
                        plusPlusHolder = null;
                        emitValue(plusPlusValue);
                        if(plusPlusState != 11)
                            emit("dup", 1);
                        plusPlusPlace = JasminClass.this.v.size();
                        return;
                    }
                    }
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("iload_").append(slot).toString(), 1);
                else
                    emit((new StringBuilder()).append("iload ").append(slot).toString(), 1);
            }

            public void caseLongType(LongType t)
            {
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("lload_").append(slot).toString(), 2);
                else
                    emit((new StringBuilder()).append("lload ").append(slot).toString(), 2);
            }

            public void caseRefType(RefType t)
            {
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("aload_").append(slot).toString(), 1);
                else
                    emit((new StringBuilder()).append("aload ").append(slot).toString(), 1);
            }

            public void caseNullType(NullType t)
            {
                if(slot >= 0 && slot <= 3)
                    emit((new StringBuilder()).append("aload_").append(slot).toString(), 1);
                else
                    emit((new StringBuilder()).append("aload ").append(slot).toString(), 1);
            }

            final int val$slot;
            final Local val$v;
            final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                slot = i;
                v = local;
                super();
            }
        }
);
    }

    void emitValue(Value value)
    {
        value.apply(new AbstractGrimpValueSwitch() {

            public void caseAddExpr(AddExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("iadd", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("ladd", -2);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dadd", -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fadd", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for add");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseAndExpr(AndExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("iand", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("land", -2);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for and");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseArrayRef(ArrayRef v)
            {
                emitValue(v.getBase());
                emitValue(v.getIndex());
                v.getType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType ty)
                    {
                        emit("aaload", -1);
                    }

                    public void caseBooleanType(BooleanType ty)
                    {
                        emit("baload", -1);
                    }

                    public void caseByteType(ByteType ty)
                    {
                        emit("baload", -1);
                    }

                    public void caseCharType(CharType ty)
                    {
                        emit("caload", -1);
                    }

                    public void defaultCase(Type ty)
                    {
                        throw new RuntimeException("invalid base type");
                    }

                    public void caseDoubleType(DoubleType ty)
                    {
                        emit("daload", 0);
                    }

                    public void caseFloatType(FloatType ty)
                    {
                        emit("faload", -1);
                    }

                    public void caseIntType(IntType ty)
                    {
                        emit("iaload", -1);
                    }

                    public void caseLongType(LongType ty)
                    {
                        emit("laload", 0);
                    }

                    public void caseNullType(NullType ty)
                    {
                        emit("aaload", -1);
                    }

                    public void caseRefType(RefType ty)
                    {
                        emit("aaload", -1);
                    }

                    public void caseShortType(ShortType ty)
                    {
                        emit("saload", -1);
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseCastExpr(final CastExpr v)
            {
                final Value op = v.getOp();
                emitValue(op);
                final Type toType = v.getCastType();
                if(toType instanceof RefType)
                    emit((new StringBuilder()).append("checkcast ").append(AbstractJasminClass.slashify(toType.toString())).toString(), 0);
                else
                if(toType instanceof ArrayType)
                    emit((new StringBuilder()).append("checkcast ").append(AbstractJasminClass.jasminDescriptorOf(toType)).toString(), 0);
                else
                    op.getType().apply(new TypeSwitch() {

                        public void defaultCase(Type ty)
                        {
                            throw new RuntimeException((new StringBuilder()).append("invalid fromType ").append(op.getType()).toString());
                        }

                        public void caseDoubleType(DoubleType ty)
                        {
                            if(IntType.v().equals(toType))
                                emit("d2i", -1);
                            else
                            if(LongType.v().equals(toType))
                                emit("d2l", 0);
                            else
                            if(FloatType.v().equals(toType))
                                emit("d2f", -1);
                            else
                                throw new RuntimeException((new StringBuilder()).append("invalid toType from double: ").append(toType).toString());
                        }

                        public void caseFloatType(FloatType ty)
                        {
                            if(IntType.v().equals(toType))
                                emit("f2i", 0);
                            else
                            if(LongType.v().equals(toType))
                                emit("f2l", 1);
                            else
                            if(DoubleType.v().equals(toType))
                                emit("f2d", 1);
                            else
                                throw new RuntimeException((new StringBuilder()).append("invalid toType from float: ").append(toType).toString());
                        }

                        public void caseIntType(IntType ty)
                        {
                            emitIntToTypeCast();
                        }

                        public void caseBooleanType(BooleanType ty)
                        {
                            emitIntToTypeCast();
                        }

                        public void caseByteType(ByteType ty)
                        {
                            emitIntToTypeCast();
                        }

                        public void caseCharType(CharType ty)
                        {
                            emitIntToTypeCast();
                        }

                        public void caseShortType(ShortType ty)
                        {
                            emitIntToTypeCast();
                        }

                        private void emitIntToTypeCast()
                        {
                            if(ByteType.v().equals(toType))
                                emit("i2b", 0);
                            else
                            if(CharType.v().equals(toType))
                                emit("i2c", 0);
                            else
                            if(ShortType.v().equals(toType))
                                emit("i2s", 0);
                            else
                            if(FloatType.v().equals(toType))
                                emit("i2f", 0);
                            else
                            if(LongType.v().equals(toType))
                                emit("i2l", 1);
                            else
                            if(DoubleType.v().equals(toType))
                                emit("i2d", 1);
                            else
                            if(!IntType.v().equals(toType) && !BooleanType.v().equals(toType))
                                throw new RuntimeException((new StringBuilder()).append("invalid toType from int: ").append(toType).append(" ").append(v.toString()).toString());
                        }

                        public void caseLongType(LongType ty)
                        {
                            if(IntType.v().equals(toType))
                                emit("l2i", -1);
                            else
                            if(FloatType.v().equals(toType))
                                emit("l2f", -1);
                            else
                            if(DoubleType.v().equals(toType))
                                emit("l2d", 0);
                            else
                            if(ByteType.v().equals(toType))
                            {
                                emit("l2i", -1);
                                emitIntToTypeCast();
                            } else
                            if(ShortType.v().equals(toType))
                            {
                                emit("l2i", -1);
                                emitIntToTypeCast();
                            } else
                            if(CharType.v().equals(toType))
                            {
                                emit("l2i", -1);
                                emitIntToTypeCast();
                            } else
                            if(BooleanType.v().equals(toType))
                            {
                                emit("l2i", -1);
                                emitIntToTypeCast();
                            } else
                            {
                                throw new RuntimeException((new StringBuilder()).append("invalid toType from long: ").append(toType).toString());
                            }
                        }

                        final Value val$op;
                        final Type val$toType;
                        final CastExpr val$v;
                        final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        op = value;
                        toType = type;
                        v = castexpr;
                        super();
                    }
                    }
);
            }

            public void caseCmpExpr(CmpExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                emit("lcmp", -3);
            }

            public void caseCmpgExpr(CmpgExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                if(FloatType.v().equals(v.getOp1().getType()))
                    emit("fcmpg", -1);
                else
                    emit("dcmpg", -3);
            }

            public void caseCmplExpr(CmplExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                if(FloatType.v().equals(v.getOp1().getType()))
                    emit("fcmpl", -1);
                else
                    emit("dcmpl", -3);
            }

            public void caseDivExpr(DivExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("idiv", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("ldiv", -2);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("ddiv", -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fdiv", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for div");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseDoubleConstant(DoubleConstant v)
            {
                double val = v.value;
                if(val == 0.0D && 1.0D / val > 0.0D)
                    emit("dconst_0", 2);
                else
                if(val == 1.0D)
                    emit("dconst_1", 2);
                else
                    emit((new StringBuilder()).append("ldc2_w ").append(doubleToString(v)).toString(), 2);
            }

            public void caseFloatConstant(FloatConstant v)
            {
                float val = v.value;
                if(val == 0.0F && 1.0F / val > 0.0F)
                    emit("fconst_0", 1);
                else
                if(val == 1.0F)
                    emit("fconst_1", 1);
                else
                if(val == 2.0F)
                    emit("fconst_2", 1);
                else
                    emit((new StringBuilder()).append("ldc ").append(floatToString(v)).toString(), 1);
            }

            public void caseInstanceFieldRef(InstanceFieldRef v)
            {
                emitValue(v.getBase());
                SootFieldRef field = v.getFieldRef();
                emit((new StringBuilder()).append("getfield ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append('/').append(field.name()).append(' ').append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString(), -1 + AbstractJasminClass.sizeOfType(field.type()));
            }

            public void caseInstanceOfExpr(InstanceOfExpr v)
            {
                emitValue(v.getOp());
                Type checkType = v.getCheckType();
                if(checkType instanceof RefType)
                    emit((new StringBuilder()).append("instanceof ").append(AbstractJasminClass.slashify(checkType.toString())).toString(), 0);
                else
                if(checkType instanceof ArrayType)
                    emit((new StringBuilder()).append("instanceof ").append(AbstractJasminClass.jasminDescriptorOf(checkType)).toString(), 0);
            }

            public void caseIntConstant(IntConstant v)
            {
                int val = v.value;
                if(val == -1)
                    emit("iconst_m1", 1);
                else
                if(val >= 0 && val <= 5)
                    emit((new StringBuilder()).append("iconst_").append(val).toString(), 1);
                else
                if(val >= -128 && val <= 127)
                    emit((new StringBuilder()).append("bipush ").append(val).toString(), 1);
                else
                if(val >= -32768 && val <= 32767)
                    emit((new StringBuilder()).append("sipush ").append(val).toString(), 1);
                else
                    emit((new StringBuilder()).append("ldc ").append(v.toString()).toString(), 1);
            }

            public void caseInterfaceInvokeExpr(InterfaceInvokeExpr v)
            {
                emitValue(v.getBase());
                SootMethodRef m = v.getMethodRef();
                for(int i = 0; i < m.parameterTypes().size(); i++)
                    emitValue(v.getArg(i));

                emit((new StringBuilder()).append("invokeinterface ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).append(" ").append(AbstractJasminClass.argCountOf(m) + 1).toString(), -(AbstractJasminClass.argCountOf(m) + 1) + AbstractJasminClass.sizeOfType(m.returnType()));
            }

            public void caseLengthExpr(LengthExpr v)
            {
                emitValue(v.getOp());
                emit("arraylength", 0);
            }

            public void caseLocal(Local v)
            {
                emitLocal(v);
            }

            public void caseLongConstant(LongConstant v)
            {
                long val = v.value;
                if(val == 0L)
                    emit("lconst_0", 2);
                else
                if(val == 1L)
                    emit("lconst_1", 2);
                else
                    emit((new StringBuilder()).append("ldc2_w ").append(v.toString()).toString(), 2);
            }

            public void caseMulExpr(MulExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("imul", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lmul", -2);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dmul", -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fmul", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for mul");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseLtExpr(LtExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getOp1().getType().apply(new TypeSwitch() {

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg", -3);
                        emitBooleanBranch("iflt");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg", -1);
                        emitBooleanBranch("iflt");
                    }

                    private void handleIntCase()
                    {
                        emit("if_icmplt", -2);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp", -3);
                        emitBooleanBranch("iflt");
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseLeExpr(LeExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getOp1().getType().apply(new TypeSwitch() {

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg", -3);
                        emitBooleanBranch("ifle");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg", -1);
                        emitBooleanBranch("ifle");
                    }

                    private void handleIntCase()
                    {
                        emit("if_icmple", -2);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp", -3);
                        emitBooleanBranch("ifle");
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseGtExpr(GtExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getOp1().getType().apply(new TypeSwitch() {

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg", -3);
                        emitBooleanBranch("ifgt");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg", -1);
                        emitBooleanBranch("ifgt");
                    }

                    private void handleIntCase()
                    {
                        emit("if_icmpgt", -2);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp", -3);
                        emitBooleanBranch("ifgt");
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseGeExpr(GeExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getOp1().getType().apply(new TypeSwitch() {

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg", -3);
                        emitBooleanBranch("ifge");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg", -1);
                        emitBooleanBranch("ifge");
                    }

                    private void handleIntCase()
                    {
                        emit("if_icmpge", -2);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp", -3);
                        emitBooleanBranch("ifge");
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseNeExpr(NeExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getOp1().getType().apply(new TypeSwitch() {

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg", -3);
                        emit("iconst_0", 1);
                        emitBooleanBranch("if_icmpne");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg", -1);
                        emit("iconst_0", 1);
                        emitBooleanBranch("if_icmpne");
                    }

                    private void handleIntCase()
                    {
                        emit("if_icmpne", -2);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp", -3);
                        emit("iconst_0", 1);
                        emitBooleanBranch("if_icmpne");
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emitBooleanBranch("if_acmpne");
                    }

                    public void caseRefType(RefType t)
                    {
                        emitBooleanBranch("if_acmpne");
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseEqExpr(EqExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getOp1().getType().apply(new TypeSwitch() {

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg", -3);
                        emit("iconst_0", 1);
                        emitBooleanBranch("if_icmpeq");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg", -3);
                        emit("iconst_0", 1);
                        emitBooleanBranch("if_icmpeq");
                    }

                    private void handleIntCase()
                    {
                        emit("if_icmpeq", -2);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp", -3);
                        emit("iconst_0", 1);
                        emitBooleanBranch("if_icmpeq");
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emitBooleanBranch("if_acmpeq");
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseNegExpr(final NegExpr v)
            {
                emitValue(v.getOp());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("ineg", 0);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lneg", 0);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dneg", 0);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fneg", 0);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Invalid argument type for neg: ").append(t).append(": ").append(v).toString());
                    }

                    final NegExpr val$v;
                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        v = negexpr;
                        super();
                    }
                }
);
            }

            public void caseNewArrayExpr(NewArrayExpr v)
            {
                emitValue(v.getSize());
                Type baseType = v.getBaseType();
                if(baseType instanceof RefType)
                    emit((new StringBuilder()).append("anewarray ").append(AbstractJasminClass.slashify(baseType.toString())).toString(), 0);
                else
                if(baseType instanceof ArrayType)
                    emit((new StringBuilder()).append("anewarray ").append(AbstractJasminClass.jasminDescriptorOf(baseType)).toString(), 0);
                else
                    emit((new StringBuilder()).append("newarray ").append(baseType.toString()).toString(), 0);
            }

            public void caseNewMultiArrayExpr(NewMultiArrayExpr v)
            {
                Value val;
                for(Iterator iterator = v.getSizes().iterator(); iterator.hasNext(); emitValue(val))
                    val = (Value)iterator.next();

                int size = v.getSizeCount();
                emit((new StringBuilder()).append("multianewarray ").append(AbstractJasminClass.jasminDescriptorOf(v.getBaseType())).append(" ").append(size).toString(), -size + 1);
            }

            public void caseNewExpr(NewExpr v)
            {
                emit((new StringBuilder()).append("new ").append(AbstractJasminClass.slashify(v.getBaseType().toString())).toString(), 1);
            }

            public void caseNewInvokeExpr(NewInvokeExpr v)
            {
                emit((new StringBuilder()).append("new ").append(AbstractJasminClass.slashify(v.getBaseType().toString())).toString(), 1);
                emit("dup", 1);
                SootMethodRef m = v.getMethodRef();
                for(int i = 0; i < m.parameterTypes().size(); i++)
                    emitValue(v.getArg(i));

                emit((new StringBuilder()).append("invokespecial ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString(), -(AbstractJasminClass.argCountOf(m) + 1) + AbstractJasminClass.sizeOfType(m.returnType()));
            }

            public void caseNullConstant(NullConstant v)
            {
                emit("aconst_null", 1);
            }

            public void caseOrExpr(OrExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("ior", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lor", -2);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for or");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseRemExpr(RemExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("irem", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lrem", -2);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("drem", -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("frem", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for rem");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseShlExpr(ShlExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("ishl", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lshl", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for shl");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseShrExpr(ShrExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("ishr", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lshr", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for shr");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseSpecialInvokeExpr(SpecialInvokeExpr v)
            {
                emitValue(v.getBase());
                SootMethodRef m = v.getMethodRef();
                for(int i = 0; i < m.parameterTypes().size(); i++)
                    emitValue(v.getArg(i));

                emit((new StringBuilder()).append("invokespecial ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString(), -(AbstractJasminClass.argCountOf(m) + 1) + AbstractJasminClass.sizeOfType(m.returnType()));
            }

            public void caseStaticInvokeExpr(StaticInvokeExpr v)
            {
                SootMethodRef m = v.getMethodRef();
                for(int i = 0; i < m.parameterTypes().size(); i++)
                    emitValue(v.getArg(i));

                emit((new StringBuilder()).append("invokestatic ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString(), -AbstractJasminClass.argCountOf(m) + AbstractJasminClass.sizeOfType(m.returnType()));
            }

            public void caseStaticFieldRef(StaticFieldRef v)
            {
                SootFieldRef field = v.getFieldRef();
                emit((new StringBuilder()).append("getstatic ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append("/").append(field.name()).append(" ").append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString(), AbstractJasminClass.sizeOfType(field.type()));
            }

            public void caseStringConstant(StringConstant v)
            {
                emit((new StringBuilder()).append("ldc ").append(v.toString()).toString(), 1);
            }

            public void caseClassConstant(ClassConstant v)
            {
                emit((new StringBuilder()).append("ldc ").append(v.toInternalString()).toString(), 1);
            }

            public void caseSubExpr(SubExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("isub", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lsub", -2);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dsub", -2);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fsub", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for sub");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseUshrExpr(UshrExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("iushr", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lushr", -1);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for ushr");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            public void caseVirtualInvokeExpr(VirtualInvokeExpr v)
            {
                emitValue(v.getBase());
                SootMethodRef m = v.getMethodRef();
                for(int i = 0; i < m.parameterTypes().size(); i++)
                    emitValue(v.getArg(i));

                emit((new StringBuilder()).append("invokevirtual ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString(), -(AbstractJasminClass.argCountOf(m) + 1) + AbstractJasminClass.sizeOfType(m.returnType()));
            }

            public void caseXorExpr(XorExpr v)
            {
                emitValue(v.getOp1());
                emitValue(v.getOp2());
                v.getType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit("ixor", -1);
                    }

                    public void caseIntType(IntType t)
                    {
                        handleIntCase();
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        handleIntCase();
                    }

                    public void caseShortType(ShortType t)
                    {
                        handleIntCase();
                    }

                    public void caseCharType(CharType t)
                    {
                        handleIntCase();
                    }

                    public void caseByteType(ByteType t)
                    {
                        handleIntCase();
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lxor", -2);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for xor");
                    }

                    final _cls7 this$1;

                    
                    {
                        this.this$1 = _cls7.this;
                        super();
                    }
                }
);
            }

            final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                super();
            }
        }
);
    }

    public void emitBooleanBranch(String s)
    {
        int count;
        if(s.contains("icmp") || s.contains("acmp"))
            count = -2;
        else
            count = -1;
        emit((new StringBuilder()).append(s).append(" label").append(labelCount).toString(), count);
        emit("iconst_0", 1);
        emit((new StringBuilder()).append("goto label").append(labelCount).append(1).toString(), 0);
        emit((new StringBuilder()).append("label").append(labelCount++).append(":").toString());
        emit("iconst_1", 1);
        emit((new StringBuilder()).append("label").append(labelCount++).append(":").toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/JasminClass);
    Value plusPlusValue;
    Local plusPlusHolder;
    int plusPlusState;
    int plusPlusPlace;
    int plusPlusHeight;
    Stmt plusPlusIncrementer;
































}
