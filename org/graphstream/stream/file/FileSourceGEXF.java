// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceGEXF.java

package org.graphstream.stream.file;

import java.awt.Color;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceXML

public class FileSourceGEXF extends FileSourceXML
{
    public static interface GEXFConstants
    {
        public static final class TimeFormatType extends Enum
        {

            public static TimeFormatType[] values()
            {
                return (TimeFormatType[])$VALUES.clone();
            }

            public static TimeFormatType valueOf(String name)
            {
                return (TimeFormatType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$TimeFormatType, name);
            }

            public static final TimeFormatType INTEGER;
            public static final TimeFormatType DOUBLE;
            public static final TimeFormatType DATE;
            public static final TimeFormatType DATETIME;
            private static final TimeFormatType $VALUES[];

            static 
            {
                INTEGER = new TimeFormatType("INTEGER", 0);
                DOUBLE = new TimeFormatType("DOUBLE", 1);
                DATE = new TimeFormatType("DATE", 2);
                DATETIME = new TimeFormatType("DATETIME", 3);
                $VALUES = (new TimeFormatType[] {
                    INTEGER, DOUBLE, DATE, DATETIME
                });
            }

            private TimeFormatType(String s, int i)
            {
                super(s, i);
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
                return (ClassType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ClassType, name);
            }

            public static final ClassType NODE;
            public static final ClassType EDGE;
            private static final ClassType $VALUES[];

            static 
            {
                NODE = new ClassType("NODE", 0);
                EDGE = new ClassType("EDGE", 1);
                $VALUES = (new ClassType[] {
                    NODE, EDGE
                });
            }

