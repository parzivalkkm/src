// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConsumingQueueIterator.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            AbstractIterator

class ConsumingQueueIterator extends AbstractIterator
{

    transient ConsumingQueueIterator(Object elements[])
    {
        queue = new ArrayDeque(elements.length);
        Collections.addAll(queue, elements);
    }

    ConsumingQueueIterator(Queue queue)
    {
        this.queue = (Queue)Preconditions.checkNotNull(queue);
    }

    public Object computeNext()
    {
        return queue.isEmpty() ? endOfData() : queue.remove();
    }

    private final Queue queue;
}
