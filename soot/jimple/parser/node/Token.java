// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Token.java

package soot.jimple.parser.node;


// Referenced classes of package soot.jimple.parser.node:
//            Node

public abstract class Token extends Node
{

    public Token()
    {
    }

    public String getText()
    {
        return text;
    }

    public void setText(String text)
    {
        this.text = text;
    }

    public int getLine()
    {
        return line;
    }

    public void setLine(int line)
    {
        this.line = line;
    }

    public int getPos()
    {
        return pos;
    }

    public void setPos(int pos)
    {
        this.pos = pos;
    }

    public String toString()
    {
        return (new StringBuilder()).append(text).append(" ").toString();
    }

    void removeChild(Node child)
    {
        throw new RuntimeException("Not a child.");
    }

    void replaceChild(Node oldChild, Node newChild)
    {
        throw new RuntimeException("Not a child.");
    }

    private String text;
    private int line;
    private int pos;
}
