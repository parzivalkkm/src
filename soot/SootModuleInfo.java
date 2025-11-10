// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootModuleInfo.java

package soot;

import com.google.common.base.Optional;
import java.util.*;
import soot.dava.toolkits.base.misc.PackageNamer;
import soot.util.Chain;

// Referenced classes of package soot:
//            SootClass, Modifier, Scene, SootModuleResolver

public class SootModuleInfo extends SootClass
{

    public SootModuleInfo(String name, int modifiers, String moduleName)
    {
        super(name, modifiers, moduleName);
        modulePackages = new HashSet();
        requiredModules = new HashMap();
        exportedPackages = new HashMap();
        openedPackages = new HashMap();
    }

    public SootModuleInfo(String name, String moduleName)
    {
        this(name, moduleName, false);
    }

    public SootModuleInfo(String name, String moduleName, boolean isAutomatic)
    {
        super(name, moduleName);
        modulePackages = new HashSet();
        requiredModules = new HashMap();
        exportedPackages = new HashMap();
        openedPackages = new HashMap();
        isAutomaticModule = isAutomatic;
    }

    public boolean isAutomaticModule()
    {
        return isAutomaticModule;
    }

    public void setAutomaticModule(boolean automaticModule)
    {
        isAutomaticModule = automaticModule;
    }

    private Map getExportedPackages()
    {
        return exportedPackages;
    }

    private Map getOpenedPackages()
    {
        return openedPackages;
    }

    public Set getPublicExportedPackages()
    {
        Set publicExportedPackages = new HashSet();
        Iterator iterator = modulePackages.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String packaze = (String)iterator.next();
            if(exportsPackage(packaze, "EVERYONE_MODULE"))
                publicExportedPackages.add(packaze);
        } while(true);
        return publicExportedPackages;
    }

    public Set getPublicOpenedPackages()
    {
        Set publicOpenedPackages = new HashSet();
        Iterator iterator = modulePackages.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String packaze = (String)iterator.next();
            if(opensPackage(packaze, "EVERYONE_MODULE"))
                publicOpenedPackages.add(packaze);
        } while(true);
        return publicOpenedPackages;
    }

    public Map getRequiredModules()
    {
        return requiredModules;
    }

    public Map retrieveRequiredModules()
    {
        Map moduleInfos = requiredModules;
        if(isAutomaticModule)
        {
            Iterator iterator = Scene.v().getClasses().iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootClass sootClass = (SootClass)iterator.next();
                if((sootClass instanceof SootModuleInfo) && sootClass.moduleName != moduleName)
                    moduleInfos.put((SootModuleInfo)sootClass, Integer.valueOf(64));
            } while(true);
        }
        SootModuleInfo moduleInfo;
        for(Iterator iterator1 = moduleInfos.keySet().iterator(); iterator1.hasNext(); SootModuleResolver.v().resolveClass("module-info", 3, Optional.fromNullable(moduleInfo.moduleName)))
            moduleInfo = (SootModuleInfo)iterator1.next();

        return moduleInfos;
    }

    public transient void addExportedPackage(String packaze, String exportedToModules[])
    {
        List qualifiedExports;
        if(exportedToModules != null && exportedToModules.length > 0)
            qualifiedExports = Arrays.asList(exportedToModules);
        else
            qualifiedExports = Collections.singletonList("EVERYONE_MODULE");
        exportedPackages.put(PackageNamer.v().get_FixedPackageName(packaze).replace('/', '.'), qualifiedExports);
    }

    public transient void addOpenedPackage(String packaze, String openedToModules[])
    {
        List qualifiedOpens;
        if(openedToModules != null && openedToModules.length > 0)
            qualifiedOpens = Arrays.asList(openedToModules);
        else
            qualifiedOpens = Collections.singletonList("EVERYONE_MODULE");
        openedPackages.put(PackageNamer.v().get_FixedPackageName(packaze).replace('/', '.'), qualifiedOpens);
    }

    public String getModuleName()
    {
        return moduleName;
    }

    public boolean isConcrete()
    {
        return false;
    }

    public boolean isExportedByModule()
    {
        return true;
    }

    public boolean isExportedByModule(String toModule)
    {
        return true;
    }

    public boolean isOpenedByModule()
    {
        return true;
    }

    public boolean exportsPackagePublic(String packaze)
    {
        return exportsPackage(packaze, "EVERYONE_MODULE");
    }

    public boolean openPackagePublic(String packaze)
    {
        return opensPackage(packaze, "EVERYONE_MODULE");
    }

    public boolean opensPackage(String packaze, String toModule)
    {
        if("module-info".equalsIgnoreCase(packaze))
            return true;
        if(getModuleName().equals(toModule) || isAutomaticModule())
            return modulePackages.contains(packaze);
        List qualifiedOpens = (List)openedPackages.get(packaze);
        if(qualifiedOpens == null)
            return false;
        if(qualifiedOpens.contains("EVERYONE_MODULE"))
            return true;
        else
            return toModule != "EVERYONE_MODULE" && qualifiedOpens.contains(toModule);
    }

    public boolean exportsPackage(String packaze, String toModule)
    {
        if("module-info".equalsIgnoreCase(packaze))
            return true;
        if(getModuleName().equals(toModule) || isAutomaticModule())
            return modulePackages.contains(packaze);
        List qualifiedExport = (List)exportedPackages.get(packaze);
        if(qualifiedExport == null)
            return false;
        if(qualifiedExport.contains("EVERYONE_MODULE"))
            return true;
        else
            return toModule != "EVERYONE_MODULE" && qualifiedExport.contains(toModule);
    }

    public Set getRequiredPublicModules()
    {
        Set requiredPublic = new HashSet();
        Iterator iterator = requiredModules.entrySet().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            java.util.Map.Entry entry = (java.util.Map.Entry)iterator.next();
            if((((Integer)entry.getValue()).intValue() & 0x20) != 0)
                requiredPublic.add(entry.getKey());
        } while(true);
        return requiredPublic;
    }

    public void addModulePackage(String packageName)
    {
        modulePackages.add(packageName);
    }

    public boolean moduleContainsPackage(String packageName)
    {
        return modulePackages.contains(packageName);
    }

    public static final String MODULE_INFO_FILE = "module-info.class";
    public static final String MODULE_INFO = "module-info";
    private static final String ALL_MODULES = "EVERYONE_MODULE";
    private final HashSet modulePackages;
    private final Map requiredModules;
    private final Map exportedPackages;
    private final Map openedPackages;
    private boolean isAutomaticModule;
}
