// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaAttribute.java

package soot.xml;

import java.io.PrintWriter;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.tagkit.*;

// Referenced classes of package soot.xml:
//            PosColorAttribute

public class JavaAttribute
{

    public JavaAttribute()
    {
    }

    public int startLn()
    {
        return startLn;
    }

    public void startLn(int x)
    {
        startLn = x;
    }

    public ArrayList tags()
    {
        return tags;
    }

    public void addTag(Tag t)
    {
        ArrayList tags = this.tags;
        if(tags == null)
            this.tags = tags = new ArrayList();
        tags.add(t);
    }

    public ArrayList vbAttrs()
    {
        return vbAttrs;
    }

    public void addVbAttr(PosColorAttribute vbAttr)
    {
        ArrayList vbAttrs = this.vbAttrs;
        if(vbAttrs == null)
            this.vbAttrs = vbAttrs = new ArrayList();
        vbAttrs.add(vbAttr);
    }

    public boolean hasColorTag()
    {
label0:
        {
            if(tags == null)
                break label0;
            Iterator iterator = tags.iterator();
            Tag t;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                t = (Tag)iterator.next();
            } while(!(t instanceof ColorTag));
            return true;
        }
label1:
        {
            if(vbAttrs == null)
                break label1;
            Iterator iterator1 = vbAttrs.iterator();
            PosColorAttribute t;
            do
            {
                if(!iterator1.hasNext())
                    break label1;
                t = (PosColorAttribute)iterator1.next();
            } while(!t.hasColor());
            return true;
        }
        return false;
    }

    private void printAttributeTag(Tag t)
    {
        if(t instanceof LineNumberTag)
        {
            int lnNum = ((LineNumberTag)t).getLineNumber();
            printJavaLnAttr(lnNum, lnNum);
        } else
        if(t instanceof JimpleLineNumberTag)
        {
            JimpleLineNumberTag jlnTag = (JimpleLineNumberTag)t;
            printJimpleLnAttr(jlnTag.getStartLineNumber(), jlnTag.getEndLineNumber());
        } else
        if(t instanceof LinkTag)
        {
            LinkTag lt = (LinkTag)t;
            Host h = lt.getLink();
            printLinkAttr(formatForXML(lt.toString()), getJimpleLnOfHost(h), getJavaLnOfHost(h), lt.getClassName());
        } else
        if(t instanceof StringTag)
            printTextAttr(formatForXML(((StringTag)t).toString()));
        else
        if(t instanceof SourcePositionTag)
        {
            SourcePositionTag pt = (SourcePositionTag)t;
            printSourcePositionAttr(pt.getStartOffset(), pt.getEndOffset());
        } else
        if(t instanceof PositionTag)
        {
            PositionTag pt = (PositionTag)t;
            printJimplePositionAttr(pt.getStartOffset(), pt.getEndOffset());
        } else
        if(t instanceof ColorTag)
        {
            ColorTag ct = (ColorTag)t;
            printColorAttr(ct.getRed(), ct.getGreen(), ct.getBlue(), ct.isForeground());
        } else
        {
            printTextAttr(t.toString());
        }
    }

    private void printJavaLnAttr(int start_ln, int end_ln)
    {
        writerOut.println((new StringBuilder()).append("<javaStartLn>").append(start_ln).append("</javaStartLn>").toString());
        writerOut.println((new StringBuilder()).append("<javaEndLn>").append(end_ln).append("</javaEndLn>").toString());
    }

    private void printJimpleLnAttr(int start_ln, int end_ln)
    {
        writerOut.println((new StringBuilder()).append("<jimpleStartLn>").append(start_ln).append("</jimpleStartLn>").toString());
        writerOut.println((new StringBuilder()).append("<jimpleEndLn>").append(end_ln).append("</jimpleEndLn>").toString());
    }

    private void printTextAttr(String text)
    {
        writerOut.println((new StringBuilder()).append("<text>").append(text).append("</text>").toString());
    }

    private void printLinkAttr(String label, int jimpleLink, int javaLink, String className)
    {
        writerOut.println("<link_attribute>");
        writerOut.println((new StringBuilder()).append("<link_label>").append(label).append("</link_label>").toString());
        writerOut.println((new StringBuilder()).append("<jimple_link>").append(jimpleLink).append("</jimple_link>").toString());
        writerOut.println((new StringBuilder()).append("<java_link>").append(javaLink).append("</java_link>").toString());
        writerOut.println((new StringBuilder()).append("<className>").append(className).append("</className>").toString());
        writerOut.println("</link_attribute>");
    }

    private void startPrintValBoxAttr()
    {
        writerOut.println("<value_box_attribute>");
    }

    private void printSourcePositionAttr(int start, int end)
    {
        writerOut.println((new StringBuilder()).append("<javaStartPos>").append(start).append("</javaStartPos>").toString());
        writerOut.println((new StringBuilder()).append("<javaEndPos>").append(end).append("</javaEndPos>").toString());
    }

    private void printJimplePositionAttr(int start, int end)
    {
        writerOut.println((new StringBuilder()).append("<jimpleStartPos>").append(start).append("</jimpleStartPos>").toString());
        writerOut.println((new StringBuilder()).append("<jimpleEndPos>").append(end).append("</jimpleEndPos>").toString());
    }

    private void printColorAttr(int r, int g, int b, boolean fg)
    {
        writerOut.println((new StringBuilder()).append("<red>").append(r).append("</red>").toString());
        writerOut.println((new StringBuilder()).append("<green>").append(g).append("</green>").toString());
        writerOut.println((new StringBuilder()).append("<blue>").append(b).append("</blue>").toString());
        writerOut.println(fg ? "<fg>1</fg>" : "<fg>0</fg>");
    }

    private void endPrintValBoxAttr()
    {
        writerOut.println("</value_box_attribute>");
    }

    public void printAllTags(PrintWriter writer)
    {
        writerOut = writer;
        if(tags != null)
        {
            Tag t;
            for(Iterator iterator = tags.iterator(); iterator.hasNext(); printAttributeTag(t))
                t = (Tag)iterator.next();

        }
        if(vbAttrs != null)
        {
            Iterator iterator1 = vbAttrs.iterator();
            do
            {
                if(!iterator1.hasNext())
                    break;
                PosColorAttribute attr = (PosColorAttribute)iterator1.next();
                if(attr.hasColor())
                {
                    startPrintValBoxAttr();
                    printSourcePositionAttr(attr.javaStartPos(), attr.javaEndPos());
                    printJimplePositionAttr(attr.jimpleStartPos(), attr.jimpleEndPos());
                    endPrintValBoxAttr();
                }
            } while(true);
        }
    }

    public void printInfoTags(PrintWriter writer)
    {
        writerOut = writer;
        Tag t;
        for(Iterator iterator = tags.iterator(); iterator.hasNext(); printAttributeTag(t))
            t = (Tag)iterator.next();

    }

    private String formatForXML(String in)
    {
        in = in.replaceAll("<", "&lt;");
        in = in.replaceAll(">", "&gt;");
        in = in.replaceAll("&", "&amp;");
        return in;
    }

    private int getJavaLnOfHost(Host h)
    {
        for(Iterator iterator = h.getTags().iterator(); iterator.hasNext();)
        {
            Tag t = (Tag)iterator.next();
            if(t instanceof SourceLnPosTag)
                return ((SourceLnPosTag)t).startLn();
            if(t instanceof LineNumberTag)
                return ((LineNumberTag)t).getLineNumber();
        }

        return 0;
    }

    private int getJimpleLnOfHost(Host h)
    {
        for(Iterator iterator = h.getTags().iterator(); iterator.hasNext();)
        {
            Tag t = (Tag)iterator.next();
            if(t instanceof JimpleLineNumberTag)
                return ((JimpleLineNumberTag)t).getStartLineNumber();
        }

        return 0;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/xml/JavaAttribute);
    private int startLn;
    private ArrayList tags;
    private ArrayList vbAttrs;
    public PrintWriter writerOut;

}
