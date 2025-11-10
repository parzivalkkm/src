// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Text.scala

package scala.xml;

import scala.Option;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml:
//            Atom, Text$, Utility$

public class Text extends Atom
{

    public static Option unapply(Object obj)
    {
        return Text$.MODULE$.unapply(obj);
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return Utility$.MODULE$.escape((String)super.data(), sb);
    }

    public Text(String data)
    {
        super(data);
    }
}
