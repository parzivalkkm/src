// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BafASMBackend.java

package soot.baf;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import soot.AbstractASMBackend;
import soot.ArrayType;
import soot.BooleanType;
import soot.ByteType;
import soot.CharType;
import soot.DoubleType;
import soot.FloatType;
import soot.IntType;
import soot.Local;
import soot.LongType;
import soot.NullType;
import soot.PolymorphicMethodRef;
import soot.RefType;
import soot.ShortType;
import soot.SootClass;
import soot.SootFieldRef;
import soot.SootMethod;
import soot.SootMethodRef;
import soot.StmtAddressType;
import soot.Trap;
import soot.Type;
import soot.TypeSwitch;
import soot.Unit;
import soot.UnitBox;
import soot.UnitPatchingChain;
import soot.Value;
import soot.ValueBox;
import soot.baf.internal.BafLocal;
import soot.jimple.CaughtExceptionRef;
import soot.jimple.ClassConstant;
import soot.jimple.Constant;
import soot.jimple.ConstantSwitch;
import soot.jimple.DoubleConstant;
import soot.jimple.FloatConstant;
import soot.jimple.IdentityRef;
import soot.jimple.IntConstant;
import soot.jimple.LongConstant;
import soot.jimple.MethodHandle;
import soot.jimple.MethodType;
import soot.jimple.NullConstant;
import soot.jimple.ParameterRef;
import soot.jimple.StringConstant;
import soot.jimple.ThisRef;
import soot.options.Options;
import soot.tagkit.LineNumberTag;
import soot.util.Chain;
import soot.util.backend.ASMBackendUtils;

// Referenced classes of package soot.baf:
//            DynamicInvokeInst, PushInst, IdentityInst, Inst, 
//            BafBody, InstSwitch, StaticInvokeInst, LookupSwitchInst, 
//            TableSwitchInst, ReturnInst, JSRInst, PopInst, 
//            StoreInst, GotoInst, LoadInst, ArrayWriteInst, 
//            ArrayReadInst, IfNullInst, IfNonNullInst, IfEqInst, 
//            IfNeInst, IfGtInst, IfGeInst, IfLtInst, 
//            IfLeInst, IfCmpEqInst, IfCmpNeInst, IfCmpGtInst, 
//            IfCmpGeInst, IfCmpLtInst, IfCmpLeInst, StaticGetInst, 
//            StaticPutInst, FieldGetInst, FieldPutInst, InstanceCastInst, 
//            InstanceOfInst, PrimitiveCastInst, VirtualInvokeInst, InterfaceInvokeInst, 
//            SpecialInvokeInst, AddInst, AndInst, OrInst, 
//            XorInst, CmpgInst, CmplInst, DivInst, 
//            IncInst, MulInst, RemInst, SubInst, 
//            ShlInst, ShrInst, UshrInst, NewInst, 
//            NegInst, Dup1Inst, Dup2Inst, Dup1_x1Inst, 
//            Dup1_x2Inst, Dup2_x1Inst, Dup2_x2Inst, NewArrayInst, 
//            NewMultiArrayInst, ReturnVoidInst, NopInst, ThrowInst, 
//            ArrayLengthInst, CmpInst, SwapInst, EnterMonitorInst, 
//            ExitMonitorInst

public class BafASMBackend extends AbstractASMBackend
{

    protected Label getBranchTargetLabel(Unit target)
    {
        return (Label)branchTargetLabels.get(target);
    }

    public BafASMBackend(SootClass sc, int javaVersion)
    {
        super(sc, javaVersion);
    }

