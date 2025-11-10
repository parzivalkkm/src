// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Local_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.CodeWriter;
import polyglot.util.Position;
import polyglot.visit.*;

// Referenced classes of package polyglot.ext.jl.ast:
//            Expr_c

public class Local_c extends Expr_c
    implements Local
{

    public Local_c(Position pos, String name)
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

    public Local name(String name)
    {
        Local_c n = (Local_c)copy();
        n.name = name;
        return n;
    }

    public Flags flags()
    {
        return li.flags();
    }

    public LocalInstance localInstance()
    {
        return li;
    }

    public Local localInstance(LocalInstance li)
    {
        Local_c n = (Local_c)copy();
        n.li = li;
        return n;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        Local_c n = (Local_c)super.buildTypes(tb);
        TypeSystem ts = tb.typeSystem();
        LocalInstance li = ts.localInstance(position(), Flags.NONE, ts.unknownType(position()), name);
        return n.localInstance(li);
    }

    public Node typeCheck(TypeChecker tc)
        throws SemanticException
    {
        Context c = tc.context();
        LocalInstance li = c.findLocal(name);
        if(!c.isLocal(li.name()) && !li.flags().isFinal())
            throw new SemanticException("Local variable \"" + li.name() + "\" is accessed from an inner class, and must be declared " + "final.", position());
        else
            return localInstance(li).type(li.type());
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
        return name;
    }

    public void prettyPrint(CodeWriter w, PrettyPrinter tr)
    {
        w.write(name);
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

    public boolean isConstant()
    {
        return li.isConstant();
    }

    public Object constantValue()
    {
        return li.constantValue();
    }

    protected String name;
    protected LocalInstance li;
}
