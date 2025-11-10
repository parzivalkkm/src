// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML.scala

package scala.xml;

import java.io.*;
import org.xml.sax.InputSource;

public final class Source$
{

    public InputSource fromFile(File file)
    {
        return new InputSource(new FileInputStream(file));
    }

    public InputSource fromFile(FileDescriptor fd)
    {
        return new InputSource(new FileInputStream(fd));
    }

    public InputSource fromFile(String name)
    {
        return new InputSource(new FileInputStream(name));
    }

    public InputSource fromInputStream(InputStream is)
    {
        return new InputSource(is);
    }

    public InputSource fromReader(Reader reader)
    {
        return new InputSource(reader);
    }

    public InputSource fromSysId(String sysID)
    {
        return new InputSource(sysID);
    }

    public InputSource fromString(String string)
    {
        return fromReader(new StringReader(string));
    }

    private Source$()
    {
    }

    public static final Source$ MODULE$ = this;

    static 
    {
        new Source$();
    }
}
