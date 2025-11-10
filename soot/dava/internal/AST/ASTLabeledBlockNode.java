// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTLabeledBlockNode.java

package soot.dava.internal.AST;

import java.util.ArrayList;
import java.util.List;
import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTLabeledNode, ASTNode

public class ASTLabeledBlockNode extends ASTLabeledNode
{

    public ASTLabeledBlockNode(SETNodeLabel label, List body)
    {
        super(label);
        this.body = body;
        subBodies.add(body);
    }

    public void replaceBody(List body)
    {
        this.body = body;
        subBodies = new ArrayList();
        subBodies.add(body);
    }

    public int size()
    {
        return body.size();
    }

    public Object clone()
    {
        return new ASTLabeledBlockNode(get_Label(), body);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("{");
        up.newline();
        up.incIndent();
        body_toString(up, body);
        up.decIndent();
        up.literal("} //end ");
        label_toString(up);
        up.newline();
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(label_toString());
        b.append("{");
        b.append("\n");
        b.append(body_toString(body));
        b.append("} //");
        b.append(label_toString());
        b.append("\n");
        return b.toString();
    }

    public void apply(Analysis a)
    {
        a.caseASTLabeledBlockNode(this);
    }

    private List body;
}