            private ClassType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class AttributeType extends Enum
        {

            public static AttributeType[] values()
            {
                return (AttributeType[])$VALUES.clone();
            }

            public static AttributeType valueOf(String name)
            {
                return (AttributeType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$AttributeType, name);
            }

            public static final AttributeType INTEGER;
            public static final AttributeType LONG;
            public static final AttributeType FLOAT;
            public static final AttributeType DOUBLE;
            public static final AttributeType BOOLEAN;
            public static final AttributeType ANYURI;
            public static final AttributeType LISTSTRING;
            public static final AttributeType STRING;
            private static final AttributeType $VALUES[];

            static 
            {
                INTEGER = new AttributeType("INTEGER", 0);
                LONG = new AttributeType("LONG", 1);
                FLOAT = new AttributeType("FLOAT", 2);
                DOUBLE = new AttributeType("DOUBLE", 3);
                BOOLEAN = new AttributeType("BOOLEAN", 4);
                ANYURI = new AttributeType("ANYURI", 5);
                LISTSTRING = new AttributeType("LISTSTRING", 6);
                STRING = new AttributeType("STRING", 7);
                $VALUES = (new AttributeType[] {
                    INTEGER, LONG, FLOAT, DOUBLE, BOOLEAN, ANYURI, LISTSTRING, STRING
                });
            }

            private AttributeType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class EdgeShapeType extends Enum
        {

            public static EdgeShapeType[] values()
            {
                return (EdgeShapeType[])$VALUES.clone();
            }

            public static EdgeShapeType valueOf(String name)
            {
                return (EdgeShapeType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EdgeShapeType, name);
            }

            public static final EdgeShapeType SOLID;
            public static final EdgeShapeType DOTTED;
            public static final EdgeShapeType DASHED;
            public static final EdgeShapeType DOUBLE;
            private static final EdgeShapeType $VALUES[];

            static 
            {
                SOLID = new EdgeShapeType("SOLID", 0);
                DOTTED = new EdgeShapeType("DOTTED", 1);
                DASHED = new EdgeShapeType("DASHED", 2);
                DOUBLE = new EdgeShapeType("DOUBLE", 3);
                $VALUES = (new EdgeShapeType[] {
                    SOLID, DOTTED, DASHED, DOUBLE
                });
            }

            private EdgeShapeType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class NodeShapeType extends Enum
        {

            public static NodeShapeType[] values()
            {
                return (NodeShapeType[])$VALUES.clone();
            }

            public static NodeShapeType valueOf(String name)
            {
                return (NodeShapeType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$NodeShapeType, name);
            }

            public static final NodeShapeType DISC;
            public static final NodeShapeType SQUARE;
            public static final NodeShapeType TRIANGLE;
            public static final NodeShapeType DIAMOND;
            public static final NodeShapeType IMAGE;
            private static final NodeShapeType $VALUES[];

            static 
            {
                DISC = new NodeShapeType("DISC", 0);
                SQUARE = new NodeShapeType("SQUARE", 1);
                TRIANGLE = new NodeShapeType("TRIANGLE", 2);
                DIAMOND = new NodeShapeType("DIAMOND", 3);
                IMAGE = new NodeShapeType("IMAGE", 4);
                $VALUES = (new NodeShapeType[] {
                    DISC, SQUARE, TRIANGLE, DIAMOND, IMAGE
                });
            }

            private NodeShapeType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class EdgeType extends Enum
        {

            public static EdgeType[] values()
            {
                return (EdgeType[])$VALUES.clone();
            }

            public static EdgeType valueOf(String name)
            {
                return (EdgeType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EdgeType, name);
            }

            public static final EdgeType DIRECTED;
            public static final EdgeType UNDIRECTED;
            public static final EdgeType MUTUAL;
            private static final EdgeType $VALUES[];

            static 
            {
                DIRECTED = new EdgeType("DIRECTED", 0);
                UNDIRECTED = new EdgeType("UNDIRECTED", 1);
                MUTUAL = new EdgeType("MUTUAL", 2);
                $VALUES = (new EdgeType[] {
                    DIRECTED, UNDIRECTED, MUTUAL
                });
            }

            private EdgeType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class WeightType extends Enum
        {

            public static WeightType[] values()
            {
                return (WeightType[])$VALUES.clone();
            }

            public static WeightType valueOf(String name)
            {
                return (WeightType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$WeightType, name);
            }

            public static final WeightType FLOAT;
            private static final WeightType $VALUES[];

            static 
            {
                FLOAT = new WeightType("FLOAT", 0);
                $VALUES = (new WeightType[] {
                    FLOAT
                });
            }

            private WeightType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class ModeType extends Enum
        {

            public static ModeType[] values()
            {
                return (ModeType[])$VALUES.clone();
            }

            public static ModeType valueOf(String name)
            {
                return (ModeType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ModeType, name);
            }

            public static final ModeType STATIC;
            public static final ModeType DYNAMIC;
            private static final ModeType $VALUES[];

            static 
            {
                STATIC = new ModeType("STATIC", 0);
                DYNAMIC = new ModeType("DYNAMIC", 1);
                $VALUES = (new ModeType[] {
                    STATIC, DYNAMIC
                });
            }

            private ModeType(String s, int i)
            {
                super(s, i);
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
                return (IDType)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$IDType, name);
            }

            public static final IDType INTEGER;
            public static final IDType STRING;
            private static final IDType $VALUES[];

            static 
            {
                INTEGER = new IDType("INTEGER", 0);
                STRING = new IDType("STRING", 1);
                $VALUES = (new IDType[] {
                    INTEGER, STRING
                });
            }

            private IDType(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class EDGESHAPEAttribute extends Enum
        {

            public static EDGESHAPEAttribute[] values()
            {
                return (EDGESHAPEAttribute[])$VALUES.clone();
            }

            public static EDGESHAPEAttribute valueOf(String name)
            {
                return (EDGESHAPEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EDGESHAPEAttribute, name);
            }

            public static final EDGESHAPEAttribute VALUE;
            public static final EDGESHAPEAttribute START;
            public static final EDGESHAPEAttribute STARTOPEN;
            public static final EDGESHAPEAttribute END;
            public static final EDGESHAPEAttribute ENDOPEN;
            private static final EDGESHAPEAttribute $VALUES[];

            static 
            {
                VALUE = new EDGESHAPEAttribute("VALUE", 0);
                START = new EDGESHAPEAttribute("START", 1);
                STARTOPEN = new EDGESHAPEAttribute("STARTOPEN", 2);
                END = new EDGESHAPEAttribute("END", 3);
                ENDOPEN = new EDGESHAPEAttribute("ENDOPEN", 4);
                $VALUES = (new EDGESHAPEAttribute[] {
                    VALUE, START, STARTOPEN, END, ENDOPEN
                });
            }

            private EDGESHAPEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class THICKNESSAttribute extends Enum
        {

            public static THICKNESSAttribute[] values()
            {
                return (THICKNESSAttribute[])$VALUES.clone();
            }

            public static THICKNESSAttribute valueOf(String name)
            {
                return (THICKNESSAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$THICKNESSAttribute, name);
            }

            public static final THICKNESSAttribute VALUE;
            public static final THICKNESSAttribute START;
            public static final THICKNESSAttribute STARTOPEN;
            public static final THICKNESSAttribute END;
            public static final THICKNESSAttribute ENDOPEN;
            private static final THICKNESSAttribute $VALUES[];

            static 
            {
                VALUE = new THICKNESSAttribute("VALUE", 0);
                START = new THICKNESSAttribute("START", 1);
                STARTOPEN = new THICKNESSAttribute("STARTOPEN", 2);
                END = new THICKNESSAttribute("END", 3);
                ENDOPEN = new THICKNESSAttribute("ENDOPEN", 4);
                $VALUES = (new THICKNESSAttribute[] {
                    VALUE, START, STARTOPEN, END, ENDOPEN
                });
            }

            private THICKNESSAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class EDGEAttribute extends Enum
        {

            public static EDGEAttribute[] values()
            {
                return (EDGEAttribute[])$VALUES.clone();
            }

            public static EDGEAttribute valueOf(String name)
            {
                return (EDGEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EDGEAttribute, name);
            }

            public static final EDGEAttribute START;
            public static final EDGEAttribute STARTOPEN;
            public static final EDGEAttribute END;
            public static final EDGEAttribute ENDOPEN;
            public static final EDGEAttribute ID;
            public static final EDGEAttribute TYPE;
            public static final EDGEAttribute LABEL;
            public static final EDGEAttribute SOURCE;
            public static final EDGEAttribute TARGET;
            public static final EDGEAttribute WEIGHT;
            private static final EDGEAttribute $VALUES[];

            static 
            {
                START = new EDGEAttribute("START", 0);
                STARTOPEN = new EDGEAttribute("STARTOPEN", 1);
                END = new EDGEAttribute("END", 2);
                ENDOPEN = new EDGEAttribute("ENDOPEN", 3);
                ID = new EDGEAttribute("ID", 4);
                TYPE = new EDGEAttribute("TYPE", 5);
                LABEL = new EDGEAttribute("LABEL", 6);
                SOURCE = new EDGEAttribute("SOURCE", 7);
                TARGET = new EDGEAttribute("TARGET", 8);
                WEIGHT = new EDGEAttribute("WEIGHT", 9);
                $VALUES = (new EDGEAttribute[] {
                    START, STARTOPEN, END, ENDOPEN, ID, TYPE, LABEL, SOURCE, TARGET, WEIGHT
                });
            }

            private EDGEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class NODESHAPEAttribute extends Enum
        {

            public static NODESHAPEAttribute[] values()
            {
                return (NODESHAPEAttribute[])$VALUES.clone();
            }

            public static NODESHAPEAttribute valueOf(String name)
            {
                return (NODESHAPEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$NODESHAPEAttribute, name);
            }

            public static final NODESHAPEAttribute VALUE;
            public static final NODESHAPEAttribute URI;
            public static final NODESHAPEAttribute START;
            public static final NODESHAPEAttribute STARTOPEN;
            public static final NODESHAPEAttribute END;
            public static final NODESHAPEAttribute ENDOPEN;
            private static final NODESHAPEAttribute $VALUES[];

            static 
            {
                VALUE = new NODESHAPEAttribute("VALUE", 0);
                URI = new NODESHAPEAttribute("URI", 1);
                START = new NODESHAPEAttribute("START", 2);
                STARTOPEN = new NODESHAPEAttribute("STARTOPEN", 3);
                END = new NODESHAPEAttribute("END", 4);
                ENDOPEN = new NODESHAPEAttribute("ENDOPEN", 5);
                $VALUES = (new NODESHAPEAttribute[] {
                    VALUE, URI, START, STARTOPEN, END, ENDOPEN
                });
            }

            private NODESHAPEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class SIZEAttribute extends Enum
        {

            public static SIZEAttribute[] values()
            {
                return (SIZEAttribute[])$VALUES.clone();
            }

            public static SIZEAttribute valueOf(String name)
            {
                return (SIZEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$SIZEAttribute, name);
            }

            public static final SIZEAttribute VALUE;
            public static final SIZEAttribute START;
            public static final SIZEAttribute STARTOPEN;
            public static final SIZEAttribute END;
            public static final SIZEAttribute ENDOPEN;
            private static final SIZEAttribute $VALUES[];

            static 
            {
                VALUE = new SIZEAttribute("VALUE", 0);
                START = new SIZEAttribute("START", 1);
                STARTOPEN = new SIZEAttribute("STARTOPEN", 2);
                END = new SIZEAttribute("END", 3);
                ENDOPEN = new SIZEAttribute("ENDOPEN", 4);
                $VALUES = (new SIZEAttribute[] {
                    VALUE, START, STARTOPEN, END, ENDOPEN
                });
            }

            private SIZEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class POSITIONAttribute extends Enum
        {

            public static POSITIONAttribute[] values()
            {
                return (POSITIONAttribute[])$VALUES.clone();
            }

            public static POSITIONAttribute valueOf(String name)
            {
                return (POSITIONAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$POSITIONAttribute, name);
            }

            public static final POSITIONAttribute X;
            public static final POSITIONAttribute Y;
            public static final POSITIONAttribute Z;
            public static final POSITIONAttribute START;
            public static final POSITIONAttribute STARTOPEN;
            public static final POSITIONAttribute END;
            public static final POSITIONAttribute ENDOPEN;
            private static final POSITIONAttribute $VALUES[];

            static 
            {
                X = new POSITIONAttribute("X", 0);
                Y = new POSITIONAttribute("Y", 1);
                Z = new POSITIONAttribute("Z", 2);
                START = new POSITIONAttribute("START", 3);
                STARTOPEN = new POSITIONAttribute("STARTOPEN", 4);
                END = new POSITIONAttribute("END", 5);
                ENDOPEN = new POSITIONAttribute("ENDOPEN", 6);
                $VALUES = (new POSITIONAttribute[] {
                    X, Y, Z, START, STARTOPEN, END, ENDOPEN
                });
            }

            private POSITIONAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class COLORAttribute extends Enum
        {

            public static COLORAttribute[] values()
            {
                return (COLORAttribute[])$VALUES.clone();
            }

            public static COLORAttribute valueOf(String name)
            {
                return (COLORAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$COLORAttribute, name);
            }

            public static final COLORAttribute R;
            public static final COLORAttribute G;
            public static final COLORAttribute B;
            public static final COLORAttribute A;
            public static final COLORAttribute START;
            public static final COLORAttribute STARTOPEN;
            public static final COLORAttribute END;
            public static final COLORAttribute ENDOPEN;
            private static final COLORAttribute $VALUES[];

            static 
            {
                R = new COLORAttribute("R", 0);
                G = new COLORAttribute("G", 1);
                B = new COLORAttribute("B", 2);
                A = new COLORAttribute("A", 3);
                START = new COLORAttribute("START", 4);
                STARTOPEN = new COLORAttribute("STARTOPEN", 5);
                END = new COLORAttribute("END", 6);
                ENDOPEN = new COLORAttribute("ENDOPEN", 7);
                $VALUES = (new COLORAttribute[] {
                    R, G, B, A, START, STARTOPEN, END, ENDOPEN
                });
            }

            private COLORAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class SPELLAttribute extends Enum
        {

            public static SPELLAttribute[] values()
            {
                return (SPELLAttribute[])$VALUES.clone();
            }

            public static SPELLAttribute valueOf(String name)
            {
                return (SPELLAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$SPELLAttribute, name);
            }

            public static final SPELLAttribute START;
            public static final SPELLAttribute STARTOPEN;
            public static final SPELLAttribute END;
            public static final SPELLAttribute ENDOPEN;
            private static final SPELLAttribute $VALUES[];

            static 
            {
                START = new SPELLAttribute("START", 0);
                STARTOPEN = new SPELLAttribute("STARTOPEN", 1);
                END = new SPELLAttribute("END", 2);
                ENDOPEN = new SPELLAttribute("ENDOPEN", 3);
                $VALUES = (new SPELLAttribute[] {
                    START, STARTOPEN, END, ENDOPEN
                });
            }

            private SPELLAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class EDGESAttribute extends Enum
        {

            public static EDGESAttribute[] values()
            {
                return (EDGESAttribute[])$VALUES.clone();
            }

            public static EDGESAttribute valueOf(String name)
            {
                return (EDGESAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EDGESAttribute, name);
            }

            public static final EDGESAttribute COUNT;
            private static final EDGESAttribute $VALUES[];

            static 
            {
                COUNT = new EDGESAttribute("COUNT", 0);
                $VALUES = (new EDGESAttribute[] {
                    COUNT
                });
            }

            private EDGESAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class PARENTAttribute extends Enum
        {

            public static PARENTAttribute[] values()
            {
                return (PARENTAttribute[])$VALUES.clone();
            }

            public static PARENTAttribute valueOf(String name)
            {
                return (PARENTAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$PARENTAttribute, name);
            }

            public static final PARENTAttribute FOR;
            private static final PARENTAttribute $VALUES[];

            static 
            {
                FOR = new PARENTAttribute("FOR", 0);
                $VALUES = (new PARENTAttribute[] {
                    FOR
                });
            }

            private PARENTAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class ATTVALUEAttribute extends Enum
        {

            public static ATTVALUEAttribute[] values()
            {
                return (ATTVALUEAttribute[])$VALUES.clone();
            }

            public static ATTVALUEAttribute valueOf(String name)
            {
                return (ATTVALUEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ATTVALUEAttribute, name);
            }

            public static final ATTVALUEAttribute FOR;
            public static final ATTVALUEAttribute VALUE;
            public static final ATTVALUEAttribute START;
            public static final ATTVALUEAttribute STARTOPEN;
            public static final ATTVALUEAttribute END;
            public static final ATTVALUEAttribute ENDOPEN;
            private static final ATTVALUEAttribute $VALUES[];

            static 
            {
                FOR = new ATTVALUEAttribute("FOR", 0);
                VALUE = new ATTVALUEAttribute("VALUE", 1);
                START = new ATTVALUEAttribute("START", 2);
                STARTOPEN = new ATTVALUEAttribute("STARTOPEN", 3);
                END = new ATTVALUEAttribute("END", 4);
                ENDOPEN = new ATTVALUEAttribute("ENDOPEN", 5);
                $VALUES = (new ATTVALUEAttribute[] {
                    FOR, VALUE, START, STARTOPEN, END, ENDOPEN
                });
            }

            private ATTVALUEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class NODEAttribute extends Enum
        {

            public static NODEAttribute[] values()
            {
                return (NODEAttribute[])$VALUES.clone();
            }

            public static NODEAttribute valueOf(String name)
            {
                return (NODEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$NODEAttribute, name);
            }

            public static final NODEAttribute START;
            public static final NODEAttribute STARTOPEN;
            public static final NODEAttribute END;
            public static final NODEAttribute ENDOPEN;
            public static final NODEAttribute PID;
            public static final NODEAttribute ID;
            public static final NODEAttribute LABEL;
            private static final NODEAttribute $VALUES[];

            static 
            {
                START = new NODEAttribute("START", 0);
                STARTOPEN = new NODEAttribute("STARTOPEN", 1);
                END = new NODEAttribute("END", 2);
                ENDOPEN = new NODEAttribute("ENDOPEN", 3);
                PID = new NODEAttribute("PID", 4);
                ID = new NODEAttribute("ID", 5);
                LABEL = new NODEAttribute("LABEL", 6);
                $VALUES = (new NODEAttribute[] {
                    START, STARTOPEN, END, ENDOPEN, PID, ID, LABEL
                });
            }

            private NODEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class NODESAttribute extends Enum
        {

            public static NODESAttribute[] values()
            {
                return (NODESAttribute[])$VALUES.clone();
            }

            public static NODESAttribute valueOf(String name)
            {
                return (NODESAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$NODESAttribute, name);
            }

            public static final NODESAttribute COUNT;
            private static final NODESAttribute $VALUES[];

            static 
            {
                COUNT = new NODESAttribute("COUNT", 0);
                $VALUES = (new NODESAttribute[] {
                    COUNT
                });
            }

            private NODESAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class ATTRIBUTEAttribute extends Enum
        {

            public static ATTRIBUTEAttribute[] values()
            {
                return (ATTRIBUTEAttribute[])$VALUES.clone();
            }

            public static ATTRIBUTEAttribute valueOf(String name)
            {
                return (ATTRIBUTEAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ATTRIBUTEAttribute, name);
            }

            public static final ATTRIBUTEAttribute ID;
            public static final ATTRIBUTEAttribute TITLE;
            public static final ATTRIBUTEAttribute TYPE;
            private static final ATTRIBUTEAttribute $VALUES[];

            static 
            {
                ID = new ATTRIBUTEAttribute("ID", 0);
                TITLE = new ATTRIBUTEAttribute("TITLE", 1);
                TYPE = new ATTRIBUTEAttribute("TYPE", 2);
                $VALUES = (new ATTRIBUTEAttribute[] {
                    ID, TITLE, TYPE
                });
            }

            private ATTRIBUTEAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class ATTRIBUTESAttribute extends Enum
        {

            public static ATTRIBUTESAttribute[] values()
            {
                return (ATTRIBUTESAttribute[])$VALUES.clone();
            }

            public static ATTRIBUTESAttribute valueOf(String name)
            {
                return (ATTRIBUTESAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ATTRIBUTESAttribute, name);
            }

            public static final ATTRIBUTESAttribute CLASS;
            public static final ATTRIBUTESAttribute MODE;
            public static final ATTRIBUTESAttribute START;
            public static final ATTRIBUTESAttribute STARTOPEN;
            public static final ATTRIBUTESAttribute END;
            public static final ATTRIBUTESAttribute ENDOPEN;
            private static final ATTRIBUTESAttribute $VALUES[];

            static 
            {
                CLASS = new ATTRIBUTESAttribute("CLASS", 0);
                MODE = new ATTRIBUTESAttribute("MODE", 1);
                START = new ATTRIBUTESAttribute("START", 2);
                STARTOPEN = new ATTRIBUTESAttribute("STARTOPEN", 3);
                END = new ATTRIBUTESAttribute("END", 4);
                ENDOPEN = new ATTRIBUTESAttribute("ENDOPEN", 5);
                $VALUES = (new ATTRIBUTESAttribute[] {
                    CLASS, MODE, START, STARTOPEN, END, ENDOPEN
                });
            }

            private ATTRIBUTESAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class GRAPHAttribute extends Enum
        {

            public static GRAPHAttribute[] values()
            {
                return (GRAPHAttribute[])$VALUES.clone();
            }

            public static GRAPHAttribute valueOf(String name)
            {
                return (GRAPHAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$GRAPHAttribute, name);
            }

            public static final GRAPHAttribute TIMEFORMAT;
            public static final GRAPHAttribute START;
            public static final GRAPHAttribute STARTOPEN;
            public static final GRAPHAttribute END;
            public static final GRAPHAttribute ENDOPEN;
            public static final GRAPHAttribute DEFAULTEDGETYPE;
            public static final GRAPHAttribute IDTYPE;
            public static final GRAPHAttribute MODE;
            private static final GRAPHAttribute $VALUES[];

            static 
            {
                TIMEFORMAT = new GRAPHAttribute("TIMEFORMAT", 0);
                START = new GRAPHAttribute("START", 1);
                STARTOPEN = new GRAPHAttribute("STARTOPEN", 2);
                END = new GRAPHAttribute("END", 3);
                ENDOPEN = new GRAPHAttribute("ENDOPEN", 4);
                DEFAULTEDGETYPE = new GRAPHAttribute("DEFAULTEDGETYPE", 5);
                IDTYPE = new GRAPHAttribute("IDTYPE", 6);
                MODE = new GRAPHAttribute("MODE", 7);
                $VALUES = (new GRAPHAttribute[] {
                    TIMEFORMAT, START, STARTOPEN, END, ENDOPEN, DEFAULTEDGETYPE, IDTYPE, MODE
                });
            }

            private GRAPHAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class METAAttribute extends Enum
        {

            public static METAAttribute[] values()
            {
                return (METAAttribute[])$VALUES.clone();
            }

            public static METAAttribute valueOf(String name)
            {
                return (METAAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$METAAttribute, name);
            }

            public static final METAAttribute LASTMODIFIEDDATE;
            private static final METAAttribute $VALUES[];

            static 
            {
                LASTMODIFIEDDATE = new METAAttribute("LASTMODIFIEDDATE", 0);
                $VALUES = (new METAAttribute[] {
                    LASTMODIFIEDDATE
                });
            }

            private METAAttribute(String s, int i)
            {
                super(s, i);
            }
        }

        public static final class GEXFAttribute extends Enum
        {

            public static GEXFAttribute[] values()
            {
                return (GEXFAttribute[])$VALUES.clone();
            }

            public static GEXFAttribute valueOf(String name)
            {
                return (GEXFAttribute)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$GEXFAttribute, name);
            }

            public static final GEXFAttribute XMLNS;
            public static final GEXFAttribute VERSION;
            private static final GEXFAttribute $VALUES[];

            static 
            {
                XMLNS = new GEXFAttribute("XMLNS", 0);
                VERSION = new GEXFAttribute("VERSION", 1);
                $VALUES = (new GEXFAttribute[] {
                    XMLNS, VERSION
                });
            }

            private GEXFAttribute(String s, int i)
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
                return (Balise)Enum.valueOf(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$Balise, name);
            }

            public static final Balise GEXF;
            public static final Balise GRAPH;
            public static final Balise META;
            public static final Balise CREATOR;
            public static final Balise KEYWORDS;
            public static final Balise DESCRIPTION;
            public static final Balise NODES;
            public static final Balise NODE;
            public static final Balise EDGES;
            public static final Balise EDGE;
            public static final Balise COLOR;
            public static final Balise POSITION;
            public static final Balise SIZE;
            public static final Balise SHAPE;
            public static final Balise THICKNESS;
            public static final Balise DEFAULT;
            public static final Balise OPTIONS;
            public static final Balise ATTVALUES;
            public static final Balise PARENTS;
            public static final Balise SPELLS;
            private static final Balise $VALUES[];

            static 
            {
                GEXF = new Balise("GEXF", 0);
                GRAPH = new Balise("GRAPH", 1);
                META = new Balise("META", 2);
                CREATOR = new Balise("CREATOR", 3);
                KEYWORDS = new Balise("KEYWORDS", 4);
                DESCRIPTION = new Balise("DESCRIPTION", 5);
                NODES = new Balise("NODES", 6);
                NODE = new Balise("NODE", 7);
                EDGES = new Balise("EDGES", 8);
                EDGE = new Balise("EDGE", 9);
                COLOR = new Balise("COLOR", 10);
                POSITION = new Balise("POSITION", 11);
                SIZE = new Balise("SIZE", 12);
                SHAPE = new Balise("SHAPE", 13);
                THICKNESS = new Balise("THICKNESS", 14);
                DEFAULT = new Balise("DEFAULT", 15);
                OPTIONS = new Balise("OPTIONS", 16);
                ATTVALUES = new Balise("ATTVALUES", 17);
                PARENTS = new Balise("PARENTS", 18);
                SPELLS = new Balise("SPELLS", 19);
                $VALUES = (new Balise[] {
                    GEXF, GRAPH, META, CREATOR, KEYWORDS, DESCRIPTION, NODES, NODE, EDGES, EDGE, 
                    COLOR, POSITION, SIZE, SHAPE, THICKNESS, DEFAULT, OPTIONS, ATTVALUES, PARENTS, SPELLS
                });
            }

            private Balise(String s, int i)
            {
                super(s, i);
            }
        }

    }

    private class GEXFParser extends FileSourceXML.Parser
        implements GEXFConstants
    {

        private long getTime(String time)
        {
            long t = 0L;
            static class _cls1
            {

                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$TimeFormatType[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$ClassType[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$NodeShapeType[];
                static final int $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$EdgeType[];

                static 
                {
                    $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$EdgeType = new int[GEXFConstants.EdgeType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$EdgeType[GEXFConstants.EdgeType.DIRECTED.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$EdgeType[GEXFConstants.EdgeType.MUTUAL.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$EdgeType[GEXFConstants.EdgeType.UNDIRECTED.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$NodeShapeType = new int[GEXFConstants.NodeShapeType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$NodeShapeType[GEXFConstants.NodeShapeType.IMAGE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$ClassType = new int[GEXFConstants.ClassType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$ClassType[GEXFConstants.ClassType.NODE.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$ClassType[GEXFConstants.ClassType.EDGE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise = new int[GEXFConstants.Balise.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.CREATOR.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.KEYWORDS.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.DESCRIPTION.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.DEFAULT.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.OPTIONS.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.ATTVALUES.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.COLOR.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.POSITION.ordinal()] = 8;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.SIZE.ordinal()] = 9;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.SHAPE.ordinal()] = 10;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.SPELLS.ordinal()] = 11;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.NODES.ordinal()] = 12;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.EDGES.ordinal()] = 13;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.PARENTS.ordinal()] = 14;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$Balise[GEXFConstants.Balise.THICKNESS.ordinal()] = 15;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$TimeFormatType = new int[GEXFConstants.TimeFormatType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$TimeFormatType[GEXFConstants.TimeFormatType.INTEGER.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$TimeFormatType[GEXFConstants.TimeFormatType.DOUBLE.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$TimeFormatType[GEXFConstants.TimeFormatType.DATE.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$TimeFormatType[GEXFConstants.TimeFormatType.DATETIME.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType = new int[GEXFConstants.AttributeType.values().length];
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.INTEGER.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.LONG.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.FLOAT.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.DOUBLE.ordinal()] = 4;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.BOOLEAN.ordinal()] = 5;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.LISTSTRING.ordinal()] = 6;
                    }
                    catch(NoSuchFieldError ex) { }
                    try
                    {
                        $SwitchMap$org$graphstream$stream$file$FileSourceGEXF$GEXFConstants$AttributeType[GEXFConstants.AttributeType.ANYURI.ordinal()] = 7;
                    }
                    catch(NoSuchFieldError ex) { }
                }
            }

            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.TimeFormatType[timeFormat.ordinal()])
            {
            case 1: // '\001'
                t = Integer.valueOf(time).intValue();
                // fall through

            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            default:
                return t;
            }
        }

        private void __gexf()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "gexf");
            e = getNextEvent();
            if(isEvent(e, 1, "meta"))
            {
                pushback(e);
                __meta();
            } else
            {
                pushback(e);
            }
            __graph();
            e = getNextEvent();
            checkValid(e, 2, "gexf");
        }

        private void __meta()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "meta");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$METAAttribute, e.asStartElement());
            if(attributes.containsKey(GEXFConstants.METAAttribute.LASTMODIFIEDDATE))
                sendGraphAttributeAdded(FileSourceGEXF.this.__gexf, "lastmodifieddate", attributes.get(GEXFConstants.METAAttribute.LASTMODIFIEDDATE));
            for(e = getNextEvent(); !isEvent(e, 2, "meta"); e = getNextEvent())
                try
                {
                    GEXFConstants.Balise b = GEXFConstants.Balise.valueOf(toConstantName(e.asStartElement().getName().getLocalPart()));
                    pushback(e);
                    switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.Balise[b.ordinal()])
                    {
                    case 1: // '\001'
                    {
                        String str = __creator();
                        sendGraphAttributeAdded(FileSourceGEXF.this.__gexf, "creator", str);
                        break;
                    }

                    case 2: // '\002'
                    {
                        String str = __keywords();
                        sendGraphAttributeAdded(FileSourceGEXF.this.__gexf, "keywords", str);
                        break;
                    }

                    case 3: // '\003'
                    {
                        String str = __description();
                        sendGraphAttributeAdded(FileSourceGEXF.this.__gexf, "description", str);
                        break;
                    }

                    default:
                    {
                        throw newParseError(e, "meta children should be one of 'creator','keywords' or 'description'", new Object[0]);
                    }
                    }
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "unknown element '%s'", new Object[] {
                        e.asStartElement().getName().getLocalPart()
                    });
                }

            checkValid(e, 2, "meta");
        }

        private String __creator()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "creator");
            String creator = __characters();
            e = getNextEvent();
            checkValid(e, 2, "creator");
            return creator;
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

        private String __description()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "description");
            String description = __characters();
            e = getNextEvent();
            checkValid(e, 2, "description");
            return description;
        }

        private void __graph()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "graph");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$GRAPHAttribute, e.asStartElement());
            if(attributes.containsKey(GEXFConstants.GRAPHAttribute.DEFAULTEDGETYPE))
                try
                {
                    defaultEdgeType = GEXFConstants.EdgeType.valueOf(toConstantName((String)attributes.get(GEXFConstants.GRAPHAttribute.DEFAULTEDGETYPE)));
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "'defaultedgetype' value should be one of 'directed', 'undirected' or 'mutual'", new Object[0]);
                }
            if(attributes.containsKey(GEXFConstants.GRAPHAttribute.TIMEFORMAT))
                try
                {
                    timeFormat = GEXFConstants.TimeFormatType.valueOf(toConstantName((String)attributes.get(GEXFConstants.GRAPHAttribute.TIMEFORMAT)));
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "'timeformat' value should be one of 'integer', 'double', 'date' or 'datetime'", new Object[0]);
                }
            for(e = getNextEvent(); isEvent(e, 1, "attributes"); e = getNextEvent())
            {
                pushback(e);
                __attributes();
            }

            for(; isEvent(e, 1, "nodes") || isEvent(e, 1, "edges"); e = getNextEvent())
                if(isEvent(e, 1, "nodes"))
                {
                    pushback(e);
                    __nodes();
                } else
                {
                    pushback(e);
                    __edges();
                }

            checkValid(e, 2, "graph");
        }

        private void __attributes()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "attributes");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ATTRIBUTESAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.ATTRIBUTESAttribute[] {
                GEXFConstants.ATTRIBUTESAttribute.CLASS
            });
            GEXFConstants.ClassType type;
            try
            {
                type = GEXFConstants.ClassType.valueOf(toConstantName((String)attributes.get(GEXFConstants.ATTRIBUTESAttribute.CLASS)));
            }
            catch(IllegalArgumentException ex)
            {
                throw newParseError(e, "'class' value shoudl be one of 'node' or 'edge'", new Object[0]);
            }
            HashMap attr;
            if(type == GEXFConstants.ClassType.NODE)
                attr = nodeAttributesDefinition;
            else
                attr = edgeAttributesDefinition;
            for(e = getNextEvent(); isEvent(e, 1, "attribute"); e = getNextEvent())
            {
                pushback(e);
                Attribute a = __attribute();
                attr.put(a.id, a);
            }

            checkValid(e, 2, "attributes");
        }

        private Attribute __attribute()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "attribute");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ATTRIBUTEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.ATTRIBUTEAttribute[] {
                GEXFConstants.ATTRIBUTEAttribute.ID, GEXFConstants.ATTRIBUTEAttribute.TITLE, GEXFConstants.ATTRIBUTEAttribute.TYPE
            });
            String id = (String)attributes.get(GEXFConstants.ATTRIBUTEAttribute.ID);
            String title = (String)attributes.get(GEXFConstants.ATTRIBUTEAttribute.TITLE);
            GEXFConstants.AttributeType type;
            try
            {
                type = GEXFConstants.AttributeType.valueOf(toConstantName((String)attributes.get(GEXFConstants.ATTRIBUTEAttribute.TYPE)));
            }
            catch(IllegalArgumentException ex)
            {
                throw newParseError(e, "'type' of attribute should be one of 'integer', 'long', 'float, 'double', 'string', 'liststring', 'anyURI' or 'boolean'", new Object[0]);
            }
            Attribute theAttribute = new Attribute(id, title, type);
            for(e = getNextEvent(); !isEvent(e, 2, "attribute"); e = getNextEvent())
                try
                {
                    GEXFConstants.Balise b = GEXFConstants.Balise.valueOf(toConstantName(e.asStartElement().getName().getLocalPart()));
                    pushback(e);
                    switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.Balise[b.ordinal()])
                    {
                    case 4: // '\004'
                        try
                        {
                            theAttribute.setDefault(__default());
                        }
                        catch(Exception invalid)
                        {
                            throw newParseError(e, "invalid 'default' value", new Object[0]);
                        }
                        break;

                    case 5: // '\005'
                        theAttribute.setOptions(__options());
                        break;

                    default:
                        throw newParseError(e, "attribute children should be one of 'default' or 'options'", new Object[0]);
                    }
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "unknown element '%s'", new Object[] {
                        e.asStartElement().getName().getLocalPart()
                    });
                }

            checkValid(e, 2, "attribute");
            return theAttribute;
        }

        private String __default()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "default");
            String def = __characters();
            e = getNextEvent();
            checkValid(e, 2, "default");
            return def;
        }

