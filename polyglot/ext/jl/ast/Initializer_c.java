// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Initializer_c.java

package polyglot.ext.jl.ast;

import java.util.Iterator;
import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.*;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public class Initializer_c extends Term_c
    implements Initializer
{

    public Initializer_c(Position pos, Flags flags, Block body)
    {
        super(pos);
        this.flags = flags;
        this.body = body;
    }

    public Flags flags()
    {
        return flags;
    }

    public Initializer flags(Flags flags)
    {
        Initializer_c n = (Initializer_c)copy();
        n.flags = flags;
        return n;
    }

    public InitializerInstance initializerInstance()
    {
        return ii;
    }

    public CodeInstance codeInstance()
    {
        return initializerInstance();
    }

    public Initializer initializerInstance(InitializerInstance ii)
    {
        Initializer_c n = (Initializer_c)copy();
        n.ii = ii;
        return n;
    }

    public Block body()
    {
        return body;
    }

    public CodeDecl body(Block body)
    {
        Initializer_c n = (Initializer_c)copy();
        n.body = body;
        return n;
    }

    protected Initializer_c reconstruct(Block body)
    {
        if(body != this.body)
        {
            Initializer_c n = (Initializer_c)copy();
            n.body = body;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        Block body = (Block)visitChild(this.body, v);
        return reconstruct(body);
    }

    public Context enterScope(Context c)
    {
        return c.pushCode(ii);
    }

    public NodeVisitor buildTypesEnter(TypeBuilder tb)
        throws SemanticException
    {
        return tb.pushCode();
    }

    public Term entry()
    {
        return body().entry();
    }

    public List acceptCFG(CFGBuilder v, List succs)
    {
        v.visitCFG(body(), this);
        return succs;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        TypeSystem ts = tb.typeSystem();
        ClassType ct = tb.currentClass();
        InitializerInstance ii = ts.initializerInstance(position(), ct, flags);
        return initializerInstance(ii);
    }

    public NodeVisitor addMembersEnter(AddMemberVisitor am)
    {
        return am.bypassChildren(this);
    }

    public NodeVisitor disambiguateEnter(AmbiguityRemover ar)
        throws SemanticException
    {
        if(ar.kind() == AmbiguityRemover.SUPER || ar.kind() == AmbiguityRemover.SIGNATURES)
            return ar.bypassChildren(this);
        else
            return ar;
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        try
        {
            ts.checkInitializerFlags(flags());
        }
        catch(SemanticException e)
        {
            throw new SemanticException(e.getMessage(), position());
        }
        if(flags().isStatic() && initializerInstance().container().toClass().isInnerClass())
            throw new SemanticException("Inner classes cannot declare static initializers.", position());
        else
            return this;
    }

    public Node exceptionCheck(ExceptionChecker ec)
        throws SemanticException
    {
        TypeSystem ts = ec.typeSystem();
        SubtypeSet s = ec.throwsSet();
        for(Iterator i = s.iterator(); i.hasNext();)
        {
            Type t = (Type)i.next();
            if(!t.isUncheckedException())
            {
                if(initializerInstance().flags().isStatic())
                    throw new SemanticException("A static initializer block may not throw a " + t + ".", ec.exceptionPosition(t));
                if(!initializerInstance().container().toClass().isAnonymous())
                    throw new SemanticException("An instance initializer block may not throw a " + t + ".", ec.exceptionPosition(t));
            }
        }

        return super.exceptionCheck(ec);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(flags.translate());
        printBlock(body, w, tr);
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(ii != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(instance " + ii + ")");
            w.end();
        }
    }

    public String toString()
    {
        return flags.translate() + "{ ... }";
    }

    protected Flags flags;
    protected Block body;
    protected InitializerInstance ii;
}
