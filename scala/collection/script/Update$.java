// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Message.scala

package scala.collection.script;

import scala.*;

// Referenced classes of package scala.collection.script:
//            Update, Location

public final class Update$
    implements Serializable
{

    public final String toString()
    {
        return "Update";
    }

    public Update apply(Location location, Object elem)
    {
        return new Update(location, elem);
    }

    public Option unapply(Update x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.location(), x$0.elem())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Update$()
    {
    }

    public static final Update$ MODULE$ = this;

    static 
    {
        new Update$();
    }
}
