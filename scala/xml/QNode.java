// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   QNode.scala

package scala.xml;

import scala.Some;

// Referenced classes of package scala.xml:
//            QNode$, Node

public final class QNode
{

    public static Some unapplySeq(Node node)
    {
        return QNode$.MODULE$.unapplySeq(node);
    }
}
