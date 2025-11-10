// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AmbPrefix.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Prefix, Ambiguous

public interface AmbPrefix
    extends Prefix, Ambiguous
{

    public abstract Prefix prefix();

    public abstract String name();
}
