// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SPhiExpr.java

package soot.shimple.internal;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.shimple.*;
import soot.toolkits.graph.Block;
import soot.toolkits.scalar.ValueUnitPair;
import soot.util.Switch;

// Referenced classes of package soot.shimple.internal:
//            SValueUnitPair

public class SPhiExpr
    implements PhiExpr
{

    public SPhiExpr(Local leftLocal, List preds)
    {
        argPairs = new ArrayList();
        predToPair = new HashMap();
        blockId = -1;
        type = leftLocal.getType();
        Block pred;
        for(Iterator iterator = preds.iterator(); iterator.hasNext(); addArg(leftLocal, pred))
            pred = (Block)iterator.next();

    }

    public SPhiExpr(List args, List preds)
    {
        argPairs = new ArrayList();
        predToPair = new HashMap();
        blockId = -1;
        if(args.isEmpty())
            throw new RuntimeException("Arg list may not be empty");
        if(args.size() != preds.size())
            throw new RuntimeException("Arg list does not match Pred list");
        type = ((Value)args.get(0)).getType();
        Iterator predsIt = preds.iterator();
        for(Iterator iterator = args.iterator(); iterator.hasNext();)
        {
            Value arg = (Value)iterator.next();
            Unit pred = (Unit)predsIt.next();
            if(pred instanceof Block)
                addArg(arg, (Block)pred);
            else
                addArg(arg, pred);
        }

    }

    public List getArgs()
    {
        return Collections.unmodifiableList(argPairs);
    }

    public List getValues()
    {
        List args = new ArrayList();
        Value arg;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); args.add(arg))
        {
            ValueUnitPair vup = (ValueUnitPair)iterator.next();
            arg = vup.getValue();
        }

        return args;
    }

    public List getPreds()
    {
        List preds = new ArrayList();
        Unit arg;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); preds.add(arg))
        {
            ValueUnitPair up = (ValueUnitPair)iterator.next();
            arg = up.getUnit();
        }

        return preds;
    }

    public int getArgCount()
    {
        return argPairs.size();
    }

    public ValueUnitPair getArgBox(int index)
    {
        if(index < 0 || index >= argPairs.size())
            return null;
        else
            return (ValueUnitPair)argPairs.get(index);
    }

    public Value getValue(int index)
    {
        ValueUnitPair arg = getArgBox(index);
        if(arg == null)
            return null;
        else
            return arg.getValue();
    }

    public Unit getPred(int index)
    {
        ValueUnitPair arg = getArgBox(index);
        if(arg == null)
            return null;
        else
            return arg.getUnit();
    }

    public int getArgIndex(Unit predTailUnit)
    {
        ValueUnitPair pair = getArgBox(predTailUnit);
        return argPairs.indexOf(pair);
    }

    public ValueUnitPair getArgBox(Unit predTailUnit)
    {
        ValueUnitPair vup = (ValueUnitPair)predToPair.get(predTailUnit);
        if(vup == null || vup.getUnit() != predTailUnit)
        {
            updateCache();
            vup = (ValueUnitPair)predToPair.get(predTailUnit);
            if(vup != null && vup.getUnit() != predTailUnit)
                throw new RuntimeException("Assertion failed.");
        }
        return vup;
    }

    public Value getValue(Unit predTailUnit)
    {
        ValueBox vb = getArgBox(predTailUnit);
        if(vb == null)
            return null;
        else
            return vb.getValue();
    }

    public int getArgIndex(Block pred)
    {
        ValueUnitPair box = getArgBox(pred);
        return argPairs.indexOf(box);
    }

    public ValueUnitPair getArgBox(Block pred)
    {
        Unit predTailUnit = pred.getTail();
        ValueUnitPair box = getArgBox(predTailUnit);
        do
        {
            if(box != null)
                break;
            predTailUnit = pred.getPredOf(predTailUnit);
            if(predTailUnit == null)
                break;
            box = getArgBox(predTailUnit);
        } while(true);
        return box;
    }

    public Value getValue(Block pred)
    {
        ValueBox vb = getArgBox(pred);
        if(vb == null)
            return null;
        else
            return vb.getValue();
    }

    public boolean setArg(int index, Value arg, Unit predTailUnit)
    {
        boolean ret1 = setValue(index, arg);
        boolean ret2 = setPred(index, predTailUnit);
        if(ret1 != ret2)
            throw new RuntimeException("Assertion failed.");
        else
            return ret1;
    }

    public boolean setArg(int index, Value arg, Block pred)
    {
        return setArg(index, arg, pred.getTail());
    }

    public boolean setValue(int index, Value arg)
    {
        ValueUnitPair argPair = getArgBox(index);
        if(argPair == null)
        {
            return false;
        } else
        {
            argPair.setValue(arg);
            return true;
        }
    }

    public boolean setValue(Unit predTailUnit, Value arg)
    {
        int index = getArgIndex(predTailUnit);
        return setValue(index, arg);
    }

    public boolean setValue(Block pred, Value arg)
    {
        int index = getArgIndex(pred);
        return setValue(index, arg);
    }

    public boolean setPred(int index, Unit predTailUnit)
    {
        ValueUnitPair argPair = getArgBox(index);
        if(argPair == null)
            return false;
        int other = getArgIndex(predTailUnit);
        if(other != -1)
        {
            logger.warn((new StringBuilder()).append("An argument with control flow predecessor ").append(predTailUnit).append(" already exists in ").append(this).append("!").toString());
            logger.warn((new StringBuilder()).append("setPred resulted in deletion of ").append(argPair).append(" from ").append(this).append(".").toString());
            removeArg(argPair);
            return false;
        } else
        {
            argPair.setUnit(predTailUnit);
            return true;
        }
    }

    public boolean setPred(int index, Block pred)
    {
        return setPred(index, pred.getTail());
    }

    public boolean removeArg(int index)
    {
        ValueUnitPair arg = getArgBox(index);
        return removeArg(arg);
    }

    public boolean removeArg(Unit predTailUnit)
    {
        ValueUnitPair arg = getArgBox(predTailUnit);
        return removeArg(arg);
    }

    public boolean removeArg(Block pred)
    {
        ValueUnitPair arg = getArgBox(pred);
        return removeArg(arg);
    }

    public boolean removeArg(ValueUnitPair arg)
    {
        if(argPairs.remove(arg))
        {
            predToPair.remove(arg.getUnit());
            arg.getUnit().removeBoxPointingToThis(arg);
            return true;
        } else
        {
            return false;
        }
    }

    public boolean addArg(Value arg, Block pred)
    {
        return addArg(arg, pred.getTail());
    }

    public boolean addArg(Value arg, Unit predTailUnit)
    {
        if(predTailUnit == null || predToPair.containsKey(predTailUnit))
        {
            return false;
        } else
        {
            ValueUnitPair vup = new SValueUnitPair(arg, predTailUnit);
            argPairs.add(vup);
            predToPair.put(predTailUnit, vup);
            return true;
        }
    }

    public void setBlockId(int blockId)
    {
        this.blockId = blockId;
    }

    public int getBlockId()
    {
        if(blockId == -1)
            throw new RuntimeException("Assertion failed:  Block Id unknown.");
        else
            return blockId;
    }

    protected void updateCache()
    {
        int needed = argPairs.size();
        predToPair = new HashMap(needed << 1, 1.0F);
        ValueUnitPair vup;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); predToPair.put(vup.getUnit(), vup))
            vup = (ValueUnitPair)iterator.next();

    }

    public boolean equivTo(Object o)
    {
        if(o instanceof SPhiExpr)
        {
            SPhiExpr pe = (SPhiExpr)o;
            int argCount = getArgCount();
            if(argCount == pe.getArgCount())
            {
                for(int i = 0; i < argCount; i++)
                    if(!((ValueUnitPair)argPairs.get(i)).equivTo(pe.argPairs.get(i)))
                        return false;

                return true;
            }
        }
        return false;
    }

    public int equivHashCode()
    {
        int hashcode = 1;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext();)
        {
            ValueUnitPair p = (ValueUnitPair)iterator.next();
            hashcode = hashcode * 17 + p.equivHashCode();
        }

        return hashcode;
    }

    public List getUnitBoxes()
    {
        return Collections.unmodifiableList(new ArrayList(new HashSet(argPairs)));
    }

    public void clearUnitBoxes()
    {
        UnitBox box;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); box.setUnit(null))
            box = (UnitBox)iterator.next();

    }

    public List getUseBoxes()
    {
        Set set = new HashSet();
        ValueUnitPair argPair;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); set.add(argPair))
        {
            argPair = (ValueUnitPair)iterator.next();
            set.addAll(argPair.getValue().getUseBoxes());
        }

        return new ArrayList(set);
    }

    public Type getType()
    {
        return type;
    }

    public String toString()
    {
        StringBuilder expr = new StringBuilder("Phi(");
        boolean isFirst = true;
        ValueUnitPair vuPair;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); expr.append(vuPair.getValue().toString()))
        {
            vuPair = (ValueUnitPair)iterator.next();
            if(!isFirst)
                expr.append(", ");
            else
                isFirst = false;
        }

        expr.append(')');
        return expr.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("Phi");
        up.literal("(");
        boolean isFirst = true;
        ValueUnitPair vuPair;
        for(Iterator iterator = argPairs.iterator(); iterator.hasNext(); vuPair.toString(up))
        {
            vuPair = (ValueUnitPair)iterator.next();
            if(!isFirst)
                up.literal(", ");
            else
                isFirst = false;
        }

        up.literal(")");
    }

    public void apply(Switch sw)
    {
        ((ShimpleExprSwitch)sw).casePhiExpr(this);
    }

    public Object clone()
    {
        return new SPhiExpr(getValues(), getPreds());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/internal/SPhiExpr);
    protected List argPairs;
    protected Map predToPair;
    protected Type type;
    protected int blockId;

}
