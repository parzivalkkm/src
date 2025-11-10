// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.scala

package scala.xml;

import scala.*;
import scala.collection.Seq;
import scala.collection.TraversableLike;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            NodeSeq, Node$, Atom, TopScope$, 
//            NamespaceBinding, MetaData, Null$, Group, 
//            Equality, Utility$, TypeSymbol

public abstract class Node extends NodeSeq
{

    public static Some unapplySeq(Node node)
    {
        return Node$.MODULE$.unapplySeq(node);
    }

    public static String EmptyNamespace()
    {
        return Node$.MODULE$.EmptyNamespace();
    }

    public static MetaData NoAttributes()
    {
        return Node$.MODULE$.NoAttributes();
    }

    public String prefix()
    {
        return null;
    }

    public abstract String label();

    public boolean isAtom()
    {
        return this instanceof Atom;
    }

    public boolean doCollectNamespaces()
    {
        return true;
    }

    public boolean doTransform()
    {
        return true;
    }

    public NamespaceBinding scope()
    {
        return TopScope$.MODULE$;
    }

    public String namespace()
    {
        return getNamespace(prefix());
    }

    public String getNamespace(String pre)
    {
        return scope() != null ? scope().getURI(pre) : null;
    }

    public final Option attribute(String key)
    {
        return attributes().get(key);
    }

    public final Option attribute(String uri, String key)
    {
        return attributes().get(uri, this, key);
    }

    public MetaData attributes()
    {
        return Null$.MODULE$;
    }

    public abstract Seq child();

    public Seq nonEmptyChildren()
    {
        return (Seq)child().filterNot(new Serializable() {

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
);
    }

    public List descendant()
    {
        return (List)child().toList().flatMap(new Serializable() {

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
, List$.MODULE$.canBuildFrom());
    }

    public List descendant_or_self()
    {
        return descendant().$colon$colon(this);
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof Group)
            flag = false;
        else
        if(other instanceof Node)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public Seq basisForHashCode()
    {
        String s = prefix();
        String s1 = label();
        MetaData metadata = attributes();
        return nonEmptyChildren().toList().$colon$colon(metadata).$colon$colon(s1).$colon$colon(s);
    }

    public boolean strict_$eq$eq(Equality other)
    {
        String s;
        Node node;
        boolean flag;
        String s2;
        if(other instanceof Group)
        {
            flag = false;
            break MISSING_BLOCK_LABEL_146;
        }
        if(!(other instanceof Node))
            break MISSING_BLOCK_LABEL_143;
        node = (Node)other;
        s2 = prefix();
        s2;
        s2;
        s = node.prefix();
        JVM INSTR ifnonnull 48;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_40;
_L2:
        break MISSING_BLOCK_LABEL_48;
        JVM INSTR pop ;
        if(s != null)
            break MISSING_BLOCK_LABEL_137;
        break MISSING_BLOCK_LABEL_55;
        s;
        equals();
        JVM INSTR ifeq 137;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_55;
_L4:
        break MISSING_BLOCK_LABEL_137;
        String s1;
        String s3 = label();
        s3;
        s3;
        s1 = node.label();
        JVM INSTR ifnonnull 77;
           goto _L5 _L6
_L5:
        break MISSING_BLOCK_LABEL_69;
_L6:
        break MISSING_BLOCK_LABEL_77;
        JVM INSTR pop ;
        if(s1 != null)
            break MISSING_BLOCK_LABEL_137;
        break MISSING_BLOCK_LABEL_84;
        s1;
        equals();
        JVM INSTR ifeq 137;
           goto _L7 _L8
_L7:
        break MISSING_BLOCK_LABEL_84;
_L8:
        break MISSING_BLOCK_LABEL_137;
        MetaData metadata;
        MetaData metadata1 = attributes();
        metadata1;
        metadata1;
        metadata = node.attributes();
        JVM INSTR ifnonnull 108;
           goto _L9 _L10
_L9:
        break MISSING_BLOCK_LABEL_99;
_L10:
        break MISSING_BLOCK_LABEL_108;
        JVM INSTR pop ;
        if(metadata != null)
            break MISSING_BLOCK_LABEL_137;
        break MISSING_BLOCK_LABEL_116;
        metadata;
        equals();
        JVM INSTR ifeq 137;
           goto _L11 _L12
_L11:
        break MISSING_BLOCK_LABEL_116;
_L12:
        break MISSING_BLOCK_LABEL_137;
        if(nonEmptyChildren().sameElements(node.nonEmptyChildren()))
        {
            flag = true;
            break MISSING_BLOCK_LABEL_146;
        }
        flag = false;
        break MISSING_BLOCK_LABEL_146;
        flag = false;
        return flag;
    }

    public Seq theSeq()
    {
        return Nil$.MODULE$.$colon$colon(this);
    }

    public String buildString(boolean stripComments)
    {
        NamespaceBinding x$10 = Utility$.MODULE$.serialize$default$2();
        StringBuilder x$11 = Utility$.MODULE$.serialize$default$3();
        boolean x$12 = Utility$.MODULE$.serialize$default$5();
        boolean x$13 = Utility$.MODULE$.serialize$default$6();
        scala.Enumeration.Value x$14 = Utility$.MODULE$.serialize$default$7();
        return Utility$.MODULE$.serialize(this, x$10, x$11, stripComments, x$12, x$13, x$14).toString();
    }

    public String toString()
    {
        return buildString(false);
    }

    public StringBuilder nameToString(StringBuilder sb)
    {
        if(prefix() != null) goto _L2; else goto _L1
_L1:
        BoxedUnit.UNIT;
          goto _L3
_L2:
        sb.append(prefix());
        sb.append(':');
_L3:
        JVM INSTR pop ;
        return sb.append(label());
    }

    public TypeSymbol xmlType()
    {
        return null;
    }

    public String text()
    {
        return super.text();
    }

    public Node()
    {
    }
}
