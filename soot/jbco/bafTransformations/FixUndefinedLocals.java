// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FixUndefinedLocals.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.baf.*;
import soot.baf.internal.AbstractOpTypeInst;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Rand;
import soot.jimple.*;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.GuaranteedDefs;

public class FixUndefinedLocals extends BodyTransformer
    implements IJbcoTransform
{

    public FixUndefinedLocals()
    {
        undefined = 0;
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
        out.println((new StringBuilder()).append("Undefined Locals fixed with pre-initializers: ").append(undefined).toString());
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        int icount = 0;
        boolean passedIDs = false;
        Map bafToJLocals = (Map)Main.methods2Baf2JLocals.get(b.getMethod());
        ArrayList initialized = new ArrayList();
        PatchingChain units = b.getUnits();
        GuaranteedDefs gd = new GuaranteedDefs(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(b));
        Iterator unitIt = units.snapshotIterator();
        Unit after = null;
        while(unitIt.hasNext()) 
        {
            Unit u = (Unit)unitIt.next();
            if(!passedIDs && (u instanceof IdentityInst))
            {
                Value v = ((IdentityInst)u).getLeftOp();
                if(v instanceof Local)
                {
                    initialized.add(v);
                    icount++;
                }
                after = u;
            } else
            {
                passedIDs = true;
                if(after == null)
                {
                    after = Baf.v().newNopInst();
                    units.addFirst(after);
                }
                List defs = gd.getGuaranteedDefs(u);
                Iterator useIt = u.getUseBoxes().iterator();
                while(useIt.hasNext()) 
                {
                    Value v = ((ValueBox)useIt.next()).getValue();
                    if((v instanceof Local) && !defs.contains(v) && !initialized.contains(v))
                    {
                        Type t = null;
                        Local l = (Local)v;
                        Local jl = (Local)bafToJLocals.get(l);
                        if(jl != null)
                        {
                            t = jl.getType();
                        } else
                        {
                            t = l.getType();
                            if(u instanceof OpTypeArgInst)
                            {
                                OpTypeArgInst ota = (OpTypeArgInst)u;
                                t = ota.getOpType();
                            } else
                            if(u instanceof AbstractOpTypeInst)
                            {
                                AbstractOpTypeInst ota = (AbstractOpTypeInst)u;
                                t = ota.getOpType();
                            } else
                            if(u instanceof IncInst)
                                t = IntType.v();
                            if((t instanceof DoubleWordType) || (t instanceof WordType))
                                throw new RuntimeException("Shouldn't get here (t is a double or word type: in FixUndefinedLocals)");
                        }
                        Unit store = Baf.v().newStoreInst(t, l);
                        units.insertAfter(store, after);
                        if(t instanceof ArrayType)
                        {
                            Unit tmp = Baf.v().newInstanceCastInst(t);
                            units.insertBefore(tmp, store);
                            store = tmp;
                        }
                        Unit pinit = getPushInitializer(l, t);
                        units.insertBefore(pinit, store);
                        initialized.add(l);
                    }
                }
            }
        }
        if(after instanceof NopInst)
            units.remove(after);
        undefined += initialized.size() - icount;
    }

    public static PushInst getPushInitializer(Local l, Type t)
    {
        if(t instanceof IntegerType)
            return Baf.v().newPushInst(IntConstant.v(Rand.getInt()));
        if((t instanceof RefLikeType) || (t instanceof StmtAddressType))
            return Baf.v().newPushInst(NullConstant.v());
        if(t instanceof LongType)
            return Baf.v().newPushInst(LongConstant.v(Rand.getLong()));
        if(t instanceof FloatType)
            return Baf.v().newPushInst(FloatConstant.v(Rand.getFloat()));
        if(t instanceof DoubleType)
            return Baf.v().newPushInst(DoubleConstant.v(Rand.getDouble()));
        else
            return null;
    }

    private int undefined;
    public static String dependancies[] = {
        "bb.jbco_j2bl", "bb.jbco_ful", "bb.lp"
    };
    public static String name = "bb.jbco_ful";

}
