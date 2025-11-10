// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTIfElseNode.java

package soot.dava.internal.AST;

import java.util.ArrayList;
import java.util.List;
import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.Analysis;
import soot.jimple.ConditionExpr;

// Referenced classes of package soot.dava.internal.AST:
//            ASTControlFlowNode, ASTNode, ASTCondition

public class ASTIfElseNode extends ASTControlFlowNode
{

    public ASTIfElseNode(SETNodeLabel label, ConditionExpr condition, List ifBody, List elseBody)
    {
        super(label, condition);
        this.ifBody = ifBody;
        this.elseBody = elseBody;
        subBodies.add(ifBody);
        subBodies.add(elseBody);
    }

    public ASTIfElseNode(SETNodeLabel label, ASTCondition condition, List ifBody, List elseBody)
    {
        super(label, condition);
        this.ifBody = ifBody;
        this.elseBody = elseBody;
        subBodies.add(ifBody);
        subBodies.add(elseBody);
    }

    public void replace(SETNodeLabel newLabel, ASTCondition newCond, List newBody, List bodyTwo)
    {
        ifBody = newBody;
        elseBody = bodyTwo;
        subBodies = new ArrayList();
        subBodies.add(newBody);
        subBodies.add(bodyTwo);
        set_Condition(newCond);
        set_Label(newLabel);
    }

    public void replaceBody(List ifBody, List elseBody)
    {
        this.ifBody = ifBody;
        this.elseBody = elseBody;
        subBodies = new ArrayList();
        subBodies.add(ifBody);
        subBodies.add(elseBody);
    }

    public void replaceElseBody(List elseBody)
    {
        this.elseBody = elseBody;
        subBodies = new ArrayList();
        subBodies.add(ifBody);
        subBodies.add(elseBody);
    }

    public List getIfBody()
    {
        return ifBody;
    }

    public List getElseBody()
    {
        return elseBody;
    }

    public Object clone()
    {
        return new ASTIfElseNode(get_Label(), get_Condition(), ifBody, elseBody);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("if");
        up.literal(" ");
        up.literal("(");
        condition.toString(up);
        up.literal(")");
        up.newline();
        up.literal("{");
        up.newline();
        up.incIndent();
        body_toString(up, ifBody);
        up.decIndent();
        up.literal("}");
        up.newline();
        up.literal("else");
        up.newline();
        up.literal("{");
        up.newline();
        up.incIndent();
        body_toString(up, elseBody);
        up.decIndent();
        up.literal("}");
        up.newline();
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(label_toString());
        b.append("if (");
        b.append(get_Condition().toString());
        b.append(")");
        b.append("\n");
        b.append("{");
        b.append("\n");
        b.append(body_toString(ifBody));
        b.append("}");
        b.append("\n");
        b.append("else");
        b.append("\n");
        b.append("{");
        b.append("\n");
        b.append(body_toString(elseBody));
        b.append("}");
        b.append("\n");
        return b.toString();
    }

    public void apply(Analysis a)
    {
        a.caseASTIfElseNode(this);
    }

    private List ifBody;
    private List elseBody;
}
