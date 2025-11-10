// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Edge.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Label

final class Edge
{

    Edge(int info, Label successor, Edge nextEdge)
    {
        this.info = info;
        this.successor = successor;
        this.nextEdge = nextEdge;
    }

    static final int JUMP = 0;
    static final int EXCEPTION = 0x7fffffff;
    final int info;
    final Label successor;
    Edge nextEdge;
}
