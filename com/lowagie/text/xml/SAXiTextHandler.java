// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.xml;

import com.lowagie.text.*;
import com.lowagie.text.factories.ElementFactory;
import com.lowagie.text.html.HtmlTagMap;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.draw.LineSeparator;
import com.lowagie.text.xml.simpleparser.EntitiesToSymbol;
import java.lang.reflect.Field;
import java.util.*;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class SAXiTextHandler extends DefaultHandler
{

    public SAXiTextHandler(DocListener doclistener)
    {
        chapters = 0;
        currentChunk = null;
        ignore = false;
        controlOpenClose = true;
        topMargin = 36F;
        rightMargin = 36F;
        leftMargin = 36F;
        bottomMargin = 36F;
        bf = null;
        document = doclistener;
        stack = new Stack();
    }

    public SAXiTextHandler(DocListener doclistener, HtmlTagMap htmltagmap)
    {
        this(doclistener);
        myTags = htmltagmap;
    }

    public SAXiTextHandler(DocListener doclistener, HtmlTagMap htmltagmap, BaseFont basefont)
    {
        this(doclistener, htmltagmap);
        bf = basefont;
    }

    public SAXiTextHandler(DocListener doclistener, HashMap hashmap)
    {
        this(doclistener);
        myTags = hashmap;
    }

    public void setControlOpenClose(boolean flag)
    {
        controlOpenClose = flag;
    }

    public void startElement(String s, String s1, String s2, Attributes attributes)
    {
        Properties properties = new Properties();
        if(attributes != null)
        {
            for(int i = 0; i < attributes.getLength(); i++)
            {
                String s3 = attributes.getQName(i);
                properties.setProperty(s3, attributes.getValue(i));
            }

        }
        handleStartingTags(s2, properties);
    }

    public void handleStartingTags(String s, Properties properties)
    {
        if(ignore || "ignore".equals(s))
        {
            ignore = true;
            return;
        }
        if(currentChunk != null)
        {
            Object obj;
            try
            {
                obj = (TextElementArray)stack.pop();
            }
            catch(EmptyStackException emptystackexception)
            {
                if(bf == null)
                    obj = new Paragraph("", new Font());
                else
                    obj = new Paragraph("", new Font(bf));
            }
            ((TextElementArray) (obj)).add(currentChunk);
            stack.push(obj);
            currentChunk = null;
        }
        if("chunk".equals(s))
        {
            currentChunk = ElementFactory.getChunk(properties);
            if(bf != null)
                currentChunk.setFont(new Font(bf));
            return;
        }
        if("entity".equals(s))
        {
            Font font = new Font();
            if(currentChunk != null)
            {
                handleEndingTags("chunk");
                font = currentChunk.getFont();
            }
            currentChunk = EntitiesToSymbol.get(properties.getProperty("id"), font);
            return;
        }
        if("phrase".equals(s))
        {
            stack.push(ElementFactory.getPhrase(properties));
            return;
        }
        if("anchor".equals(s))
        {
            stack.push(ElementFactory.getAnchor(properties));
            return;
        }
        if("paragraph".equals(s) || "title".equals(s))
        {
            stack.push(ElementFactory.getParagraph(properties));
            return;
        }
        if("list".equals(s))
        {
            stack.push(ElementFactory.getList(properties));
            return;
        }
        if("listitem".equals(s))
        {
            stack.push(ElementFactory.getListItem(properties));
            return;
        }
        if("cell".equals(s))
        {
            stack.push(ElementFactory.getCell(properties));
            return;
        }
        if("table".equals(s))
        {
            Table table = ElementFactory.getTable(properties);
            float af[] = table.getProportionalWidths();
            for(int i = 0; i < af.length; i++)
                if(af[i] == 0.0F)
                    af[i] = 100F / (float)af.length;

            try
            {
                table.setWidths(af);
            }
            catch(BadElementException badelementexception)
            {
                throw new ExceptionConverter(badelementexception);
            }
            stack.push(table);
            return;
        }
        if("section".equals(s))
        {
            Element element = (Element)stack.pop();
            Section section;
            try
            {
                section = ElementFactory.getSection((Section)element, properties);
            }
            catch(ClassCastException classcastexception)
            {
                throw new ExceptionConverter(classcastexception);
            }
            stack.push(element);
            stack.push(section);
            return;
        }
        if("chapter".equals(s))
        {
            stack.push(ElementFactory.getChapter(properties));
            return;
        }
        if("image".equals(s))
        {
            try
            {
                Image image = ElementFactory.getImage(properties);
                try
                {
                    addImage(image);
                    return;
                }
                catch(EmptyStackException emptystackexception1) { }
                try
                {
                    document.add(image);
                }
                catch(DocumentException documentexception)
                {
                    throw new ExceptionConverter(documentexception);
                }
                return;
            }
            catch(Exception exception)
            {
                throw new ExceptionConverter(exception);
            }
        } else
        {
            if("annotation".equals(s))
            {
                Annotation annotation = ElementFactory.getAnnotation(properties);
                try
                {
                    try
                    {
                        TextElementArray textelementarray3 = (TextElementArray)stack.pop();
                        try
                        {
                            textelementarray3.add(annotation);
                        }
                        catch(Exception exception1)
                        {
                            document.add(annotation);
                        }
                        stack.push(textelementarray3);
                    }
                    catch(EmptyStackException emptystackexception4)
                    {
                        document.add(annotation);
                    }
                    return;
                }
                catch(DocumentException documentexception1)
                {
                    throw new ExceptionConverter(documentexception1);
                }
            }
            if(isNewline(s))
            {
                try
                {
                    TextElementArray textelementarray = (TextElementArray)stack.pop();
                    textelementarray.add(Chunk.NEWLINE);
                    stack.push(textelementarray);
                }
                catch(EmptyStackException emptystackexception2)
                {
                    if(currentChunk == null)
                        try
                        {
                            document.add(Chunk.NEWLINE);
                        }
                        catch(DocumentException documentexception2)
                        {
                            throw new ExceptionConverter(documentexception2);
                        }
                    else
                        currentChunk.append("\n");
                }
                return;
            }
            if(isNewpage(s))
            {
                try
                {
                    TextElementArray textelementarray1 = (TextElementArray)stack.pop();
                    Chunk chunk = new Chunk("");
                    chunk.setNewPage();
                    if(bf != null)
                        chunk.setFont(new Font(bf));
                    textelementarray1.add(chunk);
                    stack.push(textelementarray1);
                }
                catch(EmptyStackException emptystackexception3)
                {
                    document.newPage();
                }
                return;
            }
            if("horizontalrule".equals(s))
            {
                LineSeparator lineseparator = new LineSeparator(1.0F, 100F, null, 1, 0.0F);
                try
                {
                    TextElementArray textelementarray2 = (TextElementArray)stack.pop();
                    textelementarray2.add(lineseparator);
                    stack.push(textelementarray2);
                }
                catch(EmptyStackException emptystackexception5)
                {
                    try
                    {
                        document.add(lineseparator);
                    }
                    catch(DocumentException documentexception3)
                    {
                        throw new ExceptionConverter(documentexception3);
                    }
                }
                return;
            }
            if(isDocumentRoot(s))
            {
                Rectangle rectangle = null;
                String s3 = null;
                Iterator iterator = properties.keySet().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    String s1 = (String)iterator.next();
                    String s2 = properties.getProperty(s1);
                    try
                    {
                        if("left".equalsIgnoreCase(s1))
                            leftMargin = Float.parseFloat(s2 + "f");
                        if("right".equalsIgnoreCase(s1))
                            rightMargin = Float.parseFloat(s2 + "f");
                        if("top".equalsIgnoreCase(s1))
                            topMargin = Float.parseFloat(s2 + "f");
                        if("bottom".equalsIgnoreCase(s1))
                            bottomMargin = Float.parseFloat(s2 + "f");
                    }
                    catch(Exception exception2)
                    {
                        throw new ExceptionConverter(exception2);
                    }
                    if("pagesize".equals(s1))
                        try
                        {
                            String s4 = s2;
                            Field field = (com.lowagie.text.PageSize.class).getField(s4);
                            rectangle = (Rectangle)field.get(null);
                        }
                        catch(Exception exception3)
                        {
                            throw new ExceptionConverter(exception3);
                        }
                    else
                    if("orientation".equals(s1))
                        try
                        {
                            if("landscape".equals(s2))
                                s3 = "landscape";
                        }
                        catch(Exception exception4)
                        {
                            throw new ExceptionConverter(exception4);
                        }
                    else
                        try
                        {
                            document.add(new Meta(s1, s2));
                        }
                        catch(DocumentException documentexception4)
                        {
                            throw new ExceptionConverter(documentexception4);
                        }
                } while(true);
                if(rectangle != null)
                {
                    if("landscape".equals(s3))
                        rectangle = rectangle.rotate();
                    document.setPageSize(rectangle);
                }
                document.setMargins(leftMargin, rightMargin, topMargin, bottomMargin);
                if(controlOpenClose)
                    document.open();
            }
            return;
        }
    }

    protected void addImage(Image image)
        throws EmptyStackException
    {
        Object obj = stack.pop();
        if((obj instanceof Chapter) || (obj instanceof Section) || (obj instanceof Cell))
        {
            ((TextElementArray)obj).add(image);
            stack.push(obj);
            return;
        }
        Stack stack1 = new Stack();
        for(; !(obj instanceof Chapter) && !(obj instanceof Section) && !(obj instanceof Cell); obj = stack.pop())
        {
            stack1.push(obj);
            if(obj instanceof Anchor)
                image.setAnnotation(new Annotation(0.0F, 0.0F, 0.0F, 0.0F, ((Anchor)obj).getReference()));
        }

        ((TextElementArray)obj).add(image);
        stack.push(obj);
        for(; !stack1.empty(); stack.push(stack1.pop()));
    }

    public void ignorableWhitespace(char ac[], int i, int j)
    {
        characters(ac, i, j);
    }

    public void characters(char ac[], int i, int j)
    {
        if(ignore)
            return;
        String s = new String(ac, i, j);
        if(s.trim().length() == 0 && s.indexOf(' ') < 0)
            return;
        StringBuffer stringbuffer = new StringBuffer();
        int k = s.length();
        boolean flag = false;
        for(int l = 0; l < k; l++)
        {
            char c;
            switch(c = s.charAt(l))
            {
            case 9: // '\t'
            case 13: // '\r'
                break;

            case 32: // ' '
                if(!flag)
                    stringbuffer.append(c);
                break;

            case 10: // '\n'
                if(l > 0)
                {
                    flag = true;
                    stringbuffer.append(' ');
                }
                break;

            default:
                flag = false;
                stringbuffer.append(c);
                break;
            }
        }

        if(currentChunk == null)
        {
            if(bf == null)
                currentChunk = new Chunk(stringbuffer.toString());
            else
                currentChunk = new Chunk(stringbuffer.toString(), new Font(bf));
        } else
        {
            currentChunk.append(stringbuffer.toString());
        }
    }

    public void setBaseFont(BaseFont basefont)
    {
        bf = basefont;
    }

    public void endElement(String s, String s1, String s2)
    {
        handleEndingTags(s2);
    }

    public void handleEndingTags(String s)
    {
        if("ignore".equals(s))
        {
            ignore = false;
            return;
        }
        if(ignore)
            return;
        if(isNewpage(s) || "annotation".equals(s) || "image".equals(s) || isNewline(s))
            return;
        Object obj;
        EmptyStackException emptystackexception;
        EmptyStackException emptystackexception1;
        Object obj1;
        int i;
        Table table;
        Cell cell;
        Object obj2;
        float af[];
        boolean aflag[];
        float f;
        int j;
        Iterator iterator;
        float af1[];
        Exception exception;
        float f1;
        int k;
        try
        {
            if("title".equals(s))
            {
                Paragraph paragraph = (Paragraph)stack.pop();
                if(currentChunk != null)
                {
                    paragraph.add(currentChunk);
                    currentChunk = null;
                }
                Section section = (Section)stack.pop();
                section.setTitle(paragraph);
                stack.push(section);
                return;
            }
        }
        catch(DocumentException documentexception)
        {
            throw new ExceptionConverter(documentexception);
        }
        if(currentChunk != null)
        {
            try
            {
                obj = (TextElementArray)stack.pop();
            }
            // Misplaced declaration of an exception variable
            catch(EmptyStackException emptystackexception1)
            {
                obj = new Paragraph();
            }
            ((TextElementArray) (obj)).add(currentChunk);
            stack.push(obj);
            currentChunk = null;
        }
        if("chunk".equals(s))
            return;
        if("phrase".equals(s) || "anchor".equals(s) || "list".equals(s) || "paragraph".equals(s))
        {
            obj = (Element)stack.pop();
            try
            {
                obj1 = (TextElementArray)stack.pop();
                ((TextElementArray) (obj1)).add(obj);
                stack.push(obj1);
            }
            // Misplaced declaration of an exception variable
            catch(Object obj1)
            {
                document.add(((Element) (obj)));
            }
            return;
        }
        if("listitem".equals(s))
        {
            obj = (ListItem)stack.pop();
            obj1 = (List)stack.pop();
            ((List) (obj1)).add(obj);
            stack.push(obj1);
        }
        if("table".equals(s))
        {
            obj = (Table)stack.pop();
            try
            {
                obj1 = (TextElementArray)stack.pop();
                ((TextElementArray) (obj1)).add(obj);
                stack.push(obj1);
            }
            // Misplaced declaration of an exception variable
            catch(Object obj1)
            {
                document.add(((Element) (obj)));
            }
            return;
        }
        if("row".equals(s))
        {
            obj = new ArrayList();
            i = 0;
            do
            {
                obj2 = (Element)stack.pop();
                if(((Element) (obj2)).type() != 20)
                    break;
                cell = (Cell)obj2;
                i += cell.getColspan();
                ((ArrayList) (obj)).add(cell);
            } while(true);
            table = (Table)obj2;
            if(table.getColumns() < i)
                table.addColumns(i - table.getColumns());
            Collections.reverse(((java.util.List) (obj)));
            af = new float[i];
            aflag = new boolean[i];
            for(f = 0; f < i; f++)
            {
                af[f] = 0.0F;
                aflag[f] = true;
            }

            f = 0.0F;
            j = 0;
            for(iterator = ((ArrayList) (obj)).iterator(); iterator.hasNext(); table.addCell(cell))
            {
                cell = (Cell)iterator.next();
                obj2 = cell.getWidthAsString();
                if(cell.getWidth() == 0.0F)
                {
                    if(cell.getColspan() == 1 && af[j] == 0.0F)
                        try
                        {
                            af[j] = 100F / (float)i;
                            f += af[j];
                        }
                        // Misplaced declaration of an exception variable
                        catch(Exception exception) { }
                    else
                    if(cell.getColspan() == 1)
                        aflag[j] = false;
                } else
                if(cell.getColspan() == 1 && ((String) (obj2)).endsWith("%"))
                    try
                    {
                        af[j] = Float.parseFloat(((String) (obj2)).substring(0, ((String) (obj2)).length() - 1) + "f");
                        f += af[j];
                    }
                    // Misplaced declaration of an exception variable
                    catch(Exception exception) { }
                j += cell.getColspan();
            }

            af1 = table.getProportionalWidths();
            if(af1.length == i)
            {
                f1 = 0.0F;
                for(k = 0; k < i; k++)
                    if(aflag[k] && af1[k] != 0.0F)
                    {
                        f1 += af1[k];
                        af[k] = af1[k];
                    }

                if(100D >= (double)f)
                    for(k = 0; k < af1.length; k++)
                        if(af[k] == 0.0F && af1[k] != 0.0F)
                            af[k] = (af1[k] / f1) * (100F - f);

                table.setWidths(af);
            }
            stack.push(table);
        }
        if("cell".equals(s))
            return;
        if("section".equals(s))
        {
            stack.pop();
            return;
        }
        if("chapter".equals(s))
        {
            document.add((Element)stack.pop());
            return;
        }
        if(isDocumentRoot(s))
        {
            try
            {
                do
                {
                    obj = (Element)stack.pop();
                    try
                    {
                        i = (TextElementArray)stack.pop();
                        i.add(obj);
                        stack.push(i);
                    }
                    // Misplaced declaration of an exception variable
                    catch(int i)
                    {
                        document.add(((Element) (obj)));
                    }
                } while(true);
            }
            // Misplaced declaration of an exception variable
            catch(EmptyStackException emptystackexception) { }
            if(controlOpenClose)
                document.close();
            return;
        }
    }

    private boolean isNewpage(String s)
    {
        return "newpage".equals(s);
    }

    private boolean isNewline(String s)
    {
        return "newline".equals(s);
    }

    protected boolean isDocumentRoot(String s)
    {
        return "itext".equals(s);
    }

    protected DocListener document;
    protected Stack stack;
    protected int chapters;
    protected Chunk currentChunk;
    protected boolean ignore;
    protected boolean controlOpenClose;
    float topMargin;
    float rightMargin;
    float leftMargin;
    float bottomMargin;
    protected HashMap myTags;
    private BaseFont bf;
}
