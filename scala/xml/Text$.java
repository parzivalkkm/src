// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Text.scala

package scala.xml;

import scala.*;

// Referenced classes of package scala.xml:
//            Text, Atom

public final class Text$
    implements Serializable
{

    public Text apply(String data)
    {
        return new Text(data);
    }

    public Option unapply(Object other)
    {
        Object obj;
        if(other instanceof Text)
        {
            Text text = (Text)other;
            obj = new Some(text.data());
        } else
        {
            obj = None$.MODULE$;
        }
        return ((Option) (obj));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private Text$()
    {
    }

    public static final Text$ MODULE$ = this;

    static 
    {
        new Text$();
    }
}
