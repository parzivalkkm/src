// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FlowSensitiveConstantPropagator.java

package soot.toolkits.scalar;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dexpler.DexNullArrayRefTransformer;
import soot.dexpler.DexNullThrowTransformer;
import soot.jimple.*;
import soot.jimple.internal.ImmediateBox;
import soot.jimple.toolkits.scalar.CopyPropagator;
import soot.options.Options;
import soot.toolkits.exceptions.ThrowAnalysis;
import soot.toolkits.graph.*;
import soot.util.LocalBitSetPacker;

// Referenced classes of package soot.toolkits.scalar:
//            ForwardFlowAnalysis

public class FlowSensitiveConstantPropagator extends BodyTransformer
{
    protected class BetterConstantPropagator extends ForwardFlowAnalysis
    {

        protected boolean omissible(Unit n)
        {
            if(!(n instanceof DefinitionStmt))
                return true;
            else
                return super.omissible(n);
        }

        protected void flowThrough(ConstantState in, Unit d, ConstantState out)
        {
            in.copyTo(out);
            if(d instanceof Stmt)
            {
                Stmt s = (Stmt)d;
                if(s instanceof AssignStmt)
                {
                    AssignStmt assign = (AssignStmt)s;
                    if(assign.getLeftOp() instanceof Local)
                    {
                        Local l = (Local)assign.getLeftOp();
                        Object rop = assign.getRightOp();
                        Constant value = null;
                        if(rop instanceof Constant)
                            value = (Constant)rop;
                        else
                        if(rop instanceof Local)
                            value = in.getConstant((Local)rop);
                        if(value == null)
                            out.setNonConstant(l);
                        else
                            out.setConstant(l, value);
                    }
                } else
                if(s instanceof IdentityStmt)
                    out.setNonConstant((Local)((IdentityStmt)s).getLeftOp());
            }
        }

        protected ConstantState newInitialFlow()
        {
            return new ConstantState();
        }

        protected void mergeInto(Unit succNode, ConstantState inout, ConstantState in)
        {
            inout.mergeInto(in);
        }

        protected void merge(ConstantState in1, ConstantState in2, ConstantState out)
        {
            out.merge(in1, in2);
        }

        protected void copy(ConstantState source, ConstantState dest)
        {
            if(source == dest)
            {
                return;
            } else
            {
                source.copyTo(dest);
                return;
            }
        }

        protected void copyFreshToExisting(ConstantState in, ConstantState dest)
        {
            dest.constants = in.constants;
            dest.nonConstant = in.nonConstant;
        }

        protected volatile void copyFreshToExisting(Object obj, Object obj1)
        {
            copyFreshToExisting((ConstantState)obj, (ConstantState)obj1);
        }

        protected volatile boolean omissible(Object obj)
        {
            return omissible((Unit)obj);
        }

        protected volatile void flowThrough(Object obj, Object obj1, Object obj2)
        {
            flowThrough((ConstantState)obj, (Unit)obj1, (ConstantState)obj2);
        }

        protected volatile void mergeInto(Object obj, Object obj1, Object obj2)
        {
            mergeInto((Unit)obj, (ConstantState)obj1, (ConstantState)obj2);
        }

        protected volatile void copy(Object obj, Object obj1)
        {
            copy((ConstantState)obj, (ConstantState)obj1);
        }

        protected volatile void merge(Object obj, Object obj1, Object obj2)
        {
            merge((ConstantState)obj, (ConstantState)obj1, (ConstantState)obj2);
        }

        protected volatile Object newInitialFlow()
        {
            return newInitialFlow();
        }

        final FlowSensitiveConstantPropagator this$0;

        public BetterConstantPropagator(DirectedGraph graph)
        {
            this.this$0 = FlowSensitiveConstantPropagator.this;
            super(graph);
        }
    }

    protected static class ConstantState
    {

        protected Map createMap()
        {
            return new HashMap();
        }

        public Constant getConstant(Local l)
        {
            Constant r = (Constant)constants.get(l);
            return r;
        }

        public void setNonConstant(Local l)
        {
            nonConstant.set(l.getNumber());
            constants.remove(l);
        }

        public void setConstant(Local l, Constant value)
        {
            if(value == null)
            {
                throw new IllegalArgumentException("Not valid");
            } else
            {
                constants.put(l, value);
                nonConstant.clear(l.getNumber());
                return;
            }
        }

        public void copyTo(ConstantState dest)
        {
            dest.nonConstant = (BitSet)nonConstant.clone();
            dest.constants = new HashMap(constants);
        }

        private void checkConsistency()
        {
            for(Iterator iterator = constants.keySet().iterator(); iterator.hasNext();)
            {
                Local i = (Local)iterator.next();
                if(nonConstant.get(i.getNumber()))
                    throw new IllegalStateException((new StringBuilder()).append("A local seems to be constant and not at the same time: ").append(i).append(" (").append(i.getNumber()).append(")").toString());
            }

        }

        public String toString()
        {
            return (new StringBuilder()).append("Non-constants: ").append(nonConstant).append("\nConstants: ").append(constants).toString();
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (constants != null ? constants.hashCode() : 0);
            result = 31 * result + (nonConstant != null ? nonConstant.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null || getClass() != obj.getClass())
                return false;
            ConstantState other = (ConstantState)obj;
            if(nonConstant == null)
            {
                if(other.nonConstant != null)
                    return false;
            } else
            if(!nonConstant.equals(other.nonConstant))
                return false;
            if(constants == null)
            {
                if(other.constants != null)
                    return false;
            } else
            if(!constants.equals(other.constants))
                return false;
            return true;
        }

