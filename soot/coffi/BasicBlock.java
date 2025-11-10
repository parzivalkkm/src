// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BasicBlock.java

package soot.coffi;

import java.util.*;
import soot.G;
import soot.jimple.Stmt;
import soot.util.ArraySet;

// Referenced classes of package soot.coffi:
//            Instruction

class BasicBlock
{

    Stmt getHeadJStmt()
    {
        return (Stmt)statements.get(0);
    }

    Stmt getTailJStmt()
    {
        return (Stmt)statements.get(statements.size() - 1);
    }

    public BasicBlock(Instruction insts)
    {
        addressesToFixup = new ArraySet();
        id = G.v().coffi_BasicBlock_ids++;
        head = insts;
        tail = head;
        size = 0;
        if(head != null)
        {
            size++;
            for(; tail.next != null; tail = tail.next)
                size++;

        }
        succ = new Vector(2, 10);
        pred = new Vector(2, 3);
    }

    public BasicBlock(Instruction headinsn, Instruction tailinsn)
    {
        addressesToFixup = new ArraySet();
        id = G.v().coffi_BasicBlock_ids++;
        head = headinsn;
        tail = tailinsn;
        succ = new Vector(2, 10);
        pred = new Vector(2, 3);
    }

    public int hashCode()
    {
        return (new Integer(head.label)).hashCode();
    }

    public boolean equals(BasicBlock b)
    {
        return this == b;
    }

    public String toString()
    {
        return (new StringBuilder()).append("BB: ").append(id).toString();
    }

    public int size;
    public Instruction head;
    public Instruction tail;
    public Vector succ;
    public Vector pred;
    public boolean inq;
    public boolean beginException;
    public boolean beginCode;
    boolean done;
    public BasicBlock next;
    public long id;
    List statements;
    Set addressesToFixup;
}
