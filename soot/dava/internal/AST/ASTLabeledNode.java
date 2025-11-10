// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTLabeledNode.java

package soot.dava.internal.AST;

import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.ASTAnalysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTNode

public abstract class ASTLabeledNode extends ASTNode
{

    public ASTLabeledNode(SETNodeLabel label)
    {
        set_Label(label);
    }

    public SETNodeLabel get_Label()
    {
        return label;
    }

    public void set_Label(SETNodeLabel label)
    {
        this.label = label;
    }

    public void perform_Analysis(ASTAnalysis a)
    {
        perform_AnalysisOnSubBodies(a);
    }

    public void label_toString(UnitPrinter up)
    {
        if(label.toString() != null)
        {
            up.literal(label.toString());
            up.literal(":");
            up.newline();
        }
    }

    public String label_toString()
    {
        if(label.toString() == null)
        {
            return new String();
        } else
        {
            StringBuffer b = new StringBuffer();
            b.append(label.toString());
            b.append(":");
            b.append("\n");
            return b.toString();
        }
    }

    private SETNodeLabel label;
}
