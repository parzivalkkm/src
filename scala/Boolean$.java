// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Boolean.scala

package scala;


// Referenced classes of package scala:
//            AnyValCompanion

public final class Boolean$
    implements AnyValCompanion
{

    public Boolean box(boolean x)
    {
        return Boolean.valueOf(x);
    }

    public boolean unbox(Object x)
    {
        return ((Boolean)x).booleanValue();
    }

    public String toString()
    {
        return "object scala.Boolean";
    }

    private Boolean$()
    {
    }

    public static final Boolean$ MODULE$ = this;

    static 
    {
        new Boolean$();
    }
}
