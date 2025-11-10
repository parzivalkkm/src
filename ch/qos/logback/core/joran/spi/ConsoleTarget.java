// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConsoleTarget.java

package ch.qos.logback.core.joran.spi;

import java.io.*;

public final class ConsoleTarget extends Enum
{

    public static ConsoleTarget[] values()
    {
        return (ConsoleTarget[])$VALUES.clone();
    }

    public static ConsoleTarget valueOf(String name)
    {
        return (ConsoleTarget)Enum.valueOf(ch/qos/logback/core/joran/spi/ConsoleTarget, name);
    }

    public static ConsoleTarget findByName(String name)
    {
        ConsoleTarget aconsoletarget[] = values();
        int i = aconsoletarget.length;
        for(int j = 0; j < i; j++)
        {
            ConsoleTarget target = aconsoletarget[j];
            if(target.name.equalsIgnoreCase(name))
                return target;
        }

        return null;
    }

    private ConsoleTarget(String s, int i, String name, OutputStream stream)
    {
        super(s, i);
        this.name = name;
        this.stream = stream;
    }

    public String getName()
    {
        return name;
    }

    public OutputStream getStream()
    {
        return stream;
    }

    public String toString()
    {
        return name;
    }

    private static ConsoleTarget[] $values()
    {
        return (new ConsoleTarget[] {
            SystemOut, SystemErr
        });
    }

    public static final ConsoleTarget SystemOut = new ConsoleTarget("SystemOut", 0, "System.out", new OutputStream() {

        public void write(int b)
            throws IOException
        {
            System.out.write(b);
        }

        public void write(byte b[])
            throws IOException
        {
            System.out.write(b);
        }

        public void write(byte b[], int off, int len)
            throws IOException
        {
            System.out.write(b, off, len);
        }

        public void flush()
            throws IOException
        {
            System.out.flush();
        }

    }
);
    public static final ConsoleTarget SystemErr = new ConsoleTarget("SystemErr", 1, "System.err", new OutputStream() {

        public void write(int b)
            throws IOException
        {
            System.err.write(b);
        }

        public void write(byte b[])
            throws IOException
        {
            System.err.write(b);
        }

        public void write(byte b[], int off, int len)
            throws IOException
        {
            System.err.write(b, off, len);
        }

        public void flush()
            throws IOException
        {
            System.err.flush();
        }

    }
);
    private final String name;
    private final OutputStream stream;
    private static final ConsoleTarget $VALUES[] = $values();

}
