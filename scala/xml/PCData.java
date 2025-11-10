// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PCData.scala

package scala.xml;

import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml:
//            Atom, PCData$

public class PCData extends Atom
{

    public static Option unapply(Object obj)
    {
        return PCData$.MODULE$.unapply(obj);
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return sb.append((new StringOps("<![CDATA[%s]]>")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            (String)super.data()
        })))));
    }

    public PCData(String data)
    {
        super(data);
    }
}
