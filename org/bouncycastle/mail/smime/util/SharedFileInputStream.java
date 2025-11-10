// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.mail.smime.util;

import java.io.*;
import java.util.*;
import javax.mail.internet.SharedInputStream;

public class SharedFileInputStream extends FilterInputStream
    implements SharedInputStream
{

    public SharedFileInputStream(String s)
        throws IOException
    {
        this(new File(s));
    }

    public SharedFileInputStream(File file)
        throws IOException
    {
        this(file, 0L, file.length());
    }

    private SharedFileInputStream(File file, long l, long l1)
        throws IOException
    {
        super(new BufferedInputStream(new FileInputStream(file)));
        _subStreams = new LinkedList();
        _parent = null;
        _file = file;
        _start = l;
        _length = l1;
        in.skip(l);
    }

    private SharedFileInputStream(SharedFileInputStream sharedfileinputstream, long l, long l1)
        throws IOException
    {
        super(new BufferedInputStream(new FileInputStream(sharedfileinputstream._file)));
        _subStreams = new LinkedList();
        _parent = sharedfileinputstream;
        _file = sharedfileinputstream._file;
        _start = l;
        _length = l1;
        in.skip(l);
    }

    public long getPosition()
    {
        return _position;
    }

    public InputStream newStream(long l, long l1)
    {
        SharedFileInputStream sharedfileinputstream;
        if(l1 < 0L)
        {
            if(_length > 0L)
                sharedfileinputstream = new SharedFileInputStream(this, _start + l, _length - l);
            else
            if(_length == 0L)
                sharedfileinputstream = new SharedFileInputStream(this, _start + l, 0L);
            else
                sharedfileinputstream = new SharedFileInputStream(this, _start + l, -1L);
        } else
        {
            sharedfileinputstream = new SharedFileInputStream(this, _start + l, l1 - l);
        }
        _subStreams.add(sharedfileinputstream);
        return sharedfileinputstream;
        IOException ioexception;
        ioexception;
        throw new IllegalStateException("unable to create shared stream: " + ioexception);
    }

    public int read(byte abyte0[])
        throws IOException
    {
        return read(abyte0, 0, abyte0.length);
    }

    public int read(byte abyte0[], int i, int j)
        throws IOException
    {
        int k = 0;
        if(j == 0)
            return 0;
        do
        {
            if(k >= j)
                break;
            int l = read();
            if(l < 0)
                break;
            abyte0[i + k] = (byte)l;
            k++;
        } while(true);
        if(k == 0)
            return -1;
        else
            return k;
    }

    public int read()
        throws IOException
    {
        if(_position == _length)
        {
            return -1;
        } else
        {
            _position++;
            return in.read();
        }
    }

    public boolean markSupported()
    {
        return true;
    }

    public long skip(long l)
        throws IOException
    {
        long l1;
        for(l1 = 0L; l1 != l && read() >= 0; l1++);
        return l1;
    }

    public void mark(int i)
    {
        _markedPosition = _position;
        in.mark(i);
    }

    public void reset()
        throws IOException
    {
        _position = _markedPosition;
        in.reset();
    }

    public SharedFileInputStream getRoot()
    {
        if(_parent != null)
            return _parent.getRoot();
        else
            return this;
    }

    public void dispose()
        throws IOException
    {
        for(Iterator iterator = _subStreams.iterator(); iterator.hasNext();)
            try
            {
                ((SharedFileInputStream)iterator.next()).dispose();
            }
            catch(IOException ioexception) { }

        in.close();
    }

    private final SharedFileInputStream _parent;
    private final File _file;
    private final long _start;
    private final long _length;
    private long _position;
    private long _markedPosition;
    private List _subStreams;
}
