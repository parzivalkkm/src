// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html;

import com.lowagie.text.*;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.OutputStreamCounter;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.*;

// Referenced classes of package com.lowagie.text.html:
//            HtmlEncoder, HtmlTags

public class HtmlWriter extends DocWriter
{

    protected HtmlWriter(Document document, OutputStream outputstream)
    {
        super(document, outputstream);
        currentfont = new Stack();
        standardfont = new Font();
        imagepath = null;
        pageN = 0;
        header = null;
        footer = null;
        markup = new Properties();
        this.document.addDocListener(this);
        pageN = this.document.getPageNumber();
        try
        {
            outputstream.write(60);
            outputstream.write(getISOBytes("html"));
            outputstream.write(62);
            outputstream.write(10);
            outputstream.write(9);
            outputstream.write(60);
            outputstream.write(getISOBytes("head"));
            outputstream.write(62);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public static HtmlWriter getInstance(Document document, OutputStream outputstream)
    {
        return new HtmlWriter(document, outputstream);
    }

    public boolean newPage()
    {
        try
        {
            writeStart("div");
            write(" ");
            write("style");
            write("=\"");
            writeCssProperty("page-break-before", "always");
            write("\" /");
            os.write(62);
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
        return true;
    }

    public boolean add(Element element)
        throws DocumentException
    {
        if(pause)
            return false;
        if(open && !element.isContent())
            throw new DocumentException("The document is open; you can only add Elements with content.");
        element.type();
        JVM INSTR lookupswitch 9: default 450
    //                   0: 124
    //                   1: 192
    //                   2: 180
    //                   3: 180
    //                   4: 180
    //                   5: 278
    //                   6: 312
    //                   7: 244
    //                   50: 346;
           goto _L1 _L2 _L3 _L4 _L4 _L4 _L5 _L6 _L7 _L8
_L2:
        try
        {
            Header header1 = (Header)element;
            if("stylesheet".equals(header1.getName()))
                writeLink(header1);
            else
            if("JavaScript".equals(header1.getName()))
                writeJavaScript(header1);
            else
                writeHeader(header1);
        }
        catch(ClassCastException classcastexception) { }
        return true;
_L4:
        try
        {
            Meta meta = (Meta)element;
            writeHeader(meta);
            return true;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
_L3:
        addTabs(2);
        writeStart("title");
        os.write(62);
        addTabs(3);
        write(HtmlEncoder.encode(((Meta)element).getContent()));
        addTabs(2);
        writeEnd("title");
        return true;
_L7:
        writeComment("Creator: " + HtmlEncoder.encode(((Meta)element).getContent()));
        return true;
_L5:
        writeComment("Producer: " + HtmlEncoder.encode(((Meta)element).getContent()));
        return true;
_L6:
        writeComment("Creationdate: " + HtmlEncoder.encode(((Meta)element).getContent()));
        return true;
_L8:
        if(element instanceof MarkedSection)
        {
            MarkedSection markedsection = (MarkedSection)element;
            addTabs(1);
            writeStart("div");
            writeMarkupAttributes(markedsection.getMarkupAttributes());
            os.write(62);
            MarkedObject markedobject1 = ((MarkedSection)element).getTitle();
            if(markedobject1 != null)
            {
                markup = markedobject1.getMarkupAttributes();
                markedobject1.process(this);
            }
            markedsection.process(this);
            writeEnd("div");
            return true;
        }
        MarkedObject markedobject = (MarkedObject)element;
        markup = markedobject.getMarkupAttributes();
        return markedobject.process(this);
_L1:
        write(element, 2);
        return true;
    }

    public void open()
    {
        super.open();
        try
        {
            writeComment(Document.getVersion());
            writeComment("CreationDate: " + (new Date()).toString());
            addTabs(1);
            writeEnd("head");
            addTabs(1);
            writeStart("body");
            if(document.leftMargin() > 0.0F)
                write("leftmargin", String.valueOf(document.leftMargin()));
            if(document.rightMargin() > 0.0F)
                write("rightmargin", String.valueOf(document.rightMargin()));
            if(document.topMargin() > 0.0F)
                write("topmargin", String.valueOf(document.topMargin()));
            if(document.bottomMargin() > 0.0F)
                write("bottommargin", String.valueOf(document.bottomMargin()));
            if(pageSize.getBackgroundColor() != null)
                write("bgcolor", HtmlEncoder.encode(pageSize.getBackgroundColor()));
            if(document.getJavaScript_onLoad() != null)
                write("onLoad", HtmlEncoder.encode(document.getJavaScript_onLoad()));
            if(document.getJavaScript_onUnLoad() != null)
                write("onUnLoad", HtmlEncoder.encode(document.getJavaScript_onUnLoad()));
            if(document.getHtmlStyleClass() != null)
                write("class", document.getHtmlStyleClass());
            os.write(62);
            initHeader();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    public void close()
    {
        try
        {
            initFooter();
            addTabs(1);
            writeEnd("body");
            os.write(10);
            writeEnd("html");
            super.close();
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    protected void initHeader()
    {
        if(header != null)
            try
            {
                add(header.paragraph());
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
    }

    protected void initFooter()
    {
        if(footer != null)
            try
            {
                footer.setPageNumber(pageN + 1);
                add(footer.paragraph());
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
    }

    protected void writeHeader(Meta meta)
        throws IOException
    {
        addTabs(2);
        writeStart("meta");
        switch(meta.type())
        {
        case 0: // '\0'
            write("name", ((Header)meta).getName());
            break;

        case 2: // '\002'
            write("name", "subject");
            break;

        case 3: // '\003'
            write("name", "keywords");
            break;

        case 4: // '\004'
            write("name", "author");
            break;
        }
        write("content", HtmlEncoder.encode(meta.getContent()));
        writeEnd();
    }

    protected void writeLink(Header header1)
        throws IOException
    {
        addTabs(2);
        writeStart("link");
        write("rel", header1.getName());
        write("type", "text/css");
        write("href", header1.getContent());
        writeEnd();
    }

    protected void writeJavaScript(Header header1)
        throws IOException
    {
        addTabs(2);
        writeStart("script");
        write("language", "JavaScript");
        if(markup.size() > 0)
        {
            writeMarkupAttributes(markup);
            os.write(62);
            writeEnd("script");
        } else
        {
            write("type", "text/javascript");
            os.write(62);
            addTabs(2);
            write(new String(BEGINCOMMENT) + "\n");
            write(header1.getContent());
            addTabs(2);
            write("//" + new String(ENDCOMMENT));
            addTabs(2);
            writeEnd("script");
        }
    }

    protected void writeComment(String s)
        throws IOException
    {
        addTabs(2);
        os.write(BEGINCOMMENT);
        write(s);
        os.write(ENDCOMMENT);
    }

    public void setStandardFont(Font font)
    {
        standardfont = font;
    }

    public boolean isOtherFont(Font font)
    {
        Font font1 = (Font)currentfont.peek();
        if(font1.compareTo(font) == 0)
            return false;
        try
        {
            return true;
        }
        catch(EmptyStackException emptystackexception) { }
        return standardfont.compareTo(font) != 0;
    }

    public void setImagepath(String s)
    {
        imagepath = s;
    }

    public void resetImagepath()
    {
        imagepath = null;
    }

    public void setHeader(HeaderFooter headerfooter)
    {
        header = headerfooter;
    }

    public void setFooter(HeaderFooter headerfooter)
    {
        footer = headerfooter;
    }

    public boolean add(String s)
    {
        if(pause)
            return false;
        try
        {
            write(s);
            return true;
        }
        catch(IOException ioexception)
        {
            throw new ExceptionConverter(ioexception);
        }
    }

    protected void write(Element element, int i)
        throws IOException
    {
        Object obj = null;
        switch(element.type())
        {
        case 50: // '2'
            try
            {
                add(element);
            }
            catch(DocumentException documentexception)
            {
                documentexception.printStackTrace();
            }
            return;

        case 10: // '\n'
            Chunk chunk = (Chunk)element;
            Image image1 = chunk.getImage();
            if(image1 != null)
            {
                write(((Element) (image1)), i);
                return;
            }
            if(chunk.isEmpty())
                return;
            HashMap hashmap = chunk.getAttributes();
            if(hashmap != null && hashmap.get("NEWPAGE") != null)
                return;
            boolean flag = isOtherFont(chunk.getFont()) || markup.size() > 0;
            if(flag)
            {
                addTabs(i);
                writeStart("span");
                if(isOtherFont(chunk.getFont()))
                    write(chunk.getFont(), ((Properties) (null)));
                writeMarkupAttributes(markup);
                os.write(62);
            }
            if(hashmap != null && hashmap.get("SUBSUPSCRIPT") != null)
            {
                if(((Float)hashmap.get("SUBSUPSCRIPT")).floatValue() > 0.0F)
                    writeStart("sup");
                else
                    writeStart("sub");
                os.write(62);
            }
            write(HtmlEncoder.encode(chunk.getContent()));
            if(hashmap != null && hashmap.get("SUBSUPSCRIPT") != null)
            {
                os.write(60);
                os.write(47);
                if(((Float)hashmap.get("SUBSUPSCRIPT")).floatValue() > 0.0F)
                    write("sup");
                else
                    write("sub");
                os.write(62);
            }
            if(flag)
                writeEnd("span");
            return;

        case 11: // '\013'
            Phrase phrase = (Phrase)element;
            Properties properties = new Properties();
            if(phrase.hasLeading())
                properties.setProperty("line-height", phrase.getLeading() + "pt");
            addTabs(i);
            writeStart("span");
            writeMarkupAttributes(markup);
            write(phrase.getFont(), properties);
            os.write(62);
            currentfont.push(phrase.getFont());
            for(Iterator iterator = phrase.iterator(); iterator.hasNext(); write((Element)iterator.next(), i + 1));
            addTabs(i);
            writeEnd("span");
            currentfont.pop();
            return;

        case 17: // '\021'
            Anchor anchor = (Anchor)element;
            Properties properties1 = new Properties();
            if(anchor.hasLeading())
                properties1.setProperty("line-height", anchor.getLeading() + "pt");
            addTabs(i);
            writeStart("a");
            if(anchor.getName() != null)
                write("name", anchor.getName());
            if(anchor.getReference() != null)
                write("href", anchor.getReference());
            writeMarkupAttributes(markup);
            write(anchor.getFont(), properties1);
            os.write(62);
            currentfont.push(anchor.getFont());
            for(Iterator iterator1 = anchor.iterator(); iterator1.hasNext(); write((Element)iterator1.next(), i + 1));
            addTabs(i);
            writeEnd("a");
            currentfont.pop();
            return;

        case 12: // '\f'
            Paragraph paragraph = (Paragraph)element;
            Properties properties2 = new Properties();
            if(paragraph.hasLeading())
                properties2.setProperty("line-height", paragraph.getTotalLeading() + "pt");
            addTabs(i);
            writeStart("div");
            writeMarkupAttributes(markup);
            String s = HtmlEncoder.getAlignment(paragraph.getAlignment());
            if(!"".equals(s))
                write("align", s);
            write(paragraph.getFont(), properties2);
            os.write(62);
            currentfont.push(paragraph.getFont());
            for(Iterator iterator4 = paragraph.iterator(); iterator4.hasNext(); write((Element)iterator4.next(), i + 1));
            addTabs(i);
            writeEnd("div");
            currentfont.pop();
            return;

        case 13: // '\r'
        case 16: // '\020'
            writeSection((Section)element, i);
            return;

        case 14: // '\016'
            List list = (List)element;
            addTabs(i);
            if(list.isNumbered())
                writeStart("ol");
            else
                writeStart("ul");
            writeMarkupAttributes(markup);
            os.write(62);
            for(Iterator iterator2 = list.getItems().iterator(); iterator2.hasNext(); write((Element)iterator2.next(), i + 1));
            addTabs(i);
            if(list.isNumbered())
                writeEnd("ol");
            else
                writeEnd("ul");
            return;

        case 15: // '\017'
            ListItem listitem = (ListItem)element;
            Properties properties3 = new Properties();
            if(listitem.hasLeading())
                properties3.setProperty("line-height", listitem.getTotalLeading() + "pt");
            addTabs(i);
            writeStart("li");
            writeMarkupAttributes(markup);
            write(listitem.getFont(), properties3);
            os.write(62);
            currentfont.push(listitem.getFont());
            for(Iterator iterator3 = listitem.iterator(); iterator3.hasNext(); write((Element)iterator3.next(), i + 1));
            addTabs(i);
            writeEnd("li");
            currentfont.pop();
            return;

        case 20: // '\024'
            Cell cell = (Cell)element;
            addTabs(i);
            if(cell.isHeader())
                writeStart("th");
            else
                writeStart("td");
            writeMarkupAttributes(markup);
            if(cell.getBorderWidth() != -1F)
                write("border", String.valueOf(cell.getBorderWidth()));
            if(cell.getBorderColor() != null)
                write("bordercolor", HtmlEncoder.encode(cell.getBorderColor()));
            if(cell.getBackgroundColor() != null)
                write("bgcolor", HtmlEncoder.encode(cell.getBackgroundColor()));
            String s1 = HtmlEncoder.getAlignment(cell.getHorizontalAlignment());
            if(!"".equals(s1))
                write("align", s1);
            s1 = HtmlEncoder.getAlignment(cell.getVerticalAlignment());
            if(!"".equals(s1))
                write("valign", s1);
            if(cell.getWidthAsString() != null)
                write("width", cell.getWidthAsString());
            if(cell.getColspan() != 1)
                write("colspan", String.valueOf(cell.getColspan()));
            if(cell.getRowspan() != 1)
                write("rowspan", String.valueOf(cell.getRowspan()));
            if(cell.getMaxLines() == 1)
                write("style", "white-space: nowrap;");
            os.write(62);
            if(cell.isEmpty())
            {
                write("&nbsp;");
            } else
            {
                for(Iterator iterator5 = cell.getElements(); iterator5.hasNext(); write((Element)iterator5.next(), i + 1));
            }
            addTabs(i);
            if(cell.isHeader())
                writeEnd("th");
            else
                writeEnd("td");
            return;

        case 21: // '\025'
            Row row = (Row)element;
            addTabs(i);
            writeStart("tr");
            writeMarkupAttributes(markup);
            os.write(62);
            for(int j = 0; j < row.getColumns(); j++)
            {
                Element element1;
                if((element1 = (Element)row.getCell(j)) != null)
                    write(element1, i + 1);
            }

            addTabs(i);
            writeEnd("tr");
            return;

        case 22: // '\026'
            Table table;
            try
            {
                table = (Table)element;
            }
            catch(ClassCastException classcastexception)
            {
                try
                {
                    table = ((SimpleTable)element).createTable();
                }
                catch(BadElementException badelementexception)
                {
                    throw new ExceptionConverter(badelementexception);
                }
            }
            table.complete();
            addTabs(i);
            writeStart("table");
            writeMarkupAttributes(markup);
            os.write(32);
            write("width");
            os.write(61);
            os.write(34);
            write(String.valueOf(table.getWidth()));
            if(!table.isLocked())
                write("%");
            os.write(34);
            String s2 = HtmlEncoder.getAlignment(table.getAlignment());
            if(!"".equals(s2))
                write("align", s2);
            write("cellpadding", String.valueOf(table.getPadding()));
            write("cellspacing", String.valueOf(table.getSpacing()));
            if(table.getBorderWidth() != -1F)
                write("border", String.valueOf(table.getBorderWidth()));
            if(table.getBorderColor() != null)
                write("bordercolor", HtmlEncoder.encode(table.getBorderColor()));
            if(table.getBackgroundColor() != null)
                write("bgcolor", HtmlEncoder.encode(table.getBackgroundColor()));
            os.write(62);
            Row row1;
            for(Iterator iterator6 = table.iterator(); iterator6.hasNext(); write(((Element) (row1)), i + 1))
                row1 = (Row)iterator6.next();

            addTabs(i);
            writeEnd("table");
            return;

        case 29: // '\035'
            Annotation annotation = (Annotation)element;
            writeComment(annotation.title() + ": " + annotation.content());
            return;

        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
            Image image = (Image)element;
            if(image.getUrl() == null)
                return;
            addTabs(i);
            writeStart("img");
            String s3 = image.getUrl().toString();
            if(imagepath != null)
                if(s3.indexOf('/') > 0)
                    s3 = imagepath + s3.substring(s3.lastIndexOf('/') + 1);
                else
                    s3 = imagepath + s3;
            write("src", s3);
            if((image.getAlignment() & 2) > 0)
                write("align", "Right");
            else
            if((image.getAlignment() & 1) > 0)
                write("align", "Middle");
            else
                write("align", "Left");
            if(image.getAlt() != null)
                write("alt", image.getAlt());
            write("width", String.valueOf(image.getScaledWidth()));
            write("height", String.valueOf(image.getScaledHeight()));
            writeMarkupAttributes(markup);
            writeEnd();
            return;

        case 18: // '\022'
        case 19: // '\023'
        case 23: // '\027'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 30: // '\036'
        case 31: // '\037'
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
        default:
            return;
        }
    }

    protected void writeSection(Section section, int i)
        throws IOException
    {
        if(section.getTitle() != null)
        {
            int j = section.getDepth() - 1;
            if(j > 5)
                j = 5;
            Properties properties = new Properties();
            if(section.getTitle().hasLeading())
                properties.setProperty("line-height", section.getTitle().getTotalLeading() + "pt");
            addTabs(i);
            writeStart(HtmlTags.H[j]);
            write(section.getTitle().getFont(), properties);
            String s = HtmlEncoder.getAlignment(section.getTitle().getAlignment());
            if(!"".equals(s))
                write("align", s);
            writeMarkupAttributes(markup);
            os.write(62);
            currentfont.push(section.getTitle().getFont());
            for(Iterator iterator1 = section.getTitle().iterator(); iterator1.hasNext(); write((Element)iterator1.next(), i + 1));
            addTabs(i);
            writeEnd(HtmlTags.H[j]);
            currentfont.pop();
        }
        for(Iterator iterator = section.iterator(); iterator.hasNext(); write((Element)iterator.next(), i));
    }

    protected void write(Font font, Properties properties)
        throws IOException
    {
        if(font == null || !isOtherFont(font))
            return;
        write(" ");
        write("style");
        write("=\"");
        if(properties != null)
        {
            String s;
            for(Enumeration enumeration = properties.propertyNames(); enumeration.hasMoreElements(); writeCssProperty(s, properties.getProperty(s)))
                s = (String)enumeration.nextElement();

        }
        if(isOtherFont(font))
        {
            writeCssProperty("font-family", font.getFamilyname());
            if(font.getSize() != -1F)
                writeCssProperty("font-size", font.getSize() + "pt");
            if(font.getColor() != null)
                writeCssProperty("color", HtmlEncoder.encode(font.getColor()));
            int i = font.getStyle();
            BaseFont basefont = font.getBaseFont();
            if(basefont != null)
            {
                String s1 = basefont.getPostscriptFontName().toLowerCase();
                if(s1.indexOf("bold") >= 0)
                {
                    if(i == -1)
                        i = 0;
                    i |= 1;
                }
                if(s1.indexOf("italic") >= 0 || s1.indexOf("oblique") >= 0)
                {
                    if(i == -1)
                        i = 0;
                    i |= 2;
                }
            }
            if(i != -1 && i != 0)
            {
                switch(i & 3)
                {
                case 1: // '\001'
                    writeCssProperty("font-weight", "bold");
                    break;

                case 2: // '\002'
                    writeCssProperty("font-style", "italic");
                    break;

                case 3: // '\003'
                    writeCssProperty("font-weight", "bold");
                    writeCssProperty("font-style", "italic");
                    break;
                }
                if((i & 4) > 0)
                    writeCssProperty("text-decoration", "underline");
                if((i & 8) > 0)
                    writeCssProperty("text-decoration", "line-through");
            }
        }
        write("\"");
    }

    protected void writeCssProperty(String s, String s1)
        throws IOException
    {
        write(s + ": " + s1 + "; ");
    }

    public static final byte BEGINCOMMENT[] = getISOBytes("<!-- ");
    public static final byte ENDCOMMENT[] = getISOBytes(" -->");
    public static final String NBSP = "&nbsp;";
    protected Stack currentfont;
    protected Font standardfont;
    protected String imagepath;
    protected int pageN;
    protected HeaderFooter header;
    protected HeaderFooter footer;
    protected Properties markup;

}
