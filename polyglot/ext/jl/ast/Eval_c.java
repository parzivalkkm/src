// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Eval_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.Type;
import polyglot.types.TypeSystem;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Eval_c extends Stmt_c
    implements Eval
{

    public Eval_c(Position pos, Expr expr)
    {
        super(pos);
        this.expr = expr;
    }

    public Expr expr()
    {
        return expr;
    }

    public Eval expr(Expr expr)
    {
        Eval_c n = (Eval_c)copy();
        n.expr = expr;
        return n;
    }

    protected Eval_c reconstruct(Expr expr)
    {
        if(expr != this.expr)
        {
            Eval_c n = (Eval_c)copy();
            n.expr = expr;
            return n;
        } else
        {
            return this;
        }
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
            return ts.Void();
        else
            return child.type();
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr expr = (Expr)visitChild(this.expr, v);
        return reconstruct(expr);
    }

    public String toString()
    {
        return "eval(" + expr.toString() + ");";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        boolean semi = tr.appendSemicolon(true);
        print(expr, w, tr);
        if(semi)
            w.write(";");
        tr.appendSemicolon(semi);
    }

    public Term entry()
    {
        return expr.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(expr, this);
        return succs;
    }

    protected Expr expr;
}
