// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Formal_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Term_c

public class Formal_c extends Term_c
    implements Formal
{

    public Formal_c(Position pos, Flags flags, TypeNode type, String name)
    {
        super(pos);
        this.flags = flags;
        this.type = type;
        this.name = name;
    }

    public Type declType()
    {
        return type.type();
    }

    public Flags flags()
    {
        return flags;
    }

    public Formal flags(Flags flags)
    {
        Formal_c n = (Formal_c)copy();
        n.flags = flags;
        return n;
    }

    public TypeNode type()
    {
        return type;
    }

    public Formal type(TypeNode type)
    {
        Formal_c n = (Formal_c)copy();
        n.type = type;
        return n;
    }

    public String name()
    {
        return name;
    }

    public Formal name(String name)
    {
        Formal_c n = (Formal_c)copy();
        n.name = name;
        return n;
    }

    public LocalInstance localInstance()
    {
        return li;
    }

    public Formal localInstance(LocalInstance li)
    {
        Formal_c n = (Formal_c)copy();
        n.li = li;
        return n;
    }

    protected Formal_c reconstruct(TypeNode type)
    {
        if(this.type != type)
        {
            Formal_c n = (Formal_c)copy();
            n.type = type;
            return n;
        } else
        {
            return this;
        }
    }

    public Node visitChildren(NodeVisitor v)
    {
        TypeNode type = (TypeNode)visitChild(this.type, v);
        return reconstruct(type);
    }

    public void addDecls(Context c)
    {
        c.addVariable(li);
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(flags.translate());
        print(type, w, tr);
        w.write(" ");
        w.write(name);
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        Formal_c n = (Formal_c)super.buildTypes(tb);
        TypeSystem ts = tb.typeSystem();
        LocalInstance li = ts.localInstance(position(), Flags.NONE, ts.unknownType(position()), name());
        return n.localInstance(li);
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        if(declType().isCanonical() && !this.li.type().isCanonical())
        {
            TypeSystem ts = ar.typeSystem();
            LocalInstance li = ts.localInstance(position(), flags(), declType(), name());
            return localInstance(li);
        } else
        {
            return this;
        }
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        TypeSystem ts = tc.typeSystem();
        try
        {
            ts.checkLocalFlags(flags());
        }
        catch(SemanticException e)
        {
            throw new SemanticException(e.getMessage(), position());
        }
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

    public void dump(CodeWriter w)
    {
        super.dump(w);
        if(li != null)
        {
            w.allowBreak(4, " ");
            w.begin(0);
            w.write("(instance " + li + ")");
            w.end();
        }
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(name " + name + ")");
        w.end();
    }

    public String toString()
    {
        return flags.translate() + type + " " + name;
    }

    protected LocalInstance li;
    protected Flags flags;
    protected TypeNode type;
    protected String name;
    boolean reachable;
}
