// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Equality.scala

package scala.xml;


// Referenced classes of package scala.xml:
//            Atom, NodeSeq, Node

public final class Equality$
{

    public Object asRef(Object x)
    {
        return x;
    }

    public boolean compareBlithely(Object x1, String x2)
    {
        Object obj;
        if(!(x1 instanceof Atom))
            break MISSING_BLOCK_LABEL_45;
        Atom atom = (Atom)x1;
        obj = atom.data();
        obj;
        if(obj != null)
            break MISSING_BLOCK_LABEL_28;
        JVM INSTR pop ;
        if(x2 != null)
            break MISSING_BLOCK_LABEL_39;
        break MISSING_BLOCK_LABEL_35;
        x2;
        equals();
        JVM INSTR ifeq 39;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_35;
_L2:
        break MISSING_BLOCK_LABEL_39;
        flag = true;
        break MISSING_BLOCK_LABEL_95;
        boolean flag;
        flag = false;
        break MISSING_BLOCK_LABEL_95;
        String s;
        if(!(x1 instanceof NodeSeq))
            break MISSING_BLOCK_LABEL_92;
        NodeSeq nodeseq = (NodeSeq)x1;
        s = nodeseq.text();
        s;
        if(s != null)
            break MISSING_BLOCK_LABEL_75;
        JVM INSTR pop ;
        if(x2 != null)
            break MISSING_BLOCK_LABEL_86;
        break MISSING_BLOCK_LABEL_82;
        x2;
        equals();
        JVM INSTR ifeq 86;
           goto _L3 _L4
_L3:
        break MISSING_BLOCK_LABEL_82;
_L4:
        break MISSING_BLOCK_LABEL_86;
        flag = true;
        break MISSING_BLOCK_LABEL_95;
        flag = false;
        break MISSING_BLOCK_LABEL_95;
        flag = false;
        return flag;
    }

    public boolean compareBlithely(Object x1, Node x2)
    {
        NodeSeq nodeseq;
        if(!(x1 instanceof NodeSeq))
            break MISSING_BLOCK_LABEL_59;
        nodeseq = (NodeSeq)x1;
        if(nodeseq.length() != 1)
            break MISSING_BLOCK_LABEL_59;
        x2;
        Node node;
        node = nodeseq.apply(0);
        if(x2 != null)
            break MISSING_BLOCK_LABEL_41;
        JVM INSTR pop ;
        if(node != null)
            break MISSING_BLOCK_LABEL_53;
        break MISSING_BLOCK_LABEL_49;
        node;
        equals();
        JVM INSTR ifeq 53;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_49;
_L2:
        break MISSING_BLOCK_LABEL_53;
        flag = true;
        break MISSING_BLOCK_LABEL_62;
        boolean flag;
        flag = false;
        break MISSING_BLOCK_LABEL_62;
        flag = false;
        return flag;
    }

    public boolean compareBlithely(Object x1, Object x2)
    {
        if(x1 == null || x2 == null)
            return x1 == x2;
        boolean flag;
        if(x2 instanceof String)
        {
            String s = (String)x2;
            flag = compareBlithely(x1, s);
        } else
        if(x2 instanceof Node)
        {
            Node node = (Node)x2;
            flag = compareBlithely(x1, node);
        } else
        {
            flag = false;
        }
        return flag;
    }

    private Equality$()
    {
    }

    public static final Equality$ MODULE$ = this;

    static 
    {
        new Equality$();
    }
}
