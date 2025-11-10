// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML.scala

package scala.xml;

import java.io.*;
import org.xml.sax.InputSource;

// Referenced classes of package scala.xml:
//            Source$

public final class Source
{

    public static InputSource fromString(String s)
    {
        return Source$.MODULE$.fromString(s);
    }

    public static InputSource fromSysId(String s)
    {
        return Source$.MODULE$.fromSysId(s);
    }

    public static InputSource fromReader(Reader reader)
    {
        return Source$.MODULE$.fromReader(reader);
    }

    public static InputSource fromInputStream(InputStream inputstream)
    {
        return Source$.MODULE$.fromInputStream(inputstream);
    }

    public static InputSource fromFile(String s)
    {
        return Source$.MODULE$.fromFile(s);
    }

    public static InputSource fromFile(FileDescriptor filedescriptor)
    {
        return Source$.MODULE$.fromFile(filedescriptor);
    }

    public static InputSource fromFile(File file)
    {
        return Source$.MODULE$.fromFile(file);
    }
}
