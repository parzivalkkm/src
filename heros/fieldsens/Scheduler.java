// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scheduler.java

package heros.fieldsens;

import com.google.common.collect.Lists;
import java.util.LinkedList;

public class Scheduler
{

    public Scheduler()
    {
        worklist = Lists.newLinkedList();
    }

    public void schedule(Runnable job)
    {
        worklist.add(job);
    }

    public void runAndAwaitCompletion()
    {
        for(; !worklist.isEmpty(); ((Runnable)worklist.removeLast()).run());
    }

    private LinkedList worklist;
}
