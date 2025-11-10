// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Do_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Loop_c

public class Do_c extends Loop_c
    implements Do
{

    public Do_c(Position pos, Stmt body, Expr cond)
    {
        super(pos);
        this.body = body;
        this.cond = cond;
    }

    public Stmt body()
    {
        return body;
    }

    public Do body(Stmt body)
    {
        Do_c n = (Do_c)copy();
        n.body = body;
        return n;
    }

    public Expr cond()
    {
        return cond;
    }

    public Do cond(Expr cond)
    {
        Do_c n = (Do_c)copy();
        n.cond = cond;
        return n;
    }

    protected Do_c reconstruct(Stmt body, Expr cond)
    {
        if(body != this.body || cond != this.cond)
        {
            Do_c n = (Do_c)copy();
            n.body = body;
            n.cond = cond;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Stmt body = (Stmt)visitChild(this.body, v);
        Expr cond = (Expr)visitChild(this.cond, v);
        return reconstruct(body, cond);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.equals(cond.type(), ts.Boolean()))
            throw new SemanticException("Condition of do statement must have boolean type.", cond.position());
        else
            return this;
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == cond)
            return ts.Boolean();
        else
            return child.type();
    }

    public String toString()
    {
        return "do { ... } while (" + cond + ")";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("do ");
        printSubStmt(body, w, tr);
        w.write("while(");
        printBlock(cond, w, tr);
        w.write("); ");
    }

    public Term entry()
    {
        return body.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.push(this).visitCFG(body, cond.entry());
        if(condIsConstantTrue())
            v.visitCFG(cond, body.entry());
        else
            v.visitCFG(cond, FlowGraph.EDGE_KEY_TRUE, body.entry(), FlowGraph.EDGE_KEY_FALSE, this);
        return succs;
    }

    public Term continueTarget()
    {
        return cond.entry();
    }

    protected Stmt body;
    protected Expr cond;
}
