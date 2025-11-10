// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractUnitPrinter.java

package soot;

import java.util.HashSet;
import soot.jimple.Constant;
import soot.jimple.Jimple;

// Referenced classes of package soot:
//            UnitPrinter, AttributesUnitPrinter, Local, Unit, 
//            UnitBox, ValueBox

public abstract class AbstractUnitPrinter
    implements UnitPrinter
{

    public AbstractUnitPrinter()
    {
        startOfLine = true;
        indent = "        ";
        output = new StringBuffer();
    }

    public void setPositionTagger(AttributesUnitPrinter pt)
    {
        this.pt = pt;
        pt.setUnitPrinter(this);
    }

    public AttributesUnitPrinter getPositionTagger()
    {
        return pt;
    }

    public void startUnit(Unit u)
    {
        handleIndent();
        if(pt != null)
            pt.startUnit(u);
    }

    public void endUnit(Unit u)
    {
        if(pt != null)
            pt.endUnit(u);
    }

    public void startUnitBox(UnitBox ub)
    {
        handleIndent();
    }

    public void endUnitBox(UnitBox unitbox)
    {
    }

    public void startValueBox(ValueBox vb)
    {
        handleIndent();
        if(pt != null)
            pt.startValueBox(vb);
    }

    public void endValueBox(ValueBox vb)
    {
        if(pt != null)
            pt.endValueBox(vb);
    }

    public void noIndent()
    {
        startOfLine = false;
    }

    public void incIndent()
    {
        new StringBuilder();
        this;
        JVM INSTR dup_x1 ;
        indent;
        append();
        "    ";
        append();
        toString();
        indent;
    }

    public void decIndent()
    {
        if(indent.length() >= 4)
            indent = indent.substring(4);
    }

    public void setIndent(String indent)
    {
        this.indent = indent;
    }

    public String getIndent()
    {
        return indent;
    }

    public void newline()
    {
        output.append('\n');
        startOfLine = true;
        if(pt != null)
            pt.newline();
    }

    public void local(Local l)
    {
        handleIndent();
        if(quotableLocals == null)
            initializeQuotableLocals();
        String name = l.getName();
        if(quotableLocals.contains(name))
            output.append('\'').append(name).append('\'');
        else
            output.append(name);
    }

    public void constant(Constant c)
    {
        handleIndent();
        output.append(c.toString());
    }

    public String toString()
    {
        String ret = output.toString();
        output = new StringBuffer();
        return ret;
    }

    public StringBuffer output()
    {
        return output;
    }

    protected void handleIndent()
    {
        if(startOfLine)
            output.append(indent);
        startOfLine = false;
    }

    protected void initializeQuotableLocals()
    {
        quotableLocals = new HashSet(Jimple.jimpleKeywordList());
    }

    protected boolean startOfLine;
    protected String indent;
    protected StringBuffer output;
    protected AttributesUnitPrinter pt;
    protected HashSet quotableLocals;
}
