// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AttributesUnitPrinter.java

package soot;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.tagkit.ColorTag;
import soot.tagkit.Host;
import soot.tagkit.JimpleLineNumberTag;
import soot.tagkit.PositionTag;
import soot.tagkit.Tag;

// Referenced classes of package soot:
//            Unit, ValueBox, UnitPrinter

public class AttributesUnitPrinter
{

    public AttributesUnitPrinter(int currentLnNum)
    {
        currentLn = currentLnNum;
    }

    public void startUnit(Unit u)
    {
        startLn = currentLn;
        startStmtOffset = outputLength() - lastNewline;
    }

    public void endUnit(Unit u)
    {
        int endStmtOffset = outputLength() - lastNewline;
        if(hasTag(u))
            u.addTag(new JimpleLineNumberTag(startLn, currentLn));
        if(hasColorTag(u))
            u.addTag(new PositionTag(startStmtOffset, endStmtOffset));
    }

    public void startValueBox(ValueBox u)
    {
        if(startOffsets == null)
            startOffsets = new Stack();
        startOffsets.push(Integer.valueOf(outputLength() - lastNewline));
    }

    public void endValueBox(ValueBox u)
    {
        endOffset = outputLength() - lastNewline;
        if(hasColorTag(u))
            u.addTag(new PositionTag(((Integer)startOffsets.pop()).intValue(), endOffset));
    }

    private boolean hasTag(Host h)
    {
label0:
        {
            if(!(h instanceof Unit))
                break label0;
            Iterator iterator = ((Unit)h).getUseAndDefBoxes().iterator();
            ValueBox box;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                box = (ValueBox)iterator.next();
            } while(!hasTag(((Host) (box))));
            return true;
        }
        return !h.getTags().isEmpty();
    }

    private boolean hasColorTag(Host h)
    {
        for(Iterator iterator = h.getTags().iterator(); iterator.hasNext();)
        {
            Tag t = (Tag)iterator.next();
            if(t instanceof ColorTag)
                return true;
        }

        return false;
    }

    public void setEndLn(int ln)
    {
        currentLn = ln;
    }

    public int getEndLn()
    {
        return currentLn;
    }

    public void newline()
    {
        currentLn++;
        lastNewline = outputLength();
    }

    private int outputLength()
    {
        return printer.output().length();
    }

    public void setUnitPrinter(UnitPrinter up)
    {
        printer = up;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/AttributesUnitPrinter);
    private Stack startOffsets;
    private int endOffset;
    private int startStmtOffset;
    private int startLn;
    private int currentLn;
    private int lastNewline;
    private UnitPrinter printer;

}