        private String __options()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "options");
            String options = __characters();
            e = getNextEvent();
            checkValid(e, 2, "options");
            return options;
        }

        private void __nodes()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "nodes");
            for(e = getNextEvent(); isEvent(e, 1, "node"); e = getNextEvent())
            {
                pushback(e);
                __node();
            }

            checkValid(e, 2, "nodes");
        }

        private void __node()
            throws IOException, XMLStreamException
        {
            HashSet defined = new HashSet();
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "node");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$NODEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.NODEAttribute[] {
                GEXFConstants.NODEAttribute.ID
            });
            String id = (String)attributes.get(GEXFConstants.NODEAttribute.ID);
            sendNodeAdded(FileSourceGEXF.this.__gexf, id);
            if(attributes.containsKey(GEXFConstants.NODEAttribute.LABEL))
                sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, id, "label", attributes.get(GEXFConstants.NODEAttribute.LABEL));
            for(e = getNextEvent(); !isEvent(e, 2, "node"); e = getNextEvent())
                try
                {
                    GEXFConstants.Balise b = GEXFConstants.Balise.valueOf(toConstantName(e.asStartElement().getName().getLocalPart()));
                    pushback(e);
                    switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.Balise[b.ordinal()])
                    {
                    case 6: // '\006'
                        defined.addAll(__attvalues(GEXFConstants.ClassType.NODE, id));
                        break;

                    case 7: // '\007'
                        __color(GEXFConstants.ClassType.NODE, id);
                        break;

                    case 8: // '\b'
                        __position(id);
                        break;

                    case 9: // '\t'
                        __size(id);
                        break;

                    case 10: // '\n'
                        __node_shape(id);
                        break;

                    case 11: // '\013'
                        __spells();
                        break;

                    case 12: // '\f'
                        __nodes();
                        break;

                    case 13: // '\r'
                        __edges();
                        break;

                    case 14: // '\016'
                        __parents(id);
                        break;

                    default:
                        throw newParseError(e, "attribute children should be one of 'attvalues', 'color', 'position', 'size', shape', 'spells', 'nodes, 'edges' or 'parents'", new Object[0]);
                    }
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "unknown element '%s'", new Object[] {
                        e.asStartElement().getName().getLocalPart()
                    });
                }

            Iterator i$ = nodeAttributesDefinition.values().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                Attribute theAttribute = (Attribute)i$.next();
                if(!defined.contains(theAttribute.id))
                    sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, id, theAttribute.title, theAttribute.def);
            } while(true);
            checkValid(e, 2, "node");
        }

        private HashSet __attvalues(GEXFConstants.ClassType type, String elementId)
            throws IOException, XMLStreamException
        {
            HashSet defined = new HashSet();
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "attvalues");
            for(e = getNextEvent(); isEvent(e, 1, "attvalue"); e = getNextEvent())
            {
                pushback(e);
                defined.add(__attvalue(type, elementId));
            }

            checkValid(e, 2, "attvalues");
            return defined;
        }

        private String __attvalue(GEXFConstants.ClassType type, String elementId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "attvalue");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$ATTVALUEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.ATTVALUEAttribute[] {
                GEXFConstants.ATTVALUEAttribute.FOR, GEXFConstants.ATTVALUEAttribute.VALUE
            });
            Attribute theAttribute;
            if(type == GEXFConstants.ClassType.NODE)
                theAttribute = (Attribute)nodeAttributesDefinition.get(attributes.get(GEXFConstants.ATTVALUEAttribute.FOR));
            else
                theAttribute = (Attribute)edgeAttributesDefinition.get(attributes.get(GEXFConstants.ATTVALUEAttribute.FOR));
            if(theAttribute == null)
                throw newParseError(e, "undefined attribute \"%s\"", new Object[] {
                    attributes.get(GEXFConstants.ATTVALUEAttribute.FOR)
                });
            Object value;
            try
            {
                value = theAttribute.getValue((String)attributes.get(GEXFConstants.ATTVALUEAttribute.VALUE));
            }
            catch(Exception ex)
            {
                throw newParseError(e, "invalid 'value' value", new Object[0]);
            }
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.ClassType[type.ordinal()])
            {
            case 1: // '\001'
                sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, elementId, theAttribute.title, value);
                break;

            case 2: // '\002'
                sendEdgeAttributeAdded(FileSourceGEXF.this.__gexf, elementId, theAttribute.title, value);
                break;
            }
            e = getNextEvent();
            checkValid(e, 2, "attvalue");
            return theAttribute.id;
        }

        private void __spells()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "spells");
            do
            {
                __spell();
                e = getNextEvent();
            } while(isEvent(e, 1, "spell"));
            checkValid(e, 2, "spells");
        }

        private void __spell()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "spell");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$SPELLAttribute, e.asStartElement());
            e = getNextEvent();
            checkValid(e, 2, "spell");
        }

        private void __parents(String nodeId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "parents");
            for(e = getNextEvent(); isEvent(e, 1, "parent"); e = getNextEvent())
                __parent(nodeId);

            checkValid(e, 2, "parents");
        }

        private void __parent(String nodeId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "parent");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$PARENTAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.PARENTAttribute[] {
                GEXFConstants.PARENTAttribute.FOR
            });
            sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, (String)attributes.get(GEXFConstants.PARENTAttribute.FOR), "parent", nodeId);
            e = getNextEvent();
            checkValid(e, 2, "parent");
        }

        private void __color(GEXFConstants.ClassType type, String id)
            throws IOException, XMLStreamException
        {
            int a = 255;
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "color");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$COLORAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.COLORAttribute[] {
                GEXFConstants.COLORAttribute.R, GEXFConstants.COLORAttribute.G, GEXFConstants.COLORAttribute.B
            });
            int r = Integer.valueOf((String)attributes.get(GEXFConstants.COLORAttribute.R)).intValue();
            int g = Integer.valueOf((String)attributes.get(GEXFConstants.COLORAttribute.G)).intValue();
            int b = Integer.valueOf((String)attributes.get(GEXFConstants.COLORAttribute.B)).intValue();
            if(attributes.containsKey(GEXFConstants.COLORAttribute.A))
                a = Integer.valueOf((String)attributes.get(GEXFConstants.COLORAttribute.A)).intValue();
            Color color = new Color(r, g, b, a);
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.ClassType[type.ordinal()])
            {
            case 1: // '\001'
                sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, id, "ui.color", color);
                break;

            case 2: // '\002'
                sendEdgeAttributeAdded(FileSourceGEXF.this.__gexf, id, "ui.color", color);
                break;
            }
            e = getNextEvent();
            if(isEvent(e, 1, "spells"))
            {
                pushback(e);
                __spells();
                e = getNextEvent();
            }
            checkValid(e, 2, "color");
        }

        private void __position(String nodeId)
            throws IOException, XMLStreamException
        {
            double xyz[] = {
                0.0D, 0.0D, 0.0D
            };
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "position");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$POSITIONAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.POSITIONAttribute[] {
                GEXFConstants.POSITIONAttribute.X, GEXFConstants.POSITIONAttribute.Y, GEXFConstants.POSITIONAttribute.Z
            });
            xyz[0] = Double.valueOf((String)attributes.get(GEXFConstants.POSITIONAttribute.X)).doubleValue();
            xyz[1] = Double.valueOf((String)attributes.get(GEXFConstants.POSITIONAttribute.Y)).doubleValue();
            xyz[2] = Double.valueOf((String)attributes.get(GEXFConstants.POSITIONAttribute.Z)).doubleValue();
            sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, nodeId, "xyz", xyz);
            e = getNextEvent();
            if(isEvent(e, 1, "spells"))
            {
                pushback(e);
                __spells();
                e = getNextEvent();
            }
            checkValid(e, 2, "position");
        }

        private void __size(String nodeId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "size");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$SIZEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.SIZEAttribute[] {
                GEXFConstants.SIZEAttribute.VALUE
            });
            double value = Double.valueOf((String)attributes.get(GEXFConstants.SIZEAttribute.VALUE)).doubleValue();
            sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, nodeId, "ui.size", Double.valueOf(value));
            e = getNextEvent();
            if(isEvent(e, 1, "spells"))
            {
                pushback(e);
                __spells();
                e = getNextEvent();
            }
            checkValid(e, 2, "size");
        }

        private void __node_shape(String nodeId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "shape");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$NODESHAPEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.NODESHAPEAttribute[] {
                GEXFConstants.NODESHAPEAttribute.VALUE
            });
            GEXFConstants.NodeShapeType type;
            try
            {
                type = GEXFConstants.NodeShapeType.valueOf(toConstantName((String)attributes.get(GEXFConstants.NODESHAPEAttribute.VALUE)));
            }
            catch(IllegalArgumentException ex)
            {
                throw newParseError(e, "'value' should be one of 'disc', 'diamond', 'triangle', 'square' or 'image'", new Object[0]);
            }
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.NodeShapeType[type.ordinal()])
            {
            case 1: // '\001'
                if(!attributes.containsKey(org.graphstream.stream.file.GEXFConstants.NODESHAPEAttribute.URI))
                    throw newParseError(e, "'image' shape type needs 'uri' attribute", new Object[0]);
                String uri = (String)attributes.get(org.graphstream.stream.file.GEXFConstants.NODESHAPEAttribute.URI);
                sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, nodeId, "ui.style", String.format("fill-mode: image-scaled; fill-image: url('%s');", new Object[] {
                    uri
                }));
                break;

            default:
                sendNodeAttributeAdded(FileSourceGEXF.this.__gexf, nodeId, "ui.style", String.format("shape: %s;", new Object[] {
                    type.name().toLowerCase()
                }));
                break;
            }
            e = getNextEvent();
            if(isEvent(e, 1, "spells"))
            {
                pushback(e);
                __spells();
                e = getNextEvent();
            }
            checkValid(e, 2, "shape");
        }

        private void __edges()
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "edges");
            for(e = getNextEvent(); isEvent(e, 1, "edge"); e = getNextEvent())
            {
                pushback(e);
                __edge();
            }

            checkValid(e, 2, "edges");
        }

        private void __edge()
            throws IOException, XMLStreamException
        {
            GEXFConstants.EdgeType type = defaultEdgeType;
            HashSet defined = new HashSet();
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "edge");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EDGEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.EDGEAttribute[] {
                GEXFConstants.EDGEAttribute.ID, GEXFConstants.EDGEAttribute.SOURCE, GEXFConstants.EDGEAttribute.TARGET
            });
            String id = (String)attributes.get(GEXFConstants.EDGEAttribute.ID);
            String source = (String)attributes.get(GEXFConstants.EDGEAttribute.SOURCE);
            String target = (String)attributes.get(GEXFConstants.EDGEAttribute.TARGET);
            if(attributes.containsKey(GEXFConstants.EDGEAttribute.TYPE))
                try
                {
                    type = GEXFConstants.EdgeType.valueOf(toConstantName((String)attributes.get(GEXFConstants.EDGEAttribute.TYPE)));
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "edge type should be one of 'undirected', 'undirected' or 'mutual'", new Object[0]);
                }
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.EdgeType[type.ordinal()])
            {
            case 1: // '\001'
                sendEdgeAdded(FileSourceGEXF.this.__gexf, id, source, target, true);
                break;

            case 2: // '\002'
            case 3: // '\003'
                sendEdgeAdded(FileSourceGEXF.this.__gexf, id, source, target, false);
                break;
            }
            if(attributes.containsKey(GEXFConstants.EDGEAttribute.LABEL))
                sendEdgeAttributeAdded(FileSourceGEXF.this.__gexf, id, "ui.label", attributes.get(GEXFConstants.EDGEAttribute.LABEL));
            if(attributes.containsKey(GEXFConstants.EDGEAttribute.WEIGHT))
                try
                {
                    double d = Double.valueOf((String)attributes.get(GEXFConstants.EDGEAttribute.WEIGHT)).doubleValue();
                    sendEdgeAttributeAdded(FileSourceGEXF.this.__gexf, id, "weight", Double.valueOf(d));
                }
                catch(NumberFormatException ex)
                {
                    throw newParseError(e, "'weight' attribute of edge should be a real", new Object[0]);
                }
            for(e = getNextEvent(); !isEvent(e, 2, "edge"); e = getNextEvent())
                try
                {
                    GEXFConstants.Balise b = GEXFConstants.Balise.valueOf(toConstantName(e.asStartElement().getName().getLocalPart()));
                    pushback(e);
                    switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.Balise[b.ordinal()])
                    {
                    case 6: // '\006'
                        defined.addAll(__attvalues(GEXFConstants.ClassType.EDGE, id));
                        break;

                    case 11: // '\013'
                        __spells();
                        break;

                    case 7: // '\007'
                        __color(GEXFConstants.ClassType.EDGE, id);
                        break;

                    case 15: // '\017'
                        __thickness(id);
                        break;

                    case 10: // '\n'
                        __edge_shape(id);
                        break;

                    case 8: // '\b'
                    case 9: // '\t'
                    case 12: // '\f'
                    case 13: // '\r'
                    case 14: // '\016'
                    default:
                        throw newParseError(e, "edge children should be one of 'attvalues', 'color', 'thicknes', 'shape' or 'spells'", new Object[0]);
                    }
                }
                catch(IllegalArgumentException ex)
                {
                    throw newParseError(e, "unknown tag '%s'", new Object[] {
                        e.asStartElement().getName().getLocalPart()
                    });
                }

            Iterator i$ = edgeAttributesDefinition.keySet().iterator();
            do
            {
                if(!i$.hasNext())
                    break;
                String key = (String)i$.next();
                if(!defined.contains(key))
                    sendEdgeAttributeAdded(FileSourceGEXF.this.__gexf, id, key, ((Attribute)edgeAttributesDefinition.get(key)).def);
            } while(true);
            checkValid(e, 2, "edge");
        }

        private void __edge_shape(String edgeId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "shape");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$EDGESHAPEAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.EDGESHAPEAttribute[] {
                GEXFConstants.EDGESHAPEAttribute.VALUE
            });
            GEXFConstants.EdgeShapeType type;
            try
            {
                type = GEXFConstants.EdgeShapeType.valueOf(toConstantName((String)attributes.get(GEXFConstants.EDGESHAPEAttribute.VALUE)));
            }
            catch(IllegalArgumentException ex)
            {
                throw newParseError(e, "'value' of shape should be one of 'solid', 'dotted', 'dashed' or 'double'", new Object[0]);
            }
            e = getNextEvent();
            if(isEvent(e, 1, "spells"))
            {
                pushback(e);
                __spells();
                e = getNextEvent();
            }
            checkValid(e, 2, "shape");
        }

        private void __thickness(String edgeId)
            throws IOException, XMLStreamException
        {
            XMLEvent e = getNextEvent();
            checkValid(e, 1, "thickness");
            EnumMap attributes = getAttributes(org/graphstream/stream/file/FileSourceGEXF$GEXFConstants$THICKNESSAttribute, e.asStartElement());
            checkRequiredAttributes(e, attributes, new GEXFConstants.THICKNESSAttribute[] {
                GEXFConstants.THICKNESSAttribute.VALUE
            });
            e = getNextEvent();
            if(isEvent(e, 1, "spells"))
            {
                pushback(e);
                __spells();
                e = getNextEvent();
            }
            checkValid(e, 2, "thickness");
        }

        GEXFConstants.EdgeType defaultEdgeType;
        GEXFConstants.TimeFormatType timeFormat;
        HashMap nodeAttributesDefinition;
        HashMap edgeAttributesDefinition;
        final FileSourceGEXF this$0;


        GEXFParser()
        {
            this$0 = FileSourceGEXF.this;
            super(FileSourceGEXF.this);
            defaultEdgeType = GEXFConstants.EdgeType.UNDIRECTED;
            timeFormat = GEXFConstants.TimeFormatType.INTEGER;
            nodeAttributesDefinition = new HashMap();
            edgeAttributesDefinition = new HashMap();
        }
    }

    private class Attribute
        implements GEXFConstants
    {

        Object getValue(String value)
        {
            Object r;
            switch(_cls1..SwitchMap.org.graphstream.stream.file.FileSourceGEXF.GEXFConstants.AttributeType[type.ordinal()])
            {
            case 1: // '\001'
                r = Integer.valueOf(value);
                break;

            case 2: // '\002'
                r = Long.valueOf(value);
                break;

            case 3: // '\003'
                r = Float.valueOf(value);
                break;

            case 4: // '\004'
                r = Double.valueOf(value);
                break;

            case 5: // '\005'
                r = Boolean.valueOf(value);
                break;

            case 6: // '\006'
                String list[] = value.split("\\|");
                boolean isDouble = true;
                for(int i = 0; i < list.length; i++)
                    isDouble = isDouble && FileSourceGEXF.IS_DOUBLE.matcher(list[i]).matches();

                if(isDouble)
                {
                    double dlist[] = new double[list.length];
                    for(int i = 0; i < list.length; i++)
                        dlist[i] = Double.parseDouble(list[i]);

                    r = dlist;
                } else
                {
                    r = list;
                }
                break;

            case 7: // '\007'
                try
                {
                    r = new URI(value);
                }
                catch(URISyntaxException e)
                {
                    throw new IllegalArgumentException(e);
                }
                break;

            default:
                r = value;
                break;
            }
            return r;
        }

        void setDefault(String value)
        {
            def = getValue(value);
        }

        void setOptions(String options)
        {
            this.options = options;
        }

        final String id;
        final String title;
        final GEXFConstants.AttributeType type;
        Object def;
        String options;
        final FileSourceGEXF this$0;

        Attribute(String id, String title, GEXFConstants.AttributeType type)
        {
            this$0 = FileSourceGEXF.this;
            super();
            this.id = id;
            this.title = title;
            this.type = type;
        }
    }


    public FileSourceGEXF()
    {
    }

    protected void afterStartDocument()
        throws IOException, XMLStreamException
    {
        parser = new GEXFParser();
        parser.__gexf();
    }

    public boolean nextEvents()
        throws IOException
    {
        return false;
    }

    protected void beforeEndDocument()
    {
        parser = null;
    }

    private static final Pattern IS_DOUBLE = Pattern.compile("^-?\\d+([.]\\d+)?$");
    protected GEXFParser parser;























}
