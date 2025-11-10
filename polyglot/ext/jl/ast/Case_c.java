// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Case_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Stmt_c

public class Case_c extends Stmt_c
    implements Case
{

    public Case_c(Position pos, Expr expr)
    {
        super(pos);
        this.expr = expr;
    }

    public boolean isDefault()
    {
        return expr == null;
    }

    public Expr expr()
    {
        return expr;
    }

    public Case expr(Expr expr)
    {
        Case_c n = (Case_c)copy();
        n.expr = expr;
        return n;
    }

    public long value()
    {
        return value;
    }

    public Case value(long value)
    {
        Case_c n = (Case_c)copy();
        n.value = value;
        return n;
    }

    protected Case_c reconstruct(Expr expr)
    {
        if(expr != this.expr)
        {
            Case_c n = (Case_c)copy();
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
        if(expr == null)
            return this;
        TypeSystem ts = tc.typeSystem();
        if(!ts.isImplicitCastValid(expr.type(), ts.Int()))
            throw new SemanticException("Case label must be an byte, char, short, or int.", position());
        Object o = null;
        if(expr instanceof Field)
        {
            FieldInstance fi = ((Field)expr).fieldInstance();
            if(fi == null)
                throw new InternalCompilerError("Undefined FieldInstance after type-checking.");
            if(!fi.isConstant())
                throw new SemanticException("Case label must be an integral constant.", position());
            o = fi.constantValue();
        } else
        if(expr instanceof Local)
        {
            LocalInstance li = ((Local)expr).localInstance();
            if(li == null)
                throw new InternalCompilerError("Undefined LocalInstance after type-checking.");
            if(!li.isConstant())
                return this;
            o = li.constantValue();
        } else
        {
            o = expr.constantValue();
        }
        if((o instanceof Number) && !(o instanceof Long) && !(o instanceof Float) && !(o instanceof Double))
            return value(((Number)o).longValue());
        if(o instanceof Character)
            return value(((Character)o).charValue());
        else
            throw new SemanticException("Case label must be an integral constant.", position());
    }

    public Type childExpectedType(Expr child, AscriptionVisitor av)
    {
        TypeSystem ts = av.typeSystem();
        if(child == expr)
            return ts.Int();
        else
            return child.type();
    }

    public String toString()
    {
        if(expr == null)
            return "default:";
        else
            return "case " + expr + ":";
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(expr == null)
        {
            w.write("default:");
        } else
        {
            w.write("case ");
            print(expr, w, tr);
            w.write(":");
        }
    }

    public Term entry()
    {
        if(expr != null)
            return expr;
        else
            return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        if(expr != null)
            v.visitCFG(expr, this);
        return succs;
    }

    protected Expr expr;
    protected long value;
}
