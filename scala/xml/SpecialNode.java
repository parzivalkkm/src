// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SpecialNode.scala

package scala.xml;

import scala.collection.Seq;
import scala.collection.immutable.Nil$;
import scala.collection.mutable.StringBuilder;
import scala.runtime.Null$;
import scala.xml.pull.XMLEvent;

// Referenced classes of package scala.xml:
//            Node, Null$, MetaData

public abstract class SpecialNode extends Node
    implements XMLEvent
{

    public final scala.xml.Null$ attributes()
    {
        return Null$.MODULE$;
    }

    public final Null$ namespace()
    {
        return null;
    }

    public final Nil$ child()
    {
        return Nil$.MODULE$;
    }

    public abstract StringBuilder buildString(StringBuilder stringbuilder);

    public final volatile Seq child()
    {
        return child();
    }

    public final volatile String namespace()
    {
        namespace();
        return null;
    }

    public final volatile MetaData attributes()
    {
        return attributes();
    }

    public SpecialNode()
    {
    }
}
