// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETStatementSequenceNode.java

package soot.dava.internal.SET;

import java.util.*;
import soot.SootMethod;
import soot.dava.DavaBody;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.AST.ASTStatementSequenceNode;
import soot.dava.internal.asg.AugmentedStmt;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.jimple.*;
import soot.util.IterableSet;

// Referenced classes of package soot.dava.internal.SET:
//            SETNode

public class SETStatementSequenceNode extends SETNode
{

    public SETStatementSequenceNode(IterableSet body, DavaBody davaBody)
    {
        super(body);
        add_SubBody(body);
        this.davaBody = davaBody;
        hasContinue = false;
    }

    public SETStatementSequenceNode(IterableSet body)
    {
        this(body, null);
    }

    public boolean has_Continue()
    {
        return hasContinue;
    }

    public IterableSet get_NaturalExits()
    {
        IterableSet c = new IterableSet();
        AugmentedStmt last = (AugmentedStmt)get_Body().getLast();
        if(last.csuccs != null && !last.csuccs.isEmpty())
            c.add(last);
        return c;
    }

    public ASTNode emit_AST()
    {
        List l = new LinkedList();
        boolean isStaticInitializer = davaBody.getMethod().getName().equals("<clinit>");
        Iterator it = get_Body().iterator();
        do
        {
            if(!it.hasNext())
                break;
            AugmentedStmt as = (AugmentedStmt)it.next();
            Stmt s = as.get_Stmt();
            if(davaBody != null)
            {
                if((s instanceof ReturnVoidStmt) && isStaticInitializer || (s instanceof GotoStmt) || (s instanceof MonitorStmt))
                    continue;
                if(s != davaBody.get_ConstructorUnit());
                if(s instanceof IdentityStmt)
                {
                    IdentityStmt ids = (IdentityStmt)s;
                    soot.Value rightOp = ids.getRightOp();
                    soot.Value leftOp = ids.getLeftOp();
                    if(davaBody.get_ThisLocals().contains(leftOp) || (rightOp instanceof ParameterRef) || (rightOp instanceof CaughtExceptionRef))
                        continue;
                }
            }
            l.add(as);
        } while(true);
        if(l.isEmpty())
            return null;
        else
            return new ASTStatementSequenceNode(l);
    }

    public AugmentedStmt get_EntryStmt()
    {
        return (AugmentedStmt)get_Body().getFirst();
    }

    public void insert_AbruptStmt(DAbruptStmt stmt)
    {
        if(hasContinue)
        {
            return;
        } else
        {
            get_Body().addLast(new AugmentedStmt(stmt));
            hasContinue = stmt.is_Continue();
            return;
        }
    }

    protected boolean resolve(SETNode parent)
    {
        throw new RuntimeException("Attempting auto-nest a SETStatementSequenceNode.");
    }

    private DavaBody davaBody;
    private boolean hasContinue;
}
