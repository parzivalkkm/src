// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SplittingModelWriter.java

package org.jfree.xml.generator;

import java.io.*;
import java.util.*;
import org.jfree.io.IOUtils;
import org.jfree.util.HashNMap;
import org.jfree.util.Log;
import org.jfree.xml.generator.model.ClassDescription;
import org.jfree.xml.generator.model.DescriptionModel;
import org.jfree.xml.generator.model.ManualMappingInfo;
import org.jfree.xml.generator.model.MappingModel;
import org.jfree.xml.generator.model.MultiplexMappingInfo;
import org.jfree.xml.writer.XMLWriterSupport;

// Referenced classes of package org.jfree.xml.generator:
//            ModelWriter

public class SplittingModelWriter extends ModelWriter
{

    public SplittingModelWriter()
    {
    }

    public synchronized void write(String target)
        throws IOException
    {
        DescriptionModel model = getModel();
        sources = new ArrayList(Arrays.asList(model.getSources()));
        targetFile = new File(target);
        plainFileName = IOUtils.getInstance().stripFileExtension(targetFile.getName());
        extension = IOUtils.getInstance().getFileExtension(target);
        classDescriptionByPackage = new HashNMap();
        for(int i = 0; i < model.size(); i++)
        {
            ClassDescription cd = model.get(i);
            if(cd.getSource() == null)
            {
                String packageName = getPackage(cd.getObjectClass());
                String includeFileName = plainFileName + "-" + packageName + extension;
                classDescriptionByPackage.add(includeFileName, cd);
            } else
            {
                classDescriptionByPackage.add(cd.getSource(), cd);
            }
        }

        MappingModel mappingModel = model.getMappingModel();
        ManualMappingInfo manualMappings[] = mappingModel.getManualMapping();
        manualMappingByPackage = new HashNMap();
        for(int i = 0; i < manualMappings.length; i++)
        {
            ManualMappingInfo mapping = manualMappings[i];
            if(mapping.getSource() == null)
                manualMappingByPackage.add("", mapping);
            else
                manualMappingByPackage.add(mapping.getSource(), mapping);
        }

        MultiplexMappingInfo multiplexMappings[] = mappingModel.getMultiplexMapping();
        multiplexMappingByPackage = new HashNMap();
        for(int i = 0; i < multiplexMappings.length; i++)
        {
            MultiplexMappingInfo mapping = multiplexMappings[i];
            if(mapping.getSource() == null)
                multiplexMappingByPackage.add("", mapping);
            else
                multiplexMappingByPackage.add(mapping.getSource(), mapping);
        }

        Object keys[] = classDescriptionByPackage.keySet().toArray();
        for(int i = 0; i < keys.length; i++)
        {
            String includeFileName = (String)keys[i];
            if(!includeFileName.equals(""))
                writePackageFile(includeFileName);
        }

        writeMasterFile();
        manualMappingByPackage = null;
        multiplexMappingByPackage = null;
        classDescriptionByPackage = null;
        sources = null;
    }

    private void writePackageFile(String includeFileName)
        throws IOException
    {
        Iterator values = classDescriptionByPackage.getAll(includeFileName);
        Iterator manualMappings = manualMappingByPackage.getAll(includeFileName);
        Iterator multiplexMappings = multiplexMappingByPackage.getAll(includeFileName);
        if(!values.hasNext() && !manualMappings.hasNext() && !multiplexMappings.hasNext())
            return;
        Log.debug("Writing included file: " + includeFileName);
        sources.remove(includeFileName);
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(targetFile.getParentFile(), includeFileName)), "UTF-8"));
        writeXMLHeader(writer);
        writeStandardComment(writer, getModel().getModelComments());
        getWriterSupport().writeTag(writer, "objects");
        ClassDescription cd;
        for(; values.hasNext(); writeClassDescription(writer, cd))
            cd = (ClassDescription)values.next();

        ManualMappingInfo mi;
        for(; manualMappings.hasNext(); writeManualMapping(writer, mi))
            mi = (ManualMappingInfo)manualMappings.next();

        MultiplexMappingInfo mi;
        for(; multiplexMappings.hasNext(); writeMultiplexMapping(writer, mi))
            mi = (MultiplexMappingInfo)multiplexMappings.next();

        writeCloseComment(writer, getModel().getModelComments());
        getWriterSupport().writeCloseTag(writer, "objects");
        writer.close();
    }

    public static String getPackage(Class c)
    {
        String className = c.getName();
        int idx = className.lastIndexOf('.');
        if(idx <= 0)
            return "";
        else
            return className.substring(0, idx);
    }

    private void writeMasterFile()
        throws IOException
    {
        Log.debug("Writing master file: " + targetFile);
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(targetFile), "UTF-8"));
        writeXMLHeader(writer);
        writeStandardComment(writer, getModel().getModelComments());
        getWriterSupport().writeTag(writer, "objects");
        for(int i = 0; i < sources.size(); i++)
        {
            String includeFileName = (String)sources.get(i);
            if(!includeFileName.equals(""))
                writeTag(writer, "include", "src", includeFileName, getModel().getIncludeComment(includeFileName));
        }

        Object keys[] = classDescriptionByPackage.keySet().toArray();
        Arrays.sort(keys);
        for(int i = 0; i < keys.length; i++)
        {
            String includeFileName = (String)keys[i];
            if(!includeFileName.equals(""))
                writeTag(writer, "include", "src", includeFileName, getModel().getIncludeComment(includeFileName));
        }

        ClassDescription cd;
        for(Iterator values = classDescriptionByPackage.getAll(""); values.hasNext(); writeClassDescription(writer, cd))
            cd = (ClassDescription)values.next();

        ManualMappingInfo mi;
        for(Iterator manualMappings = manualMappingByPackage.getAll(""); manualMappings.hasNext(); writeManualMapping(writer, mi))
            mi = (ManualMappingInfo)manualMappings.next();

        MultiplexMappingInfo mi;
        for(Iterator multiplexMappings = multiplexMappingByPackage.getAll(""); multiplexMappings.hasNext(); writeMultiplexMapping(writer, mi))
            mi = (MultiplexMappingInfo)multiplexMappings.next();

        writeCloseComment(writer, getModel().getModelComments());
        getWriterSupport().writeCloseTag(writer, "objects");
        writer.close();
    }

    private HashNMap classDescriptionByPackage;
    private ArrayList sources;
    private File targetFile;
    private String extension;
    private String plainFileName;
    private HashNMap manualMappingByPackage;
    private HashNMap multiplexMappingByPackage;
}
