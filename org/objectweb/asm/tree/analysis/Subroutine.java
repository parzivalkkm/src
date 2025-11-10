// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Subroutine.java

package org.objectweb.asm.tree.analysis;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;

final class Subroutine
{

    Subroutine(LabelNode start, int maxLocals, JumpInsnNode caller)
    {
        this.start = start;
        localsUsed = new boolean[maxLocals];
        callers = new ArrayList();
        callers.add(caller);
    }

    Subroutine(Subroutine subroutine)
    {
        start = subroutine.start;
        localsUsed = (boolean[])subroutine.localsUsed.clone();
        callers = new ArrayList(subroutine.callers);
    }

    public boolean merge(Subroutine subroutine)
    {
        boolean changed = false;
        for(int i = 0; i < localsUsed.length; i++)
            if(subroutine.localsUsed[i] && !localsUsed[i])
            {
                localsUsed[i] = true;
                changed = true;
            }

        if(subroutine.start == start)
        {
            for(int i = 0; i < subroutine.callers.size(); i++)
            {
                JumpInsnNode caller = (JumpInsnNode)subroutine.callers.get(i);
                if(!callers.contains(caller))
                {
                    callers.add(caller);
                    changed = true;
                }
            }

        }
        return changed;
    }

    final LabelNode start;
    final boolean localsUsed[];
    final List callers;
}
