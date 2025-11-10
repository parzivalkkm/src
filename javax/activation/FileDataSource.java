// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileDataSource.java

package javax.activation;

import java.io.*;

// Referenced classes of package javax.activation:
//            DataSource, FileTypeMap

public class FileDataSource
    implements DataSource
{

    public FileDataSource(File file)
    {
        _file = null;
        typeMap = null;
        _file = file;
    }

    public FileDataSource(String name)
    {
        this(new File(name));
    }

    public InputStream getInputStream()
        throws IOException
    {
        return new FileInputStream(_file);
    }

    public OutputStream getOutputStream()
        throws IOException
    {
        return new FileOutputStream(_file);
    }

    public String getContentType()
    {
        if(typeMap == null)
            return FileTypeMap.getDefaultFileTypeMap().getContentType(_file);
        else
            return typeMap.getContentType(_file);
    }

    public String getName()
    {
        return _file.getName();
    }

    public File getFile()
    {
        return _file;
    }

    public void setFileTypeMap(FileTypeMap map)
    {
        typeMap = map;
    }

    private File _file;
    private FileTypeMap typeMap;
}
