// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InfoflowResultComparator.java

package soot.jimple.infoflow.results.util;

import java.io.IOException;
import java.io.PrintStream;
import javax.xml.stream.XMLStreamException;
import soot.jimple.infoflow.results.xml.InfoflowResultsReader;
import soot.jimple.infoflow.results.xml.SerializedInfoflowResults;

public class InfoflowResultComparator
{

    public InfoflowResultComparator()
    {
    }

    public static InfoflowResultComparator v()
    {
        if(INSTANCE == null)
            INSTANCE = new InfoflowResultComparator();
        return INSTANCE;
    }

    public boolean resultEquals(String file1, String file2)
        throws XMLStreamException, IOException
    {
        InfoflowResultsReader rdr = new InfoflowResultsReader();
        SerializedInfoflowResults results1 = rdr.readResults(file1);
        SerializedInfoflowResults results2 = rdr.readResults(file2);
        return results1.equals(results2);
    }

    public static void main(String args[])
        throws XMLStreamException, IOException
    {
        if(args.length != 2)
        {
            System.err.println("Usage: InfoflowResultComparator <file1> <file2>");
            return;
        }
        if(v().resultEquals(args[0], args[1]))
            System.out.println("Files are equal");
        else
            System.out.println("Files are NOT equal");
    }

    private static InfoflowResultComparator INSTANCE = null;

}
