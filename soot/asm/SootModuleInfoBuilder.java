// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootModuleInfoBuilder.java

package soot.asm;

import com.google.common.base.Optional;
import java.util.Map;
import org.objectweb.asm.ModuleVisitor;
import org.objectweb.asm.Opcodes;
import soot.*;

// Referenced classes of package soot.asm:
//            SootClassBuilder

public class SootModuleInfoBuilder extends ModuleVisitor
{

    public SootModuleInfoBuilder(String name, SootModuleInfo klass, SootClassBuilder scb)
    {
        super(0x80000);
        this.klass = klass;
        this.name = name;
        this.scb = scb;
    }

    public void visitRequire(String module, int access, String version)
    {
        soot.SootClass moduleInfo = SootModuleResolver.v().makeClassRef("module-info", Optional.of(module));
        klass.getRequiredModules().put((SootModuleInfo)moduleInfo, Integer.valueOf(access));
        scb.addDep(RefType.v(moduleInfo));
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        if(packaze != null)
            klass.addExportedPackage(packaze, modules);
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        if(packaze != null)
            klass.addOpenedPackage(packaze, modules);
    }

    private final SootClassBuilder scb;
    private final SootModuleInfo klass;
    private final String name;
}
