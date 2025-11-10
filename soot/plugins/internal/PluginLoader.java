// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PluginLoader.java

package soot.plugins.internal;

import java.io.File;
import java.io.PrintStream;
import java.security.InvalidParameterException;
import java.util.Iterator;
import java.util.List;
import javax.xml.bind.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.plugins.SootPhasePlugin;
import soot.plugins.model.*;

// Referenced classes of package soot.plugins.internal:
//            ReflectionClassLoadingStrategy, ClassLoadingStrategy

public class PluginLoader
{

    private static String[] appendEnabled(String options[])
    {
        String result[] = options;
        int i = result.length;
        for(int j = 0; j < i; j++)
        {
            String option = result[j];
            if("enabled".equals(option))
                return options;
        }

        result = new String[options.length + 1];
        result[0] = "enabled";
        System.arraycopy(options, 0, result, 1, options.length);
        return result;
    }

    private static String concat(String options[])
    {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        String as[] = options;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String option = as[j];
            if(first)
                first = false;
            else
                sb.append(' ');
            sb.append(option);
        }

        return sb.toString();
    }

    private static String getPackName(String phaseName)
    {
        if(!phaseName.contains("."))
            throw new RuntimeException((new StringBuilder()).append("Name of phase '").append(phaseName).append("'does not contain a dot.").toString());
        else
            return phaseName.substring(0, phaseName.indexOf('.'));
    }

    private static void handlePhasePlugin(PhasePluginDescription pluginDescription)
    {
        try
        {
            Object instance = loadStrategy.create(pluginDescription.getClassName());
            if(!(instance instanceof SootPhasePlugin))
                throw new RuntimeException((new StringBuilder()).append("The plugin class '").append(pluginDescription.getClassName()).append("' does not implement SootPhasePlugin.").toString());
            SootPhasePlugin phasePlugin = (SootPhasePlugin)instance;
            phasePlugin.setDescription(pluginDescription);
            String packName = getPackName(pluginDescription.getPhaseName());
            Transform transform = new Transform(pluginDescription.getPhaseName(), phasePlugin.getTransformer());
            transform.setDeclaredOptions(concat(appendEnabled(phasePlugin.getDeclaredOptions())));
            transform.setDefaultOptions(concat(phasePlugin.getDefaultOptions()));
            PackManager.v().getPack(packName).add(transform);
        }
        catch(ClassNotFoundException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to load plugin class for ").append(pluginDescription).append(".").toString(), e);
        }
        catch(InstantiationException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Failed to instanciate plugin class for ").append(pluginDescription).append(".").toString(), e);
        }
    }

    public static boolean load(String file)
    {
        File configFile = new File(file);
        if(!configFile.exists())
        {
            System.err.println((new StringBuilder()).append("The configuration file '").append(configFile).append("' does not exist.").toString());
            return false;
        }
        if(!configFile.canRead())
        {
            System.err.println((new StringBuilder()).append("Cannot read the configuration file '").append(configFile).append("'.").toString());
            return false;
        }
        Object root;
        try
        {
            JAXBContext context = JAXBContext.newInstance(new Class[] {
                soot/plugins/model/Plugins, soot/plugins/model/PluginDescription, soot/plugins/model/PhasePluginDescription
            });
            root = context.createUnmarshaller().unmarshal(configFile);
            if(!(root instanceof Plugins))
            {
                System.err.println((new StringBuilder()).append("Expected a root node of type Plugins got ").append(root.getClass()).toString());
                return false;
            }
        }
        catch(RuntimeException e)
        {
            System.err.println("Failed to load plugin correctly.");
            logger.error(e.getMessage(), e);
            return false;
        }
        catch(JAXBException e)
        {
            System.err.println((new StringBuilder()).append("An error occured while loading plugin configuration '").append(file).append("'.").toString());
            logger.error(e.getMessage(), e);
            return false;
        }
        loadPlugins((Plugins)root);
        return true;
    }

    public static void loadPlugins(Plugins plugins)
        throws RuntimeException
    {
        for(Iterator iterator = plugins.getPluginDescriptions().iterator(); iterator.hasNext();)
        {
            PluginDescription plugin = (PluginDescription)iterator.next();
            if(plugin instanceof PhasePluginDescription)
                handlePhasePlugin((PhasePluginDescription)plugin);
            else
                logger.debug((new StringBuilder()).append("[Warning] Unhandled plugin of type '").append(plugin.getClass()).append("'").toString());
        }

    }

    public static void setClassLoadingStrategy(ClassLoadingStrategy strategy)
    {
        if(strategy == null)
        {
            throw new InvalidParameterException("Class loading strategy is not allowed to be null.");
        } else
        {
            loadStrategy = strategy;
            return;
        }
    }

    private PluginLoader()
    {
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/plugins/internal/PluginLoader);
    private static ClassLoadingStrategy loadStrategy = new ReflectionClassLoadingStrategy();

}
