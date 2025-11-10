// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbReceiver_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.*;
import polyglot.types.*;
import polyglot.util.Position;
import polyglot.visit.AmbiguityRemover;
import polyglot.visit.TypeBuilder;

// Referenced classes of package polyglot.ext.jl.ast:
//            AmbPrefix_c

public class AmbReceiver_c extends AmbPrefix_c
    implements AmbReceiver
{

    public AmbReceiver_c(Position pos, Prefix prefix, String name)
    {
        super(pos, prefix, name);
    }

    public Type type()
    {
        return type;
    }

    public AmbReceiver type(Type type)
    {
        AmbReceiver_c n = (AmbReceiver_c)copy();
        n.type = type;
        return n;
    }

    public Node buildTypes(TypeBuilder tb)
        throws SemanticException
    {
        return type(tb.typeSystem().unknownType(position()));
    }

    public Node disambiguate(AmbiguityRemover ar)
        throws SemanticException
    {
        Node n = super.disambiguate(ar);
        if(n instanceof Receiver)
            return n;
        else
            throw new SemanticException("Could not find type, field, or local variable \"" + (prefix != null ? prefix.toString() + "." + name : name) + "\".", position());
    }

    protected Type type;
}
