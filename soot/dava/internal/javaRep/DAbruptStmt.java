// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DAbruptStmt.java

package soot.dava.internal.javaRep;

import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.jimple.internal.AbstractStmt;

public class DAbruptStmt extends AbstractStmt
{

    public DAbruptStmt(String command, SETNodeLabel label)
    {
        this.command = command;
        this.label = label;
        label.set_Name();
        surpressDestinationLabel = false;
    }

    public boolean fallsThrough()
    {
        return false;
    }

    public boolean branches()
    {
        return false;
    }

    public Object clone()
    {
        return new DAbruptStmt(command, label);
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(command);
        if(!surpressDestinationLabel && label.toString() != null)
        {
            b.append(" ");
            b.append(label.toString());
        }
        return b.toString();
    }

    public void toString(UnitPrinter up)
    {
        up.literal(command);
        if(!surpressDestinationLabel && label.toString() != null)
        {
            up.literal(" ");
            up.literal(label.toString());
        }
    }

    public boolean is_Continue()
    {
        return command.equals("continue");
    }

    public boolean is_Break()
    {
        return command.equals("break");
    }

    public void setLabel(SETNodeLabel label)
    {
        this.label = label;
    }

    public SETNodeLabel getLabel()
    {
        return label;
    }

    private String command;
    private SETNodeLabel label;
    public boolean surpressDestinationLabel;
}
