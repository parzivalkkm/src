// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTForLoopNode.java

package soot.dava.internal.AST;

import java.util.*;
import soot.Unit;
import soot.UnitPrinter;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTControlFlowNode, ASTNode, ASTCondition

public class ASTForLoopNode extends ASTControlFlowNode
{

    public ASTForLoopNode(SETNodeLabel label, List init, ASTCondition condition, List update, List body)
    {
        super(label, condition);
        this.body = body;
        this.init = init;
        this.update = update;
        subBodies.add(body);
    }

    public List getInit()
    {
        return init;
    }

    public List getUpdate()
    {
        return update;
    }

    public void replaceBody(List body)
    {
        this.body = body;
        subBodies = new ArrayList();
        subBodies.add(body);
    }

    public Object clone()
    {
        return new ASTForLoopNode(get_Label(), init, get_Condition(), update, body);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("for");
        up.literal(" ");
        up.literal("(");
        Iterator it = init.iterator();
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)it.next();
            Unit u = as.get_Stmt();
            u.toString(up);
            if(it.hasNext())
                up.literal(" , ");
        } while(true);
        up.literal("; ");
        condition.toString(up);
        up.literal("; ");
        it = update.iterator();
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)it.next();
            Unit u = as.get_Stmt();
            u.toString(up);
            if(it.hasNext())
                up.literal(" , ");
        } while(true);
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
        b.append("for (");
        Iterator it = init.iterator();
        do
        {
            if(!it.hasNext())
                break;
            b.append(((AugmentedStmt)it.next()).get_Stmt().toString());
            if(it.hasNext())
                b.append(" , ");
        } while(true);
        b.append("; ");
        b.append(get_Condition().toString());
        b.append("; ");
        it = update.iterator();
        do
        {
            if(!it.hasNext())
                break;
            b.append(((AugmentedStmt)it.next()).get_Stmt().toString());
            if(it.hasNext())
                b.append(" , ");
        } while(true);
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
        a.caseASTForLoopNode(this);
    }

    private List init;
    private List update;
    private List body;
}
