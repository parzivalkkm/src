// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantArrayAnalysis.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.shimple.PhiExpr;
import soot.toolkits.graph.DirectedGraph;
import soot.toolkits.scalar.ForwardFlowAnalysis;
import soot.util.Chain;

public class ConstantArrayAnalysis extends ForwardFlowAnalysis
{
    public class ArrayState
    {

        public boolean equals(Object obj)
        {
            if(!(obj instanceof ArrayState))
            {
                return false;
            } else
            {
                ArrayState otherState = (ArrayState)obj;
                return active.equals(otherState.active) && Arrays.equals(state, otherState.state);
            }
        }

        public int hashCode()
        {
            int hash = 3;
            hash = 73 * hash + Arrays.deepHashCode(state);
            hash = 73 * hash + Objects.hashCode(active);
            return hash;
        }

        public void deepCloneLocalValueSlot(int localRef, int index)
        {
            state[localRef] = (ArrayTypesInternal)state[localRef].clone();
            state[localRef].typeState[index] = (BitSet)state[localRef].typeState[index].clone();
        }

        ArrayTypesInternal state[];
        BitSet active;
        final ConstantArrayAnalysis this$0;

        public ArrayState()
        {
            this.this$0 = ConstantArrayAnalysis.this;
            super();
            state = new ArrayTypesInternal[size];
            active = new BitSet(size);
        }
    }

    public static class ArrayTypes
    {

        public String toString()
        {
            return (new StringBuilder()).append("ArrayTypes [possibleSizes=").append(possibleSizes).append(", possibleTypes=").append(Arrays.toString(possibleTypes)).append("]").toString();
        }

        public Set possibleSizes;
        public Set possibleTypes[];

        public ArrayTypes()
        {
        }
    }

    private class ArrayTypesInternal
        implements Cloneable
    {

        public Object clone()
        {
            try
            {
                ArrayTypesInternal s = (ArrayTypesInternal)super.clone();
                s.sizeState = (BitSet)s.sizeState.clone();
                s.typeState = (BitSet[])s.typeState.clone();
                s.mustAssign = (BitSet)s.mustAssign.clone();
                return s;
            }
            catch(CloneNotSupportedException e)
            {
                throw new InternalError();
            }
        }

        public boolean equals(Object obj)
        {
            if(!(obj instanceof ArrayTypesInternal))
            {
                return false;
            } else
            {
                ArrayTypesInternal otherTypes = (ArrayTypesInternal)obj;
                return sizeState.equals(otherTypes.sizeState) && Arrays.equals(typeState, otherTypes.typeState) && mustAssign.equals(otherTypes.mustAssign);
            }
        }

        public int hashCode()
        {
            int hash = 5;
            hash = 59 * hash + Objects.hashCode(mustAssign);
            hash = 59 * hash + Arrays.deepHashCode(typeState);
            hash = 59 * hash + Objects.hashCode(sizeState);
            return hash;
        }

        BitSet mustAssign;
        BitSet typeState[];
        BitSet sizeState;
        final ConstantArrayAnalysis this$0;

        private ArrayTypesInternal()
        {
            this$0 = ConstantArrayAnalysis.this;
            super();
            sizeState = new BitSet(szSize);
        }

    }


