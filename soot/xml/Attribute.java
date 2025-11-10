// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Attribute.java

package soot.xml;

import java.io.PrintWriter;
import java.util.*;
import soot.tagkit.*;

// Referenced classes of package soot.xml:
//            LinkAttribute, StringAttribute, ColorAttribute

public class Attribute
{

    public Attribute()
    {
    }

    public ArrayList colors()
    {
        return colors;
    }

    public void addColor(ColorAttribute ca)
    {
        ArrayList colors = this.colors;
        if(colors == null)
            this.colors = colors = new ArrayList();
        colors.add(ca);
    }

    public void addText(StringAttribute s)
    {
        ArrayList texts = this.texts;
        if(texts == null)
            this.texts = texts = new ArrayList();
        texts.add(s);
    }

    public void addLink(LinkAttribute la)
    {
        ArrayList links = this.links;
        if(links == null)
            this.links = links = new ArrayList();
        links.add(la);
    }

    public int jimpleStartPos()
    {
        return jimpleStartPos;
    }

    public void jimpleStartPos(int x)
    {
        jimpleStartPos = x;
    }

    public int jimpleEndPos()
    {
        return jimpleEndPos;
    }

    public void jimpleEndPos(int x)
    {
        jimpleEndPos = x;
    }

    public int javaStartPos()
    {
        return javaStartPos;
    }

    public void javaStartPos(int x)
    {
        javaStartPos = x;
    }

    public int javaEndPos()
    {
        return javaEndPos;
    }

    public void javaEndPos(int x)
    {
        javaEndPos = x;
    }

    public int jimpleStartLn()
    {
        return jimpleStartLn;
    }

    public void jimpleStartLn(int x)
    {
        jimpleStartLn = x;
    }

    public int jimpleEndLn()
    {
        return jimpleEndLn;
    }

    public void jimpleEndLn(int x)
    {
        jimpleEndLn = x;
    }

    public int javaStartLn()
    {
        return javaStartLn;
    }

    public void javaStartLn(int x)
    {
        javaStartLn = x;
    }

    public int javaEndLn()
    {
        return javaEndLn;
    }

    public void javaEndLn(int x)
    {
        javaEndLn = x;
    }

    public boolean hasColor()
    {
        return colors != null;
    }

    public void addTag(Tag t)
    {
        if(t instanceof LineNumberTag)
        {
            int lnNum = ((LineNumberTag)t).getLineNumber();
            javaStartLn(lnNum);
            javaEndLn(lnNum);
        } else
        if(t instanceof JimpleLineNumberTag)
        {
            JimpleLineNumberTag jlnTag = (JimpleLineNumberTag)t;
            jimpleStartLn(jlnTag.getStartLineNumber());
            jimpleEndLn(jlnTag.getEndLineNumber());
        } else
        if(t instanceof SourceLnPosTag)
        {
            SourceLnPosTag jlnTag = (SourceLnPosTag)t;
            javaStartLn(jlnTag.startLn());
            javaEndLn(jlnTag.endLn());
            javaStartPos(jlnTag.startPos());
            javaEndPos(jlnTag.endPos());
        } else
        if(t instanceof LinkTag)
        {
            LinkTag lt = (LinkTag)t;
            Host h = lt.getLink();
            addLink(new LinkAttribute(lt.getInfo(), getJimpleLnOfHost(h), getJavaLnOfHost(h), lt.getClassName(), lt.getAnalysisType()));
        } else
        if(t instanceof StringTag)
        {
            StringTag st = (StringTag)t;
            addText(new StringAttribute(formatForXML(st.getInfo()), st.getAnalysisType()));
        } else
        if(t instanceof PositionTag)
        {
            PositionTag pt = (PositionTag)t;
            jimpleStartPos(pt.getStartOffset());
            jimpleEndPos(pt.getEndOffset());
        } else
        if(t instanceof ColorTag)
        {
            ColorTag ct = (ColorTag)t;
            addColor(new ColorAttribute(ct.getRed(), ct.getGreen(), ct.getBlue(), ct.isForeground(), ct.getAnalysisType()));
        } else
        {
            addText(new StringAttribute(t.toString(), t.getName()));
        }
    }

    private String formatForXML(String in)
    {
        in = in.replaceAll("<", "&lt;");
        in = in.replaceAll(">", "&gt;");
        in = in.replaceAll("&", "&amp;");
        in = in.replaceAll("\"", "&quot;");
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

    public String toString()
    {
        StringBuilder sb = new StringBuilder();
        sb.append("<srcPos sline=\"").append(javaStartLn());
        sb.append("\" eline=\"").append(javaEndLn());
        sb.append("\" spos=\"").append(javaStartPos());
        sb.append("\" epos=\"").append(javaEndPos()).append("\"/>");
        sb.append("<jmpPos sline=\"").append(jimpleStartLn());
        sb.append("\" eline=\"").append(jimpleEndLn());
        sb.append("\" spos=\"").append(jimpleStartPos());
        sb.append("\" epos=\"").append(jimpleEndPos()).append("\"/>");
        return sb.toString();
    }

    public boolean isEmpty()
    {
        return colors == null && texts == null && links == null;
    }

    public void print(PrintWriter writerOut)
    {
        if(isEmpty())
            return;
        writerOut.println("<attribute>");
        writerOut.println((new StringBuilder()).append("<srcPos sline=\"").append(javaStartLn()).append("\" eline=\"").append(javaEndLn()).append("\" spos=\"").append(javaStartPos()).append("\" epos=\"").append(javaEndPos()).append("\"/>").toString());
        writerOut.println((new StringBuilder()).append("<jmpPos sline=\"").append(jimpleStartLn()).append("\" eline=\"").append(jimpleEndLn()).append("\" spos=\"").append(jimpleStartPos()).append("\" epos=\"").append(jimpleEndPos()).append("\"/>").toString());
        if(colors != null)
        {
            ColorAttribute ca;
            for(Iterator iterator = colors.iterator(); iterator.hasNext(); writerOut.println((new StringBuilder()).append("<color r=\"").append(ca.red()).append("\" g=\"").append(ca.green()).append("\" b=\"").append(ca.blue()).append("\" fg=\"").append(ca.fg()).append("\" aType=\"").append(ca.analysisType()).append("\"/>").toString()))
                ca = (ColorAttribute)iterator.next();

        }
        if(texts != null)
        {
            StringAttribute sa;
            for(Iterator iterator1 = texts.iterator(); iterator1.hasNext(); writerOut.println((new StringBuilder()).append("<text info=\"").append(sa.info()).append("\" aType=\"").append(sa.analysisType()).append("\"/>").toString()))
                sa = (StringAttribute)iterator1.next();

        }
        if(links != null)
        {
            LinkAttribute la;
            for(Iterator iterator2 = links.iterator(); iterator2.hasNext(); writerOut.println((new StringBuilder()).append("<link label=\"").append(formatForXML(la.info())).append("\" jmpLink=\"").append(la.jimpleLink()).append("\" srcLink=\"").append(la.javaLink()).append("\" clssNm=\"").append(la.className()).append("\" aType=\"").append(la.analysisType()).append("\"/>").toString()))
                la = (LinkAttribute)iterator2.next();

        }
        writerOut.println("</attribute>");
    }

    private ArrayList colors;
    private ArrayList texts;
    private ArrayList links;
    private int jimpleStartPos;
    private int jimpleEndPos;
    private int javaStartPos;
    private int javaEndPos;
    private int javaStartLn;
    private int javaEndLn;
    private int jimpleStartLn;
    private int jimpleEndLn;
}
