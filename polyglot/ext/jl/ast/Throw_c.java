// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Throw_c.java

package polyglot.ext.jl.ast;

import java.util.Collections;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Throw_c extends Stmt_c
    implements Throw
{

    public Throw_c(Position pos, Expr expr)
    {
        super(pos);
        this.expr = expr;
    }

    public Expr expr()
    {
        return expr;
    }

    public Throw expr(Expr expr)
    {
        Throw_c n = (Throw_c)copy();
        n.expr = expr;
        return n;
    }

    protected Throw_c reconstruct(Expr expr)
    {
        if(expr != this.expr)
        {
            Throw_c n = (Throw_c)copy();
            n.expr = expr;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Expr expr = (Expr)visitChild(this.expr, v);
        return reconstruct(expr);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        if(!expr.type().isThrowable())
            throw new SemanticException("Can only throw subclasses of \"" + tc.typeSystem().Throwable() + "\".", expr.position());
        else
            return this;
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
            return ts.Throwable();
        else
            return child.type();
    }

    public String toString()
    {
        return "throw " + expr + ";";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write("throw ");
        print(expr, w, tr);
        w.write(";");
    }

    public Term entry()
    {
        return expr.entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(expr, this);
        return Collections.EMPTY_LIST;
    }

    public List throwTypes(TypeSystem ts)
    {
        return CollectionUtil.list(expr.type(), ts.NullPointerException());
    }

    protected Expr expr;
}
