// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   While_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Loop_c

public class While_c extends Loop_c
    implements While
{

    public While_c(Position pos, Expr cond, Stmt body)
    {
        super(pos);
        this.cond = cond;
        this.body = body;
    }

    public Expr cond()
    {
        return cond;
    }

    public While cond(Expr cond)
    {
        While_c n = (While_c)copy();
        n.cond = cond;
        return n;
    }

    public Stmt body()
    {
        return body;
    }

    public While body(Stmt body)
    {
        While_c n = (While_c)copy();
        n.body = body;
        return n;
    }

    protected While_c reconstruct(Expr cond, Stmt body)
    {
        if(cond != this.cond || body != this.body)
        {
            While_c n = (While_c)copy();
            n.cond = cond;
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr cond = (Expr)visitChild(this.cond, v);
        Stmt body = (Stmt)visitChild(this.body, v);
        return reconstruct(cond, body);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.equals(cond.type(), ts.Boolean()))
            throw new SemanticException("Condition of while statement must have boolean type.", cond.position());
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
        return "while (" + cond + ") ...";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("while (");
        printBlock(cond, w, tr);
        w.write(")");
        printSubStmt(body, w, tr);
    }

    public Term entry()
    {
        return cond.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(condIsConstantTrue())
            v.visitCFG(cond, body.entry());
        else
            v.visitCFG(cond, FlowGraph.EDGE_KEY_TRUE, body.entry(), FlowGraph.EDGE_KEY_FALSE, this);
        v.push(this).visitCFG(body, cond.entry());
        return succs;
    }

    public Term continueTarget()
    {
        return cond.entry();
    }

    protected Expr cond;
    protected Stmt body;
}
