// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbPrefix_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.SemanticException;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Node_c

public class AmbPrefix_c extends Node_c
    implements AmbPrefix
{

    public AmbPrefix_c(Position pos, Prefix prefix, String name)
    {
        super(pos);
        this.prefix = prefix;
        this.name = name;
    }

    public String name()
    {
        return name;
    }

    public AmbPrefix name(String name)
    {
        AmbPrefix_c n = (AmbPrefix_c)copy();
        n.name = name;
        return n;
    }

    public Prefix prefix()
    {
        return prefix;
    }

    public AmbPrefix prefix(Prefix prefix)
    {
        AmbPrefix_c n = (AmbPrefix_c)copy();
        n.prefix = prefix;
        return n;
    }

    protected AmbPrefix_c reconstruct(Prefix prefix)
    {
        if(prefix != this.prefix)
        {
            AmbPrefix_c n = (AmbPrefix_c)copy();
            n.prefix = prefix;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Prefix prefix = (Prefix)visitChild(this.prefix, v);
        return reconstruct(prefix);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        return ar.nodeFactory().disamb().disambiguate(this, ar, position(), prefix, name);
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
        if(prefix != null)
        {
            print(prefix, w, tr);
            w.write(".");
        }
        w.write(name);
    }

    public void translate(CodeWriter w, Translator tr)
    {
        throw new InternalCompilerError(position(), "Cannot translate ambiguous node " + this + ".");
    }

    public String toString()
    {
        return (prefix != null ? prefix.toString() + "." + name : name) + "{amb}";
    }

    protected Prefix prefix;
    protected String name;
}
