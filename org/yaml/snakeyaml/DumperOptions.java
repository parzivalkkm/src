// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DumperOptions.java

package org.yaml.snakeyaml;

import java.util.Map;
import java.util.TimeZone;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.serializer.AnchorGenerator;
import org.yaml.snakeyaml.serializer.NumberAnchorGenerator;

public class DumperOptions
{
    public static final class NonPrintableStyle extends Enum
    {

        public static NonPrintableStyle[] values()
        {
            return (NonPrintableStyle[])$VALUES.clone();
        }

        public static NonPrintableStyle valueOf(String name)
        {
            return (NonPrintableStyle)Enum.valueOf(org/yaml/snakeyaml/DumperOptions$NonPrintableStyle, name);
        }

        public static final NonPrintableStyle BINARY;
        public static final NonPrintableStyle ESCAPE;
        private static final NonPrintableStyle $VALUES[];

        static 
        {
            BINARY = new NonPrintableStyle("BINARY", 0);
            ESCAPE = new NonPrintableStyle("ESCAPE", 1);
            $VALUES = (new NonPrintableStyle[] {
                BINARY, ESCAPE
            });
        }

        private NonPrintableStyle(String s, int i)
        {
            super(s, i);
        }
    }

    public static final class Version extends Enum
    {

        public static Version[] values()
        {
            return (Version[])$VALUES.clone();
        }

        public static Version valueOf(String name)
        {
            return (Version)Enum.valueOf(org/yaml/snakeyaml/DumperOptions$Version, name);
        }

        public int major()
        {
            return version[0].intValue();
        }

        public int minor()
        {
            return version[1].intValue();
        }

        public String getRepresentation()
        {
            return (new StringBuilder()).append(version[0]).append(".").append(version[1]).toString();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Version: ").append(getRepresentation()).toString();
        }

        public static final Version V1_0;
        public static final Version V1_1;
        private final Integer version[];
        private static final Version $VALUES[];

        static 
        {
            V1_0 = new Version("V1_0", 0, new Integer[] {
                Integer.valueOf(1), Integer.valueOf(0)
            });
            V1_1 = new Version("V1_1", 1, new Integer[] {
                Integer.valueOf(1), Integer.valueOf(1)
            });
            $VALUES = (new Version[] {
                V1_0, V1_1
            });
        }

        private Version(String s, int i, Integer version[])
        {
            super(s, i);
            this.version = version;
        }
    }

    public static final class LineBreak extends Enum
    {

        public static LineBreak[] values()
        {
            return (LineBreak[])$VALUES.clone();
        }

        public static LineBreak valueOf(String name)
        {
            return (LineBreak)Enum.valueOf(org/yaml/snakeyaml/DumperOptions$LineBreak, name);
        }

        public String getString()
        {
            return lineBreak;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Line break: ").append(name()).toString();
        }

        public static LineBreak getPlatformLineBreak()
        {
            String platformLineBreak = System.getProperty("line.separator");
            LineBreak alinebreak[] = values();
            int i = alinebreak.length;
            for(int j = 0; j < i; j++)
            {
                LineBreak lb = alinebreak[j];
                if(lb.lineBreak.equals(platformLineBreak))
                    return lb;
            }

            return UNIX;
        }

        public static final LineBreak WIN;
        public static final LineBreak MAC;
        public static final LineBreak UNIX;
        private final String lineBreak;
        private static final LineBreak $VALUES[];

        static 
        {
            WIN = new LineBreak("WIN", 0, "\r\n");
            MAC = new LineBreak("MAC", 1, "\r");
            UNIX = new LineBreak("UNIX", 2, "\n");
            $VALUES = (new LineBreak[] {
                WIN, MAC, UNIX
            });
        }

        private LineBreak(String s, int i, String lineBreak)
        {
            super(s, i);
            this.lineBreak = lineBreak;
        }
    }

    public static final class FlowStyle extends Enum
    {

        public static FlowStyle[] values()
        {
            return (FlowStyle[])$VALUES.clone();
        }

        public static FlowStyle valueOf(String name)
        {
            return (FlowStyle)Enum.valueOf(org/yaml/snakeyaml/DumperOptions$FlowStyle, name);
        }

        public String toString()
        {
            return (new StringBuilder()).append("Flow style: '").append(styleBoolean).append("'").toString();
        }

        public static final FlowStyle FLOW;
        public static final FlowStyle BLOCK;
        public static final FlowStyle AUTO;
        private final Boolean styleBoolean;
        private static final FlowStyle $VALUES[];

