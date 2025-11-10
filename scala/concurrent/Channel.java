// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Channel.scala

package scala.concurrent;


public class Channel
{
    public class LinkedList
    {

        public Object elem()
        {
            return elem;
        }

        public void elem_$eq(Object x$1)
        {
            elem = x$1;
        }

        public LinkedList next()
        {
            return next;
        }

        public void next_$eq(LinkedList x$1)
        {
            next = x$1;
        }

        public Channel scala$concurrent$Channel$LinkedList$$$outer()
        {
            return $outer;
        }

        private Object elem;
        private LinkedList next;
        public final Channel $outer;

        public LinkedList()
        {
            if(Channel.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Channel.this;
                super();
                next = null;
                return;
            }
        }
    }


    private LinkedList written()
    {
        return written;
    }

    private void written_$eq(LinkedList x$1)
    {
        written = x$1;
    }

    private LinkedList lastWritten()
    {
        return lastWritten;
    }

    private void lastWritten_$eq(LinkedList x$1)
    {
        lastWritten = x$1;
    }

    private int nreaders()
    {
        return nreaders;
    }

    private void nreaders_$eq(int x$1)
    {
        nreaders = x$1;
    }

    public synchronized void write(Object x)
    {
        lastWritten().eq(x);
        lastWritten().eq(new LinkedList());
        lastWritten_$eq(lastWritten().next());
        if(nreaders() > 0)
            notify();
    }

    public synchronized Object read()
    {
_L2:
        if(written().next() != null)
            break; /* Loop/switch isn't completed */
        nreaders_$eq(nreaders() + 1);
        wait();
        nreaders_$eq(nreaders() - 1);
        if(true) goto _L2; else goto _L1
_L1:
        Object x = written().elem();
        written_$eq(written().next());
        return x;
        Exception exception;
        exception;
        nreaders_$eq(nreaders() - 1);
        throw exception;
    }

    public Channel()
    {
        written = new LinkedList();
        lastWritten = written();
        nreaders = 0;
    }

    private LinkedList written;
    private LinkedList lastWritten;
    private int nreaders;
}
