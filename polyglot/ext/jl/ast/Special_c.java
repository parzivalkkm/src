// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Special_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Special_c extends Expr_c
    implements Special
{

    public Special_c(Position pos, polyglot.ast.Special.Kind kind, TypeNode qualifier)
    {
        super(pos);
        this.kind = kind;
        this.qualifier = qualifier;
    }

    public Precedence precedence()
    {
        return Precedence.LITERAL;
    }

    public polyglot.ast.Special.Kind kind()
    {
        return kind;
    }

    public Special kind(polyglot.ast.Special.Kind kind)
    {
        Special_c n = (Special_c)copy();
        n.kind = kind;
        return n;
    }

    public TypeNode qualifier()
    {
        return qualifier;
    }

    public Special qualifier(TypeNode qualifier)
    {
        Special_c n = (Special_c)copy();
        n.qualifier = qualifier;
        return n;
    }

    protected Special_c reconstruct(TypeNode qualifier)
    {
        if(qualifier != this.qualifier)
        {
            Special_c n = (Special_c)copy();
            n.qualifier = qualifier;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode qualifier = (TypeNode)visitChild(this.qualifier, v);
        return reconstruct(qualifier);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        Context c = tc.context();
        ClassType t;
        if(qualifier == null)
        {
            t = c.currentClass();
        } else
        {
            if(!qualifier.type().isClass())
                throw new SemanticException("Qualified " + kind + " expression must be of a class type", qualifier.position());
            t = qualifier.type().toClass();
            if(!c.currentClass().hasEnclosingInstance(t))
                throw new SemanticException("The nested class \"" + c.currentClass() + "\" does not have " + "an enclosing instance of type \"" + t + "\".", qualifier.position());
        }
        if(c.inStaticContext() && ts.equals(t, c.currentClass()))
            throw new SemanticException("Cannot access a non-static field or method, or refer to \"this\" or \"super\" from a static context.", position());
        if(kind == Special.THIS)
            return type(t);
        if(kind == Special.SUPER)
            return type(t.superType());
        else
            return this;
    }

    public Term entry()
    {
        return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        return succs;
    }

    public String toString()
    {
        return (qualifier == null ? "" : qualifier + ".") + kind;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        if(qualifier != null)
        {
            print(qualifier, w, tr);
            w.write(".");
        }
        w.write(kind.toString());
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(kind != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(kind " + kind + ")");
            w.end();
        }
    }

    protected polyglot.ast.Special.Kind kind;
    protected TypeNode qualifier;
}