        static 
        {
            FLOW = new FlowStyle("FLOW", 0, Boolean.TRUE);
            BLOCK = new FlowStyle("BLOCK", 1, Boolean.FALSE);
            AUTO = new FlowStyle("AUTO", 2, null);
            $VALUES = (new FlowStyle[] {
                FLOW, BLOCK, AUTO
            });
        }

        private FlowStyle(String s, int i, Boolean flowStyle)
        {
            super(s, i);
            styleBoolean = flowStyle;
        }
    }

    public static final class ScalarStyle extends Enum
    {

        public static ScalarStyle[] values()
        {
            return (ScalarStyle[])$VALUES.clone();
        }

        public static ScalarStyle valueOf(String name)
        {
            return (ScalarStyle)Enum.valueOf(org/yaml/snakeyaml/DumperOptions$ScalarStyle, name);
        }

        public Character getChar()
        {
            return styleChar;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Scalar style: '").append(styleChar).append("'").toString();
        }

        public static ScalarStyle createStyle(Character style)
        {
            if(style == null)
                return PLAIN;
            switch(style.charValue())
            {
            case 34: // '"'
                return DOUBLE_QUOTED;

            case 39: // '\''
                return SINGLE_QUOTED;

            case 124: // '|'
                return LITERAL;

            case 62: // '>'
                return FOLDED;
            }
            throw new YAMLException((new StringBuilder()).append("Unknown scalar style character: ").append(style).toString());
        }

        public static final ScalarStyle DOUBLE_QUOTED;
        public static final ScalarStyle SINGLE_QUOTED;
        public static final ScalarStyle LITERAL;
        public static final ScalarStyle FOLDED;
        public static final ScalarStyle PLAIN;
        private final Character styleChar;
        private static final ScalarStyle $VALUES[];

        static 
        {
            DOUBLE_QUOTED = new ScalarStyle("DOUBLE_QUOTED", 0, Character.valueOf('"'));
            SINGLE_QUOTED = new ScalarStyle("SINGLE_QUOTED", 1, Character.valueOf('\''));
            LITERAL = new ScalarStyle("LITERAL", 2, Character.valueOf('|'));
            FOLDED = new ScalarStyle("FOLDED", 3, Character.valueOf('>'));
            PLAIN = new ScalarStyle("PLAIN", 4, null);
            $VALUES = (new ScalarStyle[] {
                DOUBLE_QUOTED, SINGLE_QUOTED, LITERAL, FOLDED, PLAIN
            });
        }

        private ScalarStyle(String s, int i, Character style)
        {
            super(s, i);
            styleChar = style;
        }
    }


    public DumperOptions()
    {
        defaultStyle = ScalarStyle.PLAIN;
        defaultFlowStyle = FlowStyle.AUTO;
        canonical = false;
        allowUnicode = true;
        allowReadOnlyProperties = false;
        indent = 2;
        indicatorIndent = 0;
        indentWithIndicator = false;
        bestWidth = 80;
        splitLines = true;
        lineBreak = LineBreak.UNIX;
        explicitStart = false;
        explicitEnd = false;
        timeZone = null;
        maxSimpleKeyLength = 128;
        processComments = false;
        nonPrintableStyle = NonPrintableStyle.BINARY;
        version = null;
        tags = null;
        prettyFlow = Boolean.valueOf(false);
        anchorGenerator = new NumberAnchorGenerator(0);
    }

    public boolean isAllowUnicode()
    {
        return allowUnicode;
    }

    public void setAllowUnicode(boolean allowUnicode)
    {
        this.allowUnicode = allowUnicode;
    }

    public ScalarStyle getDefaultScalarStyle()
    {
        return defaultStyle;
    }

    public void setDefaultScalarStyle(ScalarStyle defaultStyle)
    {
        if(defaultStyle == null)
        {
            throw new NullPointerException("Use ScalarStyle enum.");
        } else
        {
            this.defaultStyle = defaultStyle;
            return;
        }
    }

    public void setIndent(int indent)
    {
        if(indent < 1)
            throw new YAMLException("Indent must be at least 1");
        if(indent > 10)
        {
            throw new YAMLException("Indent must be at most 10");
        } else
        {
            this.indent = indent;
            return;
        }
    }

    public int getIndent()
    {
        return indent;
    }

    public void setIndicatorIndent(int indicatorIndent)
    {
        if(indicatorIndent < 0)
            throw new YAMLException("Indicator indent must be non-negative.");
        if(indicatorIndent > 9)
        {
            throw new YAMLException("Indicator indent must be at most Emitter.MAX_INDENT-1: 9");
        } else
        {
            this.indicatorIndent = indicatorIndent;
            return;
        }
    }

