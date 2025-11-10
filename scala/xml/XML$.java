// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XML.scala

package scala.xml;

import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import javax.xml.parsers.SAXParser;
import org.xml.sax.InputSource;
import scala.Enumeration;
import scala.Serializable;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxedUnit;
import scala.util.control.Exception;
import scala.util.control.Exception$;
import scala.xml.dtd.DocType;
import scala.xml.factory.XMLLoader;
import scala.xml.parsing.FactoryAdapter;

// Referenced classes of package scala.xml:
//            Utility$, MinimizeMode$, Node

public final class XML$
    implements XMLLoader
{

    public FactoryAdapter adapter()
    {
        return scala.xml.factory.XMLLoader.class.adapter(this);
    }

    public SAXParser parser()
    {
        return scala.xml.factory.XMLLoader.class.parser(this);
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

    public String xml()
    {
        return xml;
    }

    public String xmlns()
    {
        return xmlns;
    }

    public String namespace()
    {
        return namespace;
    }

    public String preserve()
    {
        return preserve;
    }

    public String space()
    {
        return space;
    }

    public String lang()
    {
        return lang;
    }

    public String encoding()
    {
        return encoding;
    }

    public XMLLoader withSAXParser(final SAXParser p)
    {
        return new XMLLoader() {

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
;
    }

    public final void save(String filename, Node node, String enc, boolean xmlDecl, DocType doctype)
    {
        FileOutputStream fos = new FileOutputStream(filename);
        Writer w = Channels.newWriter(fos.getChannel(), enc);
        Serializable serializable = new Serializable(w) {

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
;
        Exception$.MODULE$.noCatch().andFinally(serializable).apply(new Serializable(node, enc, xmlDecl, doctype, w) {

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
);
    }

    public final String save$default$3()
    {
        return encoding();
    }

    public final boolean save$default$4()
    {
        return false;
    }

    public final DocType save$default$5()
    {
        return null;
    }

    public final void write(Writer w, Node node, String enc, boolean xmlDecl, DocType doctype, scala.Enumeration.Value minimizeTags)
    {
        if(xmlDecl)
            w.write((new StringBuilder()).append("<?xml version='1.0' encoding='").append(enc).append("'?>\n").toString());
        if(doctype != null)
            w.write((new StringBuilder()).append(doctype.toString()).append("\n").toString());
        NamespaceBinding x$3;
        StringBuilder x$4;
        boolean x$5;
        boolean x$6;
        boolean x$7;
        w.write(Utility$.MODULE$.serialize(node, x$3 = Utility$.MODULE$.serialize$default$2(), x$4 = Utility$.MODULE$.serialize$default$3(), x$5 = Utility$.MODULE$.serialize$default$4(), x$6 = Utility$.MODULE$.serialize$default$5(), x$7 = Utility$.MODULE$.serialize$default$6(), minimizeTags).toString());
    }

    public final scala.Enumeration.Value write$default$6()
    {
        return MinimizeMode$.MODULE$.Default();
    }

    private XML$()
    {
        scala.xml.factory.XMLLoader.class.$init$(this);
    }

    public static final XML$ MODULE$ = this;
    private final String xml = "xml";
    private final String xmlns = "xmlns";
    private final String namespace = "http://www.w3.org/XML/1998/namespace";
    private final String preserve = "preserve";
    private final String space = "space";
    private final String lang = "lang";
    private final String encoding = "ISO-8859-1";

    static 
    {
        new XML$();
    }
}
