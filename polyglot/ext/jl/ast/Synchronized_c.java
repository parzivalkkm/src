// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Synchronized_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Synchronized_c extends Stmt_c
    implements Synchronized
{

    public Synchronized_c(Position pos, Expr expr, Block body)
    {
        super(pos);
        this.expr = expr;
        this.body = body;
    }

    public Expr expr()
    {
        return expr;
    }

    public Synchronized expr(Expr expr)
    {
        Synchronized_c n = (Synchronized_c)copy();
        n.expr = expr;
        return n;
    }

    public Block body()
    {
        return body;
    }

    public Synchronized body(Block body)
    {
        Synchronized_c n = (Synchronized_c)copy();
        n.body = body;
        return n;
    }

    protected Synchronized_c reconstruct(Expr expr, Block body)
    {
        if(expr != this.expr || body != this.body)
        {
            Synchronized_c n = (Synchronized_c)copy();
            n.expr = expr;
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr expr = (Expr)visitChild(this.expr, v);
        Block body = (Block)visitChild(this.body, v);
        return reconstruct(expr, body);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        if(!ts.isSubtype(expr.type(), ts.Object()))
            throw new SemanticException("Cannot synchronize on an expression of type \"" + expr.type() + "\".", expr.position());
        else
            return this;
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
            return ts.Object();
        else
            return child.type();
    }

    public String toString()
    {
        return "synchronized (" + expr + ") { ... }";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("synchronized (");
        printBlock(expr, w, tr);
        w.write(") ");
        printSubStmt(body, w, tr);
    }

    public Term entry()
    {
        return expr.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(expr, body.entry());
        v.visitCFG(body, this);
        return succs;
    }

    protected Expr expr;
    protected Block body;
}
