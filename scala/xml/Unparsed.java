// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Unparsed.scala

package scala.xml;

import scala.Some;
import scala.collection.mutable.StringBuilder;

// Referenced classes of package scala.xml:
//            Atom, Unparsed$

public class Unparsed extends Atom
{

    public static Some unapply(Unparsed unparsed)
    {
        return Unparsed$.MODULE$.unapply(unparsed);
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append((String)super.data());
    }

    public Unparsed(String data)
    {
        super(data);
    }
}
