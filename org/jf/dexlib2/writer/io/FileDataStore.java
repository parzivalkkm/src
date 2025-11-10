// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileDataStore.java

package org.jf.dexlib2.writer.io;

import java.io.*;
import org.jf.util.RandomAccessFileInputStream;
import org.jf.util.RandomAccessFileOutputStream;

// Referenced classes of package org.jf.dexlib2.writer.io:
//            DexDataStore

public class FileDataStore
    implements DexDataStore
{

    public FileDataStore(File file)
        throws FileNotFoundException, IOException
    {
        raf = new RandomAccessFile(file, "rw");
        raf.setLength(0L);
    }

    public OutputStream outputAt(int offset)
    {
        return new RandomAccessFileOutputStream(raf, offset);
    }

    public InputStream readAt(int offset)
    {
        return new RandomAccessFileInputStream(raf, offset);
    }

    public void close()
        throws IOException
    {
        raf.close();
    }

    private final RandomAccessFile raf;
}
