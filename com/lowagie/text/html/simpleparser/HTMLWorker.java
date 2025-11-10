// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package com.lowagie.text.html.simpleparser;

import com.lowagie.text.*;
import com.lowagie.text.html.Markup;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.draw.LineSeparator;
import com.lowagie.text.xml.simpleparser.SimpleXMLDocHandler;
import com.lowagie.text.xml.simpleparser.SimpleXMLParser;
import java.io.*;
import java.util.*;

// Referenced classes of package com.lowagie.text.html.simpleparser:
//            ChainedProperties, StyleSheet, FactoryProperties, ImageProvider, 
//            Img, IncCell, IncTable, ALink

public class HTMLWorker
    implements SimpleXMLDocHandler, DocListener
{

    public HTMLWorker(DocListener doclistener)
    {
        cprops = new ChainedProperties();
        stack = new Stack();
        pendingTR = false;
        pendingTD = false;
        pendingLI = false;
        style = new StyleSheet();
        isPRE = false;
        tableState = new Stack();
        skipText = false;
        factoryProperties = new FactoryProperties();
        document = doclistener;
    }

    public void setStyleSheet(StyleSheet stylesheet)
    {
        style = stylesheet;
    }

    public StyleSheet getStyleSheet()
    {
        return style;
    }

    public void setInterfaceProps(HashMap hashmap)
    {
        interfaceProps = hashmap;
        FontFactoryImp fontfactoryimp = null;
        if(hashmap != null)
            fontfactoryimp = (FontFactoryImp)hashmap.get("font_factory");
        if(fontfactoryimp != null)
            factoryProperties.setFontImp(fontfactoryimp);
    }

    public HashMap getInterfaceProps()
    {
        return interfaceProps;
    }

    public void parse(Reader reader)
        throws IOException
    {
        SimpleXMLParser.parse(this, null, reader, true);
    }

    public static ArrayList parseToList(Reader reader, StyleSheet stylesheet)
        throws IOException
    {
        return parseToList(reader, stylesheet, null);
    }

    public static ArrayList parseToList(Reader reader, StyleSheet stylesheet, HashMap hashmap)
        throws IOException
    {
        HTMLWorker htmlworker = new HTMLWorker(null);
        if(stylesheet != null)
            htmlworker.style = stylesheet;
        htmlworker.document = htmlworker;
        htmlworker.setInterfaceProps(hashmap);
        htmlworker.objectList = new ArrayList();
        htmlworker.parse(reader);
        return htmlworker.objectList;
    }

    public void endDocument()
    {
        try
        {
            for(int i = 0; i < stack.size(); i++)
                document.add((Element)stack.elementAt(i));

            if(currentParagraph != null)
                document.add(currentParagraph);
            currentParagraph = null;
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
    }

    public void startDocument()
    {
        HashMap hashmap = new HashMap();
        style.applyStyle("body", hashmap);
        cprops.addToChain("body", hashmap);
    }

    public void startElement(String s, HashMap hashmap)
    {
        if(!tagsSupported.containsKey(s))
            return;
        boolean flag;
        Object obj;
        int i;
        int j;
        Object obj1;
        byte byte0;
        Object obj2;
        Object obj3;
        float f;
        Object obj4;
        float f1;
        String s2;
        float f2;
        String s3;
        float f3;
        float f4;
        float f5;
        byte byte1;
        Img img;
        boolean flag1;
        try
        {
            style.applyStyle(s, hashmap);
            String s1 = (String)FactoryProperties.followTags.get(s);
            if(s1 != null)
            {
                HashMap hashmap1 = new HashMap();
                hashmap1.put(s1, null);
                cprops.addToChain(s1, hashmap1);
                return;
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        FactoryProperties.insertStyle(hashmap, cprops);
        if(s.equals("a"))
        {
            cprops.addToChain(s, hashmap);
            if(currentParagraph == null)
                currentParagraph = new Paragraph();
            stack.push(currentParagraph);
            currentParagraph = new Paragraph();
            return;
        }
        if(s.equals("br"))
        {
            if(currentParagraph == null)
                currentParagraph = new Paragraph();
            currentParagraph.add(factoryProperties.createChunk("\n", cprops));
            return;
        }
        if(s.equals("hr"))
        {
            flag = true;
            if(currentParagraph == null)
            {
                currentParagraph = new Paragraph();
                flag = false;
            }
            if(flag)
            {
                j = currentParagraph.getChunks().size();
                if(j == 0 || ((Chunk)currentParagraph.getChunks().get(j - 1)).getContent().endsWith("\n"))
                    flag = false;
            }
            obj1 = (String)hashmap.get("align");
            byte0 = 1;
            if(obj1 != null)
            {
                if(((String) (obj1)).equalsIgnoreCase("left"))
                    byte0 = 0;
                if(((String) (obj1)).equalsIgnoreCase("right"))
                    byte0 = 2;
            }
            obj3 = (String)hashmap.get("width");
            f = 1.0F;
            if(obj3 != null)
            {
                f1 = Markup.parseLength(((String) (obj3)), 12F);
                if(f1 > 0.0F)
                    f = f1;
                if(!((String) (obj3)).endsWith("%"))
                    f = 100F;
            }
            s2 = (String)hashmap.get("size");
            f2 = 1.0F;
            if(s2 != null)
            {
                f3 = Markup.parseLength(s2, 12F);
                if(f3 > 0.0F)
                    f2 = f3;
            }
            if(flag)
                currentParagraph.add(Chunk.NEWLINE);
            currentParagraph.add(new LineSeparator(f2, f, null, byte0, currentParagraph.getLeading() / 2.0F));
            currentParagraph.add(Chunk.NEWLINE);
            return;
        }
        if(s.equals("font") || s.equals("span"))
        {
            cprops.addToChain(s, hashmap);
            return;
        }
        if(!s.equals("img"))
            break MISSING_BLOCK_LABEL_1146;
        obj = (String)hashmap.get("src");
        if(obj == null)
            return;
        cprops.addToChain(s, hashmap);
        obj1 = null;
        if(interfaceProps != null)
        {
            obj2 = (ImageProvider)interfaceProps.get("img_provider");
            if(obj2 != null)
                obj1 = ((ImageProvider) (obj2)).getImage(((String) (obj)), hashmap, cprops, document);
            if(obj1 == null)
            {
                obj3 = (HashMap)interfaceProps.get("img_static");
                if(obj3 != null)
                {
                    obj4 = (Image)((HashMap) (obj3)).get(obj);
                    if(obj4 != null)
                        obj1 = Image.getInstance(((Image) (obj4)));
                } else
                if(!((String) (obj)).startsWith("http"))
                {
                    obj4 = (String)interfaceProps.get("img_baseurl");
                    if(obj4 != null)
                    {
                        obj = obj4 + obj;
                        obj1 = Image.getInstance(((String) (obj)));
                    }
                }
            }
        }
        if(obj1 == null)
        {
            if(!((String) (obj)).startsWith("http"))
            {
                obj2 = cprops.getProperty("image_path");
                if(obj2 == null)
                    obj2 = "";
                obj = (new File(((String) (obj2)), ((String) (obj)))).getPath();
            }
            obj1 = Image.getInstance(((String) (obj)));
        }
        obj2 = (String)hashmap.get("align");
        obj3 = (String)hashmap.get("width");
        obj4 = (String)hashmap.get("height");
        s2 = cprops.getProperty("before");
        s3 = cprops.getProperty("after");
        if(s2 != null)
            ((Image) (obj1)).setSpacingBefore(Float.parseFloat(s2));
        if(s3 != null)
            ((Image) (obj1)).setSpacingAfter(Float.parseFloat(s3));
        f3 = Markup.parseLength(cprops.getProperty("size"), 12F);
        if(f3 <= 0.0F)
            f3 = 12F;
        f4 = Markup.parseLength(((String) (obj3)), f3);
        f5 = Markup.parseLength(((String) (obj4)), f3);
        if(f4 > 0.0F && f5 > 0.0F)
            ((Image) (obj1)).scaleAbsolute(f4, f5);
        else
        if(f4 > 0.0F)
        {
            f5 = (((Image) (obj1)).getHeight() * f4) / ((Image) (obj1)).getWidth();
            ((Image) (obj1)).scaleAbsolute(f4, f5);
        } else
        if(f5 > 0.0F)
        {
            f4 = (((Image) (obj1)).getWidth() * f5) / ((Image) (obj1)).getHeight();
            ((Image) (obj1)).scaleAbsolute(f4, f5);
        }
        ((Image) (obj1)).setWidthPercentage(0.0F);
        if(obj2 != null)
        {
            endElement("p");
            byte1 = 1;
            if(((String) (obj2)).equalsIgnoreCase("left"))
                byte1 = 0;
            else
            if(((String) (obj2)).equalsIgnoreCase("right"))
                byte1 = 2;
            ((Image) (obj1)).setAlignment(byte1);
            img = null;
            flag1 = false;
            if(interfaceProps != null)
            {
                img = (Img)interfaceProps.get("img_interface");
                if(img != null)
                    flag1 = img.process(((Image) (obj1)), hashmap, cprops, document);
            }
            if(!flag1)
                document.add(((Element) (obj1)));
            cprops.removeChain(s);
        } else
        {
            cprops.removeChain(s);
            if(currentParagraph == null)
                currentParagraph = FactoryProperties.createParagraph(cprops);
            currentParagraph.add(new Chunk(((Image) (obj1)), 0.0F, 0.0F));
        }
        return;
        endElement("p");
        if(s.equals("h1") || s.equals("h2") || s.equals("h3") || s.equals("h4") || s.equals("h5") || s.equals("h6"))
        {
            if(!hashmap.containsKey("size"))
            {
                i = 7 - Integer.parseInt(s.substring(1));
                hashmap.put("size", Integer.toString(i));
            }
            cprops.addToChain(s, hashmap);
            return;
        }
        if(s.equals("ul"))
        {
            if(pendingLI)
                endElement("li");
            skipText = true;
            cprops.addToChain(s, hashmap);
            i = new List(false, 10F);
            i.setListSymbol("\u2022");
            stack.push(i);
            return;
        }
        if(s.equals("ol"))
        {
            if(pendingLI)
                endElement("li");
            skipText = true;
            cprops.addToChain(s, hashmap);
            i = new List(true, 10F);
            stack.push(i);
            return;
        }
        if(s.equals("li"))
        {
            if(pendingLI)
                endElement("li");
            skipText = false;
            pendingLI = true;
            cprops.addToChain(s, hashmap);
            i = FactoryProperties.createListItem(cprops);
            stack.push(i);
            return;
        }
        if(s.equals("div") || s.equals("body"))
        {
            cprops.addToChain(s, hashmap);
            return;
        }
        if(s.equals("pre"))
        {
            if(!hashmap.containsKey("face"))
                hashmap.put("face", "Courier");
            cprops.addToChain(s, hashmap);
            isPRE = true;
            return;
        }
        if(s.equals("p"))
        {
            cprops.addToChain(s, hashmap);
            currentParagraph = FactoryProperties.createParagraph(hashmap);
            return;
        }
        if(s.equals("tr"))
        {
            if(pendingTR)
                endElement("tr");
            skipText = true;
            pendingTR = true;
            cprops.addToChain("tr", hashmap);
            return;
        }
        if(s.equals("td") || s.equals("th"))
        {
            if(pendingTD)
                endElement(s);
            skipText = false;
            pendingTD = true;
            cprops.addToChain("td", hashmap);
            stack.push(new IncCell(s, cprops));
            return;
        }
        if(s.equals("table"))
        {
            cprops.addToChain("table", hashmap);
            i = new IncTable(hashmap);
            stack.push(i);
            tableState.push(new boolean[] {
                pendingTR, pendingTD
            });
            pendingTR = pendingTD = false;
            skipText = true;
            return;
        }
    }

    public void endElement(String s)
    {
        if(!tagsSupported.containsKey(s))
            return;
        boolean flag;
        Object obj;
        Object obj1;
        Object obj2;
        boolean aflag[];
        int i;
        ArrayList arraylist;
        int j;
        Chunk chunk;
        try
        {
            String s1 = (String)FactoryProperties.followTags.get(s);
            if(s1 != null)
            {
                cprops.removeChain(s1);
                return;
            }
        }
        catch(Exception exception)
        {
            throw new ExceptionConverter(exception);
        }
        if(s.equals("font") || s.equals("span"))
        {
            cprops.removeChain(s);
            return;
        }
        if(s.equals("a"))
        {
            if(currentParagraph == null)
                currentParagraph = new Paragraph();
            flag = false;
            if(interfaceProps != null)
            {
                obj1 = (ALink)interfaceProps.get("alink_interface");
                if(obj1 != null)
                    flag = ((ALink) (obj1)).process(currentParagraph, cprops);
            }
            if(!flag)
            {
                obj1 = cprops.getProperty("href");
                if(obj1 != null)
                {
                    obj2 = currentParagraph.getChunks();
                    i = ((ArrayList) (obj2)).size();
                    for(j = 0; j < i; j++)
                    {
                        chunk = (Chunk)((ArrayList) (obj2)).get(j);
                        chunk.setAnchor(((String) (obj1)));
                    }

                }
            }
            obj1 = (Paragraph)stack.pop();
            obj2 = new Phrase();
            ((Phrase) (obj2)).add(currentParagraph);
            ((Paragraph) (obj1)).add(obj2);
            currentParagraph = ((Paragraph) (obj1));
            cprops.removeChain("a");
            return;
        }
        if(s.equals("br"))
            return;
        if(currentParagraph != null)
            if(stack.empty())
            {
                document.add(currentParagraph);
            } else
            {
                obj = stack.pop();
                if(obj instanceof TextElementArray)
                {
                    obj1 = (TextElementArray)obj;
                    ((TextElementArray) (obj1)).add(currentParagraph);
                }
                stack.push(obj);
            }
        currentParagraph = null;
        if(!s.equals("ul") && !s.equals("ol"))
            break MISSING_BLOCK_LABEL_476;
        if(pendingLI)
            endElement("li");
        skipText = false;
        cprops.removeChain(s);
        if(stack.empty())
            return;
        obj = stack.pop();
        if(!(obj instanceof List))
        {
            stack.push(obj);
            return;
        }
        if(stack.empty())
            document.add((Element)obj);
        else
            ((TextElementArray)stack.peek()).add(obj);
        return;
        if(!s.equals("li"))
            break MISSING_BLOCK_LABEL_655;
        pendingLI = false;
        skipText = true;
        cprops.removeChain(s);
        if(stack.empty())
            return;
        obj = stack.pop();
        if(!(obj instanceof ListItem))
        {
            stack.push(obj);
            return;
        }
        if(stack.empty())
        {
            document.add((Element)obj);
            return;
        }
        obj1 = stack.pop();
        if(!(obj1 instanceof List))
        {
            stack.push(obj1);
            return;
        }
        obj2 = (ListItem)obj;
        ((List)obj1).add(obj2);
        arraylist = ((ListItem) (obj2)).getChunks();
        if(!arraylist.isEmpty())
            ((ListItem) (obj2)).getListSymbol().setFont(((Chunk)arraylist.get(0)).getFont());
        stack.push(obj1);
        return;
        if(s.equals("div") || s.equals("body"))
        {
            cprops.removeChain(s);
            return;
        }
        if(s.equals("pre"))
        {
            cprops.removeChain(s);
            isPRE = false;
            return;
        }
        if(s.equals("p"))
        {
            cprops.removeChain(s);
            return;
        }
        if(s.equals("h1") || s.equals("h2") || s.equals("h3") || s.equals("h4") || s.equals("h5") || s.equals("h6"))
        {
            cprops.removeChain(s);
            return;
        }
        if(s.equals("table"))
        {
            if(pendingTR)
                endElement("tr");
            cprops.removeChain("table");
            obj = (IncTable)stack.pop();
            obj1 = ((IncTable) (obj)).buildTable();
            ((PdfPTable) (obj1)).setSplitRows(true);
            if(stack.empty())
                document.add(((Element) (obj1)));
            else
                ((TextElementArray)stack.peek()).add(obj1);
            aflag = (boolean[])tableState.pop();
            pendingTR = aflag[0];
            pendingTD = aflag[1];
            skipText = false;
            return;
        }
        if(s.equals("tr"))
        {
            if(pendingTD)
                endElement("td");
            pendingTR = false;
            cprops.removeChain("tr");
            obj = new ArrayList();
            obj1 = null;
            do
            {
                aflag = ((boolean []) (stack.pop()));
                if(aflag instanceof IncCell)
                    ((ArrayList) (obj)).add(((IncCell)aflag).getCell());
            } while(!(aflag instanceof IncTable));
            obj1 = (IncTable)aflag;
            ((IncTable) (obj1)).addCols(((ArrayList) (obj)));
            ((IncTable) (obj1)).endRow();
            stack.push(obj1);
            skipText = true;
            return;
        }
        if(s.equals("td") || s.equals("th"))
        {
            pendingTD = false;
            cprops.removeChain("td");
            skipText = true;
            return;
        }
    }

    public void text(String s)
    {
        if(skipText)
            return;
        String s1 = s;
        if(isPRE)
        {
            if(currentParagraph == null)
                currentParagraph = FactoryProperties.createParagraph(cprops);
            Chunk chunk = factoryProperties.createChunk(s1, cprops);
            currentParagraph.add(chunk);
            return;
        }
        if(s1.trim().length() == 0 && s1.indexOf(' ') < 0)
            return;
        StringBuffer stringbuffer = new StringBuffer();
        int i = s1.length();
        boolean flag = false;
        for(int j = 0; j < i; j++)
        {
            char c;
            switch(c = s1.charAt(j))
            {
            case 9: // '\t'
            case 13: // '\r'
                break;

            case 32: // ' '
                if(!flag)
                    stringbuffer.append(c);
                break;

            case 10: // '\n'
                if(j > 0)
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

        if(currentParagraph == null)
            currentParagraph = FactoryProperties.createParagraph(cprops);
        Chunk chunk1 = factoryProperties.createChunk(stringbuffer.toString(), cprops);
        currentParagraph.add(chunk1);
    }

    public boolean add(Element element)
        throws DocumentException
    {
        objectList.add(element);
        return true;
    }

    public void clearTextWrap()
        throws DocumentException
    {
    }

    public void close()
    {
    }

    public boolean newPage()
    {
        return true;
    }

    public void open()
    {
    }

    public void resetFooter()
    {
    }

    public void resetHeader()
    {
    }

    public void resetPageCount()
    {
    }

    public void setFooter(HeaderFooter headerfooter)
    {
    }

    public void setHeader(HeaderFooter headerfooter)
    {
    }

    public boolean setMarginMirroring(boolean flag)
    {
        return true;
    }

    public boolean setMargins(float f, float f1, float f2, float f3)
    {
        return true;
    }

    public void setPageCount(int i)
    {
    }

    public boolean setPageSize(Rectangle rectangle)
    {
        return true;
    }

    /**
     * @deprecated Method lengthParse is deprecated
     */

    private static float lengthParse(String s, int i)
    {
        if(s == null)
            return -1F;
        if(s.endsWith("%"))
        {
            float f = Float.parseFloat(s.substring(0, s.length() - 1));
            return f;
        }
        if(s.endsWith("px"))
        {
            float f1 = Float.parseFloat(s.substring(0, s.length() - 2));
            return f1;
        } else
        {
            int j = Integer.parseInt(s);
            return ((float)j / (float)i) * 100F;
        }
    }

    protected ArrayList objectList;
    protected DocListener document;
    private Paragraph currentParagraph;
    private ChainedProperties cprops;
    private Stack stack;
    private boolean pendingTR;
    private boolean pendingTD;
    private boolean pendingLI;
    private StyleSheet style;
    private boolean isPRE;
    private Stack tableState;
    private boolean skipText;
    private HashMap interfaceProps;
    private FactoryProperties factoryProperties;
    public static final String tagsSupportedString = "ol ul li a pre font span br p div body table td th tr i b u sub sup em strong s strike h1 h2 h3 h4 h5 h6 img hr";
    public static final HashMap tagsSupported;

    static 
    {
        tagsSupported = new HashMap();
        for(StringTokenizer stringtokenizer = new StringTokenizer("ol ul li a pre font span br p div body table td th tr i b u sub sup em strong s strike h1 h2 h3 h4 h5 h6 img hr"); stringtokenizer.hasMoreTokens(); tagsSupported.put(stringtokenizer.nextToken(), null));
    }
}
