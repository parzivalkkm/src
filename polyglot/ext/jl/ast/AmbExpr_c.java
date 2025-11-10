// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbExpr_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.SemanticException;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class AmbExpr_c extends Expr_c
    implements AmbExpr
{

    public AmbExpr_c(Position pos, String name)
    {
        super(pos);
        this.name = name;
    }

    public Precedence precedence()
    {
        return Precedence.LITERAL;
    }

    public String name()
    {
        return name;
    }

    public AmbExpr name(String name)
    {
        AmbExpr_c n = (AmbExpr_c)copy();
        n.name = name;
        return n;
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        Node n = ar.nodeFactory().disamb().disambiguate(this, ar, position(), null, name);
        if(n instanceof Expr)
            return n;
        else
            throw new SemanticException("Could not find field or local variable \"" + name + "\".", position());
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        throw new InternalCompilerError(position(), "Cannot type check ambiguous node " + this + ".");
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        throw new InternalCompilerError(position(), "Cannot exception check ambiguous node " + this + ".");
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(name);
    }

    public void translate(CodeWriter w, Translator tr)
    {
        throw new InternalCompilerError(position(), "Cannot translate ambiguous node " + this + ".");
    }

    public String toString()
    {
        return name + "{amb}";
    }

    public Term entry()
    {
        return this;
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        return succs;
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name \"" + name + "\")");
        w.end();
    }

    protected String name;
}
