// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringLit.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Lit

public interface StringLit
    extends Lit
{

    public abstract String value();

    public abstract StringLit value(String s);
}
