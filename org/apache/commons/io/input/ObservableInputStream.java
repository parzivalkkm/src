// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObservableInputStream.java

package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import org.apache.commons.io.IOUtils;

// Referenced classes of package org.apache.commons.io.input:
//            ProxyInputStream

public class ObservableInputStream extends ProxyInputStream
{
    public static abstract class Observer
    {

        public void data(int i)
            throws IOException
        {
        }

        public void data(byte abyte0[], int i, int j)
            throws IOException
        {
        }

        public void finished()
            throws IOException
        {
        }

        public void closed()
            throws IOException
        {
        }

        public void error(IOException pException)
            throws IOException
        {
            throw pException;
        }

        public Observer()
        {
        }
    }


    public ObservableInputStream(InputStream pProxy)
    {
        super(pProxy);
    }

    public void add(Observer pObserver)
    {
        observers.add(pObserver);
    }

    public void remove(Observer pObserver)
    {
        observers.remove(pObserver);
    }

    public void removeAllObservers()
    {
        observers.clear();
    }

    public int read()
        throws IOException
    {
        int result = 0;
        IOException ioe = null;
        try
        {
            result = super.read();
        }
        catch(IOException pException)
        {
            ioe = pException;
        }
        if(ioe != null)
            noteError(ioe);
        else
        if(result == -1)
            noteFinished();
        else
            noteDataByte(result);
        return result;
    }

    public int read(byte pBuffer[])
        throws IOException
    {
        int result = 0;
        IOException ioe = null;
        try
        {
            result = super.read(pBuffer);
        }
        catch(IOException pException)
        {
            ioe = pException;
        }
        if(ioe != null)
            noteError(ioe);
        else
        if(result == -1)
            noteFinished();
        else
        if(result > 0)
            noteDataBytes(pBuffer, 0, result);
        return result;
    }

    public int read(byte pBuffer[], int pOffset, int pLength)
        throws IOException
    {
        int result = 0;
        IOException ioe = null;
        try
        {
            result = super.read(pBuffer, pOffset, pLength);
        }
        catch(IOException pException)
        {
            ioe = pException;
        }
        if(ioe != null)
            noteError(ioe);
        else
        if(result == -1)
            noteFinished();
        else
        if(result > 0)
            noteDataBytes(pBuffer, pOffset, result);
        return result;
    }

    protected void noteDataBytes(byte pBuffer[], int pOffset, int pLength)
        throws IOException
    {
        Observer observer;
        for(Iterator iterator = getObservers().iterator(); iterator.hasNext(); observer.data(pBuffer, pOffset, pLength))
            observer = (Observer)iterator.next();

    }

    protected void noteFinished()
        throws IOException
    {
        Observer observer;
        for(Iterator iterator = getObservers().iterator(); iterator.hasNext(); observer.finished())
            observer = (Observer)iterator.next();

    }

    protected void noteDataByte(int pDataByte)
        throws IOException
    {
        Observer observer;
        for(Iterator iterator = getObservers().iterator(); iterator.hasNext(); observer.data(pDataByte))
            observer = (Observer)iterator.next();

    }

    protected void noteError(IOException pException)
        throws IOException
    {
        Observer observer;
        for(Iterator iterator = getObservers().iterator(); iterator.hasNext(); observer.error(pException))
            observer = (Observer)iterator.next();

    }

    protected void noteClosed()
        throws IOException
    {
        Observer observer;
        for(Iterator iterator = getObservers().iterator(); iterator.hasNext(); observer.closed())
            observer = (Observer)iterator.next();

    }

    protected List getObservers()
    {
        return observers;
    }

    public void close()
        throws IOException
    {
        IOException ioe = null;
        try
        {
            super.close();
        }
        catch(IOException e)
        {
            ioe = e;
        }
        if(ioe == null)
            noteClosed();
        else
            noteError(ioe);
    }

    public void consume()
        throws IOException
    {
        byte buffer[] = new byte[8192];
        int res;
        do
            res = read(buffer);
        while(res != -1);
    }

    private final List observers = new ArrayList();
}
