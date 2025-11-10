// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FileSourceFactory.java

package org.graphstream.stream.file;

import java.io.*;
import javax.xml.namespace.QName;
import javax.xml.stream.*;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;

// Referenced classes of package org.graphstream.stream.file:
//            FileSourceDGS1And2, FileSourceDGS, FileSourceGML, FileSourceTLP, 
//            FileSourcePajek, FileSourceDOT, FileSourceEdge, FileSourceLGL, 
//            FileSourceNCol, FileSourceGEXF, FileSourceGraphML, FileSource

public class FileSourceFactory
{

    public FileSourceFactory()
    {
    }

    public static FileSource sourceFor(String fileName)
        throws IOException
    {
        File file = new File(fileName);
        if(!file.isFile())
            throw new IOException((new StringBuilder()).append("not a regular file '").append(fileName).append("'").toString());
        if(!file.canRead())
            throw new IOException((new StringBuilder()).append("not a readable file '").append(fileName).append("'").toString());
        RandomAccessFile in = new RandomAccessFile(fileName, "r");
        byte b[] = new byte[10];
        int n = in.read(b, 0, 10);
        in.close();
        if(n >= 3 && b[0] == 68 && b[1] == 71 && b[2] == 83 && n >= 6 && b[3] == 48 && b[4] == 48)
        {
            if(b[5] == 49 || b[5] == 50)
                return new FileSourceDGS1And2();
            if(b[5] == 51 || b[5] == 52)
                return new FileSourceDGS();
        }
        if(n >= 7 && b[0] == 103 && b[1] == 114 && b[2] == 97 && b[3] == 112 && b[4] == 104 && b[5] == 32 && b[6] == 91)
            return new FileSourceGML();
        if(n >= 4 && b[0] == 40 && b[1] == 116 && b[2] == 108 && b[3] == 112)
            return new FileSourceTLP();
        String flc = fileName.toLowerCase();
        if(flc.endsWith(".dgs"))
            return new FileSourceDGS();
        if(flc.endsWith(".gml") || flc.endsWith(".dgml"))
            return new FileSourceGML();
        if(flc.endsWith(".net"))
            return new FileSourcePajek();
        if(!flc.endsWith(".chaco"))
            if(!flc.endsWith(".graph"));
        if(flc.endsWith(".dot"))
            return new FileSourceDOT();
        if(flc.endsWith(".edge"))
            return new FileSourceEdge();
        if(flc.endsWith(".lgl"))
            return new FileSourceLGL();
        if(flc.endsWith(".ncol"))
            return new FileSourceNCol();
        if(flc.endsWith(".tlp"))
            return new FileSourceTLP();
        if(flc.endsWith(".xml"))
        {
            String root = getXMLRootElement(fileName);
            if(root.equalsIgnoreCase("gexf"))
                return new FileSourceGEXF();
            else
                return new FileSourceGraphML();
        }
        if(flc.endsWith(".gexf"))
            return new FileSourceGEXF();
        else
            return null;
    }

    public static String getXMLRootElement(String fileName)
        throws IOException
    {
        FileReader stream = new FileReader(fileName);
        try
        {
            XMLEventReader reader = XMLInputFactory.newInstance().createXMLEventReader(stream);
            XMLEvent e;
            do
                e = reader.nextEvent();
            while(!e.isStartElement() && !e.isEndDocument());
            if(e.isEndDocument())
            {
                throw new IOException("document ended before catching root element");
            } else
            {
                String root = e.asStartElement().getName().getLocalPart();
                reader.close();
                stream.close();
                return root;
            }
        }
        catch(XMLStreamException ex)
        {
            throw new IOException(ex);
        }
        catch(FactoryConfigurationError ex)
        {
            throw new IOException(ex);
        }
    }
}
