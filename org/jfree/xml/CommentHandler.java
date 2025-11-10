// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentHandler.java

package org.jfree.xml;

import java.util.ArrayList;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;

public class CommentHandler
    implements LexicalHandler
{

    public CommentHandler()
    {
    }

    public void startDTD(String name, String publicId, String systemId)
        throws SAXException
    {
        inDTD = true;
    }

    public void endDTD()
        throws SAXException
    {
        inDTD = false;
    }

    public void startEntity(String s)
        throws SAXException
    {
    }

    public void endEntity(String s)
        throws SAXException
    {
    }

    public void startCDATA()
        throws SAXException
    {
    }

    public void endCDATA()
        throws SAXException
    {
    }

    public void comment(char ch[], int start, int length)
        throws SAXException
    {
        if(!inDTD)
            comment.add(new String(ch, start, length));
    }

    public String[] getComments()
    {
        if(comment.isEmpty())
            return null;
        else
            return (String[])(String[])comment.toArray(new String[comment.size()]);
    }

    public void clearComments()
    {
        comment.clear();
    }

    public static final String OPEN_TAG_COMMENT = "parser.comment.open";
    public static final String CLOSE_TAG_COMMENT = "parser.comment.close";
    private final ArrayList comment = new ArrayList();
    private boolean inDTD;
}
