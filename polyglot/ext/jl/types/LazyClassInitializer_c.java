// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LazyClassInitializer_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;

public class LazyClassInitializer_c
    implements LazyClassInitializer
{

    public LazyClassInitializer_c(TypeSystem ts)
    {
        this.ts = ts;
    }

    public boolean fromClassFile()
    {
        return false;
    }

    public void initConstructors(ParsedClassType parsedclasstype)
    {
    }

    public void initMethods(ParsedClassType parsedclasstype)
    {
    }

    public void initFields(ParsedClassType parsedclasstype)
    {
    }

    public void initMemberClasses(ParsedClassType parsedclasstype)
    {
    }

    public void initInterfaces(ParsedClassType parsedclasstype)
    {
    }

    TypeSystem ts;
}
