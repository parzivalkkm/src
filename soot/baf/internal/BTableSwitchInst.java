// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BTableSwitchInst.java

package soot.baf.internal;

import java.util.List;
import soot.*;
import soot.baf.InstSwitch;
import soot.baf.TableSwitchInst;
import soot.util.Switch;

// Referenced classes of package soot.baf.internal:
//            AbstractSwitchInst

public class BTableSwitchInst extends AbstractSwitchInst
    implements TableSwitchInst
{

    public BTableSwitchInst(Unit defaultTarget, int lowIndex, int highIndex, List targets)
    {
        super(defaultTarget, targets);
        this.lowIndex = lowIndex;
        this.highIndex = highIndex;
    }

    public Object clone()
    {
        return new BTableSwitchInst(getDefaultTarget(), lowIndex, highIndex, getTargets());
    }

    public void setLowIndex(int lowIndex)
    {
        this.lowIndex = lowIndex;
    }

    public void setHighIndex(int highIndex)
    {
        this.highIndex = highIndex;
    }

    public int getLowIndex()
    {
        return lowIndex;
    }

    public int getHighIndex()
    {
        return highIndex;
    }

    public String getName()
    {
        return "tableswitch";
    }

    public String toString()
    {
        String endOfLine = " ";
        StringBuilder buffer = new StringBuilder();
        buffer.append("tableswitch").append(" ");
        buffer.append('{').append(" ");
        int low = lowIndex;
        int high = highIndex;
        for(int i = low; i < high; i++)
            buffer.append("    case ").append(i).append(": goto ").append(getTarget(i - low)).append(';').append(" ");

        buffer.append("    case ").append(high).append(": goto ").append(getTarget(high - low)).append(';').append(" ");
        buffer.append("    default: goto ").append(getDefaultTarget()).append(';').append(" ");
        buffer.append('}');
        return buffer.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal("tableswitch");
        up.newline();
        up.literal("{");
        up.newline();
        for(int i = lowIndex; i < highIndex; i++)
            printCaseTarget(up, i);

        printCaseTarget(up, highIndex);
        up.literal("    default: goto ");
        defaultTargetBox.toString(up);
        up.literal(";");
        up.newline();
        up.literal("}");
    }

    private void printCaseTarget(UnitPrinter up, int targetIndex)
    {
        up.literal("    case ");
        up.literal(Integer.toString(targetIndex));
        up.literal(": goto ");
        targetBoxes[targetIndex - lowIndex].toString(up);
        up.literal(";");
        up.newline();
    }

    public void apply(Switch sw)
    {
        ((InstSwitch)sw).caseTableSwitchInst(this);
    }

    int lowIndex;
    int highIndex;
}