    public ConstantArrayAnalysis(DirectedGraph graph, Body b)
    {
        super(graph);
        Local l;
        for(Iterator iterator = b.getLocals().iterator(); iterator.hasNext(); localToInt.put(l, Integer.valueOf(size++)))
            l = (Local)iterator.next();

        Iterator iterator1 = b.getUnits().iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit u = (Unit)iterator1.next();
            if(u instanceof DefinitionStmt)
            {
                Value rhs = ((DefinitionStmt)u).getRightOp();
                Type ty = rhs.getType();
                if(!typeToInt.containsKey(ty))
                {
                    int key = typeSize++;
                    typeToInt.put(ty, Integer.valueOf(key));
                    rvTypeToInt.put(Integer.valueOf(key), ty);
                }
                if(rhs instanceof NewArrayExpr)
                {
                    NewArrayExpr nae = (NewArrayExpr)rhs;
                    if(nae.getSize() instanceof IntConstant)
                    {
                        int sz = ((IntConstant)nae.getSize()).value;
                        if(!sizeToInt.containsKey(Integer.valueOf(sz)))
                        {
                            int key = szSize++;
                            sizeToInt.put(Integer.valueOf(sz), Integer.valueOf(key));
                            rvSizeToInt.put(Integer.valueOf(key), Integer.valueOf(sz));
                        }
                    }
                }
            }
        } while(true);
        doAnalysis();
    }

    protected void flowThrough(ArrayState in, Unit d, ArrayState out)
    {
        out.active.clear();
        out.active.or(in.active);
        out.state = (ArrayTypesInternal[])Arrays.copyOf(in.state, in.state.length);
        if(d instanceof DefinitionStmt)
        {
            DefinitionStmt ds = (DefinitionStmt)d;
            Value rhs = ds.getRightOp();
            Value lhs = ds.getLeftOp();
            if(rhs instanceof NewArrayExpr)
            {
                Local l = (Local)lhs;
                int varRef = ((Integer)localToInt.get(l)).intValue();
                out.active.set(varRef);
                Value naeSize = ((NewArrayExpr)rhs).getSize();
                if(naeSize instanceof IntConstant)
                {
                    int arraySize = ((IntConstant)naeSize).value;
                    out.state[varRef] = new ArrayTypesInternal();
                    out.state[varRef].sizeState.set(((Integer)sizeToInt.get(Integer.valueOf(arraySize))).intValue());
                    out.state[varRef].typeState = new BitSet[arraySize];
                    out.state[varRef].mustAssign = new BitSet(arraySize);
                    for(int i = 0; i < arraySize; i++)
                        out.state[varRef].typeState[i] = new BitSet(typeSize);

                } else
                {
                    out.state[varRef] = null;
                }
            } else
            if(lhs instanceof ArrayRef)
            {
                ArrayRef ar = (ArrayRef)lhs;
                int localRef = ((Integer)localToInt.get((Local)ar.getBase())).intValue();
                Value indexVal = ar.getIndex();
                if(!(indexVal instanceof IntConstant))
                {
                    out.state[localRef] = null;
                    out.active.set(localRef);
                } else
                if(out.state[localRef] != null)
                {
                    int index = ((IntConstant)indexVal).value;
                    if(!$assertionsDisabled && index >= out.state[localRef].typeState.length)
                        throw new AssertionError();
                    out.deepCloneLocalValueSlot(localRef, index);
                    if(!$assertionsDisabled && out.state[localRef].typeState[index] == null)
                        throw new AssertionError(d);
                    out.state[localRef].typeState[index].set(((Integer)typeToInt.get(rhs.getType())).intValue());
                    out.state[localRef].mustAssign.set(index);
                }
            } else
            if(lhs instanceof Local)
                if((rhs instanceof NullConstant) && (lhs.getType() instanceof ArrayType))
                {
                    int varRef = ((Integer)localToInt.get((Local)lhs)).intValue();
                    out.active.clear(varRef);
                    out.state[varRef] = null;
                } else
                if((rhs instanceof Local) && in.state[((Integer)localToInt.get((Local)rhs)).intValue()] != null && in.active.get(((Integer)localToInt.get((Local)rhs)).intValue()))
                {
                    int lhsRef = ((Integer)localToInt.get((Local)lhs)).intValue();
                    int rhsRef = ((Integer)localToInt.get((Local)rhs)).intValue();
                    out.active.set(lhsRef);
                    out.state[lhsRef] = in.state[rhsRef];
                    out.state[rhsRef] = null;
                } else
                if(rhs instanceof PhiExpr)
                {
                    PhiExpr rPhi = (PhiExpr)rhs;
                    int lhsRef = ((Integer)localToInt.get((Local)lhs)).intValue();
                    out.state[lhsRef] = null;
                    int i = 0;
                    List phiValues;
                    for(phiValues = rPhi.getValues(); i < phiValues.size(); i++)
                    {
                        int argRef = ((Integer)localToInt.get((Local)phiValues.get(i))).intValue();
                        if(!in.active.get(argRef))
                            continue;
                        out.active.set(lhsRef);
                        if(in.state[argRef] == null)
                        {
                            out.state[lhsRef] = null;
                            break;
                        }
                        if(out.state[lhsRef] == null)
                            out.state[lhsRef] = in.state[argRef];
                        else
                            out.state[lhsRef] = mergeTypeStates(in.state[argRef], out.state[lhsRef]);
                        out.state[argRef] = null;
                    }

                    for(; i < phiValues.size(); i++)
                    {
                        int argRef = ((Integer)localToInt.get((Local)phiValues.get(i))).intValue();
                        out.state[argRef] = null;
                    }

                } else
                {
                    int varRef = ((Integer)localToInt.get((Local)lhs)).intValue();
                    out.active.set(varRef);
                    out.state[varRef] = null;
                }
            Iterator iterator1 = rhs.getUseBoxes().iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                ValueBox b = (ValueBox)iterator1.next();
                Value v = b.getValue();
                if(v instanceof Local)
                {
                    Integer localRef = (Integer)localToInt.get((Local)v);
                    if(localRef != null)
                    {
                        int iLocalRef = localRef.intValue();
                        out.state[iLocalRef] = null;
                        out.active.set(iLocalRef);
                    }
                }
            } while(true);
            if(rhs instanceof Local)
            {
                Integer localRef = (Integer)localToInt.get((Local)rhs);
                if(localRef != null)
                {
                    int iLocalRef = localRef.intValue();
                    out.state[iLocalRef] = null;
                    out.active.set(iLocalRef);
                }
            }
        } else
        {
            Iterator iterator = d.getUseBoxes().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                ValueBox b = (ValueBox)iterator.next();
                Value v = b.getValue();
                if(v instanceof Local)
                {
                    Integer localRef = (Integer)localToInt.get((Local)v);
                    if(localRef != null)
                    {
                        int iLocalRef = localRef.intValue();
                        out.state[iLocalRef] = null;
                        out.active.set(iLocalRef);
                    }
                }
            } while(true);
        }
    }

    protected ArrayState newInitialFlow()
    {
        return new ArrayState();
    }

    protected void merge(ArrayState in1, ArrayState in2, ArrayState out)
    {
        out.active.clear();
        out.active.or(in1.active);
        out.active.or(in2.active);
        BitSet in2_excl = (BitSet)in2.active.clone();
        in2_excl.andNot(in1.active);
        for(int i = in1.active.nextSetBit(0); i >= 0; i = in1.active.nextSetBit(i + 1))
        {
            if(in1.state[i] == null)
            {
                out.state[i] = null;
                continue;
            }
            if(in2.active.get(i))
            {
                if(in2.state[i] == null)
                    out.state[i] = null;
                else
                    out.state[i] = mergeTypeStates(in1.state[i], in2.state[i]);
            } else
            {
                out.state[i] = in1.state[i];
            }
        }

        for(int i = in2_excl.nextSetBit(0); i >= 0; i = in2_excl.nextSetBit(i + 1))
            out.state[i] = in2.state[i];

    }

    private ArrayTypesInternal mergeTypeStates(ArrayTypesInternal a1, ArrayTypesInternal a2)
    {
        if(!$assertionsDisabled && (a1 == null || a2 == null))
            throw new AssertionError();
        ArrayTypesInternal toRet = new ArrayTypesInternal();
        toRet.sizeState.or(a1.sizeState);
        toRet.sizeState.or(a2.sizeState);
        int maxSize = Math.max(a1.typeState.length, a2.typeState.length);
        int commonSize = Math.min(a1.typeState.length, a2.typeState.length);
        toRet.mustAssign = new BitSet(maxSize);
        toRet.typeState = new BitSet[maxSize];
        for(int i = 0; i < commonSize; i++)
        {
            toRet.typeState[i] = new BitSet(typeSize);
            toRet.typeState[i].or(a1.typeState[i]);
            toRet.typeState[i].or(a2.typeState[i]);
            toRet.mustAssign.set(i, a1.mustAssign.get(i) && a2.mustAssign.get(i));
        }

        for(int i = commonSize; i < maxSize; i++)
            if(a1.typeState.length > i)
            {
                toRet.typeState[i] = (BitSet)a1.typeState[i].clone();
                toRet.mustAssign.set(i, a1.mustAssign.get(i));
            } else
            {
                toRet.mustAssign.set(i, a2.mustAssign.get(i));
                toRet.typeState[i] = (BitSet)a2.typeState[i].clone();
            }

        return toRet;
    }

    protected void copy(ArrayState source, ArrayState dest)
    {
        dest.active = source.active;
        dest.state = source.state;
    }

    public boolean isConstantBefore(Stmt s, Local arrayLocal)
    {
        ArrayState flowResults = (ArrayState)getFlowBefore(s);
        int varRef = ((Integer)localToInt.get(arrayLocal)).intValue();
        return flowResults.active.get(varRef) && flowResults.state[varRef] != null;
    }

    public ArrayTypes getArrayTypesBefore(Stmt s, Local arrayLocal)
    {
        if(!isConstantBefore(s, arrayLocal))
            return null;
        ArrayTypes toRet = new ArrayTypes();
        int varRef = ((Integer)localToInt.get(arrayLocal)).intValue();
        ArrayTypesInternal ati = ((ArrayState)getFlowBefore(s)).state[varRef];
        toRet.possibleSizes = new HashSet();
        toRet.possibleTypes = new Set[ati.typeState.length];
        for(int i = ati.sizeState.nextSetBit(0); i >= 0; i = ati.sizeState.nextSetBit(i + 1))
            toRet.possibleSizes.add(rvSizeToInt.get(Integer.valueOf(i)));

        for(int i = 0; i < toRet.possibleTypes.length; i++)
        {
            toRet.possibleTypes[i] = new HashSet();
            for(int j = ati.typeState[i].nextSetBit(0); j >= 0; j = ati.typeState[i].nextSetBit(j + 1))
                toRet.possibleTypes[i].add(rvTypeToInt.get(Integer.valueOf(j)));

            if(!ati.mustAssign.get(i))
                toRet.possibleTypes[i].add(NullType.v());
        }

        return toRet;
    }

    protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
    {
        flowThrough((ArrayState)obj, (Unit)obj1, (ArrayState)obj2);
    }

    protected volatile void copy(Object obj, Object obj1)
    {
        copy((ArrayState)obj, (ArrayState)obj1);
    }

    protected volatile void merge(Object obj, Object obj1, Object obj2)
    {
        merge((ArrayState)obj, (ArrayState)obj1, (ArrayState)obj2);
    }

    protected volatile Object newInitialFlow()
    {
        return newInitialFlow();
    }

    private final Map localToInt = new HashMap();
    private final Map typeToInt = new HashMap();
    private final Map sizeToInt = new HashMap();
    private final Map rvTypeToInt = new HashMap();
    private final Map rvSizeToInt = new HashMap();
    private int size;
    private int typeSize;
    private int szSize;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/callgraph/ConstantArrayAnalysis.desiredAssertionStatus();



}
