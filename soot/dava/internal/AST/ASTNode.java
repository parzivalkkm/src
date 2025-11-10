// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTNode.java

package soot.dava.internal.AST;

import java.util.*;
import soot.AbstractUnit;
import soot.UnitPrinter;
import soot.dava.toolkits.base.AST.ASTAnalysis;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTTryNode

public abstract class ASTNode extends AbstractUnit
{

    public ASTNode()
    {
        subBodies = new ArrayList();
    }

    public abstract void toString(UnitPrinter unitprinter);

    protected void body_toString(UnitPrinter up, List body)
    {
        Iterator it = body.iterator();
        do
        {
            if(!it.hasNext())
                break;
            ((ASTNode)it.next()).toString(up);
            if(it.hasNext())
                up.newline();
        } while(true);
    }

    protected String body_toString(List body)
    {
        StringBuffer b = new StringBuffer();
        Iterator it = body.iterator();
        do
        {
            if(!it.hasNext())
                break;
            b.append(((ASTNode)it.next()).toString());
            if(it.hasNext())
                b.append("\n");
        } while(true);
        return b.toString();
    }

    public List get_SubBodies()
    {
        return subBodies;
    }

    public abstract void perform_Analysis(ASTAnalysis astanalysis);

    protected void perform_AnalysisOnSubBodies(ASTAnalysis a)
    {
        for(Iterator sbit = subBodies.iterator(); sbit.hasNext();)
        {
            Object subBody = sbit.next();
            Iterator it = null;
            if(this instanceof ASTTryNode)
                it = ((List)((ASTTryNode.container)subBody).o).iterator();
            else
                it = ((List)subBody).iterator();
            while(it.hasNext()) 
                ((ASTNode)it.next()).perform_Analysis(a);
        }

        a.analyseASTNode(this);
    }

    public boolean fallsThrough()
    {
        return false;
    }

    public boolean branches()
    {
        return false;
    }

    public void apply(Analysis a)
    {
        throw new RuntimeException("Analysis invoked apply method on ASTNode");
    }

    public static final String TAB = "    ";
    public static final String NEWLINE = "\n";
    protected List subBodies;
}
