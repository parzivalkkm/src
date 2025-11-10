// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TryCatchBlockSorter.java

package org.objectweb.asm.commons;

import java.util.*;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.tree.*;

public class TryCatchBlockSorter extends MethodNode
{

    public TryCatchBlockSorter(MethodVisitor methodVisitor, int access, String name, String descriptor, String signature, String exceptions[])
    {
        this(0x90000, methodVisitor, access, name, descriptor, signature, exceptions);
        if(getClass() != org/objectweb/asm/commons/TryCatchBlockSorter)
            throw new IllegalStateException();
        else
            return;
    }

    protected TryCatchBlockSorter(int api, MethodVisitor methodVisitor, int access, String name, String descriptor, String signature, String exceptions[])
    {
        super(api, access, name, descriptor, signature, exceptions);
        mv = methodVisitor;
    }

    public void visitEnd()
    {
        Collections.sort(tryCatchBlocks, new Comparator() {

            public int compare(TryCatchBlockNode tryCatchBlockNode1, TryCatchBlockNode tryCatchBlockNode2)
            {
                return blockLength(tryCatchBlockNode1) - blockLength(tryCatchBlockNode2);
            }

            private int blockLength(TryCatchBlockNode tryCatchBlockNode)
            {
                int startIndex = instructions.indexOf(tryCatchBlockNode.start);
                int endIndex = instructions.indexOf(tryCatchBlockNode.end);
                return endIndex - startIndex;
            }

            public volatile int compare(Object obj, Object obj1)
            {
                return compare((TryCatchBlockNode)obj, (TryCatchBlockNode)obj1);
            }

            final TryCatchBlockSorter this$0;

            
            {
                this.this$0 = TryCatchBlockSorter.this;
                super();
            }
        }
);
        for(int i = 0; i < tryCatchBlocks.size(); i++)
            ((TryCatchBlockNode)tryCatchBlocks.get(i)).updateIndex(i);

        if(mv != null)
            accept(mv);
    }
}
