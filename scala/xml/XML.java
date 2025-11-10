// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML.scala

package scala.xml;

import java.io.*;
import java.net.URL;
import javax.xml.parsers.SAXParser;
import org.xml.sax.InputSource;
import scala.Enumeration;
import scala.Serializable;
import scala.runtime.BoxedUnit;
import scala.xml.dtd.DocType;
import scala.xml.factory.XMLLoader;
import scala.xml.parsing.FactoryAdapter;

// Referenced classes of package scala.xml:
//            XML$, Node

public final class XML
{

    public static Node loadString(String s)
    {
        return XML$.MODULE$.loadString(s);
    }

    public static Node load(URL url)
    {
        return XML$.MODULE$.load(url);
    }

    public static Node load(InputSource inputsource)
    {
        return XML$.MODULE$.load(inputsource);
    }

    public static Node load(String s)
    {
        return XML$.MODULE$.load(s);
    }

    public static Node load(Reader reader)
    {
        return XML$.MODULE$.load(reader);
    }

    public static Node load(InputStream inputstream)
    {
        return XML$.MODULE$.load(inputstream);
    }

    public static Node loadFile(String s)
    {
        return XML$.MODULE$.loadFile(s);
    }

    public static Node loadFile(FileDescriptor filedescriptor)
    {
        return XML$.MODULE$.loadFile(filedescriptor);
    }

    public static Node loadFile(File file)
    {
        return XML$.MODULE$.loadFile(file);
    }

    public static Node loadXML(InputSource inputsource, SAXParser saxparser)
    {
        return XML$.MODULE$.loadXML(inputsource, saxparser);
    }

    public static SAXParser parser()
    {
        return XML$.MODULE$.parser();
    }

    public static FactoryAdapter adapter()
    {
        return XML$.MODULE$.adapter();
    }

    public static scala.Enumeration.Value write$default$6()
    {
        return XML$.MODULE$.write$default$6();
    }

    public static DocType save$default$5()
    {
        return XML$.MODULE$.save$default$5();
    }

    public static boolean save$default$4()
    {
        return XML$.MODULE$.save$default$4();
    }

    public static String save$default$3()
    {
        return XML$.MODULE$.save$default$3();
    }

    public static void write(Writer writer, Node node, String s, boolean flag, DocType doctype, scala.Enumeration.Value value)
    {
        XML$.MODULE$.write(writer, node, s, flag, doctype, value);
    }

    public static void save(String s, Node node, String s1, boolean flag, DocType doctype)
    {
        XML$.MODULE$.save(s, node, s1, flag, doctype);
    }

    public static XMLLoader withSAXParser(SAXParser saxparser)
    {
        return XML$.MODULE$.withSAXParser(saxparser);
    }

    public static String encoding()
    {
        return XML$.MODULE$.encoding();
    }

    public static String lang()
    {
        return XML$.MODULE$.lang();
    }

    public static String space()
    {
        return XML$.MODULE$.space();
    }

    public static String preserve()
    {
        return XML$.MODULE$.preserve();
    }

    public static String namespace()
    {
        return XML$.MODULE$.namespace();
    }

    public static String xmlns()
    {
        return XML$.MODULE$.xmlns();
    }

    public static String xml()
    {
        return XML$.MODULE$.xml();
    }

    // Unreferenced inner class scala/xml/XML$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements XMLLoader
    {

        public FactoryAdapter adapter()
        {
            return scala.xml.factory.XMLLoader.class.adapter(this);
        }

        public Node loadXML(InputSource source, SAXParser parser)
        {
            return scala.xml.factory.XMLLoader.class.loadXML(this, source, parser);
        }

        public Node loadFile(File file)
        {
            return scala.xml.factory.XMLLoader.class.loadFile(this, file);
        }

        public Node loadFile(FileDescriptor fd)
        {
            return scala.xml.factory.XMLLoader.class.loadFile(this, fd);
        }

        public Node loadFile(String name)
        {
            return scala.xml.factory.XMLLoader.class.loadFile(this, name);
        }

        public Node load(InputStream is)
        {
            return scala.xml.factory.XMLLoader.class.load(this, is);
        }

        public Node load(Reader reader)
        {
            return scala.xml.factory.XMLLoader.class.load(this, reader);
        }

        public Node load(String sysID)
        {
            return scala.xml.factory.XMLLoader.class.load(this, sysID);
        }

        public Node load(InputSource source)
        {
            return scala.xml.factory.XMLLoader.class.load(this, source);
        }

        public Node load(URL url)
        {
            return scala.xml.factory.XMLLoader.class.load(this, url);
        }

        public Node loadString(String string)
        {
            return scala.xml.factory.XMLLoader.class.loadString(this, string);
        }

        public SAXParser parser()
        {
            return parser;
        }

        private final SAXParser parser;

            public 
            {
                scala.xml.factory.XMLLoader.class.$init$(this);
                parser = p$1;
            }
    }


    // Unreferenced inner class scala/xml/XML$$anonfun$save$1

/* anonymous class */
    public static class .anonfun.save._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            w$1.close();
        }

        public void apply$mcV$sp()
        {
            w$1.close();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final Writer w$1;

            public 
            {
                this.w$1 = w$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/XML$$anonfun$save$2

/* anonymous class */
    public static class .anonfun.save._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            apply$mcV$sp();
        }

        public void apply$mcV$sp()
        {
            XML$.MODULE$.write(w$1, node$1, enc$1, xmlDecl$1, doctype$1, XML$.MODULE$.write$default$6());
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Node node$1;
        private final String enc$1;
        private final boolean xmlDecl$1;
        private final DocType doctype$1;
        private final Writer w$1;

            public 
            {
                this.node$1 = node$1;
                this.enc$1 = enc$1;
                this.xmlDecl$1 = xmlDecl$1;
                this.doctype$1 = doctype$1;
                this.w$1 = w$1;
                super();
            }
    }

}
