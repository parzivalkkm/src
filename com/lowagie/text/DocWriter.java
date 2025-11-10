// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text;

import com.lowagie.text.pdf.OutputStreamCounter;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text:
//            ExceptionConverter, DocListener, DocumentException, Rectangle, 
//            Document, Element, HeaderFooter

public abstract class DocWriter
    implements DocListener
{

    protected DocWriter()
    {
        open = false;
        pause = false;
        closeStream = true;
    }

    protected DocWriter(Document document1, OutputStream outputstream)
    {
        open = false;
        pause = false;
        closeStream = true;
        document = document1;
        os = new OutputStreamCounter(new BufferedOutputStream(outputstream));
    }

    public boolean add(Element element)
        throws DocumentException
    {
        return false;
    }

    public void open()
    {
        open = true;
    }

    public boolean setPageSize(Rectangle rectangle)
    {
        pageSize = rectangle;
        return true;
    }

    public boolean setMargins(float f, float f1, float f2, float f3)
    {
        return false;
    }

    public boolean newPage()
    {
        return open;
    }

    public void setHeader(HeaderFooter headerfooter)
    {
    }

    public void resetHeader()
    {
    }

    public void setFooter(HeaderFooter headerfooter)
    {
    }

    public void resetFooter()
    {
    }

    public void resetPageCount()
    {
    }

    public void setPageCount(int i)
    {
    }

    public void close()
    {
        open = false;
        try
        {
            os.flush();
            if(closeStream)
                os.close();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public static final byte[] getISOBytes(String s)
    {
        if(s == null)
            return null;
        int i = s.length();
        byte abyte0[] = new byte[i];
        for(int j = 0; j < i; j++)
            abyte0[j] = (byte)s.charAt(j);

        return abyte0;
    }

    public void pause()
    {
        pause = true;
    }

    public boolean isPaused()
    {
        return pause;
    }

    public void resume()
    {
        pause = false;
    }

    public void flush()
    {
        try
        {
            os.flush();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    protected void write(String s)
        throws IOException
    {
        os.write(getISOBytes(s));
    }

    protected void addTabs(int i)
        throws IOException
    {
        os.write(10);
        for(int j = 0; j < i; j++)
            os.write(9);

    }

    protected void write(String s, String s1)
        throws IOException
    {
        os.write(32);
        write(s);
        os.write(61);
        os.write(34);
        write(s1);
        os.write(34);
    }

    protected void writeStart(String s)
        throws IOException
    {
        os.write(60);
        write(s);
    }

    protected void writeEnd(String s)
        throws IOException
    {
        os.write(60);
        os.write(47);
        write(s);
        os.write(62);
    }

    protected void writeEnd()
        throws IOException
    {
        os.write(32);
        os.write(47);
        os.write(62);
    }

    protected boolean writeMarkupAttributes(Properties properties)
        throws IOException
    {
        if(properties == null)
            return false;
        String s;
        for(Iterator iterator = properties.keySet().iterator(); iterator.hasNext(); write(s, properties.getProperty(s)))
            s = String.valueOf(iterator.next());

        properties.clear();
        return true;
    }

    public boolean isCloseStream()
    {
        return closeStream;
    }

    public void setCloseStream(boolean flag)
    {
        closeStream = flag;
    }

    public boolean setMarginMirroring(boolean flag)
    {
        return false;
    }

    public static final byte NEWLINE = 10;
    public static final byte TAB = 9;
    public static final byte LT = 60;
    public static final byte SPACE = 32;
    public static final byte EQUALS = 61;
    public static final byte QUOTE = 34;
    public static final byte GT = 62;
    public static final byte FORWARD = 47;
    protected Rectangle pageSize;
    protected Document document;
    protected OutputStreamCounter os;
    protected boolean open;
    protected boolean pause;
    protected boolean closeStream;
}
