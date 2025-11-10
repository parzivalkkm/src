// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CharLit.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            NumLit

public interface CharLit
    extends NumLit
{

    public abstract char value();

    public abstract CharLit value(char c);
}
