// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.scala

package scala.xml;

import scala.*;
import scala.collection.immutable.List;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.xml:
//            Null$, Node, MetaData

public final class Node$
{

    public final MetaData NoAttributes()
    {
        return Null$.MODULE$;
    }

    public String EmptyNamespace()
    {
        return EmptyNamespace;
    }

    public Some unapplySeq(Node n)
    {
        return new Some(new Tuple3(n.label(), n.attributes(), n.child()));
    }

    private Node$()
    {
    }

    public static final Node$ MODULE$ = this;
    private final String EmptyNamespace = "";

    static 
    {
        new Node$();
    }

    // Unreferenced inner class scala/xml/Node$$anonfun$descendant$1

/* anonymous class */
    public class anonfun.descendant._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final List apply(Node x)
        {
            return x.descendant().$colon$colon(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Node)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/xml/Node$$anonfun$nonEmptyChildren$1

/* anonymous class */
    public class anonfun.nonEmptyChildren._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(Node x$1)
        {
            String s = x$1.toString();
            s;
            if(s != null) goto _L2; else goto _L1
_L1:
            JVM INSTR pop ;
            if("" == null) goto _L4; else goto _L3
_L2:
            "";
            equals();
            JVM INSTR ifeq 29;
               goto _L4 _L3
_L4:
            true;
              goto _L5
_L3:
            false;
_L5:
            return;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply((Node)v1));
        }

        public static final long serialVersionUID = 0L;

    }

}
