// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;

import java.io.*;

// Referenced classes of package org.bouncycastle.cms:
//            CMSProcessable, CMSException

public class CMSProcessableFile
    implements CMSProcessable
{

    public CMSProcessableFile(File file)
    {
        this(file, 32768);
    }

    public CMSProcessableFile(File file, int i)
    {
        _file = file;
        _buf = new byte[i];
    }

    public void write(OutputStream outputstream)
        throws IOException, CMSException
    {
        FileInputStream fileinputstream = new FileInputStream(_file);
        int i;
        while((i = fileinputstream.read(_buf, 0, _buf.length)) > 0) 
            outputstream.write(_buf, 0, i);
        fileinputstream.close();
    }

    public Object getContent()
    {
        return _file;
    }

    private static final int DEFAULT_BUF_SIZE = 32768;
    private final File _file;
    private final byte _buf[];
}
