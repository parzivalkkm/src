// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DescriptionGenerator.java

package org.jfree.xml.generator;

import java.io.*;
import java.net.URL;
import java.util.*;
import org.jfree.util.*;
import org.jfree.xml.generator.model.DescriptionModel;

// Referenced classes of package org.jfree.xml.generator:
//            DefaultModelReader, JavaSourceCollector, ModelWriter, SplittingModelWriter, 
//            ModelBuilder

public final class DescriptionGenerator
{

    public DescriptionGenerator()
    {
    }

    private static Properties loadProperties(URL propertyURL)
    {
        Properties p = new Properties();
        try
        {
            InputStream in = new BufferedInputStream(propertyURL.openStream());
            p.load(in);
            in.close();
        }
        catch(Exception e)
        {
            System.err.println("Unable to load properties from " + propertyURL);
        }
        return p;
    }

    public static void main(String args[])
        throws Exception
    {
        Log.getInstance().addTarget(new PrintStreamLogTarget());
        URL propertyURL = ObjectUtilities.getResourceRelative("generator.properties", org.jfree.xml.generator.DescriptionGenerator.class);
        if(args.length > 0)
        {
            File f = new File(args[0]);
            propertyURL = f.toURL();
        }
        Properties p = loadProperties(propertyURL);
        String handlerSource = p.getProperty("attributedefinition");
        if(handlerSource != null)
        {
            Properties handlers = loadProperties(new URL(propertyURL, handlerSource));
            ModelBuilder.getInstance().addAttributeHandlers(handlers);
        }
        String source = p.getProperty("sourcedirectory", ".");
        String target = p.getProperty("targetfile", "model.xml");
        DescriptionModel model = null;
        try
        {
            model = (new DefaultModelReader()).load(target);
        }
        catch(Exception e)
        {
            Log.debug("Unable to load default model. Ignoring...");
        }
        model = generate(source, p, model);
        model.prune();
        writeMultiFile(target, model);
        System.exit(0);
    }

    public static DescriptionModel generate(String source, Properties configuration, DescriptionModel model)
    {
        JavaSourceCollector jsc = new JavaSourceCollector(new File(source));
        Iterator it = configuration.keySet().iterator();
        do
        {
            if(!it.hasNext())
                break;
            String pName = (String)it.next();
            if(pName.startsWith("ignore.baseclass."))
                jsc.addIgnoredBaseClass(configuration.getProperty(pName));
            else
            if(pName.startsWith("ignore.package."))
                jsc.addIgnoredPackage(configuration.getProperty(pName));
        } while(true);
        jsc.collectFiles();
        return ModelBuilder.getInstance().buildModel(jsc, model);
    }

    public static void writeSingleFile(String target, DescriptionModel model)
        throws IOException
    {
        Log.debug("Writing ...");
        ModelWriter writer = new ModelWriter();
        writer.setModel(model);
        Writer w = new BufferedWriter(new FileWriter(target));
        writer.write(w);
        w.close();
    }

    public static void writeMultiFile(String target, DescriptionModel model)
        throws IOException
    {
        Log.debug("Writing multiple files ...");
        SplittingModelWriter writer = new SplittingModelWriter();
        writer.setModel(model);
        writer.write(target);
    }
}
