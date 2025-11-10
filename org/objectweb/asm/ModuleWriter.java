// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModuleWriter.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            ModuleVisitor, ByteVector, SymbolTable, Symbol

final class ModuleWriter extends ModuleVisitor
{

    ModuleWriter(SymbolTable symbolTable, int name, int access, int version)
    {
        super(0x90000);
        this.symbolTable = symbolTable;
        moduleNameIndex = name;
        moduleFlags = access;
        moduleVersionIndex = version;
    }

    public void visitMainClass(String mainClass)
    {
        mainClassIndex = symbolTable.addConstantClass(mainClass).index;
    }

    public void visitPackage(String packaze)
    {
        packageIndex.putShort(symbolTable.addConstantPackage(packaze).index);
        packageCount++;
    }

    public void visitRequire(String module, int access, String version)
    {
        requires.putShort(symbolTable.addConstantModule(module).index).putShort(access).putShort(version != null ? symbolTable.addConstantUtf8(version) : 0);
        requiresCount++;
    }

    public transient void visitExport(String packaze, int access, String modules[])
    {
        exports.putShort(symbolTable.addConstantPackage(packaze).index).putShort(access);
        if(modules == null)
        {
            exports.putShort(0);
        } else
        {
            exports.putShort(modules.length);
            String as[] = modules;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String module = as[j];
                exports.putShort(symbolTable.addConstantModule(module).index);
            }

        }
        exportsCount++;
    }

    public transient void visitOpen(String packaze, int access, String modules[])
    {
        opens.putShort(symbolTable.addConstantPackage(packaze).index).putShort(access);
        if(modules == null)
        {
            opens.putShort(0);
        } else
        {
            opens.putShort(modules.length);
            String as[] = modules;
            int i = as.length;
            for(int j = 0; j < i; j++)
            {
                String module = as[j];
                opens.putShort(symbolTable.addConstantModule(module).index);
            }

        }
        opensCount++;
    }

    public void visitUse(String service)
    {
        usesIndex.putShort(symbolTable.addConstantClass(service).index);
        usesCount++;
    }

    public transient void visitProvide(String service, String providers[])
    {
        provides.putShort(symbolTable.addConstantClass(service).index);
        provides.putShort(providers.length);
        String as[] = providers;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String provider = as[j];
            provides.putShort(symbolTable.addConstantClass(provider).index);
        }

        providesCount++;
    }

    public void visitEnd()
    {
    }

    int getAttributeCount()
    {
        return 1 + (packageCount <= 0 ? 0 : 1) + (mainClassIndex <= 0 ? 0 : 1);
    }

    int computeAttributesSize()
    {
        symbolTable.addConstantUtf8("Module");
        int size = 22 + requires.length + exports.length + opens.length + usesIndex.length + provides.length;
        if(packageCount > 0)
        {
            symbolTable.addConstantUtf8("ModulePackages");
            size += 8 + packageIndex.length;
        }
        if(mainClassIndex > 0)
        {
            symbolTable.addConstantUtf8("ModuleMainClass");
            size += 8;
        }
        return size;
    }

    void putAttributes(ByteVector output)
    {
        int moduleAttributeLength = 16 + requires.length + exports.length + opens.length + usesIndex.length + provides.length;
        output.putShort(symbolTable.addConstantUtf8("Module")).putInt(moduleAttributeLength).putShort(moduleNameIndex).putShort(moduleFlags).putShort(moduleVersionIndex).putShort(requiresCount).putByteArray(requires.data, 0, requires.length).putShort(exportsCount).putByteArray(exports.data, 0, exports.length).putShort(opensCount).putByteArray(opens.data, 0, opens.length).putShort(usesCount).putByteArray(usesIndex.data, 0, usesIndex.length).putShort(providesCount).putByteArray(provides.data, 0, provides.length);
        if(packageCount > 0)
            output.putShort(symbolTable.addConstantUtf8("ModulePackages")).putInt(2 + packageIndex.length).putShort(packageCount).putByteArray(packageIndex.data, 0, packageIndex.length);
        if(mainClassIndex > 0)
            output.putShort(symbolTable.addConstantUtf8("ModuleMainClass")).putInt(2).putShort(mainClassIndex);
    }

    private final SymbolTable symbolTable;
    private final int moduleNameIndex;
    private final int moduleFlags;
    private final int moduleVersionIndex;
    private int requiresCount;
    private final ByteVector requires = new ByteVector();
    private int exportsCount;
    private final ByteVector exports = new ByteVector();
    private int opensCount;
    private final ByteVector opens = new ByteVector();
    private int usesCount;
    private final ByteVector usesIndex = new ByteVector();
    private int providesCount;
    private final ByteVector provides = new ByteVector();
    private int packageCount;
    private final ByteVector packageIndex = new ByteVector();
    private int mainClassIndex;
}
