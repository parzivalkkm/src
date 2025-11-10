// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JasminClass.java

package soot.baf;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.tagkit.*;
import soot.toolkits.graph.*;
import soot.util.ArraySet;
import soot.util.Chain;

// Referenced classes of package soot.baf:
//            BafBody, InstBox, Inst, IdentityInst, 
//            DoubleWordType, InstSwitch, DynamicInvokeInst, Dup2_x2Inst, 
//            ReturnInst, PopInst, GotoInst, JSRInst, 
//            PushInst, StoreInst, LoadInst, ArrayWriteInst, 
//            ArrayReadInst, IfNullInst, IfNonNullInst, IfEqInst, 
//            IfNeInst, IfGtInst, IfGeInst, IfLtInst, 
//            IfLeInst, IfCmpEqInst, IfCmpNeInst, IfCmpGtInst, 
//            IfCmpGeInst, IfCmpLtInst, IfCmpLeInst, StaticGetInst, 
//            StaticPutInst, FieldGetInst, FieldPutInst, InstanceCastInst, 
//            InstanceOfInst, NewInst, StaticInvokeInst, VirtualInvokeInst, 
//            InterfaceInvokeInst, SpecialInvokeInst, CmplInst, CmpgInst, 
//            OpTypeArgInst, IncInst, NewArrayInst, NewMultiArrayInst, 
//            LookupSwitchInst, TableSwitchInst, Dup1Inst, Dup2Inst, 
//            Dup1_x1Inst, Dup1_x2Inst, Dup2_x1Inst, ReturnVoidInst, 
//            NopInst, EnterMonitorInst, ExitMonitorInst, PrimitiveCastInst, 
//            ThrowInst, CmpInst, AddInst, DivInst, 
//            SubInst, MulInst, RemInst, ShlInst, 
//            AndInst, OrInst, XorInst, ShrInst, 
//            UshrInst, ArrayLengthInst, NegInst, SwapInst

public class JasminClass extends AbstractJasminClass
{

    public JasminClass(SootClass sootClass)
    {
        super(sootClass);
    }

    protected void assignColorsToLocals(Body body)
    {
        super.assignColorsToLocals(body);
        if(Options.v().time())
            Timers.v().packTimer.end();
    }

    protected void emitMethodBody(SootMethod method)
    {
        if(Options.v().time())
            Timers.v().buildJasminTimer.end();
        Body activeBody = method.getActiveBody();
        if(!(activeBody instanceof BafBody))
            if(activeBody instanceof JimpleBody)
            {
                if(Options.v().verbose())
                    logger.debug((new StringBuilder()).append("Was expecting Baf body for ").append(method).append(" but found a Jimple body. Will convert body to Baf on the fly.").toString());
                activeBody = PackManager.v().convertJimpleBodyToBaf(method);
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("method: ").append(method.getName()).append(" has an invalid active body!").toString());
            }
        BafBody body = (BafBody)activeBody;
        if(body == null)
            throw new RuntimeException((new StringBuilder()).append("method: ").append(method.getName()).append(" has no active body!").toString());
        if(Options.v().time())
            Timers.v().buildJasminTimer.start();
        Chain instList = body.getUnits();
        int stackLimitIndex = -1;
        subroutineToReturnAddressSlot = new HashMap(10, 0.7F);
        unitToLabel = new HashMap(instList.size() * 2 + 1, 0.7F);
        labelCount = 0;
        Set handlerUnits = body.getUnitBoxes(true).iterator();
        do
        {
            if(!handlerUnits.hasNext())
                break;
            UnitBox uBox = (UnitBox)handlerUnits.next();
            InstBox box = (InstBox)uBox;
            if(!unitToLabel.containsKey(box.getUnit()))
                unitToLabel.put(box.getUnit(), (new StringBuilder()).append("label").append(labelCount++).toString());
        } while(true);
        handlerUnits = new ArraySet(body.getTraps().size());
        int localCount = body.getTraps().iterator();
        do
        {
            if(!localCount.hasNext())
                break;
            Trap trap = (Trap)localCount.next();
            handlerUnits.add(trap.getHandlerUnit());
            if(trap.getBeginUnit() != trap.getEndUnit())
                emit((new StringBuilder()).append(".catch ").append(slashify(trap.getException().getName())).append(" from ").append((String)unitToLabel.get(trap.getBeginUnit())).append(" to ").append((String)unitToLabel.get(trap.getEndUnit())).append(" using ").append((String)unitToLabel.get(trap.getHandlerUnit())).toString());
        } while(true);
        localCount = 0;
        int paramSlots[] = new int[method.getParameterCount()];
        int thisSlot = 0;
        Set assignedLocals = new HashSet();
        localToSlot = new HashMap(body.getLocalCount() * 2 + 1, 0.7F);
        if(!method.isStatic())
        {
            thisSlot = 0;
            localCount++;
        }
        for(int i = 0; i < method.getParameterCount(); i++)
        {
            paramSlots[i] = localCount;
            localCount += sizeOfType(method.getParameterType(i));
        }

