// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceGPX.java

package org.graphstream.stream.file;

import java.io.IOException;
import java.util.*;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.XMLEvent;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceXML

public class FileSourceGPX extends FileSourceXML
{
    public static interface GPXConstants
    {
        public static final class FixType extends Enum
        {

            public static FixType[] values()
            {
                return (FixType[])$VALUES.clone();
            }

            public static FixType valueOf(String name)
            {
                return (FixType)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$FixType, name);
            }

            public static final FixType T_NONE;
            public static final FixType T_2D;
            public static final FixType T_3D;
            public static final FixType T_DGPS;
            public static final FixType T_PPS;
            private static final FixType $VALUES[];

            static 
            {
                T_NONE = new FixType("T_NONE", 0);
                T_2D = new FixType("T_2D", 1);
                T_3D = new FixType("T_3D", 2);
                T_DGPS = new FixType("T_DGPS", 3);
                T_PPS = new FixType("T_PPS", 4);
                $VALUES = (new FixType[] {
                    T_NONE, T_2D, T_3D, T_DGPS, T_PPS
                });
            }

            private FixType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class COPYRIGHTAttribute extends Enum
        {

            public static COPYRIGHTAttribute[] values()
            {
                return (COPYRIGHTAttribute[])$VALUES.clone();
            }

            public static COPYRIGHTAttribute valueOf(String name)
            {
                return (COPYRIGHTAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$COPYRIGHTAttribute, name);
            }

            public static final COPYRIGHTAttribute AUTHOR;
            private static final COPYRIGHTAttribute $VALUES[];

            static 
            {
                AUTHOR = new COPYRIGHTAttribute("AUTHOR", 0);
                $VALUES = (new COPYRIGHTAttribute[] {
                    AUTHOR
                });
            }

            private COPYRIGHTAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class BOUNDSAttribute extends Enum
        {

            public static BOUNDSAttribute[] values()
            {
                return (BOUNDSAttribute[])$VALUES.clone();
            }

            public static BOUNDSAttribute valueOf(String name)
            {
                return (BOUNDSAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$BOUNDSAttribute, name);
            }

            public static final BOUNDSAttribute MINLAT;
            public static final BOUNDSAttribute MAXLAT;
            public static final BOUNDSAttribute MINLON;
            public static final BOUNDSAttribute MAXLON;
            private static final BOUNDSAttribute $VALUES[];

            static 
            {
                MINLAT = new BOUNDSAttribute("MINLAT", 0);
                MAXLAT = new BOUNDSAttribute("MAXLAT", 1);
                MINLON = new BOUNDSAttribute("MINLON", 2);
                MAXLON = new BOUNDSAttribute("MAXLON", 3);
                $VALUES = (new BOUNDSAttribute[] {
                    MINLAT, MAXLAT, MINLON, MAXLON
                });
            }

            private BOUNDSAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class PTAttribute extends Enum
        {

            public static PTAttribute[] values()
            {
                return (PTAttribute[])$VALUES.clone();
            }

            public static PTAttribute valueOf(String name)
            {
                return (PTAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$PTAttribute, name);
            }

            public static final PTAttribute LAT;
            public static final PTAttribute LON;
            private static final PTAttribute $VALUES[];

            static 
            {
                LAT = new PTAttribute("LAT", 0);
                LON = new PTAttribute("LON", 1);
                $VALUES = (new PTAttribute[] {
                    LAT, LON
                });
            }

            private PTAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class EMAILAttribute extends Enum
        {

            public static EMAILAttribute[] values()
            {
                return (EMAILAttribute[])$VALUES.clone();
            }

            public static EMAILAttribute valueOf(String name)
            {
                return (EMAILAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$EMAILAttribute, name);
            }

            public static final EMAILAttribute ID;
            public static final EMAILAttribute DOMAIN;
            private static final EMAILAttribute $VALUES[];

            static 
            {
                ID = new EMAILAttribute("ID", 0);
                DOMAIN = new EMAILAttribute("DOMAIN", 1);
                $VALUES = (new EMAILAttribute[] {
                    ID, DOMAIN
                });
            }

            private EMAILAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class LINKAttribute extends Enum
        {

            public static LINKAttribute[] values()
            {
                return (LINKAttribute[])$VALUES.clone();
            }

            public static LINKAttribute valueOf(String name)
            {
                return (LINKAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$LINKAttribute, name);
            }

            public static final LINKAttribute HREF;
            private static final LINKAttribute $VALUES[];

            static 
            {
                HREF = new LINKAttribute("HREF", 0);
                $VALUES = (new LINKAttribute[] {
                    HREF
                });
            }

            private LINKAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class WPTAttribute extends Enum
        {

            public static WPTAttribute[] values()
            {
                return (WPTAttribute[])$VALUES.clone();
            }

            public static WPTAttribute valueOf(String name)
            {
                return (WPTAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$WPTAttribute, name);
            }

            public static final WPTAttribute LAT;
            public static final WPTAttribute LON;
            private static final WPTAttribute $VALUES[];

            static 
            {
                LAT = new WPTAttribute("LAT", 0);
                LON = new WPTAttribute("LON", 1);
                $VALUES = (new WPTAttribute[] {
                    LAT, LON
                });
            }

            private WPTAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class GPXAttribute extends Enum
        {

            public static GPXAttribute[] values()
            {
                return (GPXAttribute[])$VALUES.clone();
            }

            public static GPXAttribute valueOf(String name)
            {
                return (GPXAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$GPXAttribute, name);
            }

            public static final GPXAttribute CREATOR;
            public static final GPXAttribute VERSION;
            private static final GPXAttribute $VALUES[];

            static 
            {
                CREATOR = new GPXAttribute("CREATOR", 0);
                VERSION = new GPXAttribute("VERSION", 1);
                $VALUES = (new GPXAttribute[] {
                    CREATOR, VERSION
                });
            }

            private GPXAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class Balise extends Enum
        {

            public static Balise[] values()
            {
                return (Balise[])$VALUES.clone();
            }

            public static Balise valueOf(String name)
            {
                return (Balise)Enum.valueOf(org/graphstream/stream/file/FileSourceGPX$GPXConstants$Balise, name);
            }

            public static final Balise GPX;
            public static final Balise METADATA;
            public static final Balise WPT;
            public static final Balise RTE;
            public static final Balise TRK;
            public static final Balise EXTENSIONS;
            public static final Balise NAME;
            public static final Balise DESC;
            public static final Balise AUTHOR;
            public static final Balise COPYRIGHT;
            public static final Balise LINK;
            public static final Balise TIME;
            public static final Balise KEYWORDS;
            public static final Balise BOUNDS;
            public static final Balise ELE;
            public static final Balise MAGVAR;
            public static final Balise GEOIDHEIGHT;
            public static final Balise CMT;
            public static final Balise SRC;
            public static final Balise SYM;
            public static final Balise TYPE;
            public static final Balise FIX;
            public static final Balise SAT;
            public static final Balise HDOP;
            public static final Balise VDOP;
            public static final Balise PDOP;
            public static final Balise AGEOFDGPSDATA;
            public static final Balise DGPSID;
            public static final Balise NUMBER;
            public static final Balise RTEPT;
            public static final Balise TRKSEG;
            public static final Balise TRKPT;
            public static final Balise YEAR;
            public static final Balise LICENCE;
            public static final Balise TEXT;
            public static final Balise EMAIL;
            public static final Balise PT;
            private static final Balise $VALUES[];

            static 
            {
                GPX = new Balise("GPX", 0);
                METADATA = new Balise("METADATA", 1);
                WPT = new Balise("WPT", 2);
                RTE = new Balise("RTE", 3);
                TRK = new Balise("TRK", 4);
                EXTENSIONS = new Balise("EXTENSIONS", 5);
                NAME = new Balise("NAME", 6);
                DESC = new Balise("DESC", 7);
                AUTHOR = new Balise("AUTHOR", 8);
                COPYRIGHT = new Balise("COPYRIGHT", 9);
                LINK = new Balise("LINK", 10);
                TIME = new Balise("TIME", 11);
                KEYWORDS = new Balise("KEYWORDS", 12);
                BOUNDS = new Balise("BOUNDS", 13);
                ELE = new Balise("ELE", 14);
                MAGVAR = new Balise("MAGVAR", 15);
                GEOIDHEIGHT = new Balise("GEOIDHEIGHT", 16);
                CMT = new Balise("CMT", 17);
                SRC = new Balise("SRC", 18);
                SYM = new Balise("SYM", 19);
                TYPE = new Balise("TYPE", 20);
                FIX = new Balise("FIX", 21);
                SAT = new Balise("SAT", 22);
                HDOP = new Balise("HDOP", 23);
                VDOP = new Balise("VDOP", 24);
                PDOP = new Balise("PDOP", 25);
                AGEOFDGPSDATA = new Balise("AGEOFDGPSDATA", 26);
                DGPSID = new Balise("DGPSID", 27);
                NUMBER = new Balise("NUMBER", 28);
                RTEPT = new Balise("RTEPT", 29);
                TRKSEG = new Balise("TRKSEG", 30);
                TRKPT = new Balise("TRKPT", 31);
                YEAR = new Balise("YEAR", 32);
                LICENCE = new Balise("LICENCE", 33);
                TEXT = new Balise("TEXT", 34);
                EMAIL = new Balise("EMAIL", 35);
                PT = new Balise("PT", 36);
                $VALUES = (new Balise[] {
                    GPX, METADATA, WPT, RTE, TRK, EXTENSIONS, NAME, DESC, AUTHOR, COPYRIGHT, 
                    LINK, TIME, KEYWORDS, BOUNDS, ELE, MAGVAR, GEOIDHEIGHT, CMT, SRC, SYM, 
                    TYPE, FIX, SAT, HDOP, VDOP, PDOP, AGEOFDGPSDATA, DGPSID, NUMBER, RTEPT, 
                    TRKSEG, TRKPT, YEAR, LICENCE, TEXT, EMAIL, PT
                });
            }

            private Balise(String s, int i)
            {
                super(s, i);
            }
        }

    }

    protected class GPXParser extends FileSourceXML.Parser
        implements GPXConstants
    {

        private WayPoint waypoint(String elementName)
            throws IOException, XMLStreamException
        {
            WayPoint wp = new WayPoint();
            LinkedList links = new LinkedList();
            XMLEvent e = getNextEvent();
            checkValid(e, 1, elementName);
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGPX$GPXConstants$WPTAttribute, e.asStartElement());
            if(!attributes.containsKey(GPXConstants.WPTAttribute.LAT))
            {
                XMLStreamException ex = newParseError(e, "attribute 'lat' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            }
            if(!attributes.containsKey(GPXConstants.WPTAttribute.LON))
            {
                XMLStreamException ex = newParseError(e, "attribute 'lon' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            }
            wp.lat = Double.parseDouble((String)attributes.get(GPXConstants.WPTAttribute.LAT));
            wp.lon = Double.parseDouble((String)attributes.get(GPXConstants.WPTAttribute.LON));
            wp.ele = 0.0D;
            wp.attributes.put("lat", Double.valueOf(wp.lat));
            wp.attributes.put("lon", Double.valueOf(wp.lon));
            e = getNextEvent();
            if(isEvent(e, 1, "ele"))
            {
                pushback(e);
                wp.ele = __ele();
                wp.attributes.put("ele", Double.valueOf(wp.ele));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "time"))
            {
                pushback(e);
                wp.attributes.put("time", __time());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "magvar"))
            {
                pushback(e);
                wp.attributes.put("magvar", Double.valueOf(__magvar()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "geoidheight"))
            {
                pushback(e);
                wp.attributes.put("geoidheight", Double.valueOf(__geoidheight()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "name"))
            {
                pushback(e);
                wp.name = __name();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "cmt"))
            {
                pushback(e);
                wp.attributes.put("cmt", __cmt());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "desc"))
            {
                pushback(e);
                wp.attributes.put("desc", __desc());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "src"))
            {
                pushback(e);
                wp.attributes.put("src", __src());
                e = getNextEvent();
            }
            for(; isEvent(e, 1, "link"); e = getNextEvent())
            {
                pushback(e);
                links.add(__link());
            }

            wp.attributes.put("link", ((Object) (links.toArray(new String[links.size()]))));
            if(isEvent(e, 1, "sym"))
            {
                pushback(e);
                wp.attributes.put("sym", __sym());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "type"))
            {
                pushback(e);
                wp.attributes.put("type", __type());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "fix"))
            {
                pushback(e);
                wp.attributes.put("fix", __fix());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "sat"))
            {
                pushback(e);
                wp.attributes.put("sat", Integer.valueOf(__sat()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "hdop"))
            {
                pushback(e);
                wp.attributes.put("hdop", Double.valueOf(__hdop()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "vdop"))
            {
                pushback(e);
                wp.attributes.put("vdop", Double.valueOf(__vdop()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "pdop"))
            {
                pushback(e);
                wp.attributes.put("pdop", Double.valueOf(__pdop()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "ageofdgpsdata"))
            {
                pushback(e);
                wp.attributes.put("ageofdgpsdata", Double.valueOf(__ageofdgpsdata()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "dgpsid"))
            {
                pushback(e);
                wp.attributes.put("dgpsid", Integer.valueOf(__dgpsid()));
                e = getNextEvent();
            }
            if(isEvent(e, 1, "extensions"))
            {
                pushback(e);
                __extensions();
                e = getNextEvent();
            }
            checkValid(e, 2, elementName);
            if(wp.name == null)
                wp.name = String.format("wp#%08x", new Object[] {
                    Integer.valueOf(automaticPointId++)
                });
            return wp;
        }

        private void __gpx()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "gpx");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGPX$GPXConstants$GPXAttribute, e.asStartElement());
            if(!attributes.containsKey(GPXConstants.GPXAttribute.VERSION))
            {
                XMLStreamException ex = newParseError(e, "attribute 'version' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            } else
            {
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.version", attributes.get(GPXConstants.GPXAttribute.VERSION));
            }
            if(!attributes.containsKey(GPXConstants.GPXAttribute.CREATOR))
            {
                XMLStreamException ex = newParseError(e, "attribute 'creator' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            } else
            {
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.creator", attributes.get(GPXConstants.GPXAttribute.CREATOR));
            }
            e = getNextEvent();
            if(isEvent(e, 1, "metadata"))
            {
                pushback(e);
                __metadata();
                e = getNextEvent();
            }
            for(; isEvent(e, 1, "wpt"); e = getNextEvent())
            {
                pushback(e);
                __wpt();
            }

            for(; isEvent(e, 1, "rte"); e = getNextEvent())
            {
                pushback(e);
                __rte();
            }

            for(; isEvent(e, 1, "trk"); e = getNextEvent())
            {
                pushback(e);
                __trk();
            }

            if(isEvent(e, 1, "extensions"))
            {
                pushback(e);
                __extensions();
                e = getNextEvent();
            }
            checkValid(e, 2, "gpx");
        }

        private void __metadata()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "metadata");
            e = getNextEvent();
            if(isEvent(e, 1, "name"))
            {
                pushback(e);
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.name", __name());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "desc"))
            {
                pushback(e);
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.desc", __desc());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "author"))
            {
                pushback(e);
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.author", __author());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "copyright"))
            {
                pushback(e);
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.copyright", __copyright());
                e = getNextEvent();
            }
            LinkedList links = new LinkedList();
            for(; isEvent(e, 1, "link"); e = getNextEvent())
            {
                pushback(e);
                links.add(__link());
            }

            if(links.size() > 0)
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.links", ((Object) (links.toArray(new String[links.size()]))));
            if(isEvent(e, 1, "time"))
            {
                pushback(e);
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.time", __time());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "keywords"))
            {
                pushback(e);
                sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.metadata.keywords", __keywords());
                e = getNextEvent();
            }
            if(isEvent(e, 1, "bounds"))
            {
                pushback(e);
                __bounds();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "extensions"))
            {
                pushback(e);
                __extensions();
                e = getNextEvent();
            }
            checkValid(e, 2, "metadata");
        }

        private void __wpt()
            throws IOException, XMLStreamException
        {
            WayPoint wp = waypoint("wpt");
            wp.deploy();
        }

        private void __rte()
            throws IOException, XMLStreamException
        {
            LinkedList links = new LinkedList();
            LinkedList points = new LinkedList();
            String cmt;
            String desc;
            String src;
            String type;
            String time;
            String name = cmt = desc = src = type = time = null;
            int number = -1;
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "rte");
            e = getNextEvent();
            if(isEvent(e, 1, "name"))
            {
                pushback(e);
                name = __name();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "time"))
            {
                pushback(e);
                time = __time();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "cmt"))
            {
                pushback(e);
                cmt = __cmt();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "desc"))
            {
                pushback(e);
                desc = __desc();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "src"))
            {
                pushback(e);
                src = __src();
                e = getNextEvent();
            }
            for(; isEvent(e, 1, "link"); e = getNextEvent())
            {
                pushback(e);
                links.add(__link());
            }

            if(isEvent(e, 1, "number"))
            {
                pushback(e);
                number = __number();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "type"))
            {
                pushback(e);
                type = __type();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "extensions"))
            {
                pushback(e);
                __extensions();
                e = getNextEvent();
            }
            for(; isEvent(e, 1, "rtept"); e = getNextEvent())
            {
                pushback(e);
                points.addLast(__rtept());
            }

            checkValid(e, 2, "rte");
            if(name == null)
                name = String.format("route#%08x", new Object[] {
                    Integer.valueOf(automaticRouteId++)
                });
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).toString(), Boolean.TRUE);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).append(".desc").toString(), desc);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).append(".cmt").toString(), cmt);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).append(".src").toString(), src);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).append(".type").toString(), type);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).append(".time").toString(), time);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("routes.").append(name).append(".number").toString(), Integer.valueOf(number));
            for(int i = 0; i < points.size(); i++)
            {
                ((WayPoint)points.get(i)).deploy();
                if(i > 0)
                {
                    String eid = String.format("seg#%08x", new Object[] {
                        Integer.valueOf(automaticEdgeId++)
                    });
                    sendEdgeAdded(FileSourceGPX.this.__gpx, eid, ((WayPoint)points.get(i - 1)).name, ((WayPoint)points.get(i)).name, true);
                    sendEdgeAttributeAdded(FileSourceGPX.this.__gpx, eid, "route", name);
                }
            }

        }

        private void __trk()
            throws IOException, XMLStreamException
        {
            LinkedList links = new LinkedList();
            String cmt;
            String desc;
            String src;
            String type;
            String time;
            String name = cmt = desc = src = type = time = null;
            int number = -1;
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "trk");
            e = getNextEvent();
            if(isEvent(e, 1, "name"))
            {
                pushback(e);
                name = __name();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "time"))
            {
                pushback(e);
                time = __time();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "cmt"))
            {
                pushback(e);
                cmt = __cmt();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "desc"))
            {
                pushback(e);
                desc = __desc();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "src"))
            {
                pushback(e);
                src = __src();
                e = getNextEvent();
            }
            for(; isEvent(e, 1, "link"); e = getNextEvent())
            {
                pushback(e);
                links.add(__link());
            }

            if(isEvent(e, 1, "number"))
            {
                pushback(e);
                number = __number();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "type"))
            {
                pushback(e);
                type = __type();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "extensions"))
            {
                pushback(e);
                __extensions();
                e = getNextEvent();
            }
            if(name == null)
                name = String.format("route#%08x", new Object[] {
                    Integer.valueOf(automaticRouteId++)
                });
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).toString(), Boolean.TRUE);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).append(".desc").toString(), desc);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).append(".cmt").toString(), cmt);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).append(".src").toString(), src);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).append(".type").toString(), type);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).append(".time").toString(), time);
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, (new StringBuilder()).append("tracks.").append(name).append(".number").toString(), Integer.valueOf(number));
            for(; isEvent(e, 1, "trkseg"); e = getNextEvent())
            {
                pushback(e);
                List wps = __trkseg();
                for(int i = 0; i < wps.size(); i++)
                {
                    ((WayPoint)wps.get(i)).deploy();
                    if(i > 0)
                    {
                        String eid = String.format("seg#%08x", new Object[] {
                            Integer.valueOf(automaticEdgeId++)
                        });
                        sendEdgeAdded(FileSourceGPX.this.__gpx, eid, ((WayPoint)wps.get(i - 1)).name, ((WayPoint)wps.get(i)).name, true);
                        sendEdgeAttributeAdded(FileSourceGPX.this.__gpx, eid, "route", name);
                    }
                }

            }

            checkValid(e, 2, "trk");
        }

        private void __extensions()
            throws IOException, XMLStreamException
        {
            int stack = 0;
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "extensions");
            for(e = getNextEvent(); !isEvent(e, 2, "extensions") || stack != 0; e = getNextEvent())
            {
                if(isEvent(e, 2, "extensions"))
                {
                    stack--;
                    continue;
                }
                if(isEvent(e, 1, "extensions"))
                    stack++;
            }

        }

        private String __name()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "name");
            String name = __characters();
            e = getNextEvent();
            checkValid(e, 2, "name");
            return name;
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

        private String __author()
            throws IOException, XMLStreamException
        {
            String author = "";
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "author");
            e = getNextEvent();
            if(isEvent(e, 1, "name"))
            {
                pushback(e);
                author = (new StringBuilder()).append(author).append(__name()).toString();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "email"))
            {
                pushback(e);
                author = (new StringBuilder()).append(author).append(" <").append(__email()).append(">").toString();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "link"))
            {
                pushback(e);
                author = (new StringBuilder()).append(author).append(" (").append(__link()).append(")").toString();
                e = getNextEvent();
            }
            e = getNextEvent();
            checkValid(e, 2, "author");
            return author;
        }

        private String __copyright()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "copyright");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGPX$GPXConstants$COPYRIGHTAttribute, e.asStartElement());
            String copyright;
            if(!attributes.containsKey(GPXConstants.COPYRIGHTAttribute.AUTHOR))
            {
                XMLStreamException ex = newParseError(e, "attribute 'author' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
                copyright = "unknown";
            } else
            {
                copyright = (String)attributes.get(GPXConstants.COPYRIGHTAttribute.AUTHOR);
            }
            e = getNextEvent();
            if(isEvent(e, 1, "year"))
            {
                pushback(e);
                copyright = (new StringBuilder()).append(copyright).append(" ").append(__year()).toString();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "license"))
            {
                pushback(e);
                copyright = (new StringBuilder()).append(copyright).append(" ").append(__license()).toString();
                e = getNextEvent();
            }
            checkValid(e, 2, "copyright");
            return copyright;
        }

        private String __link()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "link");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGPX$GPXConstants$LINKAttribute, e.asStartElement());
            String link;
            if(!attributes.containsKey(GPXConstants.LINKAttribute.HREF))
            {
                XMLStreamException ex = newParseError(e, "attribute 'href' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
                link = "unknown";
            } else
            {
                link = (String)attributes.get(GPXConstants.LINKAttribute.HREF);
            }
            e = getNextEvent();
            if(isEvent(e, 1, "text"))
            {
                pushback(e);
                __text();
                e = getNextEvent();
            }
            if(isEvent(e, 1, "type"))
            {
                pushback(e);
                __type();
                e = getNextEvent();
            }
            checkValid(e, 2, "link");
            return link;
        }

        private String __time()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "time");
            String time = __characters();
            e = getNextEvent();
            checkValid(e, 2, "time");
            return time;
        }

        private String __keywords()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "keywords");
            String keywords = __characters();
            e = getNextEvent();
            checkValid(e, 2, "keywords");
            return keywords;
        }

        private void __bounds()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "bounds");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGPX$GPXConstants$BOUNDSAttribute, e.asStartElement());
            if(!attributes.containsKey(GPXConstants.BOUNDSAttribute.MINLAT))
            {
                XMLStreamException ex = newParseError(e, "attribute 'minlat' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            }
            if(!attributes.containsKey(GPXConstants.BOUNDSAttribute.MAXLAT))
            {
                XMLStreamException ex = newParseError(e, "attribute 'maxlat' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            }
            if(!attributes.containsKey(GPXConstants.BOUNDSAttribute.MINLON))
            {
                XMLStreamException ex = newParseError(e, "attribute 'minlon' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            }
            if(!attributes.containsKey(GPXConstants.BOUNDSAttribute.MAXLON))
            {
                XMLStreamException ex = newParseError(e, "attribute 'maxlon' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            }
            double minlat = Double.parseDouble((String)attributes.get(GPXConstants.BOUNDSAttribute.MINLAT));
            double maxlat = Double.parseDouble((String)attributes.get(GPXConstants.BOUNDSAttribute.MAXLAT));
            double minlon = Double.parseDouble((String)attributes.get(GPXConstants.BOUNDSAttribute.MINLON));
            double maxlon = Double.parseDouble((String)attributes.get(GPXConstants.BOUNDSAttribute.MAXLON));
            sendGraphAttributeAdded(FileSourceGPX.this.__gpx, "gpx.bounds", new double[] {
                minlat, minlon, maxlat, maxlon
            });
            e = getNextEvent();
            checkValid(e, 2, "bounds");
        }

        private double __ele()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "ele");
            String ele = __characters();
            e = getNextEvent();
            checkValid(e, 2, "ele");
            return Double.parseDouble(ele);
        }

        private double __magvar()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "magvar");
            String magvar = __characters();
            e = getNextEvent();
            checkValid(e, 2, "magvar");
            return Double.parseDouble(magvar);
        }

        private double __geoidheight()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "geoidheight");
            String geoidheight = __characters();
            e = getNextEvent();
            checkValid(e, 2, "geoidheight");
            return Double.parseDouble(geoidheight);
        }

        private String __cmt()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "cmt");
            String cmt = __characters();
            e = getNextEvent();
            checkValid(e, 2, "cmt");
            return cmt;
        }

        private String __src()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "src");
            String src = __characters();
            e = getNextEvent();
            checkValid(e, 2, "src");
            return src;
        }

        private String __sym()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "sym");
            String sym = __characters();
            e = getNextEvent();
            checkValid(e, 2, "sym");
            return sym;
        }

        private String __text()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "text");
            String text = __characters();
            e = getNextEvent();
            checkValid(e, 2, "text");
            return text;
        }

        private String __type()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "type");
            String type = __characters();
            e = getNextEvent();
            checkValid(e, 2, "type");
            return type;
        }

        private String __fix()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "fix");
            String fix = __characters();
            if(!fix.toLowerCase().matches("^(none|2d|3d|dgps|pps)$"))
            {
                throw newParseError(e, "invalid fix type, expecting one of 'none', '2d', '3d', 'dgps', 'pps'", new Object[0]);
            } else
            {
                e = getNextEvent();
                checkValid(e, 2, "fix");
                return fix;
            }
        }

        private int __sat()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "sat");
            String sat = __characters();
            e = getNextEvent();
            checkValid(e, 2, "sat");
            return Integer.parseInt(sat);
        }

        private double __hdop()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "hdop");
            String hdop = __characters();
            e = getNextEvent();
            checkValid(e, 2, "hdop");
            return Double.parseDouble(hdop);
        }

        private double __vdop()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "vdop");
            String vdop = __characters();
            e = getNextEvent();
            checkValid(e, 2, "vdop");
            return Double.parseDouble(vdop);
        }

        private double __pdop()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "pdop");
            String pdop = __characters();
            e = getNextEvent();
            checkValid(e, 2, "pdop");
            return Double.parseDouble(pdop);
        }

        private double __ageofdgpsdata()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "ageofdgpsdata");
            String ageofdgpsdata = __characters();
            e = getNextEvent();
            checkValid(e, 2, "ageofdgpsdata");
            return Double.parseDouble(ageofdgpsdata);
        }

        private int __dgpsid()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "dgpsid");
            String dgpsid = __characters();
            e = getNextEvent();
            checkValid(e, 2, "dgpsid");
            return Integer.parseInt(dgpsid);
        }

        private int __number()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "number");
            String number = __characters();
            e = getNextEvent();
            checkValid(e, 2, "number");
            return Integer.parseInt(number);
        }

        private WayPoint __rtept()
            throws IOException, XMLStreamException
        {
            return waypoint("rtept");
        }

        private WayPoint __trkpt()
            throws IOException, XMLStreamException
        {
            return waypoint("trkpt");
        }

        private List __trkseg()
            throws IOException, XMLStreamException
        {
            LinkedList points = new LinkedList();
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "trkseg");
            for(e = getNextEvent(); isEvent(e, 1, "trkpt"); e = getNextEvent())
            {
                pushback(e);
                points.addLast(__trkpt());
            }

            if(isEvent(e, 1, "extensions"))
            {
                pushback(e);
                __extensions();
                e = getNextEvent();
            }
            checkValid(e, 2, "trkseg");
            return points;
        }

        private String __email()
            throws IOException, XMLStreamException
        {
            String email = "";
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "email");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGPX$GPXConstants$EMAILAttribute, e.asStartElement());
            if(!attributes.containsKey(GPXConstants.EMAILAttribute.ID))
            {
                XMLStreamException ex = newParseError(e, "attribute 'version' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            } else
            {
                email = (new StringBuilder()).append(email).append((String)attributes.get(GPXConstants.EMAILAttribute.ID)).toString();
            }
            email = (new StringBuilder()).append(email).append("@").toString();
            if(!attributes.containsKey(GPXConstants.EMAILAttribute.DOMAIN))
            {
                XMLStreamException ex = newParseError(e, "attribute 'version' is required", new Object[0]);
                if(strict)
                    throw ex;
                ex.printStackTrace();
            } else
            {
                email = (new StringBuilder()).append(email).append((String)attributes.get(GPXConstants.EMAILAttribute.DOMAIN)).toString();
            }
            e = getNextEvent();
            checkValid(e, 2, "email");
            return email;
        }

        private String __year()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "year");
            String year = __characters();
            e = getNextEvent();
            checkValid(e, 2, "year");
            return year;
        }

        private String __license()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "license");
            String license = __characters();
            e = getNextEvent();
            checkValid(e, 2, "license");
            return license;
        }

        int automaticPointId;
        int automaticRouteId;
        int automaticEdgeId;
        final FileSourceGPX this$0;


        GPXParser()
        {
            this$0 = FileSourceGPX.this;
            super(FileSourceGPX.this);
            automaticRouteId = 0;
            automaticPointId = 0;
            automaticEdgeId = 0;
        }
    }

    protected class WayPoint
    {

        void deploy()
        {
            sendNodeAdded(FileSourceGPX.this.this$0, name);
            sendNodeAttributeAdded(FileSourceGPX.this.this$0, name, "xyz", new double[] {
                lon, lat, ele
            });
            String key;
            for(Iterator i$ = attributes.keySet().iterator(); i$.hasNext(); sendNodeAttributeAdded(FileSourceGPX.this.this$0, name, key, attributes.get(key)))
                key = (String)i$.next();

        }

        String name;
        double lat;
        double lon;
        double ele;
        HashMap attributes;
        final FileSourceGPX this$0;

        WayPoint()
        {
            this$0 = FileSourceGPX.this;
            super();
            attributes = new HashMap();
            name = null;
            lat = lon = ele = 0.0D;
        }
    }


    public FileSourceGPX()
    {
        strict = false;
    }

    public void setStrict(boolean on)
    {
        strict = on;
    }

    public boolean isStrict()
    {
        return strict;
    }

    protected void afterStartDocument()
        throws IOException, XMLStreamException
    {
        parser = new GPXParser();
        parser.__gpx();
    }

    protected void beforeEndDocument()
        throws IOException, XMLStreamException
    {
        parser = null;
    }

    public boolean nextEvents()
        throws IOException
    {
        return false;
    }

    protected GPXParser parser;
    protected boolean strict;































}
