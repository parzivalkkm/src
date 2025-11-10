// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Comments.java

package org.jfree.xml.generator.model;


public class Comments
{

    public Comments(String openTagComment[], String closeTagComment[])
    {
        this.openTagComment = openTagComment;
        this.closeTagComment = closeTagComment;
    }

    public String[] getOpenTagComment()
    {
        return openTagComment;
    }

    public String[] getCloseTagComment()
    {
        return closeTagComment;
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append("Comments:={open=");
        if(openTagComment == null)
        {
            b.append("null");
        } else
        {
            b.append("{");
            for(int i = 0; i < openTagComment.length; i++)
            {
                b.append("[");
                b.append(openTagComment[i]);
                b.append("]");
            }

            b.append("}");
        }
        b.append(", close=");
        if(closeTagComment == null)
        {
            b.append("null");
        } else
        {
            b.append("{");
            for(int i = 0; i < closeTagComment.length; i++)
            {
                b.append("[");
                b.append(closeTagComment[i]);
                b.append("]");
            }

            b.append("}");
        }
        b.append("}");
        return b.toString();
    }

    private String openTagComment[];
    private String closeTagComment[];
}
