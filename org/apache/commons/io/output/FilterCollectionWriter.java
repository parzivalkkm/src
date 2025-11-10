// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterCollectionWriter.java

package org.apache.commons.io.output;

import java.io.IOException;
import java.io.Writer;
import java.util.*;
import org.apache.commons.io.IOExceptionList;
import org.apache.commons.io.IOIndexedException;

public class FilterCollectionWriter extends Writer
{

    protected FilterCollectionWriter(Collection writers)
    {
        EMPTY_WRITERS = Collections.emptyList();
        this.writers = writers != null ? writers : EMPTY_WRITERS;
    }

    protected transient FilterCollectionWriter(Writer writers[])
    {
        EMPTY_WRITERS = Collections.emptyList();
        this.writers = ((Collection) (writers != null ? ((Collection) (Arrays.asList(writers))) : EMPTY_WRITERS));
    }

    public Writer append(char c)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.append(c);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return this;
    }

    public Writer append(CharSequence csq)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.append(csq);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return this;
    }

    public Writer append(CharSequence csq, int start, int end)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.append(csq, start, end);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return this;
    }

    public void close()
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.close();
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public void flush()
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.flush();
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public void write(char cbuf[], int off, int len)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.write(cbuf, off, len);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public void write(char cbuf[])
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.write(cbuf);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public void write(int c)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.write(c);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public void write(String str)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.write(str);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public void write(String str, int off, int len)
        throws IOException
    {
        List causeList = new ArrayList();
        int i = 0;
        for(Iterator iterator = writers.iterator(); iterator.hasNext(); i++)
        {
            Writer w = (Writer)iterator.next();
            if(w == null)
                continue;
            try
            {
                w.write(str, off, len);
            }
            catch(IOException e)
            {
                causeList.add(new IOIndexedException(i, e));
            }
        }

        if(!causeList.isEmpty())
            throw new IOExceptionList(causeList);
        else
            return;
    }

    public volatile Appendable append(char c)
        throws IOException
    {
        return append(c);
    }

    public volatile Appendable append(CharSequence charsequence, int i, int j)
        throws IOException
    {
        return append(charsequence, i, j);
    }

    public volatile Appendable append(CharSequence charsequence)
        throws IOException
    {
        return append(charsequence);
    }

    protected final Collection EMPTY_WRITERS;
    protected final Collection writers;
}
