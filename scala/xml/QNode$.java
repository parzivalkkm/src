// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QNode.scala

package scala.xml;

import scala.Some;
import scala.Tuple4;

// Referenced classes of package scala.xml:
//            Node, NamespaceBinding

public final class QNode$
{

    public Some unapplySeq(Node n)
    {
        return new Some(new Tuple4(n.scope().getURI(n.prefix()), n.label(), n.attributes(), n.child()));
    }

    private QNode$()
    {
    }

    public static final QNode$ MODULE$ = this;

    static 
    {
        new QNode$();
    }
}