        public void merge(ConstantState in1, ConstantState in2)
        {
            nonConstant.or(in1.nonConstant);
            nonConstant.or(in2.nonConstant);
            if(!in1.constants.isEmpty())
                mergeInternal(in1, in2);
            if(!in2.constants.isEmpty())
                mergeInternal(in2, in1);
        }

        private void mergeInternal(ConstantState in1, ConstantState in2)
        {
            for(Iterator iterator = in1.constants.entrySet().iterator(); iterator.hasNext();)
            {
                java.util.Map.Entry r = (java.util.Map.Entry)iterator.next();
                Local l = (Local)r.getKey();
                if(in2.nonConstant.get(l.getNumber()))
                {
                    setNonConstant(l);
                } else
                {
                    Constant rr = in2.getConstant(l);
                    if(rr == null)
                        setConstant(l, (Constant)r.getValue());
                    else
                    if(rr.equals(r.getValue()))
                        setConstant(l, rr);
                    else
                        setNonConstant(l);
                }
            }

        }

        public void clear()
        {
            nonConstant.clear();
            constants = createMap();
        }

        public void mergeInto(ConstantState in)
        {
            nonConstant.or(in.nonConstant);
            if(!in.constants.isEmpty())
                mergeInternal(in, this);
            Iterator it = constants.keySet().iterator();
            do
            {
                if(!it.hasNext())
                    break;
                if(in.nonConstant.get(((Local)it.next()).getNumber()))
                    it.remove();
            } while(true);
        }

        public BitSet nonConstant;
        public Map constants;

        protected ConstantState()
        {
            nonConstant = new BitSet();
            constants = createMap();
        }
    }


    public FlowSensitiveConstantPropagator(soot.Singletons.Global g)
    {
    }

    public FlowSensitiveConstantPropagator(ThrowAnalysis ta)
    {
        this(ta, false);
    }

    public FlowSensitiveConstantPropagator(ThrowAnalysis ta, boolean omitExceptingUnitEdges)
    {
        throwAnalysis = ta;
        this.omitExceptingUnitEdges = omitExceptingUnitEdges;
    }

    public static FlowSensitiveConstantPropagator v()
    {
        return G.v().soot_toolkits_scalar_FlowSensitiveConstantPropagator();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Splitting for shared initialization of locals...").toString());
        if(throwAnalysis == null)
            throwAnalysis = Scene.v().getDefaultThrowAnalysis();
        if(!omitExceptingUnitEdges)
            omitExceptingUnitEdges = Options.v().omit_excepting_unit_edges();
        LocalBitSetPacker localPacker = new LocalBitSetPacker(body);
        localPacker.pack();
        ExceptionalUnitGraph graph = ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body, throwAnalysis, omitExceptingUnitEdges);
        BetterConstantPropagator bcp = createBetterConstantPropagator(graph);
        bcp.doAnalysis();
        boolean propagatedThrow = false;
        Iterator iterator = body.getUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            ConstantState v = (ConstantState)bcp.getFlowBefore(u);
            boolean expectsRealValue = false;
            if(u instanceof AssignStmt)
            {
                AssignStmt assign = (AssignStmt)u;
                Value rop = assign.getRightOp();
                if(rop instanceof Local)
                {
                    Local l = (Local)rop;
                    Constant c = v.getConstant(l);
                    if(c != null)
                    {
                        List oldTags = assign.getRightOpBox().getTags();
                        assign.setRightOp(c);
                        assign.getRightOpBox().getTags().addAll(oldTags);
                        CopyPropagator.copyLineTags((ValueBox)assign.getUseBoxes().get(0), assign);
                        continue;
                    }
                }
                expectsRealValue = expectsRealValue(rop);
            }
            if(u instanceof IfStmt)
                expectsRealValue = expectsRealValue(((IfStmt)u).getCondition());
            Iterator iterator1 = u.getUseBoxes().iterator();
            while(iterator1.hasNext()) 
            {
                ValueBox r = (ValueBox)iterator1.next();
                if(r instanceof ImmediateBox)
                {
                    Value src = r.getValue();
                    if(src instanceof Local)
                    {
                        Constant val = v.getConstant((Local)src);
                        if(val != null)
                        {
                            if(u instanceof ThrowStmt)
                                propagatedThrow = true;
                            if(expectsRealValue && !(val instanceof RealConstant))
                                if(val instanceof IntConstant)
                                    val = FloatConstant.v(((IntConstant)val).value);
                                else
                                if(val instanceof LongConstant)
                                    val = DoubleConstant.v(((LongConstant)val).value);
                            r.setValue(val);
                        }
                    }
                }
            }
        } while(true);
        localPacker.unpack();
        if(propagatedThrow)
            DexNullThrowTransformer.v().transform(body);
        DexNullArrayRefTransformer.v().transform(body);
    }

    protected BetterConstantPropagator createBetterConstantPropagator(ExceptionalUnitGraph graph)
    {
        return new BetterConstantPropagator(graph);
    }

    private static boolean expectsRealValue(Value op)
    {
        return (op instanceof CmpgExpr) || (op instanceof CmplExpr);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/toolkits/scalar/FlowSensitiveConstantPropagator);
    protected ThrowAnalysis throwAnalysis;
    protected boolean omitExceptingUnitEdges;

}
