// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExceptionChecker.java

package polyglot.visit;

import java.util.HashMap;
import java.util.Map;
import polyglot.ast.*;
import polyglot.frontend.Job;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.visit:
//            ErrorHandlingVisitor, NodeVisitor

public class ExceptionChecker extends ErrorHandlingVisitor
{

    public ExceptionChecker(Job job, TypeSystem ts, NodeFactory nf)
    {
        super(job, ts, nf);
        scope = null;
        outer = null;
        exceptionPositions = new HashMap();
    }

    public ExceptionChecker pushNew()
    {
        ExceptionChecker ec = (ExceptionChecker)visitChildren();
        ec.scope = null;
        ec.outer = this;
        ec.exceptionPositions = new HashMap();
        return ec;
    }

    public ExceptionChecker push()
    {
        ExceptionChecker ec = (ExceptionChecker)visitChildren();
        ec.outer = this;
        ec.exceptionPositions = new HashMap();
        return ec;
    }

    public ExceptionChecker pop()
    {
        return outer;
    }

    protected NodeVisitor enterCall(Node n)
        throws SemanticException
    {
        return n.exceptionCheckEnter(this);
    }

    protected NodeVisitor enterError(Node n)
    {
        return push();
    }

    protected Node leaveCall(Node old, Node n, NodeVisitor v)
        throws SemanticException
    {
        ExceptionChecker inner = (ExceptionChecker)v;
        if(inner.outer != this)
        {
            throw new InternalCompilerError("oops!");
        } else
        {
            n = n.del().exceptionCheck(inner);
            SubtypeSet t = inner.throwsSet();
            throwsSet().addAll(t);
            exceptionPositions.putAll(inner.exceptionPositions);
            return n;
        }
    }

    public void throwsException(Type t, Position pos)
    {
        throwsSet().add(t);
        exceptionPositions.put(t, pos);
    }

    public SubtypeSet throwsSet()
    {
        if(scope == null)
            scope = new SubtypeSet(ts.Throwable());
        return scope;
    }

    public Position exceptionPosition(Type t)
    {
        return (Position)exceptionPositions.get(t);
    }

    protected ExceptionChecker outer;
    private SubtypeSet scope;
    protected Map exceptionPositions;
}
