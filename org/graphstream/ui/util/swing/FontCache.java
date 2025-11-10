// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FontCache.scala

package org.graphstream.ui.util.swing;

import java.awt.Font;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import scala.*;
import scala.collection.mutable.HashMap;
import scala.collection.mutable.Map;

// Referenced classes of package org.graphstream.ui.util.swing:
//            FontCache$

public final class FontCache
{
    public static class FontSlot
    {

        public String name()
        {
            return name;
        }

        public HashMap normal()
        {
            return normal;
        }

        public void normal_$eq(HashMap x$1)
        {
            normal = x$1;
        }

        public HashMap bold()
        {
            return bold;
        }

        public void bold_$eq(HashMap x$1)
        {
            bold = x$1;
        }

        public HashMap italic()
        {
            return italic;
        }

        public void italic_$eq(HashMap x$1)
        {
            italic = x$1;
        }

        public HashMap boldItalic()
        {
            return boldItalic;
        }

        public void boldItalic_$eq(HashMap x$1)
        {
            boldItalic = x$1;
        }

        public Map mapFromStyle(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style)
        {
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle = style;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle1;
            textstyle1 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD != null)
                break MISSING_BLOCK_LABEL_19;
            JVM INSTR pop ;
            if(textstyle1 != null)
                break MISSING_BLOCK_LABEL_53;
            break MISSING_BLOCK_LABEL_26;
            textstyle1;
            equals();
            JVM INSTR ifeq 53;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_26;
_L2:
            break MISSING_BLOCK_LABEL_53;
            HashMap hashmap;
            if(bold() == null)
                bold_$eq(new HashMap());
            hashmap = bold();
            break MISSING_BLOCK_LABEL_239;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle2;
            textstyle2 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC != null)
                break MISSING_BLOCK_LABEL_72;
            JVM INSTR pop ;
            if(textstyle2 != null)
                break MISSING_BLOCK_LABEL_107;
            break MISSING_BLOCK_LABEL_80;
            textstyle2;
            equals();
            JVM INSTR ifeq 107;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_80;
_L4:
            break MISSING_BLOCK_LABEL_107;
            if(italic() == null)
                italic_$eq(new HashMap());
            hashmap = italic();
            break MISSING_BLOCK_LABEL_239;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle3;
            textstyle3 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC != null)
                break MISSING_BLOCK_LABEL_126;
            JVM INSTR pop ;
            if(textstyle3 != null)
                break MISSING_BLOCK_LABEL_161;
            break MISSING_BLOCK_LABEL_134;
            textstyle3;
            equals();
            JVM INSTR ifeq 161;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_134;
_L6:
            break MISSING_BLOCK_LABEL_161;
            if(boldItalic() == null)
                boldItalic_$eq(new HashMap());
            hashmap = boldItalic();
            break MISSING_BLOCK_LABEL_239;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle4;
            textstyle4 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL != null)
                break MISSING_BLOCK_LABEL_180;
            JVM INSTR pop ;
            if(textstyle4 != null)
                break MISSING_BLOCK_LABEL_215;
            break MISSING_BLOCK_LABEL_188;
            textstyle4;
            equals();
            JVM INSTR ifeq 215;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_188;
_L8:
            break MISSING_BLOCK_LABEL_215;
            if(normal() == null)
                normal_$eq(new HashMap());
            hashmap = normal();
            break MISSING_BLOCK_LABEL_239;
            if(normal() == null)
                normal_$eq(new HashMap());
            hashmap = normal();
            return hashmap;
        }

        public int toJavaStyle(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style)
        {
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle = style;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle1;
            textstyle1 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD != null)
                break MISSING_BLOCK_LABEL_19;
            JVM INSTR pop ;
            if(textstyle1 != null)
                break MISSING_BLOCK_LABEL_32;
            break MISSING_BLOCK_LABEL_26;
            textstyle1;
            equals();
            JVM INSTR ifeq 32;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_26;
_L2:
            break MISSING_BLOCK_LABEL_32;
            byte byte0;
            byte0 = 1;
            break MISSING_BLOCK_LABEL_134;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle2;
            textstyle2 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC != null)
                break MISSING_BLOCK_LABEL_51;
            JVM INSTR pop ;
            if(textstyle2 != null)
                break MISSING_BLOCK_LABEL_65;
            break MISSING_BLOCK_LABEL_59;
            textstyle2;
            equals();
            JVM INSTR ifeq 65;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_59;
