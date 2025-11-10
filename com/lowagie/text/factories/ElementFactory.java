// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.factories;

import com.lowagie.text.*;
import com.lowagie.text.html.Markup;
import java.awt.Color;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.*;

public class ElementFactory
{

    public ElementFactory()
    {
    }

    public static Chunk getChunk(Properties properties)
    {
        Chunk chunk = new Chunk();
        chunk.setFont(FontFactory.getFont(properties));
        String s = properties.getProperty("itext");
        if(s != null)
            chunk.append(s);
        s = properties.getProperty(ElementTags.LOCALGOTO);
        if(s != null)
            chunk.setLocalGoto(s);
        s = properties.getProperty(ElementTags.REMOTEGOTO);
        if(s != null)
        {
            String s1 = properties.getProperty("page");
            if(s1 != null)
            {
                chunk.setRemoteGoto(s, Integer.parseInt(s1));
            } else
            {
                String s2 = properties.getProperty("destination");
                if(s2 != null)
                    chunk.setRemoteGoto(s, s2);
            }
        }
        s = properties.getProperty(ElementTags.LOCALDESTINATION);
        if(s != null)
            chunk.setLocalDestination(s);
        s = properties.getProperty(ElementTags.SUBSUPSCRIPT);
        if(s != null)
            chunk.setTextRise(Float.parseFloat(s + "f"));
        s = properties.getProperty("vertical-align");
        if(s != null && s.endsWith("%"))
        {
            float f = Float.parseFloat(s.substring(0, s.length() - 1) + "f") / 100F;
            chunk.setTextRise(f * chunk.getFont().getSize());
        }
        s = properties.getProperty(ElementTags.GENERICTAG);
        if(s != null)
            chunk.setGenericTag(s);
        s = properties.getProperty("backgroundcolor");
        if(s != null)
            chunk.setBackground(Markup.decodeColor(s));
        return chunk;
    }

    public static Phrase getPhrase(Properties properties)
    {
        Phrase phrase = new Phrase();
        phrase.setFont(FontFactory.getFont(properties));
        String s = properties.getProperty("leading");
        if(s != null)
            phrase.setLeading(Float.parseFloat(s + "f"));
        s = properties.getProperty("line-height");
        if(s != null)
            phrase.setLeading(Markup.parseLength(s, 12F));
        s = properties.getProperty("itext");
        if(s != null)
        {
            Chunk chunk = new Chunk(s);
            if((s = properties.getProperty(ElementTags.GENERICTAG)) != null)
                chunk.setGenericTag(s);
            phrase.add(chunk);
        }
        return phrase;
    }

    public static Anchor getAnchor(Properties properties)
    {
        Anchor anchor = new Anchor(getPhrase(properties));
        String s = properties.getProperty("name");
        if(s != null)
            anchor.setName(s);
        s = (String)properties.remove("reference");
        if(s != null)
            anchor.setReference(s);
        return anchor;
    }

    public static Paragraph getParagraph(Properties properties)
    {
        Paragraph paragraph = new Paragraph(getPhrase(properties));
        String s = properties.getProperty("align");
        if(s != null)
            paragraph.setAlignment(s);
        s = properties.getProperty("indentationleft");
        if(s != null)
            paragraph.setIndentationLeft(Float.parseFloat(s + "f"));
        s = properties.getProperty("indentationright");
        if(s != null)
            paragraph.setIndentationRight(Float.parseFloat(s + "f"));
        return paragraph;
    }

    public static ListItem getListItem(Properties properties)
    {
        ListItem listitem = new ListItem(getParagraph(properties));
        return listitem;
    }

    public static List getList(Properties properties)
    {
        List list = new List();
        list.setNumbered(Utilities.checkTrueOrFalse(properties, "numbered"));
        list.setLettered(Utilities.checkTrueOrFalse(properties, "lettered"));
        list.setLowercase(Utilities.checkTrueOrFalse(properties, "lowercase"));
        list.setAutoindent(Utilities.checkTrueOrFalse(properties, "autoindent"));
        list.setAlignindent(Utilities.checkTrueOrFalse(properties, "alignindent"));
        String s = properties.getProperty("first");
        if(s != null)
        {
            char c = s.charAt(0);
            if(Character.isLetter(c))
                list.setFirst(c);
            else
                list.setFirst(Integer.parseInt(s));
        }
        s = properties.getProperty("listsymbol");
        if(s != null)
            list.setListSymbol(new Chunk(s, FontFactory.getFont(properties)));
        s = properties.getProperty("indentationleft");
        if(s != null)
            list.setIndentationLeft(Float.parseFloat(s + "f"));
        s = properties.getProperty("indentationright");
        if(s != null)
            list.setIndentationRight(Float.parseFloat(s + "f"));
        s = properties.getProperty("symbolindent");
        if(s != null)
            list.setSymbolIndent(Float.parseFloat(s));
        return list;
    }

