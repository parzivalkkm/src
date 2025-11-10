// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BLookupSwitchInst.java

package soot.baf.internal;

import java.util.*;
import soot.*;
import soot.baf.InstSwitch;
import soot.baf.LookupSwitchInst;
import soot.jimple.Constant;
import soot.jimple.IntConstant;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractSwitchInst

public class BLookupSwitchInst extends AbstractSwitchInst
    implements LookupSwitchInst
{

    public BLookupSwitchInst(Unit defaultTarget, List lookupValues, List targets)
    {
        super(defaultTarget, targets);
        setLookupValues(lookupValues);
    }

    public Object clone()
    {
        return new BLookupSwitchInst(getDefaultTarget(), lookupValues, getTargets());
    }

    public void setLookupValues(List lookupValues)
    {
        this.lookupValues = new ArrayList(lookupValues);
    }

    public void setLookupValue(int index, int value)
    {
        lookupValues.set(index, IntConstant.v(value));
    }

    public int getLookupValue(int index)
    {
        return ((IntConstant)lookupValues.get(index)).value;
    }

    public List getLookupValues()
    {
        return Collections.unmodifiableList(lookupValues);
    }

    public String getName()
    {
        return "lookupswitch";
    }

    public String toString()
    {
        StringBuilder buffer = new StringBuilder();
        String endOfLine = " ";
        buffer.append("lookupswitch").append(endOfLine);
        buffer.append("{").append(endOfLine);
        for(int i = 0; i < lookupValues.size(); i++)
            buffer.append("    case ").append(lookupValues.get(i)).append(": goto ").append(getTarget(i)).append(";").append(endOfLine);

        buffer.append("    default: goto ").append(getDefaultTarget()).append(";").append(endOfLine);
        buffer.append("}");
        return buffer.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("lookupswitch");
        up.newline();
        up.literal("{");
        up.newline();
        for(int i = 0; i < lookupValues.size(); i++)
        {
            up.literal("    case ");
            up.constant((Constant)lookupValues.get(i));
            up.literal(": goto ");
            targetBoxes[i].toString(up);
            up.literal(";");
            up.newline();
        }

        up.literal("    default: goto ");
        defaultTargetBox.toString(up);
        up.literal(";");
        up.newline();
        up.literal("}");
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseLookupSwitchInst(this);
    }

    List lookupValues;
}
