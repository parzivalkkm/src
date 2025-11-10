// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PajekContext.java

package org.graphstream.stream.file.pajek;

import java.util.ArrayList;

class EdgeMatrix
{

    public EdgeMatrix(int size)
    {
        curLine = 0;
        mat = new boolean[size][size];
    }

    public int size()
    {
        return mat.length;
    }

    public boolean hasEdge(int line, int col)
    {
        return mat[line][col];
    }

    public void set(int line, int col, boolean value)
    {
        mat[line][col] = value;
    }

    public void addLine(ArrayList line)
    {
        if(curLine < mat.length)
            if(line.size() == mat.length)
            {
                for(int i = 0; i < mat.length; i++)
                    mat[curLine][i] = ((String)line.get(i)).equals("1");

                curLine++;
            } else
            if(line.size() == mat.length * mat.length)
            {
                int n = mat.length * mat.length;
                curLine = -1;
                for(int i = 0; i < n; i++)
                {
                    if(i % mat.length == 0)
                        curLine++;
                    mat[curLine][i - curLine * mat.length] = ((String)line.get(i)).equals("1");
                }

            }
    }

    public String toString()
    {
        StringBuffer buffer = new StringBuffer();
        for(int line = 0; line < mat.length; line++)
        {
            for(int col = 0; col < mat.length; col++)
                buffer.append(String.format("%s ", new Object[] {
                    mat[line][col] ? "1" : "0"
                }));

            buffer.append(String.format("%n", new Object[0]));
        }

        return buffer.toString();
    }

    protected boolean mat[][];
    protected int curLine;
}
