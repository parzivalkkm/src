// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Message.scala

package scala.collection.script;

import scala.*;

// Referenced classes of package scala.collection.script:
//            Include, Location

public final class Include$
    implements Serializable
{

    public final String toString()
    {
        return "Include";
    }

    public Include apply(Location location, Object elem)
    {
        return new Include(location, elem);
    }

    public Option unapply(Include x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.location(), x$0.elem())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Include$()
    {
    }

    public static final Include$ MODULE$ = this;

    static 
    {
        new Include$();
    }
}
