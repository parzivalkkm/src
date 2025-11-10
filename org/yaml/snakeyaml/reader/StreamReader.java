// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StreamReader.java

package org.yaml.snakeyaml.reader;

import java.io.*;
import java.util.Arrays;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.scanner.Constant;

// Referenced classes of package org.yaml.snakeyaml.reader:
//            ReaderException

public class StreamReader
{

    public StreamReader(String stream)
    {
        this(((Reader) (new StringReader(stream))));
        name = "'string'";
    }

    public StreamReader(Reader reader)
    {
        pointer = 0;
        index = 0;
        line = 0;
        column = 0;
        if(reader == null)
        {
            throw new NullPointerException("Reader must be provided.");
        } else
        {
            name = "'reader'";
            dataWindow = new int[0];
            dataLength = 0;
            stream = reader;
            eof = false;
            buffer = new char[1025];
            return;
        }
    }

    public static boolean isPrintable(String data)
    {
        int length = data.length();
        int codePoint;
        for(int offset = 0; offset < length; offset += Character.charCount(codePoint))
        {
            codePoint = data.codePointAt(offset);
            if(!isPrintable(codePoint))
                return false;
        }

        return true;
    }

    public static boolean isPrintable(int c)
    {
        return c >= 32 && c <= 126 || c == 9 || c == 10 || c == 13 || c == 133 || c >= 160 && c <= 55295 || c >= 57344 && c <= 65533 || c >= 0x10000 && c <= 0x10ffff;
    }

    public Mark getMark()
    {
        return new Mark(name, index, line, column, dataWindow, pointer);
    }

    public void forward()
    {
        forward(1);
    }

    public void forward(int length)
    {
        for(int i = 0; i < length && ensureEnoughData(); i++)
        {
            int c = dataWindow[pointer++];
            index++;
            if(Constant.LINEBR.has(c) || c == 13 && ensureEnoughData() && dataWindow[pointer] != 10)
            {
                line++;
                column = 0;
                continue;
            }
            if(c != 65279)
                column++;
        }

    }

    public int peek()
    {
        return ensureEnoughData() ? dataWindow[pointer] : 0;
    }

    public int peek(int index)
    {
        return ensureEnoughData(index) ? dataWindow[pointer + index] : 0;
    }

    public String prefix(int length)
    {
        if(length == 0)
            return "";
        if(ensureEnoughData(length))
            return new String(dataWindow, pointer, length);
        else
            return new String(dataWindow, pointer, Math.min(length, dataLength - pointer));
    }

    public String prefixForward(int length)
    {
        String prefix = prefix(length);
        pointer += length;
        index += length;
        column += length;
        return prefix;
    }

    private boolean ensureEnoughData()
    {
        return ensureEnoughData(0);
    }

    private boolean ensureEnoughData(int size)
    {
        if(!eof && pointer + size >= dataLength)
            update();
        return pointer + size < dataLength;
    }

    private void update()
    {
        try
        {
            int read = stream.read(buffer, 0, 1024);
            if(read > 0)
            {
                int cpIndex = dataLength - pointer;
                dataWindow = Arrays.copyOfRange(dataWindow, pointer, dataLength + read);
                if(Character.isHighSurrogate(buffer[read - 1]))
                    if(stream.read(buffer, read, 1) == -1)
                        eof = true;
                    else
                        read++;
                int nonPrintable = 32;
                for(int i = 0; i < read;)
                {
                    int codePoint = Character.codePointAt(buffer, i);
                    dataWindow[cpIndex] = codePoint;
                    if(isPrintable(codePoint))
                    {
                        i += Character.charCount(codePoint);
                    } else
                    {
                        nonPrintable = codePoint;
                        i = read;
                    }
                    cpIndex++;
                }

                dataLength = cpIndex;
                pointer = 0;
                if(nonPrintable != 32)
                    throw new ReaderException(name, cpIndex - 1, nonPrintable, "special characters are not allowed");
            } else
            {
                eof = true;
            }
        }
        catch(IOException ioe)
        {
            throw new YAMLException(ioe);
        }
    }

    public int getColumn()
    {
        return column;
    }

    public int getIndex()
    {
        return index;
    }

    public int getLine()
    {
        return line;
    }

    private String name;
    private final Reader stream;
    private int dataWindow[];
    private int dataLength;
    private int pointer;
    private boolean eof;
    private int index;
    private int line;
    private int column;
    private final char buffer[];
    private static final int BUFFER_SIZE = 1025;
}