_L4:
            break MISSING_BLOCK_LABEL_65;
            byte0 = 2;
            break MISSING_BLOCK_LABEL_134;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle3;
            textstyle3 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC != null)
                break MISSING_BLOCK_LABEL_84;
            JVM INSTR pop ;
            if(textstyle3 != null)
                break MISSING_BLOCK_LABEL_98;
            break MISSING_BLOCK_LABEL_92;
            textstyle3;
            equals();
            JVM INSTR ifeq 98;
               goto _L5 _L6
_L5:
            break MISSING_BLOCK_LABEL_92;
_L6:
            break MISSING_BLOCK_LABEL_98;
            byte0 = 3;
            break MISSING_BLOCK_LABEL_134;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL;
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle4;
            textstyle4 = textstyle;
            if(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL != null)
                break MISSING_BLOCK_LABEL_117;
            JVM INSTR pop ;
            if(textstyle4 != null)
                break MISSING_BLOCK_LABEL_131;
            break MISSING_BLOCK_LABEL_125;
            textstyle4;
            equals();
            JVM INSTR ifeq 131;
               goto _L7 _L8
_L7:
            break MISSING_BLOCK_LABEL_125;
_L8:
            break MISSING_BLOCK_LABEL_131;
            byte0 = 0;
            break MISSING_BLOCK_LABEL_134;
            byte0 = 0;
            return byte0;
        }

        public Font insert(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
        {
            return insert(mapFromStyle(style), toJavaStyle(style), size);
        }

        public Font insert(Map map, int style, int size)
        {
            Option option = map.get(Predef$.MODULE$.int2Integer(size));
            None$.MODULE$;
            Option option1;
            option1 = option;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_35;
            JVM INSTR pop ;
            if(option1 != null)
                break MISSING_BLOCK_LABEL_81;
            break MISSING_BLOCK_LABEL_43;
            option1;
            equals();
            JVM INSTR ifeq 81;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_43;
_L2:
            break MISSING_BLOCK_LABEL_81;
            Font font1;
            Font font = new Font(name(), style, size);
            map.put(Predef$.MODULE$.int2Integer(size), font);
            font1 = font;
            break MISSING_BLOCK_LABEL_106;
            if(!(option instanceof Some))
                break MISSING_BLOCK_LABEL_109;
            Some some = (Some)option;
            font1 = (Font)some.get();
            return font1;
            throw new MatchError(option);
        }

        public Font getFont(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
        {
            Map map;
            Option option;
            map = mapFromStyle(style);
            option = map.get(Predef$.MODULE$.int2Integer(size));
            None$.MODULE$;
            Option option1;
            option1 = option;
            if(None$.MODULE$ != null)
                break MISSING_BLOCK_LABEL_41;
            JVM INSTR pop ;
            if(option1 != null)
                break MISSING_BLOCK_LABEL_65;
            break MISSING_BLOCK_LABEL_49;
            option1;
            equals();
            JVM INSTR ifeq 65;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_49;
_L2:
            break MISSING_BLOCK_LABEL_65;
            Font font;
            font = insert(map, toJavaStyle(style), size);
            break MISSING_BLOCK_LABEL_90;
            if(!(option instanceof Some))
                break MISSING_BLOCK_LABEL_93;
            Some some = (Some)option;
            font = (Font)some.get();
            return font;
            throw new MatchError(option);
        }

        private final String name;
        private HashMap normal;
        private HashMap bold;
        private HashMap italic;
        private HashMap boldItalic;

        public FontSlot(String name, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle style, int size)
        {
            this.name = name;
            super();
            Object _tmp = null;
            normal = null;
            Object _tmp1 = null;
            bold = null;
            Object _tmp2 = null;
            italic = null;
            Object _tmp3 = null;
            boldItalic = null;
            insert(style, size);
        }
    }


    public static Font getFont(String s, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle, int i)
    {
        return FontCache$.MODULE$.getFont(s, textstyle, i);
    }

    public static Font getDefaultFont(org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textstyle, int i)
    {
        return FontCache$.MODULE$.getDefaultFont(textstyle, i);
    }

    public static Font defaultFont()
    {
        return FontCache$.MODULE$.defaultFont();
    }
}