        Iterator iterator2 = instList.iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Unit u = (Unit)iterator2.next();
            Inst s = (Inst)u;
            if(!(s instanceof IdentityInst))
                continue;
            IdentityInst is = (IdentityInst)s;
            Value lhs = is.getLeftOp();
            if(!(lhs instanceof Local))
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
            Local l = (Local)lhs;
            localToSlot.put(l, Integer.valueOf(slot));
            assignedLocals.add(l);
        } while(true);
        iterator2 = body.getLocals().iterator();
        do
        {
            if(!iterator2.hasNext())
                break;
            Local local = (Local)iterator2.next();
            if(assignedLocals.add(local))
            {
                localToSlot.put(local, Integer.valueOf(localCount));
                localCount += sizeOfType(local.getType());
            }
        } while(true);
        int modifiers = method.getModifiers();
        if(!Modifier.isNative(modifiers) && !Modifier.isAbstract(modifiers))
        {
            emit("    .limit stack ?");
            stackLimitIndex = code.size() - 1;
            emit((new StringBuilder()).append("    .limit locals ").append(localCount).toString());
        }
        isEmittingMethodCode = true;
        maxStackHeight = 0;
        isNextGotoAJsr = false;
        Inst s;
        for(localCount = instList.iterator(); localCount.hasNext(); emitInst(s))
        {
            Unit u = (Unit)localCount.next();
            s = (Inst)u;
            if(unitToLabel.containsKey(s))
                emit((new StringBuilder()).append((String)unitToLabel.get(s)).append(":").toString());
        }

        isEmittingMethodCode = false;
        maxStackHeight = 0;
        if(!activeBody.getUnits().isEmpty())
        {
            BlockGraph blockGraph = new BriefBlockGraph(activeBody);
            if(!blockGraph.getBlocks().isEmpty())
            {
                List entryPoints = blockGraph.getHeads();
                Block entryBlock;
                Integer initialHeight;
                for(Iterator iterator = entryPoints.iterator(); iterator.hasNext(); blockToLogicalStackHeight.put(entryBlock, initialHeight))
                {
                    entryBlock = (Block)iterator.next();
                    if(handlerUnits.contains(entryBlock.getHead()))
                        initialHeight = Integer.valueOf(1);
                    else
                        initialHeight = Integer.valueOf(0);
                    if(blockToStackHeight == null)
                        blockToStackHeight = new HashMap();
                    blockToStackHeight.put(entryBlock, initialHeight);
                    if(blockToLogicalStackHeight == null)
                        blockToLogicalStackHeight = new HashMap();
                }

                Block nextBlock;
                for(Iterator iterator1 = entryPoints.iterator(); iterator1.hasNext(); calculateLogicalStackHeightCheck(nextBlock))
                {
                    nextBlock = (Block)iterator1.next();
                    calculateStackHeight(nextBlock);
                }

            }
        }
        int modifiers = method.getModifiers();
        if(!Modifier.isNative(modifiers) && !Modifier.isAbstract(modifiers))
            code.set(stackLimitIndex, (new StringBuilder()).append("    .limit stack ").append(maxStackHeight).toString());
        modifiers = body.getTags().iterator();
        do
        {
            if(!modifiers.hasNext())
                break;
            Tag t = (Tag)modifiers.next();
            if(t instanceof JasminAttribute)
                emit((new StringBuilder()).append(".code_attribute ").append(t.getName()).append(" \"").append(((JasminAttribute)t).getJasminValue(unitToLabel)).append("\"").toString());
        } while(true);
    }

    void emitInst(Inst inst)
    {
        LineNumberTag lnTag = (LineNumberTag)inst.getTag("LineNumberTag");
        if(lnTag != null)
            emit((new StringBuilder()).append(".line ").append(lnTag.getLineNumber()).toString());
        inst.apply(new InstSwitch() {

            public void caseReturnVoidInst(ReturnVoidInst i)
            {
                emit("return");
            }

            public void caseReturnInst(ReturnInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("invalid return type ").append(t.toString()).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dreturn");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("freturn");
                    }

                    public void caseIntType(IntType t)
                    {
                        emit("ireturn");
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit("ireturn");
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit("ireturn");
                    }

                    public void caseCharType(CharType t)
                    {
                        emit("ireturn");
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit("ireturn");
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lreturn");
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit("areturn");
                    }

                    public void caseRefType(RefType t)
                    {
                        emit("areturn");
                    }

                    public void caseNullType(NullType t)
                    {
                        emit("areturn");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseNopInst(NopInst i)
            {
                emit("nop");
            }

            public void caseEnterMonitorInst(EnterMonitorInst i)
            {
                emit("monitorenter");
            }

            public void casePopInst(PopInst i)
            {
                if(i.getWordCount() == 2)
                    emit("pop2");
                else
                    emit("pop");
            }

            public void caseExitMonitorInst(ExitMonitorInst i)
            {
                emit("monitorexit");
            }

            public void caseGotoInst(GotoInst i)
            {
                emit((new StringBuilder()).append("goto ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseJSRInst(JSRInst i)
            {
                emit((new StringBuilder()).append("jsr ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void casePushInst(PushInst i)
            {
                Constant constant = i.getConstant();
                if(constant instanceof IntConstant)
                {
                    IntConstant v = (IntConstant)constant;
                    int val = v.value;
                    if(val == -1)
                        emit("iconst_m1");
                    else
                    if(val >= 0 && val <= 5)
                        emit((new StringBuilder()).append("iconst_").append(val).toString());
                    else
                    if(val >= -128 && val <= 127)
                        emit((new StringBuilder()).append("bipush ").append(val).toString());
                    else
                    if(val >= -32768 && val <= 32767)
                        emit((new StringBuilder()).append("sipush ").append(val).toString());
                    else
                        emit((new StringBuilder()).append("ldc ").append(v.toString()).toString());
                } else
                if(constant instanceof StringConstant)
                    emit((new StringBuilder()).append("ldc ").append(constant.toString()).toString());
                else
                if(constant instanceof ClassConstant)
                    emit((new StringBuilder()).append("ldc ").append(((ClassConstant)constant).toInternalString()).toString());
                else
                if(constant instanceof DoubleConstant)
                {
                    DoubleConstant v = (DoubleConstant)constant;
                    double val = v.value;
                    if(val == 0.0D && 1.0D / val > 0.0D)
                        emit("dconst_0");
                    else
                    if(val == 1.0D)
                        emit("dconst_1");
                    else
                        emit((new StringBuilder()).append("ldc2_w ").append(doubleToString(v)).toString());
                } else
                if(constant instanceof FloatConstant)
                {
                    FloatConstant v = (FloatConstant)constant;
                    float val = v.value;
                    if(val == 0.0F && 1.0F / val > 1.0F)
                        emit("fconst_0");
                    else
                    if(val == 1.0F)
                        emit("fconst_1");
                    else
                    if(val == 2.0F)
                        emit("fconst_2");
                    else
                        emit((new StringBuilder()).append("ldc ").append(floatToString(v)).toString());
                } else
                if(constant instanceof LongConstant)
                {
                    LongConstant v = (LongConstant)constant;
                    long val = v.value;
                    if(val == 0L)
                        emit("lconst_0");
                    else
                    if(val == 1L)
                        emit("lconst_1");
                    else
                        emit((new StringBuilder()).append("ldc2_w ").append(v.toString()).toString());
                } else
                if(constant instanceof NullConstant)
                    emit("aconst_null");
                else
                if(constant instanceof MethodHandle)
                    throw new RuntimeException("MethodHandle constants not supported by Jasmin. Please use -asm-backend.");
                else
                    throw new RuntimeException("unsupported opcode");
            }

            public void caseIdentityInst(IdentityInst i)
            {
                if(i.getRightOp() instanceof CaughtExceptionRef)
                {
                    Value leftOp = i.getLeftOp();
                    if(leftOp instanceof Local)
                    {
                        int slot = ((Integer)_22_return_22_.get((Local)leftOp)).intValue();
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString());
                    }
                }
            }

            public void caseStoreInst(StoreInst i)
            {
                final int slot = ((Integer)_22_return_22_.get(i.getLocal())).intValue();
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("dstore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("dstore ").append(slot).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("fstore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("fstore ").append(slot).toString());
                    }

                    public void caseIntType(IntType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("istore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("istore ").append(slot).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("istore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("istore ").append(slot).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("istore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("istore ").append(slot).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("istore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("istore ").append(slot).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("istore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("istore ").append(slot).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("lstore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("lstore ").append(slot).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString());
                    }

                    public void caseStmtAddressType(StmtAddressType t)
                    {
                        true. = t;
                        slot._fld0 = t;
                    }

                    public void caseNullType(NullType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("astore_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("astore ").append(slot).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Invalid local type:").append(t).toString());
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

            public void caseLoadInst(LoadInst i)
            {
                final int slot = ((Integer)_22_return_22_.get(i.getLocal())).intValue();
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("aload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("aload ").append(slot).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("invalid local type to load").append(t).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("dload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("dload ").append(slot).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("fload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("fload ").append(slot).toString());
                    }

                    public void caseIntType(IntType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("iload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("iload ").append(slot).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("iload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("iload ").append(slot).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("iload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("iload ").append(slot).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("iload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("iload ").append(slot).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("iload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("iload ").append(slot).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("lload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("lload ").append(slot).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("aload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("aload ").append(slot).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        if(slot >= 0 && slot <= 3)
                            emit((new StringBuilder()).append("aload_").append(slot).toString());
                        else
                            emit((new StringBuilder()).append("aload ").append(slot).toString());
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

            public void caseArrayWriteInst(ArrayWriteInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        emit("aastore");
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dastore");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fastore");
                    }

                    public void caseIntType(IntType t)
                    {
                        emit("iastore");
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lastore");
                    }

                    public void caseRefType(RefType t)
                    {
                        emit("aastore");
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit("bastore");
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit("bastore");
                    }

                    public void caseCharType(CharType t)
                    {
                        emit("castore");
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit("sastore");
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

            public void caseArrayReadInst(ArrayReadInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType ty)
                    {
                        emit("aaload");
                    }

                    public void caseBooleanType(BooleanType ty)
                    {
                        emit("baload");
                    }

                    public void caseByteType(ByteType ty)
                    {
                        emit("baload");
                    }

                    public void caseCharType(CharType ty)
                    {
                        emit("caload");
                    }

                    public void defaultCase(Type ty)
                    {
                        throw new RuntimeException("invalid base type");
                    }

                    public void caseDoubleType(DoubleType ty)
                    {
                        emit("daload");
                    }

                    public void caseFloatType(FloatType ty)
                    {
                        emit("faload");
                    }

                    public void caseIntType(IntType ty)
                    {
                        emit("iaload");
                    }

                    public void caseLongType(LongType ty)
                    {
                        emit("laload");
                    }

                    public void caseNullType(NullType ty)
                    {
                        emit("aaload");
                    }

                    public void caseRefType(RefType ty)
                    {
                        emit("aaload");
                    }

                    public void caseShortType(ShortType ty)
                    {
                        emit("saload");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseIfNullInst(IfNullInst i)
            {
                emit((new StringBuilder()).append("ifnull ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfNonNullInst(IfNonNullInst i)
            {
                emit((new StringBuilder()).append("ifnonnull ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfEqInst(IfEqInst i)
            {
                emit((new StringBuilder()).append("ifeq ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfNeInst(IfNeInst i)
            {
                emit((new StringBuilder()).append("ifne ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfGtInst(IfGtInst i)
            {
                emit((new StringBuilder()).append("ifgt ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfGeInst(IfGeInst i)
            {
                emit((new StringBuilder()).append("ifge ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfLtInst(IfLtInst i)
            {
                emit((new StringBuilder()).append("iflt ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfLeInst(IfLeInst i)
            {
                emit((new StringBuilder()).append("ifle ").append((String)JasminClass.this.Object.get(i.getTarget())).toString());
            }

            public void caseIfCmpEqInst(final IfCmpEqInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseIntType(IntType t)
                    {
                        emit((new StringBuilder()).append("if_icmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit((new StringBuilder()).append("if_icmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit((new StringBuilder()).append("if_icmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        emit((new StringBuilder()).append("if_icmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit((new StringBuilder()).append("if_icmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg");
                        emit((new StringBuilder()).append("ifeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp");
                        emit((new StringBuilder()).append("ifeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg");
                        emit((new StringBuilder()).append("ifeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit((new StringBuilder()).append("if_acmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        emit((new StringBuilder()).append("if_acmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        emit((new StringBuilder()).append("if_acmpeq ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final IfCmpEqInst val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = ifcmpeqinst;
                        super();
                    }
                }
);
            }

            public void caseIfCmpNeInst(final IfCmpNeInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseIntType(IntType t)
                    {
                        emit((new StringBuilder()).append("if_icmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit((new StringBuilder()).append("if_icmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit((new StringBuilder()).append("if_icmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        emit((new StringBuilder()).append("if_icmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit((new StringBuilder()).append("if_icmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg");
                        emit((new StringBuilder()).append("ifne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp");
                        emit((new StringBuilder()).append("ifne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg");
                        emit((new StringBuilder()).append("ifne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit((new StringBuilder()).append("if_acmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        emit((new StringBuilder()).append("if_acmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        emit((new StringBuilder()).append("if_acmpne ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final IfCmpNeInst val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = ifcmpneinst;
                        super();
                    }
                }
);
            }

            public void caseIfCmpGtInst(final IfCmpGtInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseIntType(IntType t)
                    {
                        emit((new StringBuilder()).append("if_icmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit((new StringBuilder()).append("if_icmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit((new StringBuilder()).append("if_icmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        emit((new StringBuilder()).append("if_icmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit((new StringBuilder()).append("if_icmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg");
                        emit((new StringBuilder()).append("ifgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp");
                        emit((new StringBuilder()).append("ifgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg");
                        emit((new StringBuilder()).append("ifgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit((new StringBuilder()).append("if_acmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        emit((new StringBuilder()).append("if_acmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        emit((new StringBuilder()).append("if_acmpgt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final IfCmpGtInst val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = ifcmpgtinst;
                        super();
                    }
                }
);
            }

            public void caseIfCmpGeInst(final IfCmpGeInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseIntType(IntType t)
                    {
                        emit((new StringBuilder()).append("if_icmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit((new StringBuilder()).append("if_icmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit((new StringBuilder()).append("if_icmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        emit((new StringBuilder()).append("if_icmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit((new StringBuilder()).append("if_icmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg");
                        emit((new StringBuilder()).append("ifge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp");
                        emit((new StringBuilder()).append("ifge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg");
                        emit((new StringBuilder()).append("ifge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit((new StringBuilder()).append("if_acmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        emit((new StringBuilder()).append("if_acmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        emit((new StringBuilder()).append("if_acmpge ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final IfCmpGeInst val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = ifcmpgeinst;
                        super();
                    }
                }
);
            }

            public void caseIfCmpLtInst(final IfCmpLtInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseIntType(IntType t)
                    {
                        emit((new StringBuilder()).append("if_icmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit((new StringBuilder()).append("if_icmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit((new StringBuilder()).append("if_icmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        emit((new StringBuilder()).append("if_icmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit((new StringBuilder()).append("if_icmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg");
                        emit((new StringBuilder()).append("iflt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp");
                        emit((new StringBuilder()).append("iflt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg");
                        emit((new StringBuilder()).append("iflt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit((new StringBuilder()).append("if_acmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        emit((new StringBuilder()).append("if_acmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        emit((new StringBuilder()).append("if_acmplt ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final IfCmpLtInst val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = ifcmpltinst;
                        super();
                    }
                }
);
            }

            public void caseIfCmpLeInst(final IfCmpLeInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseIntType(IntType t)
                    {
                        emit((new StringBuilder()).append("if_icmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        emit((new StringBuilder()).append("if_icmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseShortType(ShortType t)
                    {
                        emit((new StringBuilder()).append("if_icmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseCharType(CharType t)
                    {
                        emit((new StringBuilder()).append("if_icmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseByteType(ByteType t)
                    {
                        emit((new StringBuilder()).append("if_icmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit("dcmpg");
                        emit((new StringBuilder()).append("ifle ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseLongType(LongType t)
                    {
                        emit("lcmp");
                        emit((new StringBuilder()).append("ifle ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit("fcmpg");
                        emit((new StringBuilder()).append("ifle ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseArrayType(ArrayType t)
                    {
                        emit((new StringBuilder()).append("if_acmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseRefType(RefType t)
                    {
                        emit((new StringBuilder()).append("if_acmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void caseNullType(NullType t)
                    {
                        emit((new StringBuilder()).append("if_acmple ").append((String)_fld0.i.get(i.getTarget())).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final IfCmpLeInst val$i;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        i = ifcmpleinst;
                        super();
                    }
                }
);
            }

            public void caseStaticGetInst(StaticGetInst i)
            {
                SootFieldRef field = i.getFieldRef();
                emit((new StringBuilder()).append("getstatic ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append("/").append(field.name()).append(" ").append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString());
            }

            public void caseStaticPutInst(StaticPutInst i)
            {
                SootFieldRef field = i.getFieldRef();
                emit((new StringBuilder()).append("putstatic ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append("/").append(field.name()).append(" ").append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString());
            }

            public void caseFieldGetInst(FieldGetInst i)
            {
                SootFieldRef field = i.getFieldRef();
                emit((new StringBuilder()).append("getfield ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append("/").append(field.name()).append(" ").append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString());
            }

            public void caseFieldPutInst(FieldPutInst i)
            {
                SootFieldRef field = i.getFieldRef();
                emit((new StringBuilder()).append("putfield ").append(AbstractJasminClass.slashify(field.declaringClass().getName())).append("/").append(field.name()).append(" ").append(AbstractJasminClass.jasminDescriptorOf(field.type())).toString());
            }

            public void caseInstanceCastInst(InstanceCastInst i)
            {
                Type castType = i.getCastType();
                if(castType instanceof RefType)
                    emit((new StringBuilder()).append("checkcast ").append(AbstractJasminClass.slashify(((RefType)castType).getClassName())).toString());
                else
                if(castType instanceof ArrayType)
                    emit((new StringBuilder()).append("checkcast ").append(AbstractJasminClass.jasminDescriptorOf(castType)).toString());
            }

            public void caseInstanceOfInst(InstanceOfInst i)
            {
                Type checkType = i.getCheckType();
                if(checkType instanceof RefType)
                    emit((new StringBuilder()).append("instanceof ").append(AbstractJasminClass.slashify(checkType.toString())).toString());
                else
                if(checkType instanceof ArrayType)
                    emit((new StringBuilder()).append("instanceof ").append(AbstractJasminClass.jasminDescriptorOf(checkType)).toString());
            }

            public void caseNewInst(NewInst i)
            {
                emit((new StringBuilder()).append("new ").append(AbstractJasminClass.slashify(i.getBaseType().getClassName())).toString());
            }

            public void casePrimitiveCastInst(PrimitiveCastInst i)
            {
                emit(i.toString());
            }

            public void caseDynamicInvokeInst(DynamicInvokeInst i)
            {
                StringBuilder str = new StringBuilder();
                SootMethodRef m = i.getMethodRef();
                str.append("invokedynamic \"").append(m.name()).append("\" ").append(AbstractJasminClass.jasminDescriptorOf(m)).append(' ');
                SootMethodRef bsm = i.getBootstrapMethodRef();
                str.append(AbstractJasminClass.slashify(bsm.declaringClass().getName())).append('/').append(bsm.name()).append(AbstractJasminClass.jasminDescriptorOf(bsm));
                str.append('(');
                Iterator iterator = i.getBootstrapArgs().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Value val = (Value)iterator.next();
                    str.append('(').append(AbstractJasminClass.jasminDescriptorOf(val.getType())).append(')');
                    str.append(escape(val.toString()));
                    if(iterator.hasNext())
                        str.append(',');
                } while(true);
                str.append(')');
                emit(str.toString());
            }

            private String escape(String bsmArgString)
            {
                return bsmArgString.replace(",", "\\comma").replace(" ", "\\blank").replace("\t", "\\tab").replace("\n", "\\newline");
            }

            public void caseStaticInvokeInst(StaticInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                emit((new StringBuilder()).append("invokestatic ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString());
            }

            public void caseVirtualInvokeInst(VirtualInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                emit((new StringBuilder()).append("invokevirtual ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString());
            }

            public void caseInterfaceInvokeInst(InterfaceInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                emit((new StringBuilder()).append("invokeinterface ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).append(" ").append(AbstractJasminClass.argCountOf(m) + 1).toString());
            }

            public void caseSpecialInvokeInst(SpecialInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                emit((new StringBuilder()).append("invokespecial ").append(AbstractJasminClass.slashify(m.declaringClass().getName())).append("/").append(m.name()).append(AbstractJasminClass.jasminDescriptorOf(m)).toString());
            }

            public void caseThrowInst(ThrowInst i)
            {
                emit("athrow");
            }

            public void caseCmpInst(CmpInst i)
            {
                emit("lcmp");
            }

            public void caseCmplInst(CmplInst i)
            {
                if(i.getOpType().equals(FloatType.v()))
                    emit("fcmpl");
                else
                    emit("dcmpl");
            }

            public void caseCmpgInst(CmpgInst i)
            {
                if(i.getOpType().equals(FloatType.v()))
                    emit("fcmpg");
                else
                    emit("dcmpg");
            }

            private void emitOpTypeInst(final String s, OpTypeArgInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    private void handleIntCase()
                    {
                        emit((new StringBuilder()).append("i").append(s).toString());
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
                        emit((new StringBuilder()).append("l").append(s).toString());
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        emit((new StringBuilder()).append("d").append(s).toString());
                    }

                    public void caseFloatType(FloatType t)
                    {
                        emit((new StringBuilder()).append("f").append(s).toString());
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("Invalid argument type for div");
                    }

                    final String val$s;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        s = s1;
                        super();
                    }
                }
);
            }

            public void caseAddInst(AddInst i)
            {
                emitOpTypeInst("add", i);
            }

            public void caseDivInst(DivInst i)
            {
                emitOpTypeInst("div", i);
            }

            public void caseSubInst(SubInst i)
            {
                emitOpTypeInst("sub", i);
            }

            public void caseMulInst(MulInst i)
            {
                emitOpTypeInst("mul", i);
            }

            public void caseRemInst(RemInst i)
            {
                emitOpTypeInst("rem", i);
            }

            public void caseShlInst(ShlInst i)
            {
                emitOpTypeInst("shl", i);
            }

            public void caseAndInst(AndInst i)
            {
                emitOpTypeInst("and", i);
            }

            public void caseOrInst(OrInst i)
            {
                emitOpTypeInst("or", i);
            }

            public void caseXorInst(XorInst i)
            {
                emitOpTypeInst("xor", i);
            }

            public void caseShrInst(ShrInst i)
            {
                emitOpTypeInst("shr", i);
            }

            public void caseUshrInst(UshrInst i)
            {
                emitOpTypeInst("ushr", i);
            }

            public void caseIncInst(IncInst i)
            {
                if(((ValueBox)i.getUseBoxes().get(0)).getValue() != ((ValueBox)i.getDefBoxes().get(0)).getValue())
                {
                    throw new RuntimeException("iinc def and use boxes don't match");
                } else
                {
                    emit((new StringBuilder()).append("iinc ").append(_22_return_22_.get(i.getLocal())).append(" ").append(i.getConstant()).toString());
                    return;
                }
            }

            public void caseArrayLengthInst(ArrayLengthInst i)
            {
                emit("arraylength");
            }

            public void caseNegInst(NegInst i)
            {
                emitOpTypeInst("neg", i);
            }

            public void caseNewArrayInst(NewArrayInst i)
            {
                if(i.getBaseType() instanceof RefType)
                    emit((new StringBuilder()).append("anewarray ").append(AbstractJasminClass.slashify(((RefType)i.getBaseType()).getClassName())).toString());
                else
                if(i.getBaseType() instanceof ArrayType)
                    emit((new StringBuilder()).append("anewarray ").append(AbstractJasminClass.jasminDescriptorOf(i.getBaseType())).toString());
                else
                    emit((new StringBuilder()).append("newarray ").append(i.getBaseType().toString()).toString());
            }

            public void caseNewMultiArrayInst(NewMultiArrayInst i)
            {
                emit((new StringBuilder()).append("multianewarray ").append(AbstractJasminClass.jasminDescriptorOf(i.getBaseType())).append(" ").append(i.getDimensionCount()).toString());
            }

            public void caseLookupSwitchInst(LookupSwitchInst i)
            {
                emit("lookupswitch");
                List targets = i.getTargets();
                List lookupValues = i.getLookupValues();
                for(int j = 0; j < lookupValues.size(); j++)
                    emit((new StringBuilder()).append("  ").append(lookupValues.get(j)).append(" : ").append((String)JasminClass.this.Object.get(targets.get(j))).toString());

                emit((new StringBuilder()).append("  default : ").append((String)JasminClass.this.Object.get(i.getDefaultTarget())).toString());
            }

            public void caseTableSwitchInst(TableSwitchInst i)
            {
                emit((new StringBuilder()).append("tableswitch ").append(i.getLowIndex()).append(" ; high = ").append(i.getHighIndex()).toString());
                Unit t;
                for(Iterator iterator = i.getTargets().iterator(); iterator.hasNext(); emit((new StringBuilder()).append("  ").append((String)JasminClass.this.Object.get(t)).toString()))
                    t = (Unit)iterator.next();

                emit((new StringBuilder()).append("default : ").append((String)JasminClass.this.Object.get(i.getDefaultTarget())).toString());
            }

            private boolean isDwordType(Type t)
            {
                return (t instanceof LongType) || (t instanceof DoubleType) || (t instanceof DoubleWordType);
            }

            public void caseDup1Inst(Dup1Inst i)
            {
                Type firstOpType = i.getOp1Type();
                if(isDwordType(firstOpType))
                    emit("dup2");
                else
                    emit("dup");
            }

            public void caseDup2Inst(Dup2Inst i)
            {
                Type firstOpType = i.getOp1Type();
                Type secondOpType = i.getOp2Type();
                if(isDwordType(firstOpType))
                {
                    emit("dup2");
                    if(isDwordType(secondOpType))
                        emit("dup2");
                    else
                        emit("dup");
                } else
                if(isDwordType(secondOpType))
                {
                    if(isDwordType(firstOpType))
                        emit("dup2");
                    else
                        emit("dup");
                    emit("dup2");
                } else
                {
                    emit("dup2");
                }
            }

            public void caseDup1_x1Inst(Dup1_x1Inst i)
            {
                Type opType = i.getOp1Type();
                Type underType = i.getUnder1Type();
                if(isDwordType(opType))
                {
                    if(isDwordType(underType))
                        emit("dup2_x2");
                    else
                        emit("dup2_x1");
                } else
                if(isDwordType(underType))
                    emit("dup_x2");
                else
                    emit("dup_x1");
            }

            public void caseDup1_x2Inst(Dup1_x2Inst i)
            {
                Type opType = i.getOp1Type();
                Type under1Type = i.getUnder1Type();
                Type under2Type = i.getUnder2Type();
                if(isDwordType(opType))
                {
                    if(!isDwordType(under1Type) && !isDwordType(under2Type))
                        emit("dup2_x2");
                    else
                        throw new RuntimeException("magic not implemented yet");
                } else
                if(isDwordType(under1Type) || isDwordType(under2Type))
                    throw new RuntimeException("magic not implemented yet");
                emit("dup_x2");
            }

            public void caseDup2_x1Inst(Dup2_x1Inst i)
            {
                Type op1Type = i.getOp1Type();
                Type op2Type = i.getOp2Type();
                Type under1Type = i.getUnder1Type();
                if(isDwordType(under1Type))
                {
                    if(!isDwordType(op1Type) && !isDwordType(op2Type))
                        throw new RuntimeException("magic not implemented yet");
                    emit("dup2_x2");
                } else
                if(isDwordType(op1Type) && op2Type != null || isDwordType(op2Type))
                    throw new RuntimeException("magic not implemented yet");
                emit("dup2_x1");
            }

            public void caseDup2_x2Inst(Dup2_x2Inst i)
            {
                Type op1Type = i.getOp1Type();
                Type op2Type = i.getOp2Type();
                Type under1Type = i.getUnder1Type();
                Type under2Type = i.getUnder2Type();
                boolean malformed = true;
                if(isDwordType(op1Type))
                {
                    if(op2Type == null && under1Type != null && (under2Type == null && isDwordType(under1Type) || !isDwordType(under1Type) && under2Type != null && !isDwordType(under2Type)))
                        malformed = false;
                } else
                if(op1Type != null && op2Type != null && !isDwordType(op2Type) && (under2Type == null && isDwordType(under1Type) || under1Type != null && !isDwordType(under1Type) && under2Type != null && !isDwordType(under2Type)))
                    malformed = false;
                if(malformed)
                {
                    throw new RuntimeException("magic not implemented yet");
                } else
                {
                    emit("dup2_x2");
                    return;
                }
            }

            public void caseSwapInst(SwapInst i)
            {
                emit("swap");
            }

            final JasminClass this$0;

            
            {
                this.this$0 = JasminClass.this;
                super();
            }
        }
);
    }

    private void calculateStackHeight(Block aBlock)
    {
        int blockHeight = ((Integer)blockToStackHeight.get(aBlock)).intValue();
        if(blockHeight > maxStackHeight)
            maxStackHeight = blockHeight;
        Iterator iterator = aBlock.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Inst nInst = (Inst)u;
            blockHeight -= nInst.getInMachineCount();
            if(blockHeight < 0)
                throw new RuntimeException((new StringBuilder()).append("Negative Stack height has been attained in :").append(aBlock.getBody().getMethod().getSignature()).append(" \nStackHeight: ").append(blockHeight).append("\nAt instruction:").append(nInst).append("\nBlock:\n").append(aBlock).append("\n\nMethod: ").append(aBlock.getBody().getMethod().getName()).append("\n").append(aBlock.getBody().getMethod()).toString());
            blockHeight += nInst.getOutMachineCount();
            if(blockHeight > maxStackHeight)
                maxStackHeight = blockHeight;
        } while(true);
        iterator = aBlock.getSuccs().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Block b = (Block)iterator.next();
            Integer i = (Integer)blockToStackHeight.get(b);
            if(i != null)
            {
                if(i.intValue() != blockHeight)
                    throw new RuntimeException((new StringBuilder()).append(aBlock.getBody().getMethod().getSignature()).append(": incoherent stack height at block merge point ").append(b).append(aBlock).append("\ncomputed blockHeight == ").append(blockHeight).append(" recorded blockHeight = ").append(i).toString());
            } else
            {
                blockToStackHeight.put(b, Integer.valueOf(blockHeight));
                calculateStackHeight(b);
            }
        } while(true);
    }

    private void calculateLogicalStackHeightCheck(Block aBlock)
    {
        int blockHeight = ((Integer)blockToLogicalStackHeight.get(aBlock)).intValue();
        for(Iterator iterator = aBlock.iterator(); iterator.hasNext();)
        {
            Unit u = (Unit)iterator.next();
            Inst nInst = (Inst)u;
            blockHeight -= nInst.getInCount();
            if(blockHeight < 0)
                throw new RuntimeException((new StringBuilder()).append("Negative Stack Logical height has been attained: \nStackHeight: ").append(blockHeight).append("\nAt instruction:").append(nInst).append("\nBlock:\n").append(aBlock).append("\n\nMethod: ").append(aBlock.getBody().getMethod().getName()).append("\n").append(aBlock.getBody().getMethod()).toString());
            blockHeight += nInst.getOutCount();
        }

        Iterator iterator1 = aBlock.getSuccs().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Block b = (Block)iterator1.next();
            Integer i = (Integer)blockToLogicalStackHeight.get(b);
            if(i != null)
            {
                if(i.intValue() != blockHeight)
                    throw new RuntimeException((new StringBuilder()).append("incoherent logical stack height at block merge point ").append(b).append(aBlock).toString());
            } else
            {
                blockToLogicalStackHeight.put(b, Integer.valueOf(blockHeight));
                calculateLogicalStackHeightCheck(b);
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/baf/JasminClass);





















































































































































































































































































































































}
