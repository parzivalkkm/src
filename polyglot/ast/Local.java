// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Local.java

package polyglot.ast;

import polyglot.types.LocalInstance;

// Referenced classes of package polyglot.ast:
//            Variable

public interface Local
    extends Variable
{

    public abstract String name();

    public abstract Local name(String s);

    public abstract LocalInstance localInstance();

    public abstract Local localInstance(LocalInstance localinstance);
}
