// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringAdd.scala

package scala.runtime;


// Referenced classes of package scala.runtime:
//            StringAdd$

public final class StringAdd
{

    public static boolean equals$extension(Object obj, Object obj1)
    {
        return StringAdd$.MODULE$.equals$extension(obj, obj1);
    }

    public static int hashCode$extension(Object obj)
    {
        return StringAdd$.MODULE$.hashCode$extension(obj);
    }

    public static String $plus$extension(Object obj, String s)
    {
        return StringAdd$.MODULE$.$plus$extension(obj, s);
    }

    public Object self()
    {
        return self;
    }

    public String $plus(String other)
    {
        return StringAdd$.MODULE$.$plus$extension(self(), other);
    }

    public int hashCode()
    {
        return StringAdd$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return StringAdd$.MODULE$.equals$extension(self(), x$1);
    }

    public StringAdd(Object self)
    {
        this.self = self;
        super();
    }

    private final Object self;
}
