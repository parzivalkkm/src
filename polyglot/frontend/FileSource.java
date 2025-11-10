// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSource.java

package polyglot.frontend;

import java.io.*;
import java.util.Date;

// Referenced classes of package polyglot.frontend:
//            Source

public class FileSource extends Source
{

    public FileSource(File file)
        throws IOException
    {
        this(file, false);
    }

    public FileSource(File file, boolean userSpecified)
        throws IOException
    {
        super(file.getName(), userSpecified);
        this.file = file;
        if(!file.exists())
        {
            throw new FileNotFoundException(file.getName());
        } else
        {
            path = file.getPath();
            lastModified = new Date(file.lastModified());
            return;
        }
    }

    public boolean equals(Object o)
    {
        if(o instanceof FileSource)
        {
            FileSource s = (FileSource)o;
            return file.equals(s.file);
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return file.getPath().hashCode();
    }

    public Reader open()
        throws IOException
    {
        if(reader == null)
            reader = new FileReader(file);
        return reader;
    }

    public void close()
        throws IOException
    {
        if(reader != null)
        {
            reader.close();
            reader = null;
        }
    }

    public String toString()
    {
        return file.getPath();
    }

    protected final File file;
    protected FileReader reader;
}
