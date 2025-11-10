// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Name.java

package polyglot.ext.jl.parse;

import polyglot.ast.*;
import polyglot.parse.BaseParser;
import polyglot.types.TypeSystem;
import polyglot.util.Position;

public class Name
{

    public Name(BaseParser parser, Position pos, String name)
    {
        this(parser, pos, null, name);
    }

    public Name(BaseParser parser, Position pos, Name prefix, String name)
    {
        nf = parser.nf;
        ts = parser.ts;
        this.pos = pos;
        this.prefix = prefix;
        this.name = name;
    }

    public Expr toExpr()
    {
        if(prefix == null)
            return nf.AmbExpr(pos, name);
        else
            return nf.Field(pos, prefix.toReceiver(), name);
    }

    public Receiver toReceiver()
    {
        if(prefix == null)
            return nf.AmbReceiver(pos, name);
        else
            return nf.AmbReceiver(pos, prefix.toPrefix(), name);
    }

    public Prefix toPrefix()
    {
        if(prefix == null)
            return nf.AmbPrefix(pos, name);
        else
            return nf.AmbPrefix(pos, prefix.toPrefix(), name);
    }

    public QualifierNode toQualifier()
    {
        if(prefix == null)
            return nf.AmbQualifierNode(pos, name);
        else
            return nf.AmbQualifierNode(pos, prefix.toQualifier(), name);
    }

    public PackageNode toPackage()
    {
        if(prefix == null)
            return nf.PackageNode(pos, ts.createPackage(null, name));
        else
            return nf.PackageNode(pos, ts.createPackage(prefix.toPackage().package_(), name));
    }

    public TypeNode toType()
    {
        if(prefix == null)
            return nf.AmbTypeNode(pos, name);
        else
            return nf.AmbTypeNode(pos, prefix.toQualifier(), name);
    }

    public String toString()
    {
        if(prefix == null)
            return name;
        else
            return prefix.toString() + "." + name;
    }

    public final Name prefix;
    public final String name;
    public final Position pos;
    NodeFactory nf;
    TypeSystem ts;
}
