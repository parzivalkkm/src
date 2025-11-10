// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotnetClassSource.java

package soot.dotnet;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.dotnet.proto.ProtoAssemblyAllTypes;
import soot.dotnet.types.DotnetBasicTypes;
import soot.dotnet.types.DotnetFakeLdFtnType;
import soot.dotnet.types.DotnetType;
import soot.dotnet.types.DotnetTypeFactory;
import soot.javaToJimple.IInitialResolver;
import soot.options.Options;

// Referenced classes of package soot.dotnet:
//            AssemblyFile

public class DotnetClassSource extends ClassSource
{

    public DotnetClassSource(String className, File path)
    {
        super(className);
        if(className.equals("Fake.LdFtn"))
            return;
        if(!(path instanceof AssemblyFile))
        {
            throw new RuntimeException("Given File object is no assembly file!");
        } else
        {
            assemblyFile = (AssemblyFile)path;
            return;
        }
    }

    public soot.javaToJimple.IInitialResolver.Dependencies resolve(SootClass sc)
    {
        if(sc.getName().equals("Fake.LdFtn"))
            return DotnetFakeLdFtnType.resolve(sc);
        if(Options.v().verbose())
            logger.info((new StringBuilder()).append("resolving ").append(className).append(" type definition from file ").append(assemblyFile.getPath()).toString());
        resolveSignatureDependencies();
        soot.dotnet.proto.ProtoAssemblyAllTypes.TypeDefinition typeDefinition = assemblyFile.getTypeDefinition(sc.getName());
        DotnetType dotnetType = new DotnetType(typeDefinition, assemblyFile);
        return dotnetType.resolveSootClass(sc);
    }

    private void resolveSignatureDependencies()
    {
        List allModuleTypesList = assemblyFile.getAllReferencedModuleTypes();
        Iterator iterator = allModuleTypesList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            String i = (String)iterator.next();
            Type st = DotnetTypeFactory.toSootType(i);
            String sootTypeName = st.toString();
            if(!Scene.v().containsClass(sootTypeName))
            {
                if((st instanceof PrimType) || (st instanceof VoidType))
                    continue;
                SootResolver.v().makeClassRef(sootTypeName);
            }
            SootResolver.v().resolveClass(sootTypeName, 2);
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dotnet/DotnetClassSource);
    protected AssemblyFile assemblyFile;

}
