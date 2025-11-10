// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DatasetReader.java

package org.jfree.data.xml;

import java.io.*;
import javax.xml.parsers.*;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.general.PieDataset;
import org.xml.sax.SAXException;

// Referenced classes of package org.jfree.data.xml:
//            PieDatasetHandler, CategoryDatasetHandler

public class DatasetReader
{

    public DatasetReader()
    {
    }

    public static PieDataset readPieDatasetFromXML(File file)
        throws IOException
    {
        InputStream in = new FileInputStream(file);
        return readPieDatasetFromXML(in);
    }

    public static PieDataset readPieDatasetFromXML(InputStream in)
        throws IOException
    {
        PieDataset result = null;
        SAXParserFactory factory = SAXParserFactory.newInstance();
        try
        {
            SAXParser parser = factory.newSAXParser();
            PieDatasetHandler handler = new PieDatasetHandler();
            parser.parse(in, handler);
            result = handler.getDataset();
        }
        catch(SAXException e)
        {
            System.out.println(e.getMessage());
        }
        catch(ParserConfigurationException e2)
        {
            System.out.println(e2.getMessage());
        }
        return result;
    }

    public static CategoryDataset readCategoryDatasetFromXML(File file)
        throws IOException
    {
        InputStream in = new FileInputStream(file);
        return readCategoryDatasetFromXML(in);
    }

    public static CategoryDataset readCategoryDatasetFromXML(InputStream in)
        throws IOException
    {
        CategoryDataset result = null;
        SAXParserFactory factory = SAXParserFactory.newInstance();
        try
        {
            SAXParser parser = factory.newSAXParser();
            CategoryDatasetHandler handler = new CategoryDatasetHandler();
            parser.parse(in, handler);
            result = handler.getDataset();
        }
        catch(SAXException e)
        {
            System.out.println(e.getMessage());
        }
        catch(ParserConfigurationException e2)
        {
            System.out.println(e2.getMessage());
        }
        return result;
    }
}
