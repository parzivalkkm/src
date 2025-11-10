// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GEXFElement.java

package org.graphstream.stream.file.gexf;

import java.text.*;
import java.util.Locale;
import javax.xml.stream.XMLStreamException;

// Referenced classes of package org.graphstream.stream.file.gexf:
//            SmartXMLWriter

public interface GEXFElement
{
    public static final class AttrType extends Enum
    {

        public static AttrType[] values()
        {
            return (AttrType[])$VALUES.clone();
        }

        public static AttrType valueOf(String name)
        {
            return (AttrType)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$AttrType, name);
        }

        public static final AttrType INTEGER;
        public static final AttrType LONG;
        public static final AttrType DOUBLE;
        public static final AttrType FLOAT;
        public static final AttrType BOOLEAN;
        public static final AttrType LISTSTRING;
        public static final AttrType STRING;
        public static final AttrType ANYURI;
        final String qname;
        private static final AttrType $VALUES[];

        static 
        {
            INTEGER = new AttrType("INTEGER", 0, "integer");
            LONG = new AttrType("LONG", 1, "long");
            DOUBLE = new AttrType("DOUBLE", 2, "double");
            FLOAT = new AttrType("FLOAT", 3, "float");
            BOOLEAN = new AttrType("BOOLEAN", 4, "boolean");
            LISTSTRING = new AttrType("LISTSTRING", 5, "liststring");
            STRING = new AttrType("STRING", 6, "string");
            ANYURI = new AttrType("ANYURI", 7, "anyURI");
            $VALUES = (new AttrType[] {
                INTEGER, LONG, DOUBLE, FLOAT, BOOLEAN, LISTSTRING, STRING, ANYURI
            });
        }

        private AttrType(String s, int i, String qname)
        {
            super(s, i);
            this.qname = qname;
        }
    }

    public static final class ClassType extends Enum
    {

        public static ClassType[] values()
        {
            return (ClassType[])$VALUES.clone();
        }

        public static ClassType valueOf(String name)
        {
            return (ClassType)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$ClassType, name);
        }

        public static final ClassType NODE;
        public static final ClassType EDGE;
        final String qname;
        private static final ClassType $VALUES[];

        static 
        {
            NODE = new ClassType("NODE", 0, "node");
            EDGE = new ClassType("EDGE", 1, "edge");
            $VALUES = (new ClassType[] {
                NODE, EDGE
            });
        }

        private ClassType(String s, int i, String qname)
        {
            super(s, i);
            this.qname = qname;
        }
    }

    public static final class Mode extends Enum
    {

        public static Mode[] values()
        {
            return (Mode[])$VALUES.clone();
        }

        public static Mode valueOf(String name)
        {
            return (Mode)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$Mode, name);
        }

        public static final Mode STATIC;
        public static final Mode DYNAMIC;
        final String qname;
        private static final Mode $VALUES[];

        static 
        {
            STATIC = new Mode("STATIC", 0, "static");
            DYNAMIC = new Mode("DYNAMIC", 1, "dynamic");
            $VALUES = (new Mode[] {
                STATIC, DYNAMIC
            });
        }

        private Mode(String s, int i, String qname)
        {
            super(s, i);
            this.qname = qname;
        }
    }

    public static final class IDType extends Enum
    {

        public static IDType[] values()
        {
            return (IDType[])$VALUES.clone();
        }

        public static IDType valueOf(String name)
        {
            return (IDType)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$IDType, name);
        }

        public static final IDType INTEGER;
        public static final IDType STRING;
        final String qname;
        private static final IDType $VALUES[];

        static 
        {
            INTEGER = new IDType("INTEGER", 0, "integer");
            STRING = new IDType("STRING", 1, "string");
            $VALUES = (new IDType[] {
                INTEGER, STRING
            });
        }

        private IDType(String s, int i, String qname)
        {
            super(s, i);
            this.qname = qname;
        }
    }

    public static final class DefaultEdgeType extends Enum
    {

        public static DefaultEdgeType[] values()
        {
            return (DefaultEdgeType[])$VALUES.clone();
        }

        public static DefaultEdgeType valueOf(String name)
        {
            return (DefaultEdgeType)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$DefaultEdgeType, name);
        }

        public static final DefaultEdgeType UNDIRECTED;
        public static final DefaultEdgeType DIRECTED;
        public static final DefaultEdgeType MUTUAL;
        final String qname;
        private static final DefaultEdgeType $VALUES[];

        static 
        {
            UNDIRECTED = new DefaultEdgeType("UNDIRECTED", 0, "undirected");
            DIRECTED = new DefaultEdgeType("DIRECTED", 1, "directed");
            MUTUAL = new DefaultEdgeType("MUTUAL", 2, "mutual");
            $VALUES = (new DefaultEdgeType[] {
                UNDIRECTED, DIRECTED, MUTUAL
            });
        }

        private DefaultEdgeType(String s, int i, String qname)
        {
            super(s, i);
            this.qname = qname;
        }
    }

    public static final class TimeFormat extends Enum
    {

        public static TimeFormat[] values()
        {
            return (TimeFormat[])$VALUES.clone();
        }

        public static TimeFormat valueOf(String name)
        {
            return (TimeFormat)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$TimeFormat, name);
        }

        public static final TimeFormat INTEGER;
        public static final TimeFormat DOUBLE;
        public static final TimeFormat DATE;
        public static final TimeFormat DATETIME;
        String qname;
        Format format;
        private static final TimeFormat $VALUES[];

        static 
        {
            INTEGER = new TimeFormat("INTEGER", 0, "integer", new DecimalFormat("#", new DecimalFormatSymbols(Locale.ROOT)));
            DOUBLE = new TimeFormat("DOUBLE", 1, "double", new DecimalFormat("#.0###################", new DecimalFormatSymbols(Locale.ROOT)));
            DATE = new TimeFormat("DATE", 2, "date", new SimpleDateFormat("yyyy-MM-dd"));
            DATETIME = new TimeFormat("DATETIME", 3, "datetime", new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ss.SSSZ"));
            $VALUES = (new TimeFormat[] {
                INTEGER, DOUBLE, DATE, DATETIME
            });
        }

        private TimeFormat(String s, int i, String qname, Format f)
        {
            super(s, i);
            this.qname = qname;
            format = f;
        }
    }

    public static final class Extension extends Enum
    {

        public static Extension[] values()
        {
            return (Extension[])$VALUES.clone();
        }

        public static Extension valueOf(String name)
        {
            return (Extension)Enum.valueOf(org/graphstream/stream/file/gexf/GEXFElement$Extension, name);
        }

        public static final Extension VIZ;
        public static final Extension DYNAMICS;
        public static final Extension DATA;
        private static final Extension $VALUES[];

        static 
        {
            VIZ = new Extension("VIZ", 0);
            DYNAMICS = new Extension("DYNAMICS", 1);
            DATA = new Extension("DATA", 2);
            $VALUES = (new Extension[] {
                VIZ, DYNAMICS, DATA
            });
        }

        private Extension(String s, int i)
        {
            super(s, i);
        }
    }


    public abstract void export(SmartXMLWriter smartxmlwriter)
        throws XMLStreamException;
}