    public static Cell getCell(Properties properties)
    {
        Cell cell = new Cell();
        cell.setHorizontalAlignment(properties.getProperty("horizontalalign"));
        cell.setVerticalAlignment(properties.getProperty("verticalalign"));
        String s = properties.getProperty("width");
        if(s != null)
            cell.setWidth(s);
        s = properties.getProperty("colspan");
        if(s != null)
            cell.setColspan(Integer.parseInt(s));
        s = properties.getProperty("rowspan");
        if(s != null)
            cell.setRowspan(Integer.parseInt(s));
        s = properties.getProperty("leading");
        if(s != null)
            cell.setLeading(Float.parseFloat(s + "f"));
        cell.setHeader(Utilities.checkTrueOrFalse(properties, "header"));
        if(Utilities.checkTrueOrFalse(properties, "nowrap"))
            cell.setMaxLines(1);
        setRectangleProperties(cell, properties);
        return cell;
    }

    public static Table getTable(Properties properties)
    {
        try
        {
            String s = properties.getProperty("widths");
            Table table;
            if(s != null)
            {
                StringTokenizer stringtokenizer = new StringTokenizer(s, ";");
                ArrayList arraylist = new ArrayList();
                for(; stringtokenizer.hasMoreTokens(); arraylist.add(stringtokenizer.nextToken()));
                table = new Table(arraylist.size());
                float af[] = new float[table.getColumns()];
                for(int i = 0; i < arraylist.size(); i++)
                {
                    s = (String)arraylist.get(i);
                    af[i] = Float.parseFloat(s + "f");
                }

                table.setWidths(af);
            } else
            {
                s = properties.getProperty("columns");
                try
                {
                    table = new Table(Integer.parseInt(s));
                }
                catch(Exception exception)
                {
                    table = new Table(1);
                }
            }
            table.setBorder(15);
            table.setBorderWidth(1.0F);
            table.getDefaultCell().setBorder(15);
            s = properties.getProperty("lastHeaderRow");
            if(s != null)
                table.setLastHeaderRow(Integer.parseInt(s));
            s = properties.getProperty("align");
            if(s != null)
                table.setAlignment(s);
            s = properties.getProperty("cellspacing");
            if(s != null)
                table.setSpacing(Float.parseFloat(s + "f"));
            s = properties.getProperty("cellpadding");
            if(s != null)
                table.setPadding(Float.parseFloat(s + "f"));
            s = properties.getProperty("offset");
            if(s != null)
                table.setOffset(Float.parseFloat(s + "f"));
            s = properties.getProperty("width");
            if(s != null)
                if(s.endsWith("%"))
                {
                    table.setWidth(Float.parseFloat(s.substring(0, s.length() - 1) + "f"));
                } else
                {
                    table.setWidth(Float.parseFloat(s + "f"));
                    table.setLocked(true);
                }
            table.setTableFitsPage(Utilities.checkTrueOrFalse(properties, "tablefitspage"));
            table.setCellsFitPage(Utilities.checkTrueOrFalse(properties, "cellsfitpage"));
            table.setConvert2pdfptable(Utilities.checkTrueOrFalse(properties, "convert2pdfp"));
            setRectangleProperties(table, properties);
            return table;
        }
        catch(BadElementException badelementexception)
        {
            throw new ExceptionConverter(badelementexception);
        }
    }

    private static void setRectangleProperties(Rectangle rectangle, Properties properties)
    {
        String s = properties.getProperty("borderwidth");
        if(s != null)
            rectangle.setBorderWidth(Float.parseFloat(s + "f"));
        int i = 0;
        if(Utilities.checkTrueOrFalse(properties, "left"))
            i |= 4;
        if(Utilities.checkTrueOrFalse(properties, "right"))
            i |= 8;
        if(Utilities.checkTrueOrFalse(properties, "top"))
            i |= 1;
        if(Utilities.checkTrueOrFalse(properties, "bottom"))
            i |= 2;
        rectangle.setBorder(i);
        String s2 = properties.getProperty("red");
        String s3 = properties.getProperty("green");
        String s4 = properties.getProperty("blue");
        if(s2 != null || s3 != null || s4 != null)
        {
            int j = 0;
            int l = 0;
            int j1 = 0;
            if(s2 != null)
                j = Integer.parseInt(s2);
            if(s3 != null)
                l = Integer.parseInt(s3);
            if(s4 != null)
                j1 = Integer.parseInt(s4);
            rectangle.setBorderColor(new Color(j, l, j1));
        } else
        {
            rectangle.setBorderColor(Markup.decodeColor(properties.getProperty("bordercolor")));
        }
        s2 = (String)properties.remove("bgred");
        s3 = (String)properties.remove("bggreen");
        s4 = (String)properties.remove("bgblue");
        s = properties.getProperty("backgroundcolor");
        if(s2 != null || s3 != null || s4 != null)
        {
            int k = 0;
            int i1 = 0;
            int k1 = 0;
            if(s2 != null)
                k = Integer.parseInt(s2);
            if(s3 != null)
                i1 = Integer.parseInt(s3);
            if(s4 != null)
                k1 = Integer.parseInt(s4);
            rectangle.setBackgroundColor(new Color(k, i1, k1));
        } else
        if(s != null)
        {
            rectangle.setBackgroundColor(Markup.decodeColor(s));
        } else
        {
            String s1 = properties.getProperty("grayfill");
            if(s1 != null)
                rectangle.setGrayFill(Float.parseFloat(s1 + "f"));
        }
    }

