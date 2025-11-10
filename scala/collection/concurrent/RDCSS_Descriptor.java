// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrieMap.scala

package scala.collection.concurrent;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.collection.concurrent:
//            BasicNode, INode, MainNode

public class RDCSS_Descriptor
    implements Product, Serializable
{

    public INode old()
    {
        return old;
    }

    public MainNode expectedmain()
    {
        return expectedmain;
    }

    public INode nv()
    {
        return nv;
    }

    public boolean committed()
    {
        return committed;
    }

    public void committed_$eq(boolean x$1)
    {
        committed = x$1;
    }

    public RDCSS_Descriptor copy(INode old, MainNode expectedmain, INode nv)
    {
        return new RDCSS_Descriptor(old, expectedmain, nv);
    }

    public INode copy$default$1()
    {
        return old();
    }

    public MainNode copy$default$2()
    {
        return expectedmain();
    }

    public INode copy$default$3()
    {
        return nv();
    }

    public String productPrefix()
    {
        return "RDCSS_Descriptor";
    }

    public int productArity()
    {
        return 3;
    }

    public Object productElement(int x$1)
    {
        x$1;
        JVM INSTR tableswitch 0 2: default 28
    //                   0 57
    //                   1 50
    //                   2 43;
           goto _L1 _L2 _L3 _L4
_L1:
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L4:
        nv();
          goto _L5
_L3:
        expectedmain();
          goto _L5
_L2:
        old();
_L5:
        return;
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof RDCSS_Descriptor;
    }

    public int hashCode()
    {
        return ScalaRunTime$.MODULE$._hashCode(this);
    }

    public String toString()
    {
        return ScalaRunTime$.MODULE$._toString(this);
    }

    public boolean equals(Object x$1)
    {
        if(this == x$1) goto _L2; else goto _L1
_L1:
        boolean flag;
        if(x$1 instanceof RDCSS_Descriptor)
            flag = true;
        else
            flag = false;
        if(!flag) goto _L4; else goto _L3
_L3:
        INode inode;
        RDCSS_Descriptor rdcss_descriptor;
        INode inode2;
        rdcss_descriptor = (RDCSS_Descriptor)x$1;
        inode2 = old();
        inode2;
        inode2;
        inode = rdcss_descriptor.old();
        JVM INSTR ifnonnull 51;
           goto _L5 _L6
_L5:
        JVM INSTR pop ;
        if(inode == null) goto _L8; else goto _L7
_L6:
        inode;
        equals();
        JVM INSTR ifeq 135;
           goto _L8 _L7
_L8:
        MainNode mainnode;
        MainNode mainnode1 = expectedmain();
        mainnode1;
        mainnode1;
        mainnode = rdcss_descriptor.expectedmain();
        JVM INSTR ifnonnull 82;
           goto _L9 _L10
_L9:
        JVM INSTR pop ;
        if(mainnode == null) goto _L11; else goto _L7
_L10:
        mainnode;
        equals();
        JVM INSTR ifeq 135;
           goto _L11 _L7
_L11:
        INode inode1;
        INode inode3 = nv();
        inode3;
        inode3;
        inode1 = rdcss_descriptor.nv();
        JVM INSTR ifnonnull 114;
           goto _L12 _L13
_L12:
        JVM INSTR pop ;
        if(inode1 == null) goto _L14; else goto _L7
_L13:
        inode1;
        equals();
        JVM INSTR ifeq 135;
           goto _L14 _L7
_L14:
        if(!rdcss_descriptor.canEqual(this)) goto _L7; else goto _L15
_L15:
        if(true) goto _L2; else goto _L4
_L7:
        if(true) goto _L4; else goto _L2
_L2:
        true;
          goto _L16
_L4:
        false;
_L16:
        return;
    }

    public RDCSS_Descriptor(INode old, MainNode expectedmain, INode nv)
    {
        this.old = old;
        this.expectedmain = expectedmain;
        this.nv = nv;
        super();
        scala.Product.class.$init$(this);
        committed = false;
    }

    private final INode old;
    private final MainNode expectedmain;
    private final INode nv;
    private volatile boolean committed;
}
