// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTSwitchNode.java

package soot.dava.internal.AST;

import java.util.*;
import soot.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.*;
import soot.dava.toolkits.base.AST.analysis.Analysis;
import soot.jimple.Jimple;

// Referenced classes of package soot.dava.internal.AST:
//            ASTLabeledNode, ASTNode

public class ASTSwitchNode extends ASTLabeledNode
{

    public ASTSwitchNode(SETNodeLabel label, Value key, List indexList, Map index2BodyList)
    {
        super(label);
        keyBox = Jimple.v().newRValueBox(key);
        this.indexList = indexList;
        this.index2BodyList = index2BodyList;
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            List body = (List)index2BodyList.get(it.next());
            if(body != null)
                subBodies.add(body);
        } while(true);
    }

    public List getIndexList()
    {
        return indexList;
    }

    public Map getIndex2BodyList()
    {
        return index2BodyList;
    }

    public void replaceIndex2BodyList(Map index2BodyList)
    {
        this.index2BodyList = index2BodyList;
        subBodies = new ArrayList();
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            List body = (List)index2BodyList.get(it.next());
            if(body != null)
                subBodies.add(body);
        } while(true);
    }

    public ValueBox getKeyBox()
    {
        return keyBox;
    }

    public Value get_Key()
    {
        return keyBox.getValue();
    }

    public void set_Key(Value key)
    {
        keyBox = Jimple.v().newRValueBox(key);
    }

    public Object clone()
    {
        return new ASTSwitchNode(get_Label(), get_Key(), indexList, index2BodyList);
    }

    public void perform_Analysis(ASTAnalysis a)
    {
        ASTWalker.v().walk_value(a, get_Key());
        if(a instanceof TryContentsFinder)
            TryContentsFinder.v().add_ExceptionSet(this, TryContentsFinder.v().remove_CurExceptionSet());
        perform_AnalysisOnSubBodies(a);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("switch");
        up.literal(" ");
        up.literal("(");
        keyBox.toString(up);
        up.literal(")");
        up.newline();
        up.literal("{");
        up.newline();
        for(Iterator it = indexList.iterator(); it.hasNext(); up.decIndent())
        {
            Object index = it.next();
            up.incIndent();
            if(index instanceof String)
            {
                up.literal("default");
            } else
            {
                up.literal("case");
                up.literal(" ");
                up.literal(index.toString());
            }
            up.literal(":");
            up.newline();
            List subBody = (List)index2BodyList.get(index);
            if(subBody == null)
                continue;
            up.incIndent();
            body_toString(up, subBody);
            if(it.hasNext())
                up.newline();
            up.decIndent();
        }

        up.literal("}");
        up.newline();
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(label_toString());
        b.append("switch (");
        b.append(get_Key());
        b.append(")");
        b.append("\n");
        b.append("{");
        b.append("\n");
        Iterator it = indexList.iterator();
        do
        {
            if(!it.hasNext())
                break;
            Object index = it.next();
            b.append("    ");
            if(index instanceof String)
            {
                b.append("default");
            } else
            {
                b.append("case ");
                b.append(((Integer)index).toString());
            }
            b.append(":");
            b.append("\n");
            List subBody = (List)index2BodyList.get(index);
            if(subBody != null)
            {
                b.append(body_toString(subBody));
                if(it.hasNext())
                    b.append("\n");
            }
        } while(true);
        b.append("}");
        b.append("\n");
        return b.toString();
    }

    public void apply(Analysis a)
    {
        a.caseASTSwitchNode(this);
    }

    private ValueBox keyBox;
    private List indexList;
    private Map index2BodyList;
}
