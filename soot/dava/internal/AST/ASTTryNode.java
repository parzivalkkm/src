// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASTTryNode.java

package soot.dava.internal.AST;

import java.util.*;
import soot.*;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.toolkits.base.AST.ASTAnalysis;
import soot.dava.toolkits.base.AST.TryContentsFinder;
import soot.dava.toolkits.base.AST.analysis.Analysis;

// Referenced classes of package soot.dava.internal.AST:
//            ASTLabeledNode, ASTNode

public class ASTTryNode extends ASTLabeledNode
{
    public class container
    {

        public void replaceBody(Object newBody)
        {
            o = newBody;
        }

        public Object o;
        final ASTTryNode this$0;

        public container(Object o)
        {
            this.this$0 = ASTTryNode.this;
            super();
            this.o = o;
        }
    }


    public ASTTryNode(SETNodeLabel label, List tryBody, List catchList, Map exceptionMap, Map paramMap)
    {
        super(label);
        this.tryBody = tryBody;
        tryBodyContainer = new container(tryBody);
        this.catchList = new ArrayList();
        for(Iterator cit = catchList.iterator(); cit.hasNext(); this.catchList.add(new container(cit.next())));
        this.exceptionMap = new HashMap();
        container c;
        for(Iterator cit = this.catchList.iterator(); cit.hasNext(); this.exceptionMap.put(c, exceptionMap.get(c.o)))
            c = (container)cit.next();

        this.paramMap = new HashMap();
        container c;
        for(Iterator cit = this.catchList.iterator(); cit.hasNext(); this.paramMap.put(c, paramMap.get(c.o)))
            c = (container)cit.next();

        subBodies.add(tryBodyContainer);
        for(Iterator cit = this.catchList.iterator(); cit.hasNext(); subBodies.add(cit.next()));
    }

    public void replaceTryBody(List tryBody)
    {
        this.tryBody = tryBody;
        tryBodyContainer = new container(tryBody);
        List oldSubBodies = subBodies;
        subBodies = new ArrayList();
        subBodies.add(tryBodyContainer);
        Iterator oldIt = oldSubBodies.iterator();
        oldIt.next();
        for(; oldIt.hasNext(); subBodies.add(oldIt.next()));
    }

    protected void perform_AnalysisOnSubBodies(ASTAnalysis a)
    {
        if(a instanceof TryContentsFinder)
        {
            for(Iterator sbit = subBodies.iterator(); sbit.hasNext();)
            {
                container subBody = (container)sbit.next();
                Iterator it = ((List)subBody.o).iterator();
                while(it.hasNext()) 
                {
                    ASTNode n = (ASTNode)it.next();
                    n.perform_Analysis(a);
                    TryContentsFinder.v().add_ExceptionSet(subBody, TryContentsFinder.v().get_ExceptionSet(n));
                }
            }

            a.analyseASTNode(this);
        } else
        {
            super.perform_AnalysisOnSubBodies(a);
        }
    }

    public boolean isEmpty()
    {
        return tryBody.isEmpty();
    }

    public List get_TryBody()
    {
        return tryBody;
    }

    public container get_TryBodyContainer()
    {
        return tryBodyContainer;
    }

    public List get_CatchList()
    {
        return catchList;
    }

    public Map get_ExceptionMap()
    {
        return exceptionMap;
    }

    public Map get_ParamMap()
    {
        return paramMap;
    }

    public Set get_ExceptionSet()
    {
        HashSet s = new HashSet();
        for(Iterator it = catchList.iterator(); it.hasNext(); s.add(exceptionMap.get(it.next())));
        return s;
    }

    public Object clone()
    {
        ArrayList newCatchList = new ArrayList();
        for(Iterator it = catchList.iterator(); it.hasNext(); newCatchList.add(((container)it.next()).o));
        return new ASTTryNode(get_Label(), tryBody, newCatchList, exceptionMap, paramMap);
    }

    public void toString(UnitPrinter up)
    {
        label_toString(up);
        up.literal("try");
        up.newline();
        up.literal("{");
        up.newline();
        up.incIndent();
        body_toString(up, tryBody);
        up.decIndent();
        up.literal("}");
        up.newline();
        for(Iterator cit = catchList.iterator(); cit.hasNext(); up.newline())
        {
            container catchBody = (container)cit.next();
            up.literal("catch");
            up.literal(" ");
            up.literal("(");
            up.type(((SootClass)exceptionMap.get(catchBody)).getType());
            up.literal(" ");
            up.local((Local)paramMap.get(catchBody));
            up.literal(")");
            up.newline();
            up.literal("{");
            up.newline();
            up.incIndent();
            body_toString(up, (List)catchBody.o);
            up.decIndent();
            up.literal("}");
        }

    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(label_toString());
        b.append("try");
        b.append("\n");
        b.append("{");
        b.append("\n");
        b.append(body_toString(tryBody));
        b.append("}");
        b.append("\n");
        for(Iterator cit = catchList.iterator(); cit.hasNext(); b.append("\n"))
        {
            container catchBody = (container)cit.next();
            b.append("catch (");
            b.append(((SootClass)exceptionMap.get(catchBody)).getName());
            b.append(" ");
            b.append(((Local)paramMap.get(catchBody)).getName());
            b.append(")");
            b.append("\n");
            b.append("{");
            b.append("\n");
            b.append(body_toString((List)catchBody.o));
            b.append("}");
        }

        return b.toString();
    }

    public void apply(Analysis a)
    {
        a.caseASTTryNode(this);
    }

    private List tryBody;
    private List catchList;
    private Map exceptionMap;
    private Map paramMap;
    private container tryBodyContainer;
}
