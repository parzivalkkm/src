// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTWhileNode.java

package soot.dava.internal.AST;

import java.util.ArrayList;
import java.util.List;
import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.Analysis;
import soot.jimple.ConditionExpr;

// Referenced classes of package soot.dava.internal.AST:
//            ASTControlFlowNode, ASTNode, ASTCondition

public class ASTWhileNode extends ASTControlFlowNode
{

    public ASTWhileNode(SETNodeLabel label, ConditionExpr ce, List body)
    {
        super(label, ce);
        this.body = body;
        subBodies.add(body);
    }

    public ASTWhileNode(SETNodeLabel label, ASTCondition ce, List body)
    {
        super(label, ce);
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
        return new ASTWhileNode(get_Label(), get_Condition(), body);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("while");
        up.literal(" ");
        up.literal("(");
        condition.toString(up);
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
        b.append("while (");
        b.append(get_Condition().toString());
        b.append(")");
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
        a.caseASTWhileNode(this);
    }

    private List body;
}
