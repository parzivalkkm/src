// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTSynchronizedBlockNode.java

package soot.dava.internal.AST;

import java.util.ArrayList;
import java.util.List;
import soot.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.analysis.Analysis;
import soot.jimple.Jimple;

// Referenced classes of package soot.dava.internal.AST:
//            ASTLabeledNode, ASTNode

public class ASTSynchronizedBlockNode extends ASTLabeledNode
{

    public ASTSynchronizedBlockNode(SETNodeLabel label, List body, Value local)
    {
        super(label);
        this.body = body;
        localBox = Jimple.v().newLocalBox(local);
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

    public Local getLocal()
    {
        return (Local)localBox.getValue();
    }

    public void setLocal(Local local)
    {
        localBox = Jimple.v().newLocalBox(local);
    }

    public Object clone()
    {
        return new ASTSynchronizedBlockNode(get_Label(), body, getLocal());
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("synchronized (");
        localBox.toString(up);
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
        b.append("synchronized (");
        b.append(getLocal());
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
        a.caseASTSynchronizedBlockNode(this);
    }

    private List body;
    private ValueBox localBox;
}
