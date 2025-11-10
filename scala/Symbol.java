// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Symbol.scala

package scala;

import java.io.ObjectStreamException;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala:
//            Serializable, Symbol$, Option

public final class Symbol
    implements Serializable
{

    public static Symbol apply(String s)
    {
        return Symbol$.MODULE$.apply(s);
    }

    public static Option unapply(Object obj)
    {
        return Symbol$.MODULE$.unapply(obj);
    }

    public static Object apply(Object obj)
    {
        return Symbol$.MODULE$.apply(obj);
    }

    public String name()
    {
        return name;
    }

    public String toString()
    {
        return (new StringBuilder()).append("'").append(name()).toString();
    }

    private Object readResolve()
        throws ObjectStreamException
    {
        return Symbol$.MODULE$.apply(name());
    }

    public int hashCode()
    {
        return name().hashCode();
    }

    public boolean equals(Object other)
    {
        return this == other;
    }

    public Symbol(String name)
    {
        this.name = name;
        super();
    }

    private final String name;
}