    public int getIndicatorIndent()
    {
        return indicatorIndent;
    }

    public boolean getIndentWithIndicator()
    {
        return indentWithIndicator;
    }

    public void setIndentWithIndicator(boolean indentWithIndicator)
    {
        this.indentWithIndicator = indentWithIndicator;
    }

    public void setVersion(Version version)
    {
        this.version = version;
    }

    public Version getVersion()
    {
        return version;
    }

    public void setCanonical(boolean canonical)
    {
        this.canonical = canonical;
    }

    public boolean isCanonical()
    {
        return canonical;
    }

    public void setPrettyFlow(boolean prettyFlow)
    {
        this.prettyFlow = Boolean.valueOf(prettyFlow);
    }

    public boolean isPrettyFlow()
    {
        return prettyFlow.booleanValue();
    }

    public void setWidth(int bestWidth)
    {
        this.bestWidth = bestWidth;
    }

    public int getWidth()
    {
        return bestWidth;
    }

    public void setSplitLines(boolean splitLines)
    {
        this.splitLines = splitLines;
    }

    public boolean getSplitLines()
    {
        return splitLines;
    }

    public LineBreak getLineBreak()
    {
        return lineBreak;
    }

    public void setDefaultFlowStyle(FlowStyle defaultFlowStyle)
    {
        if(defaultFlowStyle == null)
        {
            throw new NullPointerException("Use FlowStyle enum.");
        } else
        {
            this.defaultFlowStyle = defaultFlowStyle;
            return;
        }
    }

    public FlowStyle getDefaultFlowStyle()
    {
        return defaultFlowStyle;
    }

    public void setLineBreak(LineBreak lineBreak)
    {
        if(lineBreak == null)
        {
            throw new NullPointerException("Specify line break.");
        } else
        {
            this.lineBreak = lineBreak;
            return;
        }
    }

    public boolean isExplicitStart()
    {
        return explicitStart;
    }

    public void setExplicitStart(boolean explicitStart)
    {
        this.explicitStart = explicitStart;
    }

    public boolean isExplicitEnd()
    {
        return explicitEnd;
    }

    public void setExplicitEnd(boolean explicitEnd)
    {
        this.explicitEnd = explicitEnd;
    }

    public Map getTags()
    {
        return tags;
    }

    public void setTags(Map tags)
    {
        this.tags = tags;
    }

    public boolean isAllowReadOnlyProperties()
    {
        return allowReadOnlyProperties;
    }

    public void setAllowReadOnlyProperties(boolean allowReadOnlyProperties)
    {
        this.allowReadOnlyProperties = allowReadOnlyProperties;
    }

    public TimeZone getTimeZone()
    {
        return timeZone;
    }

    public void setTimeZone(TimeZone timeZone)
    {
        this.timeZone = timeZone;
    }

    public AnchorGenerator getAnchorGenerator()
    {
        return anchorGenerator;
    }

    public void setAnchorGenerator(AnchorGenerator anchorGenerator)
    {
        this.anchorGenerator = anchorGenerator;
    }

    public int getMaxSimpleKeyLength()
    {
        return maxSimpleKeyLength;
    }

    public void setMaxSimpleKeyLength(int maxSimpleKeyLength)
    {
        if(maxSimpleKeyLength > 1024)
        {
            throw new YAMLException("The simple key must not span more than 1024 stream characters. See https://yaml.org/spec/1.1/#id934537");
        } else
        {
            this.maxSimpleKeyLength = maxSimpleKeyLength;
            return;
        }
    }

    public void setProcessComments(boolean processComments)
    {
        this.processComments = processComments;
    }

    public boolean isProcessComments()
    {
        return processComments;
    }

    public NonPrintableStyle getNonPrintableStyle()
    {
        return nonPrintableStyle;
    }

    public void setNonPrintableStyle(NonPrintableStyle style)
    {
        nonPrintableStyle = style;
    }

    private ScalarStyle defaultStyle;
    private FlowStyle defaultFlowStyle;
    private boolean canonical;
    private boolean allowUnicode;
    private boolean allowReadOnlyProperties;
    private int indent;
    private int indicatorIndent;
    private boolean indentWithIndicator;
    private int bestWidth;
    private boolean splitLines;
    private LineBreak lineBreak;
    private boolean explicitStart;
    private boolean explicitEnd;
    private TimeZone timeZone;
    private int maxSimpleKeyLength;
    private boolean processComments;
    private NonPrintableStyle nonPrintableStyle;
    private Version version;
    private Map tags;
    private Boolean prettyFlow;
    private AnchorGenerator anchorGenerator;
}
