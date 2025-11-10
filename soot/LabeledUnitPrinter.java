// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LabeledUnitPrinter.java

package soot;

import java.util.*;
import soot.util.Chain;

// Referenced classes of package soot:
//            AbstractUnitPrinter, UnitBox, Unit, Body

public abstract class LabeledUnitPrinter extends AbstractUnitPrinter
{

    public LabeledUnitPrinter(Body b)
    {
        labelIndent = "     ";
        createLabelMaps(b);
    }

    public Map labels()
    {
        return labels;
    }

    public Map references()
    {
        return references;
    }

    public void unitRef(Unit u, boolean branchTarget)
    {
        String oldIndent = getIndent();
        if(branchTarget)
        {
            setIndent(labelIndent);
            handleIndent();
            setIndent(oldIndent);
            String label = (String)labels.get(u);
            if(label == null || "<unnamed>".equals(label))
                label = (new StringBuilder()).append("[?= ").append(u).append("]").toString();
            output.append(label);
        } else
        {
            String ref = (String)references.get(u);
            if(startOfLine)
            {
                String newIndent = (new StringBuilder()).append("(").append(ref).append(")").append(indent.substring(ref.length() + 2)).toString();
                setIndent(newIndent);
                handleIndent();
                setIndent(oldIndent);
            } else
            {
                output.append(ref);
            }
        }
    }

    private void createLabelMaps(Body body)
    {
        Chain units = body.getUnits();
        labels = new HashMap(units.size() * 2 + 1, 0.7F);
        references = new HashMap(units.size() * 2 + 1, 0.7F);
        Set labelStmts = new HashSet();
        Set refStmts = new HashSet();
        for(Iterator iterator = body.getAllUnitBoxes().iterator(); iterator.hasNext();)
        {
            UnitBox box = (UnitBox)iterator.next();
            Unit stmt = box.getUnit();
            if(box.isBranchTarget())
                labelStmts.add(stmt);
            else
                refStmts.add(stmt);
        }

        int maxDigits = 1 + (int)Math.log10(labelStmts.size());
        String formatString = (new StringBuilder()).append("label%0").append(maxDigits).append("d").toString();
        int labelCount = 0;
        int refCount = 0;
        Iterator iterator1 = units.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            Unit s = (Unit)iterator1.next();
            if(labelStmts.contains(s))
                labels.put(s, String.format(formatString, new Object[] {
                    Integer.valueOf(++labelCount)
                }));
            if(refStmts.contains(s))
                references.put(s, Integer.toString(refCount++));
        } while(true);
    }

    protected Map labels;
    protected Map references;
    protected String labelIndent;
}
