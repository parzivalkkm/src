// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTUnconditionalLoopNode.java

package soot.dava.internal.AST;

import java.util.ArrayList;
import java.util.List;
import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTLabeledNode, ASTNode

public class ASTUnconditionalLoopNode extends ASTLabeledNode
{

    public ASTUnconditionalLoopNode(SETNodeLabel label, List body)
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

    public Object clone()
    {
        return new ASTUnconditionalLoopNode(get_Label(), body);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("while");
        up.literal(" ");
        up.literal("(");
        up.literal("true");
        up.literal(")");
        up.newline();
        up.literal("{");
        up.newline();
        up.incIndent();
        body_toString(up, body);
        up.decIndent();
        up.literal("}");
        up.newline();
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(label_toString());
        b.append("while (true)");
        b.append("\n");
        b.append("{");
        b.append("\n");
        b.append(body_toString(body));
        b.append("}");
        b.append("\n");
        return b.toString();
    }

    public void apply(Analysis a)
    {
        a.caseASTUnconditionalLoopNode(this);
    }

    private List body;
}
