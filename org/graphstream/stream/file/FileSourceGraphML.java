// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceGraphML.java

package org.graphstream.stream.file;

import java.io.*;
import java.net.URL;
import java.util.*;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.*;
import org.graphstream.stream.SourceBase;

// Referenced classes of package org.graphstream.stream.file:
//            FileSource

public class FileSourceGraphML extends SourceBase
    implements FileSource, XMLStreamConstants
{
    protected static class EndPoint
    {

        String id;
        String node;
        String port;
        String desc;
        EndPointType type;

        EndPoint()
        {
            id = null;
            node = null;
            port = null;
            desc = null;
            type = EndPointType.UNDIR;
        }
    }

    protected static class Port
    {

        String name;
        String desc;
        LinkedList datas;
        LinkedList ports;

        Port()
        {
            name = null;
            desc = null;
            datas = new LinkedList();
            ports = new LinkedList();
        }
    }

    protected static class Locator
    {

        String href;
        String xlink;
        String type;

        Locator()
        {
            xlink = "http://www.w3.org/TR/2000/PR-xlink-20001220/";
            type = "simple";
            href = null;
        }
    }

    protected static class Data
    {

        Key key;
        String id;
        String value;

        protected Data()
        {
        }
    }

    protected static class Key
    {

        Object getKeyValue(String value)
        {
            if(value == null)
                return null;
            static class _cls1
            {

                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$LocatorAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$PortAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EndPointAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$DataAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$GraphAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$NodeAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$HyperEdgeAttribute[];

                static 
                {
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$HyperEdgeAttribute = new int[HyperEdgeAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$HyperEdgeAttribute[HyperEdgeAttribute.ID.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute = new int[EdgeAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[EdgeAttribute.ID.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[EdgeAttribute.DIRECTED.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[EdgeAttribute.SOURCE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[EdgeAttribute.TARGET.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[EdgeAttribute.SOURCEPORT.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EdgeAttribute[EdgeAttribute.TARGETPORT.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$NodeAttribute = new int[NodeAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$NodeAttribute[NodeAttribute.ID.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$GraphAttribute = new int[GraphAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$GraphAttribute[GraphAttribute.ID.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$GraphAttribute[GraphAttribute.EDGEDEFAULT.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$DataAttribute = new int[DataAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$DataAttribute[DataAttribute.KEY.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$DataAttribute[DataAttribute.ID.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EndPointAttribute = new int[EndPointAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EndPointAttribute[EndPointAttribute.NODE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EndPointAttribute[EndPointAttribute.ID.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EndPointAttribute[EndPointAttribute.PORT.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$EndPointAttribute[EndPointAttribute.TYPE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$PortAttribute = new int[PortAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$PortAttribute[PortAttribute.NAME.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttribute = new int[KeyAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttribute[KeyAttribute.ID.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttribute[KeyAttribute.FOR.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttribute[KeyAttribute.ATTR_TYPE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttribute[KeyAttribute.ATTR_NAME.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$LocatorAttribute = new int[LocatorAttribute.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$LocatorAttribute[LocatorAttribute.XMLNS_XLINK.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$LocatorAttribute[LocatorAttribute.XLINK_HREF.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$LocatorAttribute[LocatorAttribute.XLINK_TYPE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType = new int[KeyAttrType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[KeyAttrType.STRING.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[KeyAttrType.INT.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[KeyAttrType.LONG.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[KeyAttrType.FLOAT.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[KeyAttrType.DOUBLE.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGraphML$KeyAttrType[KeyAttrType.BOOLEAN.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.KeyAttrType[type.ordinal()])
            {
            case 1: // '\001'
                return value;

            case 2: // '\002'
                return Integer.valueOf(value);

            case 3: // '\003'
                return Long.valueOf(value);

            case 4: // '\004'
                return Float.valueOf(value);

            case 5: // '\005'
                return Double.valueOf(value);

            case 6: // '\006'
                return Boolean.valueOf(value);
            }
            return value;
        }

        Object getDefaultValue()
        {
            return getKeyValue(def);
        }

        KeyDomain domain;
        String name;
        KeyAttrType type;
        String def;

        Key()
        {
            def = null;
            domain = KeyDomain.ALL;
            name = null;
            type = KeyAttrType.STRING;
        }
    }

    protected static final class KeyAttrType extends Enum
    {

        public static KeyAttrType[] values()
        {
            return (KeyAttrType[])$VALUES.clone();
        }

        public static KeyAttrType valueOf(String name)
        {
            return (KeyAttrType)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$KeyAttrType, name);
        }

        public static final KeyAttrType BOOLEAN;
        public static final KeyAttrType INT;
        public static final KeyAttrType LONG;
        public static final KeyAttrType FLOAT;
        public static final KeyAttrType DOUBLE;
        public static final KeyAttrType STRING;
        private static final KeyAttrType $VALUES[];

        static 
        {
            BOOLEAN = new KeyAttrType("BOOLEAN", 0);
            INT = new KeyAttrType("INT", 1);
            LONG = new KeyAttrType("LONG", 2);
            FLOAT = new KeyAttrType("FLOAT", 3);
            DOUBLE = new KeyAttrType("DOUBLE", 4);
            STRING = new KeyAttrType("STRING", 5);
            $VALUES = (new KeyAttrType[] {
                BOOLEAN, INT, LONG, FLOAT, DOUBLE, STRING
            });
        }

        private KeyAttrType(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class KeyDomain extends Enum
    {

        public static KeyDomain[] values()
        {
            return (KeyDomain[])$VALUES.clone();
        }

        public static KeyDomain valueOf(String name)
        {
            return (KeyDomain)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$KeyDomain, name);
        }

        public static final KeyDomain GRAPHML;
        public static final KeyDomain GRAPH;
        public static final KeyDomain NODE;
        public static final KeyDomain EDGE;
        public static final KeyDomain HYPEREDGE;
        public static final KeyDomain PORT;
        public static final KeyDomain ENDPOINT;
        public static final KeyDomain ALL;
        private static final KeyDomain $VALUES[];

        static 
        {
            GRAPHML = new KeyDomain("GRAPHML", 0);
            GRAPH = new KeyDomain("GRAPH", 1);
            NODE = new KeyDomain("NODE", 2);
            EDGE = new KeyDomain("EDGE", 3);
            HYPEREDGE = new KeyDomain("HYPEREDGE", 4);
            PORT = new KeyDomain("PORT", 5);
            ENDPOINT = new KeyDomain("ENDPOINT", 6);
            ALL = new KeyDomain("ALL", 7);
            $VALUES = (new KeyDomain[] {
                GRAPHML, GRAPH, NODE, EDGE, HYPEREDGE, PORT, ENDPOINT, ALL
            });
        }

        private KeyDomain(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class KeyAttribute extends Enum
    {

        public static KeyAttribute[] values()
        {
            return (KeyAttribute[])$VALUES.clone();
        }

        public static KeyAttribute valueOf(String name)
        {
            return (KeyAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$KeyAttribute, name);
        }

        public static final KeyAttribute ID;
        public static final KeyAttribute FOR;
        public static final KeyAttribute ATTR_NAME;
        public static final KeyAttribute ATTR_TYPE;
        private static final KeyAttribute $VALUES[];

        static 
        {
            ID = new KeyAttribute("ID", 0);
            FOR = new KeyAttribute("FOR", 1);
            ATTR_NAME = new KeyAttribute("ATTR_NAME", 2);
            ATTR_TYPE = new KeyAttribute("ATTR_TYPE", 3);
            $VALUES = (new KeyAttribute[] {
                ID, FOR, ATTR_NAME, ATTR_TYPE
            });
        }

        private KeyAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class HyperEdgeAttribute extends Enum
    {

        public static HyperEdgeAttribute[] values()
        {
            return (HyperEdgeAttribute[])$VALUES.clone();
        }

        public static HyperEdgeAttribute valueOf(String name)
        {
            return (HyperEdgeAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$HyperEdgeAttribute, name);
        }

        public static final HyperEdgeAttribute ID;
        private static final HyperEdgeAttribute $VALUES[];

        static 
        {
            ID = new HyperEdgeAttribute("ID", 0);
            $VALUES = (new HyperEdgeAttribute[] {
                ID
            });
        }

        private HyperEdgeAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class EndPointType extends Enum
    {

        public static EndPointType[] values()
        {
            return (EndPointType[])$VALUES.clone();
        }

        public static EndPointType valueOf(String name)
        {
            return (EndPointType)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$EndPointType, name);
        }

        public static final EndPointType IN;
        public static final EndPointType OUT;
        public static final EndPointType UNDIR;
        private static final EndPointType $VALUES[];

        static 
        {
            IN = new EndPointType("IN", 0);
            OUT = new EndPointType("OUT", 1);
            UNDIR = new EndPointType("UNDIR", 2);
            $VALUES = (new EndPointType[] {
                IN, OUT, UNDIR
            });
        }

        private EndPointType(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class EndPointAttribute extends Enum
    {

        public static EndPointAttribute[] values()
        {
            return (EndPointAttribute[])$VALUES.clone();
        }

        public static EndPointAttribute valueOf(String name)
        {
            return (EndPointAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$EndPointAttribute, name);
        }

        public static final EndPointAttribute ID;
        public static final EndPointAttribute NODE;
        public static final EndPointAttribute PORT;
        public static final EndPointAttribute TYPE;
        private static final EndPointAttribute $VALUES[];

        static 
        {
            ID = new EndPointAttribute("ID", 0);
            NODE = new EndPointAttribute("NODE", 1);
            PORT = new EndPointAttribute("PORT", 2);
            TYPE = new EndPointAttribute("TYPE", 3);
            $VALUES = (new EndPointAttribute[] {
                ID, NODE, PORT, TYPE
            });
        }

        private EndPointAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class PortAttribute extends Enum
    {

        public static PortAttribute[] values()
        {
            return (PortAttribute[])$VALUES.clone();
        }

        public static PortAttribute valueOf(String name)
        {
            return (PortAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$PortAttribute, name);
        }

        public static final PortAttribute NAME;
        private static final PortAttribute $VALUES[];

        static 
        {
            NAME = new PortAttribute("NAME", 0);
            $VALUES = (new PortAttribute[] {
                NAME
            });
        }

        private PortAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class DataAttribute extends Enum
    {

        public static DataAttribute[] values()
        {
            return (DataAttribute[])$VALUES.clone();
        }

        public static DataAttribute valueOf(String name)
        {
            return (DataAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$DataAttribute, name);
        }

        public static final DataAttribute KEY;
        public static final DataAttribute ID;
        private static final DataAttribute $VALUES[];

        static 
        {
            KEY = new DataAttribute("KEY", 0);
            ID = new DataAttribute("ID", 1);
            $VALUES = (new DataAttribute[] {
                KEY, ID
            });
        }

        private DataAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class EdgeAttribute extends Enum
    {

        public static EdgeAttribute[] values()
        {
            return (EdgeAttribute[])$VALUES.clone();
        }

        public static EdgeAttribute valueOf(String name)
        {
            return (EdgeAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$EdgeAttribute, name);
        }

        public static final EdgeAttribute ID;
        public static final EdgeAttribute SOURCE;
        public static final EdgeAttribute SOURCEPORT;
        public static final EdgeAttribute TARGET;
        public static final EdgeAttribute TARGETPORT;
        public static final EdgeAttribute DIRECTED;
        private static final EdgeAttribute $VALUES[];

        static 
        {
            ID = new EdgeAttribute("ID", 0);
            SOURCE = new EdgeAttribute("SOURCE", 1);
            SOURCEPORT = new EdgeAttribute("SOURCEPORT", 2);
            TARGET = new EdgeAttribute("TARGET", 3);
            TARGETPORT = new EdgeAttribute("TARGETPORT", 4);
            DIRECTED = new EdgeAttribute("DIRECTED", 5);
            $VALUES = (new EdgeAttribute[] {
                ID, SOURCE, SOURCEPORT, TARGET, TARGETPORT, DIRECTED
            });
        }

        private EdgeAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class NodeAttribute extends Enum
    {

        public static NodeAttribute[] values()
        {
            return (NodeAttribute[])$VALUES.clone();
        }

        public static NodeAttribute valueOf(String name)
        {
            return (NodeAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$NodeAttribute, name);
        }

        public static final NodeAttribute ID;
        private static final NodeAttribute $VALUES[];

        static 
        {
            ID = new NodeAttribute("ID", 0);
            $VALUES = (new NodeAttribute[] {
                ID
            });
        }

        private NodeAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class LocatorAttribute extends Enum
    {

        public static LocatorAttribute[] values()
        {
            return (LocatorAttribute[])$VALUES.clone();
        }

        public static LocatorAttribute valueOf(String name)
        {
            return (LocatorAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$LocatorAttribute, name);
        }

        public static final LocatorAttribute XMLNS_XLINK;
        public static final LocatorAttribute XLINK_HREF;
        public static final LocatorAttribute XLINK_TYPE;
        private static final LocatorAttribute $VALUES[];

        static 
        {
            XMLNS_XLINK = new LocatorAttribute("XMLNS_XLINK", 0);
            XLINK_HREF = new LocatorAttribute("XLINK_HREF", 1);
            XLINK_TYPE = new LocatorAttribute("XLINK_TYPE", 2);
            $VALUES = (new LocatorAttribute[] {
                XMLNS_XLINK, XLINK_HREF, XLINK_TYPE
            });
        }

        private LocatorAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class GraphAttribute extends Enum
    {

        public static GraphAttribute[] values()
        {
            return (GraphAttribute[])$VALUES.clone();
        }

        public static GraphAttribute valueOf(String name)
        {
            return (GraphAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$GraphAttribute, name);
        }

        public static final GraphAttribute ID;
        public static final GraphAttribute EDGEDEFAULT;
        private static final GraphAttribute $VALUES[];

        static 
        {
            ID = new GraphAttribute("ID", 0);
            EDGEDEFAULT = new GraphAttribute("EDGEDEFAULT", 1);
            $VALUES = (new GraphAttribute[] {
                ID, EDGEDEFAULT
            });
        }

        private GraphAttribute(String s, int i)
        {
            super(s, i);
        }
    }

    protected static final class Balise extends Enum
    {

        public static Balise[] values()
        {
            return (Balise[])$VALUES.clone();
        }

        public static Balise valueOf(String name)
        {
            return (Balise)Enum.valueOf(org/graphstream/stream/file/FileSourceGraphML$Balise, name);
        }

        public static final Balise GRAPHML;
        public static final Balise GRAPH;
        public static final Balise NODE;
        public static final Balise EDGE;
        public static final Balise HYPEREDGE;
        public static final Balise DESC;
        public static final Balise DATA;
        public static final Balise LOCATOR;
        public static final Balise PORT;
        public static final Balise KEY;
        public static final Balise DEFAULT;
        private static final Balise $VALUES[];

        static 
        {
            GRAPHML = new Balise("GRAPHML", 0);
            GRAPH = new Balise("GRAPH", 1);
            NODE = new Balise("NODE", 2);
            EDGE = new Balise("EDGE", 3);
            HYPEREDGE = new Balise("HYPEREDGE", 4);
            DESC = new Balise("DESC", 5);
            DATA = new Balise("DATA", 6);
            LOCATOR = new Balise("LOCATOR", 7);
            PORT = new Balise("PORT", 8);
            KEY = new Balise("KEY", 9);
            DEFAULT = new Balise("DEFAULT", 10);
            $VALUES = (new Balise[] {
                GRAPHML, GRAPH, NODE, EDGE, HYPEREDGE, DESC, DATA, LOCATOR, PORT, KEY, 
                DEFAULT
            });
        }

        private Balise(String s, int i)
        {
            super(s, i);
        }
    }


    public FileSourceGraphML()
    {
        events = new Stack();
        keys = new HashMap();
        datas = new LinkedList();
        graphId = new Stack();
        graphCounter = 0;
        sourceId = String.format("<GraphML stream %x>", new Object[] {
            Long.valueOf(System.nanoTime())
        });
    }

    public void readAll(String fileName)
        throws IOException
    {
        readAll(((Reader) (new FileReader(fileName))));
    }

    public void readAll(URL url)
        throws IOException
    {
        readAll(url.openStream());
    }

    public void readAll(InputStream stream)
        throws IOException
    {
        readAll(((Reader) (new InputStreamReader(stream))));
    }

    public void readAll(Reader reader)
        throws IOException
    {
        begin(reader);
        while(nextEvents()) ;
        end();
    }

    public void begin(String fileName)
        throws IOException
    {
        begin(((Reader) (new FileReader(fileName))));
    }

    public void begin(URL url)
        throws IOException
    {
        begin(url.openStream());
    }

    public void begin(InputStream stream)
        throws IOException
    {
        begin(((Reader) (new InputStreamReader(stream))));
    }

    public void begin(Reader reader)
        throws IOException
    {
        openStream(reader);
    }

    public boolean nextEvents()
        throws IOException
    {
        try
        {
            __graphml();
        }
        catch(XMLStreamException ex)
        {
            throw new IOException(ex);
        }
        return false;
    }

    public boolean nextStep()
        throws IOException
    {
        return nextEvents();
    }

    public void end()
        throws IOException
    {
        closeStream();
    }

    protected XMLEvent getNextEvent()
        throws IOException, XMLStreamException
    {
        skipWhiteSpaces();
        if(events.size() > 0)
            return (XMLEvent)events.pop();
        else
            return reader.nextEvent();
    }

    protected void pushback(XMLEvent e)
    {
        events.push(e);
    }

    private transient XMLStreamException newParseError(XMLEvent e, String msg, Object args[])
    {
        return new XMLStreamException(String.format(msg, args), e.getLocation());
    }

    private boolean isEvent(XMLEvent e, int type, String name)
    {
        boolean valid = e.getEventType() == type;
        if(valid)
            switch(type)
            {
            case 1: // '\001'
                valid = e.asStartElement().getName().getLocalPart().equals(name);
                break;

            case 2: // '\002'
                valid = e.asEndElement().getName().getLocalPart().equals(name);
                break;

            case 10: // '\n'
                valid = ((Attribute)e).getName().getLocalPart().equals(name);
                break;
            }
        return valid;
    }

    private void checkValid(XMLEvent e, int type, String name)
        throws XMLStreamException
    {
        boolean valid = isEvent(e, type, name);
        if(!valid)
            throw newParseError(e, "expecting %s, got %s", new Object[] {
                gotWhat(type, name), gotWhat(e)
            });
        else
            return;
    }

    private String gotWhat(XMLEvent e)
    {
        String v = null;
        switch(e.getEventType())
        {
        case 1: // '\001'
            v = e.asStartElement().getName().getLocalPart();
            break;

        case 2: // '\002'
            v = e.asEndElement().getName().getLocalPart();
            break;

        case 10: // '\n'
            v = ((Attribute)e).getName().getLocalPart();
            break;
        }
        return gotWhat(e.getEventType(), v);
    }

    private String gotWhat(int type, String v)
    {
        switch(type)
        {
        case 1: // '\001'
            return String.format("'<%s>'", new Object[] {
                v
            });

        case 2: // '\002'
            return String.format("'</%s>'", new Object[] {
                v
            });

        case 10: // '\n'
            return String.format("attribute '%s'", new Object[] {
                v
            });

        case 13: // '\r'
            return "namespace";

        case 3: // '\003'
            return "processing instruction";

        case 5: // '\005'
            return "comment";

        case 7: // '\007'
            return "document start";

        case 8: // '\b'
            return "document end";

        case 11: // '\013'
            return "dtd";

        case 4: // '\004'
            return "characters";

        case 6: // '\006'
        case 9: // '\t'
        case 12: // '\f'
        default:
            return "UNKNOWN";
        }
    }

    private Object getValue(Data data)
    {
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.KeyAttrType[data.key.type.ordinal()])
        {
        case 6: // '\006'
            return Boolean.valueOf(Boolean.parseBoolean(data.value));

        case 2: // '\002'
            return Integer.valueOf(Integer.parseInt(data.value));

        case 3: // '\003'
            return Long.valueOf(Long.parseLong(data.value));

        case 4: // '\004'
            return Float.valueOf(Float.parseFloat(data.value));

        case 5: // '\005'
            return Double.valueOf(Double.parseDouble(data.value));

        case 1: // '\001'
            return data.value;
        }
        return data.value;
    }

    private Object getDefaultValue(Key key)
    {
        switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.KeyAttrType[key.type.ordinal()])
        {
        case 6: // '\006'
            return Boolean.TRUE;

        case 2: // '\002'
            if(key.def != null)
                return Integer.valueOf(key.def);
            else
                return Integer.valueOf(0);

        case 3: // '\003'
            if(key.def != null)
                return Long.valueOf(key.def);
            else
                return Long.valueOf(0L);

        case 4: // '\004'
            if(key.def != null)
                return Float.valueOf(key.def);
            else
                return Float.valueOf(0.0F);

        case 5: // '\005'
            if(key.def != null)
                return Double.valueOf(key.def);
            else
                return Double.valueOf(0.0D);

        case 1: // '\001'
            if(key.def != null)
                return key.def;
            else
                return "";
        }
        return key.def == null ? Boolean.TRUE : key.def;
    }

    private void skipWhiteSpaces()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        do
            if(events.size() > 0)
                e = (XMLEvent)events.pop();
            else
                e = reader.nextEvent();
        while(isEvent(e, 4, null) && e.asCharacters().getData().matches("^\\s*$"));
        pushback(e);
    }

    protected void openStream(Reader stream)
        throws IOException
    {
        if(reader != null)
            closeStream();
        try
        {
            reader = XMLInputFactory.newInstance().createXMLEventReader(stream);
            XMLEvent e = getNextEvent();
            checkValid(e, 7, null);
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        catch(FactoryConfigurationError e)
        {
            throw new IOException(e);
        }
    }

    protected void closeStream()
        throws IOException
    {
        try
        {
            reader.close();
        }
        catch(XMLStreamException e)
        {
            throw new IOException(e);
        }
        reader = null;
        break MISSING_BLOCK_LABEL_35;
        Exception exception;
        exception;
        reader = null;
        throw exception;
    }

    protected String toConstantName(Attribute a)
    {
        return toConstantName(a.getName().getLocalPart());
    }

    protected String toConstantName(String value)
    {
        return value.toUpperCase().replaceAll("\\W", "_");
    }

    private void __graphml()
        throws IOException, XMLStreamException
    {
        XMLEvent e = getNextEvent();
        checkValid(e, 1, "graphml");
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            __desc();
            e = getNextEvent();
        }
        for(; isEvent(e, 1, "key"); e = getNextEvent())
        {
            pushback(e);
            __key();
        }

        for(; isEvent(e, 1, "data") || isEvent(e, 1, "graph"); e = getNextEvent())
        {
            pushback(e);
            if(isEvent(e, 1, "data"))
                __data();
            else
                __graph();
        }

        checkValid(e, 2, "graphml");
    }

    private String __characters()
        throws IOException, XMLStreamException
    {
        StringBuilder buffer = new StringBuilder();
        XMLEvent e;
        for(e = getNextEvent(); e.getEventType() == 4; e = getNextEvent())
            buffer.append(e.asCharacters());

        pushback(e);
        return buffer.toString();
    }

    private String __desc()
        throws IOException, XMLStreamException
    {
        XMLEvent e = getNextEvent();
        checkValid(e, 1, "desc");
        String desc = __characters();
        e = getNextEvent();
        checkValid(e, 2, "desc");
        return desc;
    }

    private Locator __locator()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        Iterator attributes;
        Locator loc;
        e = getNextEvent();
        checkValid(e, 1, "locator");
        attributes = e.asStartElement().getAttributes();
        loc = new Locator();
_L8:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        LocatorAttribute attribute = LocatorAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.LocatorAttribute[attribute.ordinal()];
        JVM INSTR tableswitch 1 3: default 139
    //                   1 100
    //                   2 114
    //                   3 128;
           goto _L3 _L4 _L5 _L6
_L3:
        if(true) goto _L8; else goto _L7
_L7:
_L4:
        loc.xlink = a.getValue();
          goto _L8
_L5:
        loc.href = a.getValue();
          goto _L8
_L6:
        loc.type = a.getValue();
          goto _L8
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid locator attribute '%s'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        e = getNextEvent();
        checkValid(e, 2, "locator");
        if(loc.href == null)
            throw newParseError(e, "locator requires an href", new Object[0]);
        else
            return loc;
    }

    private void __key()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        Iterator attributes;
        String id;
        KeyDomain domain;
        KeyAttrType type;
        String name;
        String def;
        e = getNextEvent();
        checkValid(e, 1, "key");
        attributes = e.asStartElement().getAttributes();
        id = null;
        domain = KeyDomain.ALL;
        type = KeyAttrType.STRING;
        name = null;
        def = null;
_L9:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        KeyAttribute attribute = KeyAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.KeyAttribute[attribute.ordinal()];
        JVM INSTR tableswitch 1 4: default 218
    //                   1 112
    //                   2 123
    //                   3 166
    //                   4 209;
           goto _L3 _L4 _L5 _L6 _L7
_L3:
        if(true) goto _L9; else goto _L8
_L8:
_L4:
        id = a.getValue();
          goto _L9
_L5:
        try
        {
            domain = KeyDomain.valueOf(toConstantName(a.getValue()));
        }
        catch(IllegalArgumentException ex)
        {
            throw newParseError(e, "invalid key domain '%s'", new Object[] {
                a.getValue()
            });
        }
          goto _L9
_L6:
        try
        {
            type = KeyAttrType.valueOf(toConstantName(a.getValue()));
        }
        catch(IllegalArgumentException ex)
        {
            throw newParseError(e, "invalid key type '%s'", new Object[] {
                a.getValue()
            });
        }
          goto _L9
_L7:
        name = a.getValue();
          goto _L9
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid key attribute '%s'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        e = getNextEvent();
        if(isEvent(e, 1, "default"))
        {
            def = __characters();
            e = getNextEvent();
            checkValid(e, 2, "default");
            e = getNextEvent();
        }
        checkValid(e, 2, "key");
        if(id == null)
            throw newParseError(e, "key requires an id", new Object[0]);
        if(name == null)
            name = id;
        System.out.printf("add key \"%s\"\n", new Object[] {
            id
        });
        Key k = new Key();
        k.name = name;
        k.domain = domain;
        k.type = type;
        k.def = def;
        keys.put(id, k);
        return;
    }

    private Port __port()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        Port port;
        Iterator attributes;
        e = getNextEvent();
        checkValid(e, 1, "port");
        port = new Port();
        attributes = e.asStartElement().getAttributes();
_L6:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        PortAttribute attribute = PortAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.PortAttribute[attribute.ordinal()];
        JVM INSTR lookupswitch 1: default 103
    //                   1: 92;
           goto _L3 _L4
_L3:
        if(true) goto _L6; else goto _L5
_L5:
_L4:
        port.name = a.getValue();
          goto _L6
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid attribute '%s' for '<port>'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        if(port.name == null)
            throw newParseError(e, "'<port>' element requires a 'name' attribute", new Object[0]);
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            port.desc = __desc();
        } else
        {
            for(; isEvent(e, 1, "data") || isEvent(e, 1, "port"); e = getNextEvent())
                if(isEvent(e, 1, "data"))
                {
                    pushback(e);
                    Data data = __data();
                    port.datas.add(data);
                } else
                {
                    pushback(e);
                    Port portChild = __port();
                    port.ports.add(portChild);
                }

        }
        e = getNextEvent();
        checkValid(e, 2, "port");
        return port;
    }

    private EndPoint __endpoint()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        Iterator attributes;
        EndPoint ep;
        e = getNextEvent();
        checkValid(e, 1, "endpoint");
        attributes = e.asStartElement().getAttributes();
        ep = new EndPoint();
_L9:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        EndPointAttribute attribute = EndPointAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.EndPointAttribute[attribute.ordinal()];
        JVM INSTR tableswitch 1 4: default 191
    //                   1 104
    //                   2 118
    //                   3 132
    //                   4 146;
           goto _L3 _L4 _L5 _L6 _L7
_L3:
        if(true) goto _L9; else goto _L8
_L8:
_L4:
        ep.node = a.getValue();
          goto _L9
_L5:
        ep.id = a.getValue();
          goto _L9
_L6:
        ep.port = a.getValue();
          goto _L9
_L7:
        try
        {
            ep.type = EndPointType.valueOf(toConstantName(a.getValue()));
        }
        catch(IllegalArgumentException ex)
        {
            throw newParseError(e, "invalid end point type '%s'", new Object[] {
                a.getValue()
            });
        }
          goto _L9
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid attribute '%s' for '<endpoint>'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        if(ep.node == null)
            throw newParseError(e, "'<endpoint>' element requires a 'node' attribute", new Object[0]);
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            ep.desc = __desc();
        }
        e = getNextEvent();
        checkValid(e, 2, "endpoint");
        return ep;
    }

    private Data __data()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        StringBuilder buffer;
        Iterator attributes;
        String key;
        String id;
        buffer = new StringBuilder();
        e = getNextEvent();
        checkValid(e, 1, "data");
        attributes = e.asStartElement().getAttributes();
        key = null;
        id = null;
_L7:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        DataAttribute attribute = DataAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.DataAttribute[attribute.ordinal()];
        JVM INSTR lookupswitch 2: default 125
    //                   1: 104
    //                   2: 116;
           goto _L3 _L4 _L5
_L3:
        if(true) goto _L7; else goto _L6
_L6:
_L4:
        key = a.getValue();
          goto _L7
_L5:
        id = a.getValue();
          goto _L7
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid attribute '%s' for '<data>'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        if(key == null)
            throw newParseError(e, "'<data>' element must have a 'key' attribute", new Object[0]);
        for(e = getNextEvent(); e.getEventType() == 4; e = getNextEvent())
            buffer.append(e.asCharacters());

        checkValid(e, 2, "data");
        if(keys.containsKey(key))
            newParseError(e, "unknown key '%s'", new Object[] {
                key
            });
        Data d = new Data();
        d.key = (Key)keys.get(key);
        d.id = id;
        d.value = buffer.toString();
        return d;
    }

    private void __graph()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        Iterator attributes;
        String id;
        boolean directed;
        boolean directedSet;
        e = getNextEvent();
        checkValid(e, 1, "graph");
        attributes = e.asStartElement().getAttributes();
        id = null;
        String desc = null;
        directed = false;
        directedSet = false;
_L7:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        GraphAttribute attribute = GraphAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.GraphAttribute[attribute.ordinal()];
        JVM INSTR lookupswitch 2: default 182
    //                   1: 104
    //                   2: 115;
           goto _L3 _L4 _L5
_L3:
        if(true) goto _L7; else goto _L6
_L6:
_L4:
        id = a.getValue();
          goto _L7
_L5:
        if(a.getValue().equals("directed"))
            directed = true;
        else
        if(a.getValue().equals("undirected"))
            directed = false;
        else
            throw newParseError(e, "invalid 'edgefault' value '%s'", new Object[] {
                a.getValue()
            });
        directedSet = true;
          goto _L7
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid node attribute '%s'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        if(!directedSet)
            throw newParseError(e, "graph requires attribute 'edgedefault'", new Object[0]);
        String gid = "";
        if(graphId.size() > 0)
            gid = (new StringBuilder()).append((String)graphId.peek()).append(":").toString();
        if(id != null)
            gid = (new StringBuilder()).append(gid).append(id).toString();
        else
            gid = (new StringBuilder()).append(gid).append(Integer.toString(graphCounter++)).toString();
        graphId.push(gid);
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            String desc = __desc();
            sendGraphAttributeAdded(sourceId, "desc", desc);
            e = getNextEvent();
        }
        if(isEvent(e, 1, "locator"))
        {
            pushback(e);
            __locator();
            e = getNextEvent();
        } else
        {
            for(; isEvent(e, 1, "data") || isEvent(e, 1, "node") || isEvent(e, 1, "edge") || isEvent(e, 1, "hyperedge"); e = getNextEvent())
            {
                pushback(e);
                if(isEvent(e, 1, "data"))
                {
                    datas.add(__data());
                    continue;
                }
                if(isEvent(e, 1, "node"))
                {
                    __node();
                    continue;
                }
                if(isEvent(e, 1, "edge"))
                    __edge(directed);
                else
                    __hyperedge();
            }

        }
        graphId.pop();
        checkValid(e, 2, "graph");
        return;
    }

    private void __node()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        Iterator attributes;
        String id;
        HashSet sentAttributes;
        e = getNextEvent();
        checkValid(e, 1, "node");
        attributes = e.asStartElement().getAttributes();
        id = null;
        sentAttributes = new HashSet();
_L6:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        NodeAttribute attribute = NodeAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.NodeAttribute[attribute.ordinal()];
        JVM INSTR lookupswitch 1: default 104
    //                   1: 96;
           goto _L3 _L4
_L3:
        if(true) goto _L6; else goto _L5
_L5:
_L4:
        id = a.getValue();
          goto _L6
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid node attribute '%s'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        if(id == null)
            throw newParseError(e, "node requires an id", new Object[0]);
        sendNodeAdded(sourceId, id);
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            String desc = __desc();
            sendNodeAttributeAdded(sourceId, id, "desc", desc);
        } else
        if(isEvent(e, 1, "locator"))
        {
            pushback(e);
            __locator();
        } else
        {
            for(; isEvent(e, 1, "data") || isEvent(e, 1, "port"); e = getNextEvent())
                if(isEvent(e, 1, "data"))
                {
                    pushback(e);
                    Data data = __data();
                    sendNodeAttributeAdded(sourceId, id, data.key.name, getValue(data));
                    sentAttributes.add(data.key);
                } else
                {
                    pushback(e);
                    __port();
                }

        }
        Iterator i$ = keys.values().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Key k = (Key)i$.next();
            if((k.domain == KeyDomain.NODE || k.domain == KeyDomain.ALL) && !sentAttributes.contains(k))
                sendNodeAttributeAdded(sourceId, id, k.name, getDefaultValue(k));
        } while(true);
        if(isEvent(e, 1, "graph"))
        {
            Location loc = e.getLocation();
            System.err.printf("[WARNING] %d:%d graph inside node is not implemented", new Object[] {
                Integer.valueOf(loc.getLineNumber()), Integer.valueOf(loc.getColumnNumber())
            });
            pushback(e);
            __graph();
            e = getNextEvent();
        }
        checkValid(e, 2, "node");
        return;
    }

    private void __edge(boolean edgedefault)
        throws IOException, XMLStreamException
    {
        XMLEvent e = getNextEvent();
        checkValid(e, 1, "edge");
        Iterator attributes = e.asStartElement().getAttributes();
        HashSet sentAttributes = new HashSet();
        String id = null;
        boolean directed = edgedefault;
        String source = null;
        String target = null;
        do
        {
            if(!attributes.hasNext())
                break;
            Attribute a = (Attribute)attributes.next();
            try
            {
                EdgeAttribute attribute = EdgeAttribute.valueOf(toConstantName(a));
                switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.EdgeAttribute[attribute.ordinal()])
                {
                case 1: // '\001'
                    id = a.getValue();
                    break;

                case 2: // '\002'
                    directed = Boolean.parseBoolean(a.getValue());
                    break;

                case 3: // '\003'
                    source = a.getValue();
                    break;

                case 4: // '\004'
                    target = a.getValue();
                    break;

                case 5: // '\005'
                case 6: // '\006'
                    throw newParseError(e, "sourceport and targetport not implemented", new Object[0]);
                }
            }
            catch(IllegalArgumentException ex)
            {
                throw newParseError(e, "invalid graph attribute '%s'", new Object[] {
                    a.getName().getLocalPart()
                });
            }
        } while(true);
        if(id == null)
            throw newParseError(e, "edge must have an id", new Object[0]);
        if(source == null || target == null)
            throw newParseError(e, "edge must have a source and a target", new Object[0]);
        sendEdgeAdded(sourceId, id, source, target, directed);
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            String desc = __desc();
            sendEdgeAttributeAdded(sourceId, id, "desc", desc);
        } else
        {
            for(; isEvent(e, 1, "data"); e = getNextEvent())
            {
                pushback(e);
                Data data = __data();
                sendEdgeAttributeAdded(sourceId, id, data.key.name, getValue(data));
                sentAttributes.add(data.key);
            }

        }
        Iterator i$ = keys.values().iterator();
        do
        {
            if(!i$.hasNext())
                break;
            Key k = (Key)i$.next();
            if((k.domain == KeyDomain.EDGE || k.domain == KeyDomain.ALL) && !sentAttributes.contains(k))
                sendEdgeAttributeAdded(sourceId, id, k.name, getDefaultValue(k));
        } while(true);
        if(isEvent(e, 1, "graph"))
        {
            Location loc = e.getLocation();
            System.err.printf("[WARNING] %d:%d graph inside node is not implemented", new Object[] {
                Integer.valueOf(loc.getLineNumber()), Integer.valueOf(loc.getColumnNumber())
            });
            pushback(e);
            __graph();
            e = getNextEvent();
        }
        checkValid(e, 2, "edge");
    }

    private void __hyperedge()
        throws IOException, XMLStreamException
    {
        XMLEvent e;
        String id;
        Iterator attributes;
        e = getNextEvent();
        checkValid(e, 1, "hyperedge");
        Location loc = e.getLocation();
        System.err.printf("[WARNING] %d:%d hyperedge feature is not implemented", new Object[] {
            Integer.valueOf(loc.getLineNumber()), Integer.valueOf(loc.getColumnNumber())
        });
        id = null;
        attributes = e.asStartElement().getAttributes();
_L6:
        if(!attributes.hasNext()) goto _L2; else goto _L1
_L1:
        Attribute a = (Attribute)attributes.next();
        HyperEdgeAttribute attribute = HyperEdgeAttribute.valueOf(toConstantName(a));
        _cls1..SwitchMap.org.graphstream.stream.file.FileSourceGraphML.HyperEdgeAttribute[attribute.ordinal()];
        JVM INSTR lookupswitch 1: default 140
    //                   1: 132;
           goto _L3 _L4
_L3:
        if(true) goto _L6; else goto _L5
_L5:
_L4:
        id = a.getValue();
          goto _L6
        IllegalArgumentException ex;
        ex;
        throw newParseError(e, "invalid attribute '%s' for '<endpoint>'", new Object[] {
            a.getName().getLocalPart()
        });
_L2:
        if(id == null)
            throw newParseError(e, "'<hyperedge>' element requires a 'node' attribute", new Object[0]);
        e = getNextEvent();
        if(isEvent(e, 1, "desc"))
        {
            pushback(e);
            __desc();
        } else
        {
            for(; isEvent(e, 1, "data") || isEvent(e, 1, "endpoint"); e = getNextEvent())
                if(isEvent(e, 1, "data"))
                {
                    pushback(e);
                    __data();
                } else
                {
                    pushback(e);
                    __endpoint();
                }

        }
        if(isEvent(e, 1, "graph"))
        {
            Location loc = e.getLocation();
            System.err.printf("[WARNING] %d:%d graph inside node is not implemented", new Object[] {
                Integer.valueOf(loc.getLineNumber()), Integer.valueOf(loc.getColumnNumber())
            });
            pushback(e);
            __graph();
            e = getNextEvent();
        }
        e = getNextEvent();
        checkValid(e, 2, "hyperedge");
        return;
    }

    protected XMLEventReader reader;
    protected HashMap keys;
    protected LinkedList datas;
    protected Stack events;
    protected Stack graphId;
    protected int graphCounter;
}
