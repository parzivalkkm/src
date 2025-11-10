// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StackTypesValidator.java

package soot.baf.toolkits.base;

import java.util.*;
import soot.*;
import soot.baf.*;
import soot.jimple.IdentityRef;
import soot.toolkits.exceptions.PedanticThrowAnalysis;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.ForwardFlowAnalysis;
import soot.util.Chain;
import soot.validation.BodyValidator;
import soot.validation.ValidationException;

// Referenced classes of package soot.baf.toolkits.base:
//            OpStackCalculator

public final class StackTypesValidator extends Enum
    implements BodyValidator
{
    private static final class VMStateAnalysis extends ForwardFlowAnalysis
    {

        protected static Type canonicalize(Type t)
        {
            return !(t instanceof RefLikeType) && !(t instanceof NullType) ? (t instanceof IntegerType) ? TYPE_INT : t : TYPE_REF;
        }

        protected static int typeToBits(Type type)
        {
            if(type == TYPE_UNK)
                return 0;
            if(type == TYPE_INT || (type instanceof IntegerType))
                return 2;
            if(type == TYPE_REF || (type instanceof RefLikeType) || (type instanceof NullType))
                return 1;
            if(type == TYPE_DUB)
                return 3;
            if(type == TYPE_FLT)
                return 4;
            if(type == TYPE_LNG)
                return 5;
            if(type == TYPE_ERR)
                return 7;
            else
                throw new IllegalArgumentException(Objects.toString(type));
        }

        protected static Type bitsToType(int bits)
        {
            switch(bits)
            {
            case 0: // '\0'
                return TYPE_UNK;

            case 1: // '\001'
                return TYPE_REF;

            case 2: // '\002'
                return TYPE_INT;

            case 3: // '\003'
                return TYPE_DUB;

            case 4: // '\004'
                return TYPE_FLT;

            case 5: // '\005'
                return TYPE_LNG;

            case 7: // '\007'
                return TYPE_ERR;

            case 6: // '\006'
            default:
                throw new IllegalArgumentException(Integer.toString(bits));
            }
        }

        protected static String toString(Type t)
        {
            return t != TYPE_REF ? t.toString() : "RefType";
        }

        protected int indexOf(Local loc)
        {
            Integer idx = (Integer)varToIdx.get(loc);
            if(!$assertionsDisabled && idx == null)
                throw new AssertionError((new StringBuilder()).append("Unrecognized Local: ").append(loc).toString());
            else
                return idx.intValue();
        }

        protected Type peekStackAt(Unit u)
        {
            try
            {
                return (Type)((Stack)opStacks.get(u)).peek();
            }
            catch(EmptyStackException ex)
            {
                exceptions.add(new ValidationException(u, "Stack is empty!"));
            }
            return ErroneousType.v();
        }

        protected void flowThrough(BitArray in, Unit u, BitArray out)
        {
            if(!$assertionsDisabled && !(u instanceof Inst))
                throw new AssertionError();
            copy(in, out);
            if(u instanceof IdentityInst)
            {
                IdentityInst i = (IdentityInst)u;
                if(!$assertionsDisabled && !(i.getLeftOp() instanceof Local))
                    throw new AssertionError();
                if(!$assertionsDisabled && !(i.getRightOp() instanceof IdentityRef))
                    throw new AssertionError();
                int x = indexOf((Local)i.getLeftOp());
                out.set(x, merge(out.get(x), typeToBits(i.getRightOp().getType()), u));
            } else
            if(u instanceof StoreInst)
            {
                StoreInst i = (StoreInst)u;
                int x = indexOf(i.getLocal());
                out.set(x, merge(out.get(x), typeToBits(peekStackAt(u)), u));
            }
        }

        protected BitArray newInitialFlow()
        {
            return initFlow.clone();
        }

        protected boolean omissible(Unit u)
        {
            return !(u instanceof IdentityInst) && !(u instanceof StoreInst);
        }

        protected void copy(BitArray in, BitArray out)
        {
            in.copyTo(out);
        }

        protected void merge(BitArray in1, BitArray in2, BitArray out)
        {
            merge(((Unit) (null)), in1, in2, out);
        }

        protected void merge(Unit successor, BitArray in1, BitArray in2, BitArray out)
        {
            if(in1.equals(in2))
            {
                copy(in1, out);
            } else
            {
                int i = 0;
                for(int e = varToIdx.size(); i < e; i++)
                    out.set(i, merge(in1.get(i), in2.get(i), successor));

            }
        }

        private int merge(int in1, int in2, Unit u)
        {
            if(in1 == in2)
                return in1;
            if(in1 == 0)
                return in2;
            if(in2 == 0)
                return in1;
            if(in1 == 7 || in2 == 7)
            {
                return 7;
            } else
            {
                exceptions.add(new ValidationException(u, (new StringBuilder()).append("Ambiguous type: '").append(toString(bitsToType(in1))).append("' vs '").append(toString(bitsToType(in2))).append("'").toString()));
                return 7;
            }
        }

        public InstSwitch createVerifier()
        {
            return new InstSwitch() {

                private void checkType(Inst i, Type expect, Type actual)
                {
                    Type canonExpect = VMStateAnalysis.canonicalize(expect);
                    Type canonActual = VMStateAnalysis.canonicalize(actual);
                    if(!Objects.equals(canonExpect, canonActual))
                        exceptions.add(new ValidationException(i, (new StringBuilder()).append("Expected ").append(VMStateAnalysis.toString(canonExpect)).append(" but found ").append(VMStateAnalysis.toString(canonActual)).toString()));
                }

                private void checkStack1(Inst i, Type expect)
                {
                    checkType(i, expect, peekStackAt(i));
                }

                private void checkStack2(Inst i, Type expect)
                {
                    checkStackN(i, expect, 2);
                }

                private void checkStack2(Inst i, Type expect1, Type expect2)
                {
                    Stack stk = (Stack)opStacks.get(i);
                    int idx = stk.size();
                    checkType(i, expect1, (Type)stk.elementAt(--idx));
                    checkType(i, expect2, (Type)stk.elementAt(--idx));
                }

                private void checkStack3(Inst i, Type expect1, Type expect2, Type expect3)
                {
                    Stack stk = (Stack)opStacks.get(i);
                    int idx = stk.size();
                    checkType(i, expect1, (Type)stk.elementAt(--idx));
                    checkType(i, expect2, (Type)stk.elementAt(--idx));
                    checkType(i, expect3, (Type)stk.elementAt(--idx));
                }

                private void checkStackN(Inst i, Type expect, int count)
                {
                    Stack stk = (Stack)opStacks.get(i);
                    int idx = stk.size();
                    for(int j = 0; j < count; j++)
                        checkType(i, expect, (Type)stk.elementAt(--idx));

                }

                public void caseIdentityInst(IdentityInst identityinst)
                {
                }

                public void caseNopInst(NopInst nopinst)
                {
                }

                public void caseGotoInst(GotoInst gotoinst)
                {
                }

                public void caseJSRInst(JSRInst i)
                {
                    throw new UnsupportedOperationException("deprecated bytecode");
                }

                public void caseReturnVoidInst(ReturnVoidInst returnvoidinst)
                {
                }

                public void caseReturnInst(ReturnInst i)
                {
                    checkStack1(i, i.getOpType());
                }

                public void casePushInst(PushInst pushinst)
                {
                }

                public void casePopInst(PopInst popinst)
                {
                }

                public void caseStoreInst(StoreInst i)
                {
                    checkStack1(i, i.getOpType());
                }

                public void caseLoadInst(LoadInst i)
                {
                    checkType(i, i.getOpType(), VMStateAnalysis.bitsToType(((BitArray)getFlowBefore(i)).get(indexOf(i.getLocal()))));
                }

                public void caseArrayWriteInst(ArrayWriteInst i)
                {
                    checkStack3(i, i.getOpType(), VMStateAnalysis.TYPE_INT, VMStateAnalysis.TYPE_REF);
                }

                public void caseArrayReadInst(ArrayReadInst i)
                {
                    checkStack2(i, VMStateAnalysis.TYPE_INT, VMStateAnalysis.TYPE_REF);
                }

                public void caseArrayLengthInst(ArrayLengthInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseNewArrayInst(NewArrayInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseNewMultiArrayInst(NewMultiArrayInst i)
                {
                    checkStackN(i, VMStateAnalysis.TYPE_INT, i.getDimensionCount());
                }

                public void caseIfNullInst(IfNullInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseIfNonNullInst(IfNonNullInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseIfEqInst(IfEqInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseIfNeInst(IfNeInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseIfGtInst(IfGtInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseIfGeInst(IfGeInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseIfLtInst(IfLtInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseIfLeInst(IfLeInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseIfCmpEqInst(IfCmpEqInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseIfCmpNeInst(IfCmpNeInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseIfCmpGtInst(IfCmpGtInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseIfCmpGeInst(IfCmpGeInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseIfCmpLtInst(IfCmpLtInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseIfCmpLeInst(IfCmpLeInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseCmpInst(CmpInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseCmpgInst(CmpgInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseCmplInst(CmplInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseStaticGetInst(StaticGetInst staticgetinst)
                {
                }

                public void caseStaticPutInst(StaticPutInst i)
                {
                    checkStack1(i, i.getFieldRef().type());
                }

                public void caseFieldGetInst(FieldGetInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseFieldPutInst(FieldPutInst i)
                {
                    checkStack2(i, i.getFieldRef().type(), VMStateAnalysis.TYPE_REF);
                }

                public void caseInstanceCastInst(InstanceCastInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseInstanceOfInst(InstanceOfInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void casePrimitiveCastInst(PrimitiveCastInst i)
                {
                    checkStack1(i, i.getFromType());
                }

                private void checkStackForParams(Inst i, List pTypes, Type baseType)
                {
                    Stack stk = (Stack)opStacks.get(i);
                    int idx = stk.size();
                    int numParams = pTypes.size();
                    if(numParams > 0)
                    {
                        Type t;
                        for(ListIterator it = pTypes.listIterator(numParams); it.hasPrevious(); checkType(i, t, (Type)stk.elementAt(--idx)))
                            t = (Type)it.previous();

                    }
                    if(baseType != null)
                        checkType(i, baseType, (Type)stk.elementAt(--idx));
                }

                public void caseDynamicInvokeInst(DynamicInvokeInst i)
                {
                    checkStackForParams(i, i.getMethodRef().getParameterTypes(), null);
                }

                public void caseStaticInvokeInst(StaticInvokeInst i)
                {
                    checkStackForParams(i, i.getMethodRef().getParameterTypes(), null);
                }

                public void caseVirtualInvokeInst(VirtualInvokeInst i)
                {
                    checkStackForParams(i, i.getMethodRef().getParameterTypes(), VMStateAnalysis.TYPE_REF);
                }

                public void caseInterfaceInvokeInst(InterfaceInvokeInst i)
                {
                    checkStackForParams(i, i.getMethodRef().getParameterTypes(), VMStateAnalysis.TYPE_REF);
                }

                public void caseSpecialInvokeInst(SpecialInvokeInst i)
                {
                    checkStackForParams(i, i.getMethodRef().getParameterTypes(), VMStateAnalysis.TYPE_REF);
                }

                public void caseThrowInst(ThrowInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseAndInst(AndInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseOrInst(OrInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseXorInst(XorInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseAddInst(AddInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseSubInst(SubInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseMulInst(MulInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseDivInst(DivInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseRemInst(RemInst i)
                {
                    checkStack2(i, i.getOpType());
                }

                public void caseShlInst(ShlInst i)
                {
                    checkStack2(i, VMStateAnalysis.TYPE_INT, i.getOpType());
                }

                public void caseShrInst(ShrInst i)
                {
                    checkStack2(i, VMStateAnalysis.TYPE_INT, i.getOpType());
                }

                public void caseUshrInst(UshrInst i)
                {
                    checkStack2(i, VMStateAnalysis.TYPE_INT, i.getOpType());
                }

                public void caseNegInst(NegInst i)
                {
                    checkStack1(i, i.getOpType());
                }

                public void caseIncInst(IncInst i)
                {
                    checkType(i, VMStateAnalysis.TYPE_INT, VMStateAnalysis.bitsToType(((BitArray)getFlowBefore(i)).get(indexOf(i.getLocal()))));
                }

                public void caseNewInst(NewInst newinst)
                {
                }

                public void caseSwapInst(SwapInst swapinst)
                {
                }

                public void caseDup1Inst(Dup1Inst dup1inst)
                {
                }

                public void caseDup2Inst(Dup2Inst dup2inst)
                {
                }

                public void caseDup1_x1Inst(Dup1_x1Inst dup1_x1inst)
                {
                }

                public void caseDup1_x2Inst(Dup1_x2Inst dup1_x2inst)
                {
                }

                public void caseDup2_x1Inst(Dup2_x1Inst dup2_x1inst)
                {
                }

                public void caseDup2_x2Inst(Dup2_x2Inst dup2_x2inst)
                {
                }

                public void caseLookupSwitchInst(LookupSwitchInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseTableSwitchInst(TableSwitchInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_INT);
                }

                public void caseEnterMonitorInst(EnterMonitorInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                public void caseExitMonitorInst(ExitMonitorInst i)
                {
                    checkStack1(i, VMStateAnalysis.TYPE_REF);
                }

                final VMStateAnalysis this$0;

                
                {
                    this.this$0 = VMStateAnalysis.this;
                    super();
                }
            }
;
        }

        protected volatile boolean omissible(Object obj)
        {
            return omissible((Unit)obj);
        }

        protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
        {
            flowThrough((BitArray)obj, (Unit)obj1, (BitArray)obj2);
        }

        protected volatile void copy(Object obj, Object obj1)
        {
            copy((BitArray)obj, (BitArray)obj1);
        }

        protected volatile void merge(Object obj, Object obj1, Object obj2, Object obj3)
        {
            merge((Unit)obj, (BitArray)obj1, (BitArray)obj2, (BitArray)obj3);
        }

        protected volatile void merge(Object obj, Object obj1, Object obj2)
        {
            merge((BitArray)obj, (BitArray)obj1, (BitArray)obj2);
        }

        protected volatile Object newInitialFlow()
        {
            return newInitialFlow();
        }

        protected static final Type TYPE_UNK = UnknownType.v();
        protected static final Type TYPE_REF = RefType.v();
        protected static final Type TYPE_INT = IntType.v();
        protected static final Type TYPE_DUB = DoubleType.v();
        protected static final Type TYPE_FLT = FloatType.v();
        protected static final Type TYPE_LNG = LongType.v();
        protected static final Type TYPE_ERR = ErroneousType.v();
        protected static final int TYPE_UNK_BITS = 0;
        protected static final int TYPE_ERR_BITS = 7;
        protected final List exceptions;
        protected final Map opStacks;
        protected final Map varToIdx;
        protected final BitArray initFlow;
        static final boolean $assertionsDisabled = !soot/baf/toolkits/base/StackTypesValidator.desiredAssertionStatus();


        public VMStateAnalysis(BafBody body, List exceptions)
        {
            super(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, PedanticThrowAnalysis.v(), false));
            this.exceptions = exceptions;
            opStacks = OpStackCalculator.calculateStacks(body);
            if(!$assertionsDisabled && !opStacks.keySet().equals(new HashSet(body.getUnits())))
                throw new AssertionError();
            HashMap varToIdx = new HashMap();
            int varNum = 0;
            Local l;
            for(Iterator iterator = body.getLocals().iterator(); iterator.hasNext(); varToIdx.put(l, Integer.valueOf(varNum++)))
                l = (Local)iterator.next();

            this.varToIdx = varToIdx;
            initFlow = new BitArray(varNum);
            doAnalysis();
        }
    }

    private static final class BitArray
        implements Cloneable
    {

        public int get(int index)
        {
            int arrIdx = index / 8;
            int bitShift = (index % 8) * 4;
            return data[arrIdx] >>> bitShift & 0xf;
        }

        public void set(int index, int value)
        {
            if((value & 0xf) != value)
            {
                throw new IllegalArgumentException((new StringBuilder()).append(value).append(" does not fit in ").append(4).append(" bits!").toString());
            } else
            {
                int arrIdx = index / 8;
                int bitShift = (index % 8) * 4;
                data[arrIdx] = data[arrIdx] & Integer.rotateLeft(-16, bitShift) | value << bitShift;
                return;
            }
        }

        public int hashCode()
        {
            return Arrays.hashCode(data);
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null || soot/baf/toolkits/base/StackTypesValidator$BitArray != obj.getClass())
            {
                return false;
            } else
            {
                BitArray other = (BitArray)obj;
                return Arrays.equals(data, other.data);
            }
        }

        public BitArray clone()
        {
            return new BitArray(data);
        }

        public void copyTo(BitArray dest)
        {
            if(this != dest)
            {
                if(!$assertionsDisabled && data.length != dest.data.length)
                    throw new AssertionError();
                System.arraycopy(data, 0, dest.data, 0, data.length);
            }
        }

        public volatile Object clone()
            throws CloneNotSupportedException
        {
            return clone();
        }

        public static final int BITS_PER_VAL = 4;
        public static final int VALS_PER_IDX = 8;
        public static final int VAL_MASK = 15;
        private final int data[];
        static final boolean $assertionsDisabled = !soot/baf/toolkits/base/StackTypesValidator.desiredAssertionStatus();


        public BitArray(int numValues)
        {
            if(!$assertionsDisabled && numValues < 0)
            {
                throw new AssertionError();
            } else
            {
                data = new int[numValues / 8 + (numValues % 8 != 0 ? 1 : 0)];
                return;
            }
        }

        private BitArray(int otherData[])
        {
            int count = otherData.length;
            int temp[] = new int[count];
            System.arraycopy(otherData, 0, temp, 0, count);
            data = temp;
        }
    }


    public static StackTypesValidator[] values()
    {
        return (StackTypesValidator[])$VALUES.clone();
    }

    public static StackTypesValidator valueOf(String name)
    {
        return (StackTypesValidator)Enum.valueOf(soot/baf/toolkits/base/StackTypesValidator, name);
    }

    private StackTypesValidator(String s, int i)
    {
        super(s, i);
    }

    public static StackTypesValidator v()
    {
        return INSTANCE;
    }

    public boolean isBasicValidator()
    {
        return false;
    }

    public void validate(Body body, List exceptions)
    {
        if(!$assertionsDisabled && !(body instanceof BafBody))
            throw new AssertionError();
        VMStateAnalysis a = new VMStateAnalysis((BafBody)body, exceptions);
        InstSwitch verif = a.createVerifier();
        Unit u;
        for(Iterator iterator = body.getUnits().iterator(); iterator.hasNext(); u.apply(verif))
            u = (Unit)iterator.next();

    }

    public volatile void validate(Object obj, List list)
    {
        validate((Body)obj, list);
    }

    public static final StackTypesValidator INSTANCE;
    private static final StackTypesValidator $VALUES[];
    static final boolean $assertionsDisabled = !soot/baf/toolkits/base/StackTypesValidator.desiredAssertionStatus();

    static 
    {
        INSTANCE = new StackTypesValidator("INSTANCE", 0);
        $VALUES = (new StackTypesValidator[] {
            INSTANCE
        });
    }
}
