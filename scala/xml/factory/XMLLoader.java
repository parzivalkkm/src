// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLLoader.scala

package scala.xml.factory;

import java.io.*;
import java.net.URL;
import javax.xml.parsers.SAXParser;
import org.xml.sax.InputSource;
import scala.xml.Node;
import scala.xml.parsing.FactoryAdapter;

public interface XMLLoader
{

    public abstract FactoryAdapter adapter();

    public abstract SAXParser parser();

    public abstract Node loadXML(InputSource inputsource, SAXParser saxparser);

    public abstract Node loadFile(File file);

    public abstract Node loadFile(FileDescriptor filedescriptor);

    public abstract Node loadFile(String s);

    public abstract Node load(InputStream inputstream);

    public abstract Node load(Reader reader);

    public abstract Node load(String s);

    public abstract Node load(InputSource inputsource);

    public abstract Node load(URL url);

    public abstract Node loadString(String s);
}