    protected int getMinJavaVersion(SootMethod method)
    {
        BafBody body = getBafBody(method);
        int minVersion = 2;
        if(method.getDeclaringClass().isInterface() && !method.isAbstract())
            minVersion = Math.max(minVersion, 9);
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(minVersion == 10)
                return minVersion;
            if(u instanceof DynamicInvokeInst)
                minVersion = Math.max(minVersion, 8);
            if(u instanceof PushInst)
            {
                Constant constant = ((PushInst)u).getConstant();
                if(constant instanceof ClassConstant)
                    minVersion = Math.max(minVersion, 6);
                String typeString = constant.getType().toQuotedString();
                if("java.lang.invoke.MethodHandle".equals(typeString))
                    minVersion = Math.max(minVersion, 8);
                if("java.lang.invoke.VarHandle".equals(typeString))
                    minVersion = Math.max(minVersion, 10);
            }
        } while(true);
        return minVersion;
    }

    protected void generateMethodBody(MethodVisitor mv, SootMethod method)
    {
        BafBody body = getBafBody(method);
        Label startLabel = body.getUnitBoxes(true).iterator();
        do
        {
            if(!startLabel.hasNext())
                break;
            UnitBox box = (UnitBox)startLabel.next();
            Unit u = box.getUnit();
            if(!branchTargetLabels.containsKey(u))
                branchTargetLabels.put(u, new Label());
        } while(true);
        startLabel = null;
        if(Options.v().write_local_annotations())
        {
            startLabel = new Label();
            mv.visitLabel(startLabel);
        }
        Iterator iterator = body.getTraps().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Trap trap = (Trap)iterator.next();
            if(trap.getBeginUnit() != trap.getEndUnit())
            {
                Label start = (Label)branchTargetLabels.get(trap.getBeginUnit());
                Label end = (Label)branchTargetLabels.get(trap.getEndUnit());
                Label handler = (Label)branchTargetLabels.get(trap.getHandlerUnit());
                String type = ASMBackendUtils.slashify(trap.getException().getName());
                mv.visitTryCatchBlock(start, end, handler, type);
            }
        } while(true);
        int localCount = method.isStatic() ? 0 : 1;
        int paramSlots[] = new int[method.getParameterCount()];
        int i = 0;
        for(int e = paramSlots.length; i < e; i++)
        {
            paramSlots[i] = localCount;
            localCount += ASMBackendUtils.sizeOfType(method.getParameterType(i));
        }

        Set assignedLocals = new HashSet();
        Chain instructions = body.getUnits();
        Iterator iterator1 = instructions.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            if(!(u instanceof IdentityInst))
                continue;
            Value leftOp = ((IdentityInst)u).getLeftOp();
            if(!(leftOp instanceof Local))
                continue;
            int slot = 0;
            IdentityRef identity = (IdentityRef)((IdentityInst)u).getRightOp();
            if(identity instanceof ThisRef)
            {
                if(method.isStatic())
                    throw new RuntimeException("Attempting to use 'this' in static method");
            } else
            {
                if(!(identity instanceof ParameterRef))
                    continue;
                slot = paramSlots[((ParameterRef)identity).getIndex()];
            }
            Local l = (Local)leftOp;
            localToSlot.put(l, Integer.valueOf(slot));
            assignedLocals.add(l);
        } while(true);
        iterator1 = body.getLocals().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Local local = (Local)iterator1.next();
            if(assignedLocals.add(local))
            {
                localToSlot.put(local, Integer.valueOf(localCount));
                localCount += ASMBackendUtils.sizeOfType(local.getType());
            }
        } while(true);
        Unit u;
        for(Iterator iterator2 = instructions.iterator(); iterator2.hasNext(); generateInstruction(mv, (Inst)u))
        {
            u = (Unit)iterator2.next();
            if(branchTargetLabels.containsKey(u))
                mv.visitLabel((Label)branchTargetLabels.get(u));
            generateTagsForUnit(mv, u);
        }

        if(Options.v().write_local_annotations())
        {
            Label endLabel = new Label();
            mv.visitLabel(endLabel);
            Iterator iterator3 = body.getLocals().iterator();
            do
            {
                if(!iterator3.hasNext())
                    break;
                Local local = (Local)iterator3.next();
                Integer slot = (Integer)localToSlot.get(local);
                if(slot != null)
                {
                    BafLocal l = (BafLocal)local;
                    Local jimpleLocal = l.getOriginalLocal();
                    if(jimpleLocal != null)
                        mv.visitLocalVariable(jimpleLocal.getName(), ASMBackendUtils.toTypeDesc(jimpleLocal.getType()), null, startLabel, endLabel, slot.intValue());
                }
            } while(true);
        }
    }

    protected void generateTagsForUnit(MethodVisitor mv, Unit u)
    {
        LineNumberTag lnt = (LineNumberTag)u.getTag("LineNumberTag");
        if(lnt != null)
        {
            Label l;
            if(branchTargetLabels.containsKey(u))
            {
                l = (Label)branchTargetLabels.get(u);
            } else
            {
                l = new Label();
                mv.visitLabel(l);
            }
            mv.visitLineNumber(lnt.getLineNumber(), l);
        }
    }

    protected void generateInstruction(final MethodVisitor mv, Inst inst)
    {
        inst.apply(new InstSwitch() {

            public void caseReturnVoidInst(ReturnVoidInst i)
            {
                mv.visitInsn(177);
            }

            public void caseReturnInst(ReturnInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitInsn(176);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(172);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(172);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(172);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(175);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(174);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(172);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(173);
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitInsn(176);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(172);
                    }

                    public void caseNullType(NullType t)
                    {
                        mv.visitInsn(176);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("Invalid return type ").append(t.toString()).toString());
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
                mv.visitInsn(0);
            }

            public void caseJSRInst(JSRInst i)
            {
                mv.visitJumpInsn(168, getBranchTargetLabel(i.getTarget()));
            }

            public void casePushInst(PushInst i)
            {
                Constant c = i.getConstant();
                if(c instanceof IntConstant)
                {
                    int v = ((IntConstant)c).value;
                    switch(v)
                    {
                    case -1: 
                        mv.visitInsn(2);
                        break;

                    case 0: // '\0'
                        mv.visitInsn(3);
                        break;

                    case 1: // '\001'
                        mv.visitInsn(4);
                        break;

                    case 2: // '\002'
                        mv.visitInsn(5);
                        break;

                    case 3: // '\003'
                        mv.visitInsn(6);
                        break;

                    case 4: // '\004'
                        mv.visitInsn(7);
                        break;

                    case 5: // '\005'
                        mv.visitInsn(8);
                        break;

                    default:
                        if(v >= -128 && v <= 127)
                            mv.visitIntInsn(16, v);
                        else
                        if(v >= -32768 && v <= 32767)
                            mv.visitIntInsn(17, v);
                        else
                            mv.visitLdcInsn(Integer.valueOf(v));
                        break;
                    }
                } else
                if(c instanceof StringConstant)
                    mv.visitLdcInsn(((StringConstant)c).value);
                else
                if(c instanceof ClassConstant)
                    mv.visitLdcInsn(org.objectweb.asm.Type.getType(((ClassConstant)c).getValue()));
                else
                if(c instanceof DoubleConstant)
                {
                    double v = ((DoubleConstant)c).value;
                    if((new Double(v)).equals(Double.valueOf(0.0D)))
                        mv.visitInsn(14);
                    else
                    if(v == 1.0D)
                        mv.visitInsn(15);
                    else
                        mv.visitLdcInsn(Double.valueOf(v));
                } else
                if(c instanceof FloatConstant)
                {
                    float v = ((FloatConstant)c).value;
                    if((new Float(v)).equals(Float.valueOf(0.0F)))
                        mv.visitInsn(11);
                    else
                    if(v == 1.0F)
                        mv.visitInsn(12);
                    else
                    if(v == 2.0F)
                        mv.visitInsn(13);
                    else
                        mv.visitLdcInsn(Float.valueOf(v));
                } else
                if(c instanceof LongConstant)
                {
                    long v = ((LongConstant)c).value;
                    if(v == 0L)
                        mv.visitInsn(9);
                    else
                    if(v == 1L)
                        mv.visitInsn(10);
                    else
                        mv.visitLdcInsn(Long.valueOf(v));
                } else
                if(c instanceof NullConstant)
                    mv.visitInsn(1);
                else
                if(c instanceof MethodHandle)
                {
                    Handle handle;
                    if(((MethodHandle)c).isMethodRef())
                    {
                        SootMethodRef methodRef = ((MethodHandle)c).getMethodRef();
                        handle = new Handle(((MethodHandle)c).getKind(), ASMBackendUtils.slashify(methodRef.declaringClass().getName()), methodRef.name(), ASMBackendUtils.toTypeDesc(methodRef), methodRef.declaringClass().isInterface());
                    } else
                    {
                        SootFieldRef fieldRef = ((MethodHandle)c).getFieldRef();
                        handle = new Handle(((MethodHandle)c).getKind(), ASMBackendUtils.slashify(fieldRef.declaringClass().getName()), fieldRef.name(), ASMBackendUtils.toTypeDesc(fieldRef.type()), fieldRef.declaringClass().isInterface());
                    }
                    mv.visitLdcInsn(handle);
                } else
                {
                    throw new RuntimeException("unsupported opcode");
                }
            }

            public void casePopInst(PopInst i)
            {
                if(i.getWordCount() == 2)
                    mv.visitInsn(88);
                else
                    mv.visitInsn(87);
            }

            public void caseIdentityInst(IdentityInst i)
            {
                Value l = i.getLeftOp();
                Value r = i.getRightOp();
                if((r instanceof CaughtExceptionRef) && (l instanceof Local))
                    mv.visitVarInsn(58, ((Integer)localToSlot.get((Local)l)).intValue());
            }

            public void caseStoreInst(StoreInst i)
            {
                final int slot = ((Integer)localToSlot.get(i.getLocal())).intValue();
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitVarInsn(58, slot);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitVarInsn(54, slot);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitVarInsn(54, slot);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitVarInsn(54, slot);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitVarInsn(57, slot);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitVarInsn(56, slot);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitVarInsn(54, slot);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitVarInsn(55, slot);
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitVarInsn(58, slot);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitVarInsn(54, slot);
                    }

                    public void caseStmtAddressType(StmtAddressType t)
                    {
                        throw new RuntimeException("JSR not supported, use recent Java compiler!");
                    }

                    public void caseNullType(NullType t)
                    {
                        mv.visitVarInsn(58, slot);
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

            public void caseGotoInst(GotoInst i)
            {
                mv.visitJumpInsn(167, getBranchTargetLabel(i.getTarget()));
            }

            public void caseLoadInst(LoadInst i)
            {
                final int slot = ((Integer)localToSlot.get(i.getLocal())).intValue();
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitVarInsn(25, slot);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitVarInsn(21, slot);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitVarInsn(21, slot);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitVarInsn(21, slot);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitVarInsn(24, slot);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitVarInsn(23, slot);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitVarInsn(21, slot);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitVarInsn(22, slot);
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitVarInsn(25, slot);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitVarInsn(21, slot);
                    }

                    public void caseNullType(NullType t)
                    {
                        mv.visitVarInsn(25, slot);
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

            public void caseArrayWriteInst(ArrayWriteInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitInsn(83);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(84);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(84);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(85);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(82);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(81);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(79);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(80);
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitInsn(83);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(86);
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

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitInsn(50);
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(51);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(51);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(52);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(49);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(48);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(46);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(47);
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitInsn(50);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(53);
                    }

                    public void caseNullType(NullType t)
                    {
                        mv.visitInsn(50);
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

            public void caseIfNullInst(IfNullInst i)
            {
                mv.visitJumpInsn(198, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfNonNullInst(IfNonNullInst i)
            {
                mv.visitJumpInsn(199, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfEqInst(IfEqInst i)
            {
                mv.visitJumpInsn(153, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfNeInst(IfNeInst i)
            {
                mv.visitJumpInsn(154, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfGtInst(IfGtInst i)
            {
                mv.visitJumpInsn(157, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfGeInst(IfGeInst i)
            {
                mv.visitJumpInsn(156, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfLtInst(IfLtInst i)
            {
                mv.visitJumpInsn(155, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfLeInst(IfLeInst i)
            {
                mv.visitJumpInsn(158, getBranchTargetLabel(i.getTarget()));
            }

            public void caseIfCmpEqInst(final IfCmpEqInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitJumpInsn(165, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitJumpInsn(159, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitJumpInsn(159, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitJumpInsn(159, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(152);
                        mv.visitJumpInsn(153, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(150);
                        mv.visitJumpInsn(153, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitJumpInsn(159, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(148);
                        mv.visitJumpInsn(153, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitJumpInsn(165, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitJumpInsn(159, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseNullType(NullType t)
                    {
                        mv.visitJumpInsn(165, getBranchTargetLabel(i.getTarget()));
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

                    public void caseArrayType(ArrayType t)
                    {
                        mv.visitJumpInsn(166, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitJumpInsn(160, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitJumpInsn(160, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitJumpInsn(160, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(152);
                        mv.visitJumpInsn(154, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(150);
                        mv.visitJumpInsn(154, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitJumpInsn(160, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(148);
                        mv.visitJumpInsn(154, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseRefType(RefType t)
                    {
                        mv.visitJumpInsn(166, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitJumpInsn(160, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseNullType(NullType t)
                    {
                        mv.visitJumpInsn(166, getBranchTargetLabel(i.getTarget()));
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

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitJumpInsn(163, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitJumpInsn(163, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitJumpInsn(163, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(152);
                        mv.visitJumpInsn(157, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(150);
                        mv.visitJumpInsn(157, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitJumpInsn(163, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(148);
                        mv.visitJumpInsn(157, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitJumpInsn(163, getBranchTargetLabel(i.getTarget()));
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

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitJumpInsn(162, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitJumpInsn(162, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitJumpInsn(162, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(152);
                        mv.visitJumpInsn(156, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(150);
                        mv.visitJumpInsn(156, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitJumpInsn(162, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(148);
                        mv.visitJumpInsn(156, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitJumpInsn(162, getBranchTargetLabel(i.getTarget()));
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

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitJumpInsn(161, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitJumpInsn(161, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitJumpInsn(161, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(152);
                        mv.visitJumpInsn(155, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(150);
                        mv.visitJumpInsn(155, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitJumpInsn(161, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(148);
                        mv.visitJumpInsn(155, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitJumpInsn(161, getBranchTargetLabel(i.getTarget()));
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

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitJumpInsn(164, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitJumpInsn(164, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitJumpInsn(164, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(152);
                        mv.visitJumpInsn(158, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(150);
                        mv.visitJumpInsn(158, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitJumpInsn(164, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(148);
                        mv.visitJumpInsn(158, getBranchTargetLabel(i.getTarget()));
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitJumpInsn(164, getBranchTargetLabel(i.getTarget()));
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
                mv.visitFieldInsn(178, ASMBackendUtils.slashify(field.declaringClass().getName()), field.name(), ASMBackendUtils.toTypeDesc(field.type()));
            }

            public void caseStaticPutInst(StaticPutInst i)
            {
                SootFieldRef field = i.getFieldRef();
                mv.visitFieldInsn(179, ASMBackendUtils.slashify(field.declaringClass().getName()), field.name(), ASMBackendUtils.toTypeDesc(field.type()));
            }

            public void caseFieldGetInst(FieldGetInst i)
            {
                SootFieldRef field = i.getFieldRef();
                mv.visitFieldInsn(180, ASMBackendUtils.slashify(field.declaringClass().getName()), field.name(), ASMBackendUtils.toTypeDesc(field.type()));
            }

            public void caseFieldPutInst(FieldPutInst i)
            {
                SootFieldRef field = i.getFieldRef();
                mv.visitFieldInsn(181, ASMBackendUtils.slashify(field.declaringClass().getName()), field.name(), ASMBackendUtils.toTypeDesc(field.type()));
            }

            public void caseInstanceCastInst(InstanceCastInst i)
            {
                Type castType = i.getCastType();
                if(castType instanceof RefType)
                    mv.visitTypeInsn(192, ASMBackendUtils.slashify(((RefType)castType).getClassName()));
                else
                if(castType instanceof ArrayType)
                    mv.visitTypeInsn(192, ASMBackendUtils.toTypeDesc(castType));
            }

            public void caseInstanceOfInst(InstanceOfInst i)
            {
                Type checkType = i.getCheckType();
                if(checkType instanceof RefType)
                    mv.visitTypeInsn(193, ASMBackendUtils.slashify(((RefType)checkType).getClassName()));
                else
                if(checkType instanceof ArrayType)
                    mv.visitTypeInsn(193, ASMBackendUtils.toTypeDesc(checkType));
            }

            public void casePrimitiveCastInst(PrimitiveCastInst i)
            {
                final Type to = i.getToType();
                i.getFromType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        emitIntToTypeCast();
                    }

                    public void caseByteType(ByteType t)
                    {
                        emitIntToTypeCast();
                    }

                    public void caseCharType(CharType t)
                    {
                        emitIntToTypeCast();
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        if(IntType.v().equals(to))
                            mv.visitInsn(142);
                        else
                        if(LongType.v().equals(to))
                            mv.visitInsn(143);
                        else
                        if(FloatType.v().equals(to))
                            mv.visitInsn(144);
                        else
                            throw new RuntimeException("invalid to-type from double");
                    }

                    public void caseFloatType(FloatType t)
                    {
                        if(IntType.v().equals(to))
                            mv.visitInsn(139);
                        else
                        if(LongType.v().equals(to))
                            mv.visitInsn(140);
                        else
                        if(DoubleType.v().equals(to))
                            mv.visitInsn(141);
                        else
                            throw new RuntimeException("invalid to-type from float");
                    }

                    public void caseIntType(IntType t)
                    {
                        emitIntToTypeCast();
                    }

                    public void caseLongType(LongType t)
                    {
                        if(IntType.v().equals(to))
                            mv.visitInsn(136);
                        else
                        if(FloatType.v().equals(to))
                            mv.visitInsn(137);
                        else
                        if(DoubleType.v().equals(to))
                            mv.visitInsn(138);
                        else
                            throw new RuntimeException("invalid to-type from long");
                    }

                    public void caseShortType(ShortType t)
                    {
                        emitIntToTypeCast();
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException((new StringBuilder()).append("invalid from-type: ").append(t).toString());
                    }

                    private void emitIntToTypeCast()
                    {
                        if(ByteType.v().equals(to))
                            mv.visitInsn(145);
                        else
                        if(CharType.v().equals(to))
                            mv.visitInsn(146);
                        else
                        if(ShortType.v().equals(to))
                            mv.visitInsn(147);
                        else
                        if(FloatType.v().equals(to))
                            mv.visitInsn(134);
                        else
                        if(LongType.v().equals(to))
                            mv.visitInsn(133);
                        else
                        if(DoubleType.v().equals(to))
                            mv.visitInsn(135);
                        else
                        if(!IntType.v().equals(to) && !BooleanType.v().equals(to))
                            throw new RuntimeException("invalid to-type from int");
                    }

                    final Type val$to;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        to = type;
                        super();
                    }
                }
);
            }

            public void caseDynamicInvokeInst(DynamicInvokeInst i)
            {
                List args = i.getBootstrapArgs();
                final Object argsArray[] = new Object[args.size()];
                int index = 0;
                for(Iterator iterator = args.iterator(); iterator.hasNext();)
                {
                    Value v = (Value)iterator.next();
                    final int j = index;
                    v.apply(new ConstantSwitch() {

                        public void defaultCase(Object object)
                        {
                            throw new RuntimeException("Unexpected constant type!");
                        }

                        public void caseStringConstant(StringConstant v)
                        {
                            argsArray[j] = v.value;
                        }

                        public void caseNullConstant(NullConstant v)
                        {
                            throw new RuntimeException("Unexpected NullType as argument-type in invokedynamic!");
                        }

                        public void caseMethodHandle(MethodHandle handle)
                        {
                            if(handle.isMethodRef())
                            {
                                SootMethodRef methodRef = handle.getMethodRef();
                                argsArray[j] = new Handle(handle.getKind(), ASMBackendUtils.slashify(methodRef.declaringClass().getName()), methodRef.name(), ASMBackendUtils.toTypeDesc(methodRef), methodRef.declaringClass().isInterface());
                            } else
                            {
                                SootFieldRef fieldRef = handle.getFieldRef();
                                argsArray[j] = new Handle(handle.getKind(), ASMBackendUtils.slashify(fieldRef.declaringClass().getName()), fieldRef.name(), ASMBackendUtils.toTypeDesc(fieldRef.type()), fieldRef.declaringClass().isInterface());
                            }
                        }

                        public void caseMethodType(MethodType type)
                        {
                            argsArray[j] = org.objectweb.asm.Type.getType(ASMBackendUtils.toTypeDesc(type.getParameterTypes(), type.getReturnType()));
                        }

                        public void caseLongConstant(LongConstant v)
                        {
                            argsArray[j] = Long.valueOf(v.value);
                        }

                        public void caseIntConstant(IntConstant v)
                        {
                            argsArray[j] = Integer.valueOf(v.value);
                        }

                        public void caseFloatConstant(FloatConstant v)
                        {
                            argsArray[j] = Float.valueOf(v.value);
                        }

                        public void caseDoubleConstant(DoubleConstant v)
                        {
                            argsArray[j] = Double.valueOf(v.value);
                        }

                        public void caseClassConstant(ClassConstant v)
                        {
                            argsArray[j] = org.objectweb.asm.Type.getType(v.getValue());
                        }

                        final Object val$argsArray[];
                        final int val$j;
                        final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        argsArray = aobj;
                        j = i;
                        super();
                    }
                    }
);
                    index++;
                }

                SootMethodRef m = i.getMethodRef();
                SootMethodRef bsm = i.getBootstrapMethodRef();
                mv.visitInvokeDynamicInsn(m.name(), ASMBackendUtils.toTypeDesc(m), new Handle(i.getHandleTag(), ASMBackendUtils.slashify(bsm.declaringClass().getName()), bsm.name(), ASMBackendUtils.toTypeDesc(bsm), bsm.declaringClass().isInterface()), argsArray);
            }

            public void caseStaticInvokeInst(StaticInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                mv.visitMethodInsn(184, ASMBackendUtils.slashify(m.declaringClass().getName()), m.name(), ASMBackendUtils.toTypeDesc(m), m.declaringClass().isInterface() && !m.isStatic());
            }

            public void caseVirtualInvokeInst(VirtualInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                mv.visitMethodInsn(182, ASMBackendUtils.slashify(m.declaringClass().getName()), m.name(), ASMBackendUtils.toTypeDesc(m), m.declaringClass().isInterface());
            }

            public void caseInterfaceInvokeInst(InterfaceInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                SootClass declaration = m.declaringClass();
                boolean isInterface = true;
                if(!declaration.isPhantom() && !declaration.isInterface())
                    isInterface = false;
                mv.visitMethodInsn(185, ASMBackendUtils.slashify(declaration.getName()), m.name(), ASMBackendUtils.toTypeDesc(m), isInterface);
            }

            public void caseSpecialInvokeInst(SpecialInvokeInst i)
            {
                SootMethodRef m = i.getMethodRef();
                mv.visitMethodInsn(183, ASMBackendUtils.slashify(m.declaringClass().getName()), m.name(), ASMBackendUtils.toTypeDesc(m), m.declaringClass().isInterface());
            }

            public void caseThrowInst(ThrowInst i)
            {
                mv.visitInsn(191);
            }

            public void caseAddInst(AddInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(96);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(96);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(96);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(99);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(98);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(96);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(97);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(96);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseAndInst(AndInst i)
            {
                if(i.getOpType().equals(LongType.v()))
                    mv.visitInsn(127);
                else
                    mv.visitInsn(126);
            }

            public void caseOrInst(OrInst i)
            {
                if(i.getOpType().equals(LongType.v()))
                    mv.visitInsn(129);
                else
                    mv.visitInsn(128);
            }

            public void caseXorInst(XorInst i)
            {
                if(i.getOpType().equals(LongType.v()))
                    mv.visitInsn(131);
                else
                    mv.visitInsn(130);
            }

            public void caseArrayLengthInst(ArrayLengthInst i)
            {
                mv.visitInsn(190);
            }

            public void caseCmpInst(CmpInst i)
            {
                mv.visitInsn(148);
            }

            public void caseCmpgInst(CmpgInst i)
            {
                if(i.getOpType().equals(FloatType.v()))
                    mv.visitInsn(150);
                else
                    mv.visitInsn(152);
            }

            public void caseCmplInst(CmplInst i)
            {
                if(i.getOpType().equals(FloatType.v()))
                    mv.visitInsn(149);
                else
                    mv.visitInsn(151);
            }

            public void caseDivInst(DivInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(108);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(108);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(108);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(111);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(110);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(108);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(109);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(108);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseIncInst(IncInst i)
            {
                if(((ValueBox)i.getUseBoxes().get(0)).getValue() != ((ValueBox)i.getDefBoxes().get(0)).getValue())
                    throw new RuntimeException("iinc def and use boxes don't match");
                if(i.getConstant() instanceof IntConstant)
                    mv.visitIincInsn(((Integer)localToSlot.get(i.getLocal())).intValue(), ((IntConstant)i.getConstant()).value);
                else
                    throw new RuntimeException("Wrong constant type for increment!");
            }

            public void caseMulInst(MulInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(104);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(104);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(104);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(107);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(106);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(104);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(105);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(104);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseRemInst(RemInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(112);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(112);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(112);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(115);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(114);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(112);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(113);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(112);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseSubInst(SubInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(100);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(100);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(100);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(103);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(102);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(100);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(101);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(100);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseShlInst(ShlInst i)
            {
                if(i.getOpType().equals(LongType.v()))
                    mv.visitInsn(121);
                else
                    mv.visitInsn(120);
            }

            public void caseShrInst(ShrInst i)
            {
                if(i.getOpType().equals(LongType.v()))
                    mv.visitInsn(123);
                else
                    mv.visitInsn(122);
            }

            public void caseUshrInst(UshrInst i)
            {
                if(i.getOpType().equals(LongType.v()))
                    mv.visitInsn(125);
                else
                    mv.visitInsn(124);
            }

            public void caseNewInst(NewInst i)
            {
                mv.visitTypeInsn(187, ASMBackendUtils.slashify(i.getBaseType().getClassName()));
            }

            public void caseNegInst(NegInst i)
            {
                i.getOpType().apply(new TypeSwitch() {

                    public void caseBooleanType(BooleanType t)
                    {
                        mv.visitInsn(116);
                    }

                    public void caseByteType(ByteType t)
                    {
                        mv.visitInsn(116);
                    }

                    public void caseCharType(CharType t)
                    {
                        mv.visitInsn(116);
                    }

                    public void caseDoubleType(DoubleType t)
                    {
                        mv.visitInsn(119);
                    }

                    public void caseFloatType(FloatType t)
                    {
                        mv.visitInsn(118);
                    }

                    public void caseIntType(IntType t)
                    {
                        mv.visitInsn(116);
                    }

                    public void caseLongType(LongType t)
                    {
                        mv.visitInsn(117);
                    }

                    public void caseShortType(ShortType t)
                    {
                        mv.visitInsn(116);
                    }

                    public void defaultCase(Type t)
                    {
                        throw new RuntimeException("invalid type");
                    }

                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                    }
                }
);
            }

            public void caseSwapInst(SwapInst i)
            {
                mv.visitInsn(95);
            }

            public void caseDup1Inst(Dup1Inst i)
            {
                if(ASMBackendUtils.sizeOfType(i.getOp1Type()) == 2)
                    mv.visitInsn(92);
                else
                    mv.visitInsn(89);
            }

            public void caseDup2Inst(Dup2Inst i)
            {
                Type firstOpType = i.getOp1Type();
                Type secondOpType = i.getOp2Type();
                if(ASMBackendUtils.sizeOfType(firstOpType) == 2)
                {
                    mv.visitInsn(92);
                    if(ASMBackendUtils.sizeOfType(secondOpType) == 2)
                        mv.visitInsn(92);
                    else
                        mv.visitInsn(89);
                } else
                if(ASMBackendUtils.sizeOfType(secondOpType) == 2)
                {
                    mv.visitInsn(89);
                    mv.visitInsn(92);
                } else
                {
                    mv.visitInsn(92);
                }
            }

            public void caseDup1_x1Inst(Dup1_x1Inst i)
            {
                Type opType = i.getOp1Type();
                Type underType = i.getUnder1Type();
                if(ASMBackendUtils.sizeOfType(opType) == 2)
                {
                    if(ASMBackendUtils.sizeOfType(underType) == 2)
                        mv.visitInsn(94);
                    else
                        mv.visitInsn(93);
                } else
                if(ASMBackendUtils.sizeOfType(underType) == 2)
                    mv.visitInsn(91);
                else
                    mv.visitInsn(90);
            }

            public void caseDup1_x2Inst(Dup1_x2Inst i)
            {
                int toSkip = ASMBackendUtils.sizeOfType(i.getUnder1Type()) + ASMBackendUtils.sizeOfType(i.getUnder2Type());
                if(ASMBackendUtils.sizeOfType(i.getOp1Type()) == 2)
                {
                    if(toSkip == 2)
                        mv.visitInsn(94);
                    else
                        throw new RuntimeException("magic not implemented yet");
                } else
                if(toSkip == 2)
                    mv.visitInsn(91);
                else
                    throw new RuntimeException("magic not implemented yet");
            }

            public void caseDup2_x1Inst(Dup2_x1Inst i)
            {
                int toDup = ASMBackendUtils.sizeOfType(i.getOp1Type()) + ASMBackendUtils.sizeOfType(i.getOp2Type());
                if(toDup == 2)
                {
                    if(ASMBackendUtils.sizeOfType(i.getUnder1Type()) == 2)
                        mv.visitInsn(94);
                    else
                        mv.visitInsn(93);
                } else
                {
                    throw new RuntimeException("magic not implemented yet");
                }
            }

            public void caseDup2_x2Inst(Dup2_x2Inst i)
            {
                int toDup = ASMBackendUtils.sizeOfType(i.getOp1Type()) + ASMBackendUtils.sizeOfType(i.getOp2Type());
                int toSkip = ASMBackendUtils.sizeOfType(i.getUnder1Type()) + ASMBackendUtils.sizeOfType(i.getUnder2Type());
                if(toDup > 2 || toSkip > 2)
                    throw new RuntimeException("magic not implemented yet");
                if(toDup == 2 && toSkip == 2)
                    mv.visitInsn(94);
                else
                    throw new RuntimeException("VoidType not allowed in Dup2_x2 Instruction");
            }

            public void caseNewArrayInst(NewArrayInst i)
            {
                Type t = i.getBaseType();
                if(t instanceof RefType)
                    mv.visitTypeInsn(189, ASMBackendUtils.slashify(((RefType)t).getClassName()));
                else
                if(t instanceof ArrayType)
                {
                    mv.visitTypeInsn(189, ASMBackendUtils.toTypeDesc(t));
                } else
                {
                    int type;
                    if(BooleanType.v().equals(t))
                        type = 4;
                    else
                    if(CharType.v().equals(t))
                        type = 5;
                    else
                    if(FloatType.v().equals(t))
                        type = 6;
                    else
                    if(DoubleType.v().equals(t))
                        type = 7;
                    else
                    if(ByteType.v().equals(t))
                        type = 8;
                    else
                    if(ShortType.v().equals(t))
                        type = 9;
                    else
                    if(IntType.v().equals(t))
                        type = 10;
                    else
                    if(LongType.v().equals(t))
                        type = 11;
                    else
                        throw new RuntimeException("invalid type");
                    mv.visitIntInsn(188, type);
                }
            }

            public void caseNewMultiArrayInst(NewMultiArrayInst i)
            {
                mv.visitMultiANewArrayInsn(ASMBackendUtils.toTypeDesc(i.getBaseType()), i.getDimensionCount());
            }

            public void caseLookupSwitchInst(LookupSwitchInst i)
            {
                List values = i.getLookupValues();
                List targets = i.getTargets();
                int size = values.size();
                int keys[] = new int[size];
                Label labels[] = new Label[size];
                for(int j = 0; j < size; j++)
                {
                    keys[j] = ((IntConstant)values.get(j)).value;
                    labels[j] = (Label)branchTargetLabels.get(targets.get(j));
                }

                mv.visitLookupSwitchInsn((Label)branchTargetLabels.get(i.getDefaultTarget()), keys, labels);
            }

            public void caseTableSwitchInst(TableSwitchInst i)
            {
                List targets = i.getTargets();
                int size = targets.size();
                Label labels[] = new Label[size];
                for(int j = 0; j < size; j++)
                    labels[j] = (Label)branchTargetLabels.get(targets.get(j));

                mv.visitTableSwitchInsn(i.getLowIndex(), i.getHighIndex(), (Label)branchTargetLabels.get(i.getDefaultTarget()), labels);
            }

            public void caseEnterMonitorInst(EnterMonitorInst i)
            {
                mv.visitInsn(194);
            }

            public void caseExitMonitorInst(ExitMonitorInst i)
            {
                mv.visitInsn(195);
            }

            final MethodVisitor val$mv;
            final BafASMBackend this$0;

            
            {
                this.this$0 = BafASMBackend.this;
                mv = methodvisitor;
                super();
            }
        }
);
    }

    protected final Map branchTargetLabels = new HashMap();
    protected final Map localToSlot = new HashMap();
}
