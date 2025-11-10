// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StringFormat.scala

package scala.runtime;


// Referenced classes of package scala.runtime:
//            StringFormat$

public final class StringFormat
{

    public static boolean equals$extension(Object obj, Object obj1)
    {
        return StringFormat$.MODULE$.equals$extension(obj, obj1);
    }

    public static int hashCode$extension(Object obj)
    {
        return StringFormat$.MODULE$.hashCode$extension(obj);
    }

    public static String formatted$extension(Object obj, String s)
    {
        return StringFormat$.MODULE$.formatted$extension(obj, s);
    }

    public Object self()
    {
        return self;
    }

    public String formatted(String fmtstr)
    {
        return StringFormat$.MODULE$.formatted$extension(self(), fmtstr);
    }

    public int hashCode()
    {
        return StringFormat$.MODULE$.hashCode$extension(self());
    }

    public boolean equals(Object x$1)
    {
        return StringFormat$.MODULE$.equals$extension(self(), x$1);
    }

    public StringFormat(Object self)
    {
        this.self = self;
        super();
    }

    private final Object self;
}
