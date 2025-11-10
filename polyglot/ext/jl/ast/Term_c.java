// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Term_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.Node;
import polyglot.ast.Term;
import polyglot.types.SemanticException;
import polyglot.util.*;
import polyglot.visit.CFGBuilder;
import polyglot.visit.ExceptionChecker;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public abstract class Term_c extends Node_c
    implements Term
{

    public Term_c(Position pos)
    {
        super(pos);
    }

    public abstract Term entry();

    public abstract List acceptCFG(CFGBuilder cfgbuilder, List list);

    public boolean reachable()
    {
        return reachable;
    }

    public Term reachable(boolean reachability)
    {
        if(reachable == reachability)
        {
            return this;
        } else
        {
            Term_c t = (Term_c)copy();
            t.reachable = reachability;
            return t;
        }
    }

    public static Term listEntry(List l, Term alt)
    {
        Term c = (Term)CollectionUtil.firstOrElse(l, alt);
        if(c != alt)
            return c.entry();
        else
            return alt;
    }

    public SubtypeSet exceptions()
    {
        return exceptions;
    }

    public Term exceptions(SubtypeSet exceptions)
    {
        Term_c n = (Term_c)copy();
        n.exceptions = new SubtypeSet(exceptions);
        return n;
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        Term t = (Term)super.exceptionCheck(ec);
        return t.exceptions(ec.throwsSet());
    }

    protected boolean reachable;
    protected SubtypeSet exceptions;
}