    public static ChapterAutoNumber getChapter(Properties properties)
    {
        ChapterAutoNumber chapterautonumber = new ChapterAutoNumber("");
        setSectionParameters(chapterautonumber, properties);
        return chapterautonumber;
    }

    public static Section getSection(Section section, Properties properties)
    {
        Section section1 = section.addSection("");
        setSectionParameters(section1, properties);
        return section1;
    }

    private static void setSectionParameters(Section section, Properties properties)
    {
        String s = properties.getProperty("numberdepth");
        if(s != null)
            section.setNumberDepth(Integer.parseInt(s));
        s = properties.getProperty("indent");
        if(s != null)
            section.setIndentation(Float.parseFloat(s + "f"));
        s = properties.getProperty("indentationleft");
        if(s != null)
            section.setIndentationLeft(Float.parseFloat(s + "f"));
        s = properties.getProperty("indentationright");
        if(s != null)
            section.setIndentationRight(Float.parseFloat(s + "f"));
    }

    public static Image getImage(Properties properties)
        throws BadElementException, MalformedURLException, IOException
    {
        String s = properties.getProperty("url");
        if(s == null)
            throw new MalformedURLException("The URL of the image is missing.");
        Image image = Image.getInstance(s);
        s = properties.getProperty("align");
        int i = 0;
        if(s != null)
            if("Left".equalsIgnoreCase(s))
                i |= 0;
            else
            if("Right".equalsIgnoreCase(s))
                i |= 2;
            else
            if("Middle".equalsIgnoreCase(s))
                i |= 1;
        if("true".equalsIgnoreCase(properties.getProperty("underlying")))
            i |= 8;
        if("true".equalsIgnoreCase(properties.getProperty("textwrap")))
            i |= 4;
        image.setAlignment(i);
        s = properties.getProperty("alt");
        if(s != null)
            image.setAlt(s);
        String s1 = properties.getProperty("absolutex");
        String s2 = properties.getProperty("absolutey");
        if(s1 != null && s2 != null)
            image.setAbsolutePosition(Float.parseFloat(s1 + "f"), Float.parseFloat(s2 + "f"));
        s = properties.getProperty("plainwidth");
        if(s != null)
            image.scaleAbsoluteWidth(Float.parseFloat(s + "f"));
        s = properties.getProperty("plainheight");
        if(s != null)
            image.scaleAbsoluteHeight(Float.parseFloat(s + "f"));
        s = properties.getProperty("rotation");
        if(s != null)
            image.setRotation(Float.parseFloat(s + "f"));
        return image;
    }

    public static Annotation getAnnotation(Properties properties)
    {
        float f = 0.0F;
        float f1 = 0.0F;
        float f2 = 0.0F;
        float f3 = 0.0F;
        String s = properties.getProperty("llx");
        if(s != null)
            f = Float.parseFloat(s + "f");
        s = properties.getProperty("lly");
        if(s != null)
            f1 = Float.parseFloat(s + "f");
        s = properties.getProperty("urx");
        if(s != null)
            f2 = Float.parseFloat(s + "f");
        s = properties.getProperty("ury");
        if(s != null)
            f3 = Float.parseFloat(s + "f");
        String s1 = properties.getProperty("title");
        String s2 = properties.getProperty("content");
        if(s1 != null || s2 != null)
            return new Annotation(s1, s2, f, f1, f2, f3);
        s = properties.getProperty("url");
        if(s != null)
            return new Annotation(f, f1, f2, f3, s);
        s = properties.getProperty("named");
        if(s != null)
            return new Annotation(f, f1, f2, f3, Integer.parseInt(s));
        String s3 = properties.getProperty("file");
        String s4 = properties.getProperty("destination");
        String s5 = (String)properties.remove("page");
        if(s3 != null)
        {
            if(s4 != null)
                return new Annotation(f, f1, f2, f3, s3, s4);
            if(s5 != null)
                return new Annotation(f, f1, f2, f3, s3, Integer.parseInt(s5));
        }
        return new Annotation("", "", f, f1, f2, f3);
    }
}
