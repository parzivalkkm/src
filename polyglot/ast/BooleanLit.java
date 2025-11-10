// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BooleanLit.java

package polyglot.ast;


// Referenced classes of package polyglot.ast:
//            Lit

public interface BooleanLit
    extends Lit
{

    public abstract boolean value();

    public abstract BooleanLit value(boolean flag);
}
