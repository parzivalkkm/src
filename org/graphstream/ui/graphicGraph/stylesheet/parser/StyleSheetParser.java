// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StyleSheetParser.java

package org.graphstream.ui.graphicGraph.stylesheet.parser;

import java.awt.Color;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.graphstream.ui.graphicGraph.stylesheet.Colors;
import org.graphstream.ui.graphicGraph.stylesheet.Rule;
import org.graphstream.ui.graphicGraph.stylesheet.Selector;
import org.graphstream.ui.graphicGraph.stylesheet.Style;
import org.graphstream.ui.graphicGraph.stylesheet.StyleConstants;
import org.graphstream.ui.graphicGraph.stylesheet.StyleSheet;
import org.graphstream.ui.graphicGraph.stylesheet.Value;
import org.graphstream.ui.graphicGraph.stylesheet.Values;
import org.graphstream.util.parser.ParseException;
import org.graphstream.util.parser.SimpleCharStream;
import org.graphstream.util.parser.Token;

// Referenced classes of package org.graphstream.ui.graphicGraph.stylesheet.parser:
//            StyleSheetParserTokenManager, StyleSheetParserConstants

public class StyleSheetParser
    implements StyleSheetParserConstants
{
    public static class Number
    {

        public float value;
        public org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units;

        public Number(float value, org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units)
        {
            this.units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
            this.value = value;
            this.units = units;
        }
    }


    public StyleSheetParser(StyleSheet stylesheet, InputStream stream)
    {
        this(stream);
        this.stylesheet = stylesheet;
    }

    public StyleSheetParser(StyleSheet stylesheet, Reader stream)
    {
        this(stream);
        this.stylesheet = stylesheet;
    }

    public void close()
        throws IOException
    {
        jj_input_stream.close();
    }

    public final void start()
        throws ParseException
    {
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[0] = jj_gen;
                break label0;

            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 143: 
                switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
                {
                case 24: // '\030'
                case 25: // '\031'
                case 26: // '\032'
                case 27: // '\033'
                    Rule r = rule();
                    stylesheet.addRule(r);
                    break;

                case 143: 
                    jj_consume_token(143);
                    break;

                default:
                    jj_la1[1] = jj_gen;
                    jj_consume_token(-1);
                    throw new ParseException();
                }
                break;
            }
        while(true);
        jj_consume_token(0);
    }

    public final Rule rule()
        throws ParseException
    {
        Selector select = select();
        Rule rule = new Rule(select);
        Style style = new Style();
        rule.setStyle(style);
        jj_consume_token(10);
        styles(style);
        jj_consume_token(11);
        return rule;
    }

    public final void styles(Style style)
        throws ParseException
    {
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 66: // 'B'
            case 67: // 'C'
            case 68: // 'D'
            case 69: // 'E'
            case 70: // 'F'
            case 71: // 'G'
            case 72: // 'H'
            case 73: // 'I'
            case 74: // 'J'
            case 75: // 'K'
            case 76: // 'L'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 83: // 'S'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            case 90: // 'Z'
            case 91: // '['
            case 92: // '\\'
            case 93: // ']'
            case 94: // '^'
            case 95: // '_'
            case 96: // '`'
            case 97: // 'a'
            case 98: // 'b'
            case 99: // 'c'
            case 100: // 'd'
            case 101: // 'e'
            case 102: // 'f'
            case 103: // 'g'
            case 104: // 'h'
            case 105: // 'i'
            case 106: // 'j'
            case 107: // 'k'
            case 108: // 'l'
            case 109: // 'm'
            case 110: // 'n'
            case 111: // 'o'
            case 112: // 'p'
            case 113: // 'q'
            case 114: // 'r'
            case 115: // 's'
            case 116: // 't'
            case 117: // 'u'
            case 118: // 'v'
            case 119: // 'w'
            case 120: // 'x'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 124: // '|'
            case 125: // '}'
            case 126: // '~'
            case 127: // '\177'
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 132: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 137: 
            case 138: 
            case 139: 
            case 140: 
            case 141: 
            case 142: 
            default:
                jj_la1[2] = jj_gen;
                break label0;

            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
            case 59: // ';'
            case 60: // '<'
            case 61: // '='
            case 62: // '>'
            case 63: // '?'
            case 64: // '@'
            case 65: // 'A'
            case 143: 
                style(style);
                break;
            }
        while(true);
    }

    public final void stylesStart(Style style)
        throws ParseException
    {
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 66: // 'B'
            case 67: // 'C'
            case 68: // 'D'
            case 69: // 'E'
            case 70: // 'F'
            case 71: // 'G'
            case 72: // 'H'
            case 73: // 'I'
            case 74: // 'J'
            case 75: // 'K'
            case 76: // 'L'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 83: // 'S'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            case 90: // 'Z'
            case 91: // '['
            case 92: // '\\'
            case 93: // ']'
            case 94: // '^'
            case 95: // '_'
            case 96: // '`'
            case 97: // 'a'
            case 98: // 'b'
            case 99: // 'c'
            case 100: // 'd'
            case 101: // 'e'
            case 102: // 'f'
            case 103: // 'g'
            case 104: // 'h'
            case 105: // 'i'
            case 106: // 'j'
            case 107: // 'k'
            case 108: // 'l'
            case 109: // 'm'
            case 110: // 'n'
            case 111: // 'o'
            case 112: // 'p'
            case 113: // 'q'
            case 114: // 'r'
            case 115: // 's'
            case 116: // 't'
            case 117: // 'u'
            case 118: // 'v'
            case 119: // 'w'
            case 120: // 'x'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 124: // '|'
            case 125: // '}'
            case 126: // '~'
            case 127: // '\177'
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 132: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 137: 
            case 138: 
            case 139: 
            case 140: 
            case 141: 
            case 142: 
            default:
                jj_la1[3] = jj_gen;
                break label0;

            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
            case 59: // ';'
            case 60: // '<'
            case 61: // '='
            case 62: // '>'
            case 63: // '?'
            case 64: // '@'
            case 65: // 'A'
            case 143: 
                style(style);
                break;
            }
        while(true);
        jj_consume_token(0);
    }

    public final Selector select()
        throws ParseException
    {
        Selector select;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 24: // '\030'
            jj_consume_token(24);
            select = new Selector(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.GRAPH);
            break;

        case 26: // '\032'
            jj_consume_token(26);
            select = new Selector(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.NODE);
            break;

        case 25: // '\031'
            jj_consume_token(25);
            select = new Selector(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.EDGE);
            break;

        case 27: // '\033'
            jj_consume_token(27);
            select = new Selector(org.graphstream.ui.graphicGraph.stylesheet.Selector.Type.SPRITE);
            break;

        default:
            jj_la1[4] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 9: // '\t'
        case 14: // '\016'
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 14: // '\016'
                jj_consume_token(14);
                switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
                {
                case 142: 
                {
                    Token t = jj_consume_token(142);
                    select.setId(t.image);
                    break;
                }

                case 22: // '\026'
                {
                    Token t = jj_consume_token(22);
                    select.setId(t.image.substring(1, t.image.length() - 1));
                    break;
                }

                case 21: // '\025'
                {
                    Token t = jj_consume_token(21);
                    select.setId(t.image.toString());
                    break;
                }

                default:
                {
                    jj_la1[5] = jj_gen;
                    jj_consume_token(-1);
                    throw new ParseException();
                }
                }
                break;

            case 9: // '\t'
                jj_consume_token(9);
                switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
                {
                case 142: 
                {
                    Token t = jj_consume_token(142);
                    select.setClass(t.image);
                    break;
                }

                case 140: 
                {
                    Token t = jj_consume_token(140);
                    select.setClass("clicked");
                    break;
                }

                case 141: 
                {
                    Token t = jj_consume_token(141);
                    select.setClass("selected");
                    break;
                }

                case 22: // '\026'
                {
                    Token t = jj_consume_token(22);
                    select.setClass(t.image.substring(1, t.image.length() - 1));
                    break;
                }

                default:
                {
                    jj_la1[6] = jj_gen;
                    jj_consume_token(-1);
                    throw new ParseException();
                }
                }
                break;

            default:
                jj_la1[7] = jj_gen;
                jj_consume_token(-1);
                throw new ParseException();
            }
            break;

        default:
            jj_la1[8] = jj_gen;
            break;
        }
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 15: // '\017'
            jj_consume_token(15);
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            case 140: 
            {
                jj_consume_token(140);
                select.setPseudoClass("clicked");
                break;
            }

            case 141: 
            {
                jj_consume_token(141);
                select.setPseudoClass("selected");
                break;
            }

            case 22: // '\026'
            {
                Token t = jj_consume_token(22);
                select.setPseudoClass(t.image.substring(1, t.image.length() - 1));
                break;
            }

            case 142: 
            {
                Token t = jj_consume_token(142);
                select.setPseudoClass(t.image);
                break;
            }

            default:
            {
                jj_la1[9] = jj_gen;
                jj_consume_token(-1);
                throw new ParseException();
            }
            }
            break;

        default:
            jj_la1[10] = jj_gen;
            break;
        }
        return select;
    }

    public final void style(Style style)
        throws ParseException
    {
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 143: 
        {
            jj_consume_token(143);
            break;
        }

        case 52: // '4'
        {
            jj_consume_token(52);
            jj_consume_token(15);
            Value value = value();
            jj_consume_token(16);
            style.setValue("z-index", new Integer((int)value.value));
            break;
        }

        case 28: // '\034'
        {
            jj_consume_token(28);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillMode = fillMode();
            jj_consume_token(16);
            style.setValue("fill-mode", fillMode);
            break;
        }

        case 29: // '\035'
        {
            jj_consume_token(29);
            jj_consume_token(15);
            Colors colors = colors();
            jj_consume_token(16);
            style.setValue("fill-color", colors);
            break;
        }

        case 30: // '\036'
        {
            jj_consume_token(30);
            jj_consume_token(15);
            String url = url();
            jj_consume_token(16);
            style.setValue("fill-image", url);
            break;
        }

        case 31: // '\037'
        {
            jj_consume_token(31);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokeMode = strokeMode();
            jj_consume_token(16);
            style.setValue("stroke-mode", strokeMode);
            break;
        }

        case 32: // ' '
        {
            jj_consume_token(32);
            jj_consume_token(15);
            Colors colors = colors();
            jj_consume_token(16);
            style.setValue("stroke-color", colors);
            break;
        }

        case 33: // '!'
        {
            jj_consume_token(33);
            jj_consume_token(15);
            Value value = value();
            jj_consume_token(16);
            style.setValue("stroke-width", value);
            break;
        }

        case 34: // '"'
        {
            jj_consume_token(34);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowMode = shadowMode();
            jj_consume_token(16);
            style.setValue("shadow-mode", shadowMode);
            break;
        }

        case 35: // '#'
        {
            jj_consume_token(35);
            jj_consume_token(15);
            Colors colors = colors();
            jj_consume_token(16);
            style.setValue("shadow-color", colors);
            break;
        }

        case 36: // '$'
        {
            jj_consume_token(36);
            jj_consume_token(15);
            Value value = value();
            jj_consume_token(16);
            style.setValue("shadow-width", value);
            break;
        }

        case 37: // '%'
        {
            jj_consume_token(37);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("shadow-offset", values);
            break;
        }

        case 51: // '3'
        {
            jj_consume_token(51);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("padding", values);
            break;
        }

        case 38: // '&'
        {
            jj_consume_token(38);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode textMode = textMode();
            jj_consume_token(16);
            style.setValue("text-mode", textMode);
            break;
        }

        case 43: // '+'
        {
            jj_consume_token(43);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textVisMode = textVisMode();
            jj_consume_token(16);
            style.setValue("text-visibility-mode", textVisMode);
            break;
        }

        case 44: // ','
        {
            jj_consume_token(44);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("text-visibility", values);
            break;
        }

        case 45: // '-'
        {
            jj_consume_token(45);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode textBgMode = textBgMode();
            jj_consume_token(16);
            style.setValue("text-background-mode", textBgMode);
            break;
        }

        case 39: // '\''
        {
            jj_consume_token(39);
            jj_consume_token(15);
            Colors colors = colors();
            jj_consume_token(16);
            style.setValue("text-color", colors);
            break;
        }

        case 46: // '.'
        {
            jj_consume_token(46);
            jj_consume_token(15);
            Colors colors = colors();
            jj_consume_token(16);
            style.setValue("text-background-color", colors);
            break;
        }

        case 40: // '('
        {
            jj_consume_token(40);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textStyle = textStyle();
            jj_consume_token(16);
            style.setValue("text-style", textStyle);
            break;
        }

        case 41: // ')'
        {
            jj_consume_token(41);
            jj_consume_token(15);
            String url = font();
            jj_consume_token(16);
            style.setValue("text-font", url);
            break;
        }

        case 42: // '*'
        {
            jj_consume_token(42);
            jj_consume_token(15);
            Value value = value();
            jj_consume_token(16);
            style.setValue("text-size", value);
            break;
        }

        case 59: // ';'
        {
            jj_consume_token(59);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textAlignment = textAlign();
            jj_consume_token(16);
            style.setValue("text-alignment", textAlignment);
            break;
        }

        case 47: // '/'
        {
            jj_consume_token(47);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("text-offset", values);
            break;
        }

        case 48: // '0'
        {
            jj_consume_token(48);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("text-padding", values);
            break;
        }

        case 49: // '1'
        {
            jj_consume_token(49);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconMode = iconMode();
            jj_consume_token(16);
            style.setValue("icon-mode", iconMode);
            break;
        }

        case 50: // '2'
        {
            jj_consume_token(50);
            jj_consume_token(15);
            String url = icon();
            jj_consume_token(16);
            style.setValue("icon", url);
            break;
        }

        case 60: // '<'
        {
            jj_consume_token(60);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents component = jcomponent();
            jj_consume_token(16);
            style.setValue("jcomponent", component);
            break;
        }

        case 53: // '5'
        {
            jj_consume_token(53);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visMode = visMode();
            jj_consume_token(16);
            style.setValue("visibility-mode", visMode);
            break;
        }

        case 54: // '6'
        {
            jj_consume_token(54);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("visibility", values);
            break;
        }

        case 57: // '9'
        {
            jj_consume_token(57);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode sizeMode = sizeMode();
            jj_consume_token(16);
            style.setValue("size-mode", sizeMode);
            break;
        }

        case 56: // '8'
        {
            jj_consume_token(56);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("size", values);
            break;
        }

        case 58: // ':'
        {
            jj_consume_token(58);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("shape-points", values);
            break;
        }

        case 55: // '7'
        {
            jj_consume_token(55);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape = shape();
            jj_consume_token(16);
            style.setValue("shape", shape);
            break;
        }

        case 64: // '@'
        {
            jj_consume_token(64);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteOrient = spriteOrient();
            jj_consume_token(16);
            style.setValue("sprite-orientation", spriteOrient);
            break;
        }

        case 63: // '?'
        {
            jj_consume_token(63);
            jj_consume_token(15);
            org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowShape = arrowShape();
            jj_consume_token(16);
            style.setValue("arrow-shape", arrowShape);
            break;
        }

        case 61: // '='
        {
            jj_consume_token(61);
            jj_consume_token(15);
            String url = url();
            jj_consume_token(16);
            style.setValue("arrow-image", url);
            break;
        }

        case 62: // '>'
        {
            jj_consume_token(62);
            jj_consume_token(15);
            Values values = values();
            jj_consume_token(16);
            style.setValue("arrow-size", values);
            break;
        }

        case 65: // 'A'
        {
            jj_consume_token(65);
            jj_consume_token(15);
            Colors colors = colors();
            jj_consume_token(16);
            style.setValue("canvas-color", colors);
            break;
        }

        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 99: // 'c'
        case 100: // 'd'
        case 101: // 'e'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 110: // 'n'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        case 115: // 's'
        case 116: // 't'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        case 120: // 'x'
        case 121: // 'y'
        case 122: // 'z'
        case 123: // '{'
        case 124: // '|'
        case 125: // '}'
        case 126: // '~'
        case 127: // '\177'
        case 128: 
        case 129: 
        case 130: 
        case 131: 
        case 132: 
        case 133: 
        case 134: 
        case 135: 
        case 136: 
        case 137: 
        case 138: 
        case 139: 
        case 140: 
        case 141: 
        case 142: 
        default:
        {
            jj_la1[11] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        }
    }

    public final Value value()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
        Value value = null;
        Token t = jj_consume_token(21);
        String nb = t.image.toLowerCase();
        if(nb.endsWith("px"))
        {
            units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PX;
            nb = nb.substring(0, nb.length() - 2);
        } else
        if(nb.endsWith("gu"))
        {
            units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.GU;
            nb = nb.substring(0, nb.length() - 2);
        } else
        if(nb.endsWith("%"))
        {
            units = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Units.PERCENTS;
            nb = nb.substring(0, nb.length() - 1);
        }
        try
        {
            value = new Value(units, Float.parseFloat(nb));
        }
        catch(NumberFormatException e)
        {
            generateParseException();
        }
        return value;
    }

    public final Values values()
        throws ParseException
    {
        Value value = value();
        Values values = new Values(value.units, new double[] {
            value.value
        });
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[12] = jj_gen;
                break label0;

            case 17: // '\021'
                jj_consume_token(17);
                value = value();
                values.addValues(new double[] {
                    value.value
                });
                break;
            }
        while(true);
        return values;
    }

    public final String url()
        throws ParseException
    {
        jj_consume_token(23);
        jj_consume_token(12);
        Token t = jj_consume_token(22);
        jj_consume_token(13);
        return t.image.substring(1, t.image.length() - 1);
    }

    public final String icon()
        throws ParseException
    {
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 69: // 'E'
            jj_consume_token(69);
            return "dynamic";

        case 23: // '\027'
            String s = url();
            return s;
        }
        jj_la1[13] = jj_gen;
        jj_consume_token(-1);
        throw new ParseException();
    }

    public final String font()
        throws ParseException
    {
        String s;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 142: 
        {
            Token t = jj_consume_token(142);
            s = t.image;
            break;
        }

        case 22: // '\026'
        {
            Token t = jj_consume_token(22);
            s = t.image.substring(1, t.image.length() - 1);
            break;
        }

        default:
        {
            jj_la1[14] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        }
        return s;
    }

    public final Color color()
        throws ParseException
    {
        String s;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 19: // '\023'
        {
            jj_consume_token(19);
            jj_consume_token(12);
            Token r = jj_consume_token(21);
            jj_consume_token(17);
            Token g = jj_consume_token(21);
            jj_consume_token(17);
            Token b = jj_consume_token(21);
            jj_consume_token(13);
            s = String.format("rgb(%s,%s,%s)", new Object[] {
                r.image, g.image, b.image
            });
            break;
        }

        case 18: // '\022'
        {
            jj_consume_token(18);
            jj_consume_token(12);
            Token r = jj_consume_token(21);
            jj_consume_token(17);
            Token g = jj_consume_token(21);
            jj_consume_token(17);
            Token b = jj_consume_token(21);
            jj_consume_token(17);
            Token a = jj_consume_token(21);
            jj_consume_token(13);
            s = String.format("rgba(%s,%s,%s,%s)", new Object[] {
                r.image, g.image, b.image, a.image
            });
            break;
        }

        case 20: // '\024'
        {
            Token t = jj_consume_token(20);
            s = t.image;
            break;
        }

        case 142: 
        {
            Token t = jj_consume_token(142);
            s = t.image;
            break;
        }

        case 22: // '\026'
        {
            Token t = jj_consume_token(22);
            s = t.image.substring(1, t.image.length() - 1);
            break;
        }

        default:
        {
            jj_la1[15] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        }
        Color color = Style.convertColor(s);
        if(color == null)
            color = Color.BLACK;
        return color;
    }

    public final Colors colors()
        throws ParseException
    {
        Colors colors = new Colors();
        Color color = color();
        colors.add(color);
label0:
        do
            switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
            {
            default:
                jj_la1[16] = jj_gen;
                break label0;

            case 17: // '\021'
                jj_consume_token(17);
                color = color();
                colors.add(color);
                break;
            }
        while(true);
        return colors;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode fillMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.NONE;
            break;

        case 66: // 'B'
            jj_consume_token(66);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.PLAIN;
            break;

        case 67: // 'C'
            jj_consume_token(67);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.DYN_PLAIN;
            break;

        case 76: // 'L'
            jj_consume_token(76);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_RADIAL;
            break;

        case 77: // 'M'
            jj_consume_token(77);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_VERTICAL;
            break;

        case 75: // 'K'
            jj_consume_token(75);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_HORIZONTAL;
            break;

        case 73: // 'I'
            jj_consume_token(73);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL1;
            break;

        case 74: // 'J'
            jj_consume_token(74);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.GRADIENT_DIAGONAL2;
            break;

        case 79: // 'O'
            jj_consume_token(79);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_TILED;
            break;

        case 80: // 'P'
            jj_consume_token(80);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED;
            break;

        case 81: // 'Q'
            jj_consume_token(81);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MAX;
            break;

        case 82: // 'R'
            jj_consume_token(82);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.FillMode.IMAGE_SCALED_RATIO_MIN;
            break;

        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 78: // 'N'
        default:
            jj_la1[17] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode strokeMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.NONE;
            break;

        case 66: // 'B'
            jj_consume_token(66);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.PLAIN;
            break;

        case 70: // 'F'
            jj_consume_token(70);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DASHES;
            break;

        case 71: // 'G'
            jj_consume_token(71);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOTS;
            break;

        case 72: // 'H'
            jj_consume_token(72);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.StrokeMode.DOUBLE;
            break;

        default:
            jj_la1[18] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode shadowMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode s;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.NONE;
            break;

        case 66: // 'B'
            jj_consume_token(66);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.PLAIN;
            break;

        case 76: // 'L'
            jj_consume_token(76);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_RADIAL;
            break;

        case 75: // 'K'
            jj_consume_token(75);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_HORIZONTAL;
            break;

        case 77: // 'M'
            jj_consume_token(77);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_VERTICAL;
            break;

        case 73: // 'I'
            jj_consume_token(73);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_DIAGONAL1;
            break;

        case 74: // 'J'
            jj_consume_token(74);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ShadowMode.GRADIENT_DIAGONAL2;
            break;

        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        default:
            jj_la1[19] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return s;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode textMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 84: // 'T'
            jj_consume_token(84);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode.NORMAL;
            break;

        case 78: // 'N'
            jj_consume_token(78);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode.HIDDEN;
            break;

        case 85: // 'U'
            jj_consume_token(85);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextMode.TRUNCATED;
            break;

        default:
            jj_la1[20] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode textVisMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 84: // 'T'
            jj_consume_token(84);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.NORMAL;
            break;

        case 78: // 'N'
            jj_consume_token(78);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.HIDDEN;
            break;

        case 87: // 'W'
            jj_consume_token(87);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.AT_ZOOM;
            break;

        case 88: // 'X'
            jj_consume_token(88);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.UNDER_ZOOM;
            break;

        case 89: // 'Y'
            jj_consume_token(89);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.OVER_ZOOM;
            break;

        case 86: // 'V'
            jj_consume_token(86);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.ZOOM_RANGE;
            break;

        case 90: // 'Z'
            jj_consume_token(90);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextVisibilityMode.ZOOMS;
            break;

        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 85: // 'U'
        default:
            jj_la1[21] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode textBgMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.NONE;
            break;

        case 66: // 'B'
            jj_consume_token(66);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.PLAIN;
            break;

        case 113: // 'q'
            jj_consume_token(113);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextBackgroundMode.ROUNDEDBOX;
            break;

        default:
            jj_la1[22] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle textStyle()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle t;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 84: // 'T'
            jj_consume_token(84);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.NORMAL;
            break;

        case 92: // '\\'
            jj_consume_token(92);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD;
            break;

        case 94: // '^'
            jj_consume_token(94);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.ITALIC;
            break;

        case 93: // ']'
            jj_consume_token(93);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextStyle.BOLD_ITALIC;
            break;

        default:
            jj_la1[23] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return t;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode sizeMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 84: // 'T'
            jj_consume_token(84);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode.NORMAL;
            break;

        case 91: // '['
            jj_consume_token(91);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode.FIT;
            break;

        case 68: // 'D'
            jj_consume_token(68);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SizeMode.DYN_SIZE;
            break;

        default:
            jj_la1[24] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment textAlign()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment t;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 98: // 'b'
            jj_consume_token(98);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.CENTER;
            break;

        case 99: // 'c'
            jj_consume_token(99);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.LEFT;
            break;

        case 100: // 'd'
            jj_consume_token(100);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.RIGHT;
            break;

        case 96: // '`'
            jj_consume_token(96);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_LEFT;
            break;

        case 97: // 'a'
            jj_consume_token(97);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.AT_RIGHT;
            break;

        case 101: // 'e'
            jj_consume_token(101);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.UNDER;
            break;

        case 102: // 'f'
            jj_consume_token(102);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ABOVE;
            break;

        case 103: // 'g'
            jj_consume_token(103);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.JUSTIFY;
            break;

        case 95: // '_'
            jj_consume_token(95);
            t = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.TextAlignment.ALONG;
            break;

        default:
            jj_la1[25] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return t;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode iconMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode i;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            i = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.NONE;
            break;

        case 96: // '`'
            jj_consume_token(96);
            i = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_LEFT;
            break;

        case 97: // 'a'
            jj_consume_token(97);
            i = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.AT_RIGHT;
            break;

        case 102: // 'f'
            jj_consume_token(102);
            i = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.ABOVE;
            break;

        case 101: // 'e'
            jj_consume_token(101);
            i = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.IconMode.UNDER;
            break;

        default:
            jj_la1[26] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return i;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode visMode()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode m;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 84: // 'T'
            jj_consume_token(84);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.NORMAL;
            break;

        case 78: // 'N'
            jj_consume_token(78);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.HIDDEN;
            break;

        case 87: // 'W'
            jj_consume_token(87);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.AT_ZOOM;
            break;

        case 88: // 'X'
            jj_consume_token(88);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.UNDER_ZOOM;
            break;

        case 89: // 'Y'
            jj_consume_token(89);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.OVER_ZOOM;
            break;

        case 86: // 'V'
            jj_consume_token(86);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.ZOOM_RANGE;
            break;

        case 90: // 'Z'
            jj_consume_token(90);
            m = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.VisibilityMode.ZOOMS;
            break;

        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 85: // 'U'
        default:
            jj_la1[27] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return m;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape shape()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape s;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 104: // 'h'
            jj_consume_token(104);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CIRCLE;
            break;

        case 112: // 'p'
            jj_consume_token(112);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BOX;
            break;

        case 113: // 'q'
            jj_consume_token(113);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ROUNDED_BOX;
            break;

        case 105: // 'i'
            jj_consume_token(105);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TRIANGLE;
            break;

        case 114: // 'r'
            jj_consume_token(114);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CROSS;
            break;

        case 115: // 's'
            jj_consume_token(115);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.DIAMOND;
            break;

        case 116: // 't'
            jj_consume_token(116);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYGON;
            break;

        case 106: // 'j'
            jj_consume_token(106);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FREEPLANE;
            break;

        case 107: // 'k'
            jj_consume_token(107);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_BOX;
            break;

        case 108: // 'l'
            jj_consume_token(108);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_ROUNDED_BOX;
            break;

        case 109: // 'm'
            jj_consume_token(109);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_CIRCLE;
            break;

        case 110: // 'n'
            jj_consume_token(110);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_DIAMOND;
            break;

        case 111: // 'o'
            jj_consume_token(111);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.TEXT_PARAGRAPH;
            break;

        case 60: // '<'
            jj_consume_token(60);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.JCOMPONENT;
            break;

        case 132: 
            jj_consume_token(132);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.PIE_CHART;
            break;

        case 131: 
            jj_consume_token(131);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.FLOW;
            break;

        case 130: 
            jj_consume_token(130);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ARROW;
            break;

        case 120: // 'x'
            jj_consume_token(120);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.LINE;
            break;

        case 123: // '{'
            jj_consume_token(123);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.ANGLE;
            break;

        case 124: // '|'
            jj_consume_token(124);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.CUBIC_CURVE;
            break;

        case 121: // 'y'
            jj_consume_token(121);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYLINE;
            break;

        case 122: // 'z'
            jj_consume_token(122);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.POLYLINE_SCALED;
            break;

        case 125: // '}'
            jj_consume_token(125);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.BLOB;
            break;

        case 126: // '~'
            jj_consume_token(126);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.SQUARELINE;
            break;

        case 127: // '\177'
            jj_consume_token(127);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.LSQUARELINE;
            break;

        case 128: 
            jj_consume_token(128);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.HSQUARELINE;
            break;

        case 129: 
            jj_consume_token(129);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.Shape.VSQUARELINE;
            break;

        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        case 64: // '@'
        case 65: // 'A'
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 83: // 'S'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 90: // 'Z'
        case 91: // '['
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 99: // 'c'
        case 100: // 'd'
        case 101: // 'e'
        case 102: // 'f'
        case 103: // 'g'
        case 117: // 'u'
        case 118: // 'v'
        case 119: // 'w'
        default:
            jj_la1[28] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return s;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape arrowShape()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape s;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.NONE;
            break;

        case 130: 
            jj_consume_token(130);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.ARROW;
            break;

        case 104: // 'h'
            jj_consume_token(104);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.CIRCLE;
            break;

        case 115: // 's'
            jj_consume_token(115);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.DIAMOND;
            break;

        case 133: 
            jj_consume_token(133);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.ArrowShape.IMAGE;
            break;

        default:
            jj_la1[29] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return s;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents jcomponent()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents c;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 117: // 'u'
            jj_consume_token(117);
            c = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.BUTTON;
            break;

        case 118: // 'v'
            jj_consume_token(118);
            c = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.TEXT_FIELD;
            break;

        case 119: // 'w'
            jj_consume_token(119);
            c = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.JComponents.PANEL;
            break;

        default:
            jj_la1[30] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return c;
    }

    public final org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation spriteOrient()
        throws ParseException
    {
        org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation s;
        switch(jj_ntk != -1 ? jj_ntk : jj_ntk())
        {
        case 83: // 'S'
            jj_consume_token(83);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.NONE;
            break;

        case 137: 
            jj_consume_token(137);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.TO;
            break;

        case 135: 
            jj_consume_token(135);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.FROM;
            break;

        case 136: 
            jj_consume_token(136);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.NODE0;
            break;

        case 138: 
            jj_consume_token(138);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.NODE1;
            break;

        case 139: 
            jj_consume_token(139);
            s = org.graphstream.ui.graphicGraph.stylesheet.StyleConstants.SpriteOrientation.PROJECTION;
            break;

        default:
            jj_la1[31] = jj_gen;
            jj_consume_token(-1);
            throw new ParseException();
        }
        return s;
    }

    private static void jj_la1_init_0()
    {
        jj_la1_0 = (new int[] {
            0xf000000, 0xf000000, 0xf0000000, 0xf0000000, 0xf000000, 0x600000, 0x400000, 16896, 16896, 0x400000, 
            32768, 0xf0000000, 0x20000, 0x800000, 0x400000, 0x5c0000, 0x20000, 0, 0, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, 0
        });
    }

    private static void jj_la1_init_1()
    {
        jj_la1_1 = (new int[] {
            0, 0, -1, -1, 0, 0, 0, 0, 0, 0, 
            0, -1, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, 0x10000000, 0, 
            0, 0
        });
    }

    private static void jj_la1_init_2()
    {
        jj_la1_2 = (new int[] {
            0, 0, 3, 3, 0, 0, 0, 0, 0, 0, 
            0, 3, 0, 32, 0, 0, 0, 0xfbe0c, 0x801c4, 0x83e04, 
            0x304000, 0x7d04000, 0x80004, 0x70100000, 0x8100010, 0x80000000, 0x80000, 0x7d04000, 0, 0x80000, 
            0, 0x80000
        });
    }

    private static void jj_la1_init_3()
    {
        jj_la1_3 = (new int[] {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 
            0, 0, 0x20000, 0, 0, 255, 99, 0, 0xff1fff00, 0x80100, 
            0xe00000, 0
        });
    }

    private static void jj_la1_init_4()
    {
        jj_la1_4 = (new int[] {
            32768, 32768, 32768, 32768, 0, 16384, 28672, 0, 0, 28672, 
            0, 32768, 0, 0, 16384, 16384, 0, 0, 0, 0, 
            0, 0, 0, 0, 0, 0, 0, 0, 31, 36, 
            0, 3968
        });
    }

    public StyleSheetParser(InputStream stream)
    {
        this(stream, ((String) (null)));
    }

    public StyleSheetParser(InputStream stream, String encoding)
    {
        jj_la1 = new int[32];
        jj_expentries = new ArrayList();
        jj_kind = -1;
        try
        {
            jj_input_stream = new SimpleCharStream(stream, encoding, 1, 1);
        }
        catch(UnsupportedEncodingException e)
        {
            throw new RuntimeException(e);
        }
        token_source = new StyleSheetParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 32; i++)
            jj_la1[i] = -1;

    }

    public void ReInit(InputStream stream)
    {
        ReInit(stream, null);
    }

    public void ReInit(InputStream stream, String encoding)
    {
        try
        {
            jj_input_stream.ReInit(stream, encoding, 1, 1);
        }
        catch(UnsupportedEncodingException e)
        {
            throw new RuntimeException(e);
        }
        token_source.ReInit(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 32; i++)
            jj_la1[i] = -1;

    }

    public StyleSheetParser(Reader stream)
    {
        jj_la1 = new int[32];
        jj_expentries = new ArrayList();
        jj_kind = -1;
        jj_input_stream = new SimpleCharStream(stream, 1, 1);
        token_source = new StyleSheetParserTokenManager(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 32; i++)
            jj_la1[i] = -1;

    }

    public void ReInit(Reader stream)
    {
        jj_input_stream.ReInit(stream, 1, 1);
        token_source.ReInit(jj_input_stream);
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 32; i++)
            jj_la1[i] = -1;

    }

    public StyleSheetParser(StyleSheetParserTokenManager tm)
    {
        jj_la1 = new int[32];
        jj_expentries = new ArrayList();
        jj_kind = -1;
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 32; i++)
            jj_la1[i] = -1;

    }

    public void ReInit(StyleSheetParserTokenManager tm)
    {
        token_source = tm;
        token = new Token();
        jj_ntk = -1;
        jj_gen = 0;
        for(int i = 0; i < 32; i++)
            jj_la1[i] = -1;

    }

    private Token jj_consume_token(int kind)
        throws ParseException
    {
        Token oldToken;
        if((oldToken = token).next != null)
            token = token.next;
        else
            token = token.next = token_source.getNextToken();
        jj_ntk = -1;
        if(token.kind == kind)
        {
            jj_gen++;
            return token;
        } else
        {
            token = oldToken;
            jj_kind = kind;
            throw generateParseException();
        }
    }

    public final Token getNextToken()
    {
        if(token.next != null)
            token = token.next;
        else
            token = token.next = token_source.getNextToken();
        jj_ntk = -1;
        jj_gen++;
        return token;
    }

    public final Token getToken(int index)
    {
        Token t = token;
        for(int i = 0; i < index; i++)
            if(t.next != null)
                t = t.next;
            else
                t = t.next = token_source.getNextToken();

        return t;
    }

    private int jj_ntk()
    {
        if((jj_nt = token.next) == null)
            return jj_ntk = (token.next = token_source.getNextToken()).kind;
        else
            return jj_ntk = jj_nt.kind;
    }

    public ParseException generateParseException()
    {
        jj_expentries.clear();
        boolean la1tokens[] = new boolean[144];
        if(jj_kind >= 0)
        {
            la1tokens[jj_kind] = true;
            jj_kind = -1;
        }
        for(int i = 0; i < 32; i++)
        {
            if(jj_la1[i] != jj_gen)
                continue;
            for(int j = 0; j < 32; j++)
            {
                if((jj_la1_0[i] & 1 << j) != 0)
                    la1tokens[j] = true;
                if((jj_la1_1[i] & 1 << j) != 0)
                    la1tokens[32 + j] = true;
                if((jj_la1_2[i] & 1 << j) != 0)
                    la1tokens[64 + j] = true;
                if((jj_la1_3[i] & 1 << j) != 0)
                    la1tokens[96 + j] = true;
                if((jj_la1_4[i] & 1 << j) != 0)
                    la1tokens[128 + j] = true;
            }

        }

        for(int i = 0; i < 144; i++)
            if(la1tokens[i])
            {
                jj_expentry = new int[1];
                jj_expentry[0] = i;
                jj_expentries.add(jj_expentry);
            }

        int exptokseq[][] = new int[jj_expentries.size()][];
        for(int i = 0; i < jj_expentries.size(); i++)
            exptokseq[i] = (int[])jj_expentries.get(i);

        return new ParseException(token, exptokseq, tokenImage);
    }

    public final void enable_tracing()
    {
    }

    public final void disable_tracing()
    {
    }

    protected StyleSheet stylesheet;
    public StyleSheetParserTokenManager token_source;
    SimpleCharStream jj_input_stream;
    public Token token;
    public Token jj_nt;
    private int jj_ntk;
    private int jj_gen;
    private final int jj_la1[];
    private static int jj_la1_0[];
    private static int jj_la1_1[];
    private static int jj_la1_2[];
    private static int jj_la1_3[];
    private static int jj_la1_4[];
    private java.util.List jj_expentries;
    private int jj_expentry[];
    private int jj_kind;

    static 
    {
        jj_la1_init_0();
        jj_la1_init_1();
        jj_la1_init_2();
        jj_la1_init_3();
        jj_la1_init_4();
    }
}
