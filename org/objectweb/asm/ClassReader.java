// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassReader.java

package org.objectweb.asm;

import java.io.*;

// Referenced classes of package org.objectweb.asm:
//            ConstantDynamic, Attribute, Context, ClassVisitor, 
//            ModuleVisitor, RecordComponentVisitor, FieldVisitor, MethodWriter, 
//            MethodVisitor, AnnotationVisitor, Label, Handle, 
//            TypePath, Type, Opcodes

public class ClassReader
{

    public ClassReader(byte classFile[])
    {
        this(classFile, 0, classFile.length);
    }

    public ClassReader(byte classFileBuffer[], int classFileOffset, int classFileLength)
    {
        this(classFileBuffer, classFileOffset, true);
    }

    ClassReader(byte classFileBuffer[], int classFileOffset, boolean checkClassVersion)
    {
        this.classFileBuffer = classFileBuffer;
        b = classFileBuffer;
        if(checkClassVersion && readShort(classFileOffset + 6) > 64)
            throw new IllegalArgumentException((new StringBuilder()).append("Unsupported class file major version ").append(readShort(classFileOffset + 6)).toString());
        int constantPoolCount = readUnsignedShort(classFileOffset + 8);
        cpInfoOffsets = new int[constantPoolCount];
        constantUtf8Values = new String[constantPoolCount];
        int currentCpInfoIndex = 1;
        int currentCpInfoOffset = classFileOffset + 10;
        int currentMaxStringLength = 0;
        boolean hasBootstrapMethods = false;
        boolean hasConstantDynamic = false;
        while(currentCpInfoIndex < constantPoolCount) 
        {
            cpInfoOffsets[currentCpInfoIndex++] = currentCpInfoOffset + 1;
            int cpInfoSize;
            switch(classFileBuffer[currentCpInfoOffset])
            {
            case 3: // '\003'
            case 4: // '\004'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
                cpInfoSize = 5;
                break;

            case 17: // '\021'
                cpInfoSize = 5;
                hasBootstrapMethods = true;
                hasConstantDynamic = true;
                break;

            case 18: // '\022'
                cpInfoSize = 5;
                hasBootstrapMethods = true;
                break;

            case 5: // '\005'
            case 6: // '\006'
                cpInfoSize = 9;
                currentCpInfoIndex++;
                break;

            case 1: // '\001'
                cpInfoSize = 3 + readUnsignedShort(currentCpInfoOffset + 1);
                if(cpInfoSize > currentMaxStringLength)
                    currentMaxStringLength = cpInfoSize;
                break;

            case 15: // '\017'
                cpInfoSize = 4;
                break;

            case 7: // '\007'
            case 8: // '\b'
            case 16: // '\020'
            case 19: // '\023'
            case 20: // '\024'
                cpInfoSize = 3;
                break;

            case 2: // '\002'
            case 13: // '\r'
            case 14: // '\016'
            default:
                throw new IllegalArgumentException();
            }
            currentCpInfoOffset += cpInfoSize;
        }
        maxStringLength = currentMaxStringLength;
        header = currentCpInfoOffset;
        constantDynamicValues = hasConstantDynamic ? new ConstantDynamic[constantPoolCount] : null;
        bootstrapMethodOffsets = hasBootstrapMethods ? readBootstrapMethodsAttribute(currentMaxStringLength) : null;
    }

    public ClassReader(InputStream inputStream)
        throws IOException
    {
        this(readStream(inputStream, false));
    }

    public ClassReader(String className)
        throws IOException
    {
        this(readStream(ClassLoader.getSystemResourceAsStream((new StringBuilder()).append(className.replace('.', '/')).append(".class").toString()), true));
    }

    private static byte[] readStream(InputStream inputStream, boolean close)
        throws IOException
    {
        int bufferSize;
        if(inputStream == null)
            throw new IOException("Class not found");
        bufferSize = computeBufferSize(inputStream);
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte abyte0[];
        byte data[] = new byte[bufferSize];
        int bytesRead;
        int readCount;
        for(readCount = 0; (bytesRead = inputStream.read(data, 0, bufferSize)) != -1; readCount++)
            outputStream.write(data, 0, bytesRead);

        outputStream.flush();
        if(readCount != 1)
            break MISSING_BLOCK_LABEL_94;
        abyte0 = data;
        outputStream.close();
        if(close)
            inputStream.close();
        return abyte0;
        abyte0 = outputStream.toByteArray();
        outputStream.close();
        if(close)
            inputStream.close();
        return abyte0;
        Throwable throwable;
        throwable;
        outputStream.close();
          goto _L1
        Throwable throwable1;
        throwable1;
        throwable;
        throwable1;
        JVM INSTR pop2 ;
_L1:
        throw throwable;
        Exception exception;
        exception;
        if(close)
            inputStream.close();
        throw exception;
    }

    private static int computeBufferSize(InputStream inputStream)
        throws IOException
    {
        int expectedLength = inputStream.available();
        if(expectedLength < 256)
            return 4096;
        else
            return Math.min(expectedLength, 0x100000);
    }

    public int getAccess()
    {
        return readUnsignedShort(header);
    }

    public String getClassName()
    {
        return readClass(header + 2, new char[maxStringLength]);
    }

    public String getSuperName()
    {
        return readClass(header + 4, new char[maxStringLength]);
    }

    public String[] getInterfaces()
    {
        int currentOffset = header + 6;
        int interfacesCount = readUnsignedShort(currentOffset);
        String interfaces[] = new String[interfacesCount];
        if(interfacesCount > 0)
        {
            char charBuffer[] = new char[maxStringLength];
            for(int i = 0; i < interfacesCount; i++)
            {
                currentOffset += 2;
                interfaces[i] = readClass(currentOffset, charBuffer);
            }

        }
        return interfaces;
    }

    public void accept(ClassVisitor classVisitor, int parsingOptions)
    {
        accept(classVisitor, new Attribute[0], parsingOptions);
    }

    public void accept(ClassVisitor classVisitor, Attribute attributePrototypes[], int parsingOptions)
    {
        Context context = new Context();
        context.attributePrototypes = attributePrototypes;
        context.parsingOptions = parsingOptions;
        context.charBuffer = new char[maxStringLength];
        char charBuffer[] = context.charBuffer;
        int currentOffset = header;
        int accessFlags = readUnsignedShort(currentOffset);
        String thisClass = readClass(currentOffset + 2, charBuffer);
        String superClass = readClass(currentOffset + 4, charBuffer);
        String interfaces[] = new String[readUnsignedShort(currentOffset + 6)];
        currentOffset += 8;
        for(int i = 0; i < interfaces.length; i++)
        {
            interfaces[i] = readClass(currentOffset, charBuffer);
            currentOffset += 2;
        }

        int innerClassesOffset = 0;
        int enclosingMethodOffset = 0;
        String signature = null;
        String sourceFile = null;
        String sourceDebugExtension = null;
        int runtimeVisibleAnnotationsOffset = 0;
        int runtimeInvisibleAnnotationsOffset = 0;
        int runtimeVisibleTypeAnnotationsOffset = 0;
        int runtimeInvisibleTypeAnnotationsOffset = 0;
        int moduleOffset = 0;
        int modulePackagesOffset = 0;
        String moduleMainClass = null;
        String nestHostClass = null;
        int nestMembersOffset = 0;
        int permittedSubclassesOffset = 0;
        int recordOffset = 0;
        Attribute attributes = null;
        int currentAttributeOffset = getFirstAttributeOffset();
        for(int i = readUnsignedShort(currentAttributeOffset - 2); i > 0; i--)
        {
            String attributeName = readUTF8(currentAttributeOffset, charBuffer);
            int attributeLength = readInt(currentAttributeOffset + 2);
            currentAttributeOffset += 6;
            if("SourceFile".equals(attributeName))
                sourceFile = readUTF8(currentAttributeOffset, charBuffer);
            else
            if("InnerClasses".equals(attributeName))
                innerClassesOffset = currentAttributeOffset;
            else
            if("EnclosingMethod".equals(attributeName))
                enclosingMethodOffset = currentAttributeOffset;
            else
            if("NestHost".equals(attributeName))
                nestHostClass = readClass(currentAttributeOffset, charBuffer);
            else
            if("NestMembers".equals(attributeName))
                nestMembersOffset = currentAttributeOffset;
            else
            if("PermittedSubclasses".equals(attributeName))
                permittedSubclassesOffset = currentAttributeOffset;
            else
            if("Signature".equals(attributeName))
                signature = readUTF8(currentAttributeOffset, charBuffer);
            else
            if("RuntimeVisibleAnnotations".equals(attributeName))
                runtimeVisibleAnnotationsOffset = currentAttributeOffset;
            else
            if("RuntimeVisibleTypeAnnotations".equals(attributeName))
                runtimeVisibleTypeAnnotationsOffset = currentAttributeOffset;
            else
            if("Deprecated".equals(attributeName))
                accessFlags |= 0x20000;
            else
            if("Synthetic".equals(attributeName))
                accessFlags |= 0x1000;
            else
            if("SourceDebugExtension".equals(attributeName))
            {
                if(attributeLength > classFileBuffer.length - currentAttributeOffset)
                    throw new IllegalArgumentException();
                sourceDebugExtension = readUtf(currentAttributeOffset, attributeLength, new char[attributeLength]);
            } else
            if("RuntimeInvisibleAnnotations".equals(attributeName))
                runtimeInvisibleAnnotationsOffset = currentAttributeOffset;
            else
            if("RuntimeInvisibleTypeAnnotations".equals(attributeName))
                runtimeInvisibleTypeAnnotationsOffset = currentAttributeOffset;
            else
            if("Record".equals(attributeName))
            {
                recordOffset = currentAttributeOffset;
                accessFlags |= 0x10000;
            } else
            if("Module".equals(attributeName))
                moduleOffset = currentAttributeOffset;
            else
            if("ModuleMainClass".equals(attributeName))
                moduleMainClass = readClass(currentAttributeOffset, charBuffer);
            else
            if("ModulePackages".equals(attributeName))
                modulePackagesOffset = currentAttributeOffset;
            else
            if(!"BootstrapMethods".equals(attributeName))
            {
                Attribute attribute = readAttribute(attributePrototypes, attributeName, currentAttributeOffset, attributeLength, charBuffer, -1, null);
                attribute.nextAttribute = attributes;
                attributes = attribute;
            }
            currentAttributeOffset += attributeLength;
        }

        classVisitor.visit(readInt(cpInfoOffsets[1] - 7), accessFlags, thisClass, signature, superClass, interfaces);
        if((parsingOptions & 2) == 0 && (sourceFile != null || sourceDebugExtension != null))
            classVisitor.visitSource(sourceFile, sourceDebugExtension);
        if(moduleOffset != 0)
            readModuleAttributes(classVisitor, context, moduleOffset, modulePackagesOffset, moduleMainClass);
        if(nestHostClass != null)
            classVisitor.visitNestHost(nestHostClass);
        if(enclosingMethodOffset != 0)
        {
            String className = readClass(enclosingMethodOffset, charBuffer);
            int methodIndex = readUnsignedShort(enclosingMethodOffset + 2);
            String name = methodIndex != 0 ? readUTF8(cpInfoOffsets[methodIndex], charBuffer) : null;
            String type = methodIndex != 0 ? readUTF8(cpInfoOffsets[methodIndex] + 2, charBuffer) : null;
            classVisitor.visitOuterClass(className, name, type);
        }
        if(runtimeVisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(classVisitor.visitAnnotation(annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(classVisitor.visitAnnotation(annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeVisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(classVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(classVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        Attribute nextAttribute;
        for(; attributes != null; attributes = nextAttribute)
        {
            nextAttribute = attributes.nextAttribute;
            attributes.nextAttribute = null;
            classVisitor.visitAttribute(attributes);
        }

        if(nestMembersOffset != 0)
        {
            int numberOfNestMembers = readUnsignedShort(nestMembersOffset);
            for(int currentNestMemberOffset = nestMembersOffset + 2; numberOfNestMembers-- > 0; currentNestMemberOffset += 2)
                classVisitor.visitNestMember(readClass(currentNestMemberOffset, charBuffer));

        }
        if(permittedSubclassesOffset != 0)
        {
            int numberOfPermittedSubclasses = readUnsignedShort(permittedSubclassesOffset);
            for(int currentPermittedSubclassesOffset = permittedSubclassesOffset + 2; numberOfPermittedSubclasses-- > 0; currentPermittedSubclassesOffset += 2)
                classVisitor.visitPermittedSubclass(readClass(currentPermittedSubclassesOffset, charBuffer));

        }
        if(innerClassesOffset != 0)
        {
            int numberOfClasses = readUnsignedShort(innerClassesOffset);
            for(int currentClassesOffset = innerClassesOffset + 2; numberOfClasses-- > 0; currentClassesOffset += 8)
                classVisitor.visitInnerClass(readClass(currentClassesOffset, charBuffer), readClass(currentClassesOffset + 2, charBuffer), readUTF8(currentClassesOffset + 4, charBuffer), readUnsignedShort(currentClassesOffset + 6));

        }
        if(recordOffset != 0)
        {
            int recordComponentsCount = readUnsignedShort(recordOffset);
            for(recordOffset += 2; recordComponentsCount-- > 0; recordOffset = readRecordComponent(classVisitor, context, recordOffset));
        }
        int fieldsCount = readUnsignedShort(currentOffset);
        for(currentOffset += 2; fieldsCount-- > 0; currentOffset = readField(classVisitor, context, currentOffset));
        int methodsCount = readUnsignedShort(currentOffset);
        for(currentOffset += 2; methodsCount-- > 0; currentOffset = readMethod(classVisitor, context, currentOffset));
        classVisitor.visitEnd();
    }

    private void readModuleAttributes(ClassVisitor classVisitor, Context context, int moduleOffset, int modulePackagesOffset, String moduleMainClass)
    {
        char buffer[] = context.charBuffer;
        int currentOffset = moduleOffset;
        String moduleName = readModule(currentOffset, buffer);
        int moduleFlags = readUnsignedShort(currentOffset + 2);
        String moduleVersion = readUTF8(currentOffset + 4, buffer);
        currentOffset += 6;
        ModuleVisitor moduleVisitor = classVisitor.visitModule(moduleName, moduleFlags, moduleVersion);
        if(moduleVisitor == null)
            return;
        if(moduleMainClass != null)
            moduleVisitor.visitMainClass(moduleMainClass);
        if(modulePackagesOffset != 0)
        {
            int packageCount = readUnsignedShort(modulePackagesOffset);
            for(int currentPackageOffset = modulePackagesOffset + 2; packageCount-- > 0; currentPackageOffset += 2)
                moduleVisitor.visitPackage(readPackage(currentPackageOffset, buffer));

        }
        int requiresCount = readUnsignedShort(currentOffset);
        currentOffset += 2;
        while(requiresCount-- > 0) 
        {
            String requires = readModule(currentOffset, buffer);
            int requiresFlags = readUnsignedShort(currentOffset + 2);
            String requiresVersion = readUTF8(currentOffset + 4, buffer);
            currentOffset += 6;
            moduleVisitor.visitRequire(requires, requiresFlags, requiresVersion);
        }
        int exportsCount = readUnsignedShort(currentOffset);
        currentOffset += 2;
        String exports;
        int exportsFlags;
        String exportsTo[];
        for(; exportsCount-- > 0; moduleVisitor.visitExport(exports, exportsFlags, exportsTo))
        {
            exports = readPackage(currentOffset, buffer);
            exportsFlags = readUnsignedShort(currentOffset + 2);
            int exportsToCount = readUnsignedShort(currentOffset + 4);
            currentOffset += 6;
            exportsTo = null;
            if(exportsToCount == 0)
                continue;
            exportsTo = new String[exportsToCount];
            for(int i = 0; i < exportsToCount; i++)
            {
                exportsTo[i] = readModule(currentOffset, buffer);
                currentOffset += 2;
            }

        }

        int opensCount = readUnsignedShort(currentOffset);
        currentOffset += 2;
        String opens;
        int opensFlags;
        String opensTo[];
        for(; opensCount-- > 0; moduleVisitor.visitOpen(opens, opensFlags, opensTo))
        {
            opens = readPackage(currentOffset, buffer);
            opensFlags = readUnsignedShort(currentOffset + 2);
            int opensToCount = readUnsignedShort(currentOffset + 4);
            currentOffset += 6;
            opensTo = null;
            if(opensToCount == 0)
                continue;
            opensTo = new String[opensToCount];
            for(int i = 0; i < opensToCount; i++)
            {
                opensTo[i] = readModule(currentOffset, buffer);
                currentOffset += 2;
            }

        }

        int usesCount = readUnsignedShort(currentOffset);
        for(currentOffset += 2; usesCount-- > 0; currentOffset += 2)
            moduleVisitor.visitUse(readClass(currentOffset, buffer));

        int providesCount = readUnsignedShort(currentOffset);
        currentOffset += 2;
        while(providesCount-- > 0) 
        {
            String provides = readClass(currentOffset, buffer);
            int providesWithCount = readUnsignedShort(currentOffset + 2);
            currentOffset += 4;
            String providesWith[] = new String[providesWithCount];
            for(int i = 0; i < providesWithCount; i++)
            {
                providesWith[i] = readClass(currentOffset, buffer);
                currentOffset += 2;
            }

            moduleVisitor.visitProvide(provides, providesWith);
        }
        moduleVisitor.visitEnd();
    }

    private int readRecordComponent(ClassVisitor classVisitor, Context context, int recordComponentOffset)
    {
        char charBuffer[] = context.charBuffer;
        int currentOffset = recordComponentOffset;
        String name = readUTF8(currentOffset, charBuffer);
        String descriptor = readUTF8(currentOffset + 2, charBuffer);
        currentOffset += 4;
        String signature = null;
        int runtimeVisibleAnnotationsOffset = 0;
        int runtimeInvisibleAnnotationsOffset = 0;
        int runtimeVisibleTypeAnnotationsOffset = 0;
        int runtimeInvisibleTypeAnnotationsOffset = 0;
        Attribute attributes = null;
        int attributesCount = readUnsignedShort(currentOffset);
        int attributeLength;
        for(currentOffset += 2; attributesCount-- > 0; currentOffset += attributeLength)
        {
            String attributeName = readUTF8(currentOffset, charBuffer);
            attributeLength = readInt(currentOffset + 2);
            currentOffset += 6;
            if("Signature".equals(attributeName))
            {
                signature = readUTF8(currentOffset, charBuffer);
                continue;
            }
            if("RuntimeVisibleAnnotations".equals(attributeName))
            {
                runtimeVisibleAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeVisibleTypeAnnotations".equals(attributeName))
            {
                runtimeVisibleTypeAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeInvisibleAnnotations".equals(attributeName))
            {
                runtimeInvisibleAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeInvisibleTypeAnnotations".equals(attributeName))
            {
                runtimeInvisibleTypeAnnotationsOffset = currentOffset;
            } else
            {
                Attribute attribute = readAttribute(context.attributePrototypes, attributeName, currentOffset, attributeLength, charBuffer, -1, null);
                attribute.nextAttribute = attributes;
                attributes = attribute;
            }
        }

        RecordComponentVisitor recordComponentVisitor = classVisitor.visitRecordComponent(name, descriptor, signature);
        if(recordComponentVisitor == null)
            return currentOffset;
        if(runtimeVisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(recordComponentVisitor.visitAnnotation(annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(recordComponentVisitor.visitAnnotation(annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeVisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(recordComponentVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(recordComponentVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        Attribute nextAttribute;
        for(; attributes != null; attributes = nextAttribute)
        {
            nextAttribute = attributes.nextAttribute;
            attributes.nextAttribute = null;
            recordComponentVisitor.visitAttribute(attributes);
        }

        recordComponentVisitor.visitEnd();
        return currentOffset;
    }

    private int readField(ClassVisitor classVisitor, Context context, int fieldInfoOffset)
    {
        char charBuffer[] = context.charBuffer;
        int currentOffset = fieldInfoOffset;
        int accessFlags = readUnsignedShort(currentOffset);
        String name = readUTF8(currentOffset + 2, charBuffer);
        String descriptor = readUTF8(currentOffset + 4, charBuffer);
        currentOffset += 6;
        Object constantValue = null;
        String signature = null;
        int runtimeVisibleAnnotationsOffset = 0;
        int runtimeInvisibleAnnotationsOffset = 0;
        int runtimeVisibleTypeAnnotationsOffset = 0;
        int runtimeInvisibleTypeAnnotationsOffset = 0;
        Attribute attributes = null;
        int attributesCount = readUnsignedShort(currentOffset);
        int attributeLength;
        for(currentOffset += 2; attributesCount-- > 0; currentOffset += attributeLength)
        {
            String attributeName = readUTF8(currentOffset, charBuffer);
            attributeLength = readInt(currentOffset + 2);
            currentOffset += 6;
            if("ConstantValue".equals(attributeName))
            {
                int constantvalueIndex = readUnsignedShort(currentOffset);
                constantValue = constantvalueIndex != 0 ? readConst(constantvalueIndex, charBuffer) : null;
                continue;
            }
            if("Signature".equals(attributeName))
            {
                signature = readUTF8(currentOffset, charBuffer);
                continue;
            }
            if("Deprecated".equals(attributeName))
            {
                accessFlags |= 0x20000;
                continue;
            }
            if("Synthetic".equals(attributeName))
            {
                accessFlags |= 0x1000;
                continue;
            }
            if("RuntimeVisibleAnnotations".equals(attributeName))
            {
                runtimeVisibleAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeVisibleTypeAnnotations".equals(attributeName))
            {
                runtimeVisibleTypeAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeInvisibleAnnotations".equals(attributeName))
            {
                runtimeInvisibleAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeInvisibleTypeAnnotations".equals(attributeName))
            {
                runtimeInvisibleTypeAnnotationsOffset = currentOffset;
            } else
            {
                Attribute attribute = readAttribute(context.attributePrototypes, attributeName, currentOffset, attributeLength, charBuffer, -1, null);
                attribute.nextAttribute = attributes;
                attributes = attribute;
            }
        }

        FieldVisitor fieldVisitor = classVisitor.visitField(accessFlags, name, descriptor, signature, constantValue);
        if(fieldVisitor == null)
            return currentOffset;
        if(runtimeVisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(fieldVisitor.visitAnnotation(annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(fieldVisitor.visitAnnotation(annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeVisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(fieldVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(fieldVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        Attribute nextAttribute;
        for(; attributes != null; attributes = nextAttribute)
        {
            nextAttribute = attributes.nextAttribute;
            attributes.nextAttribute = null;
            fieldVisitor.visitAttribute(attributes);
        }

        fieldVisitor.visitEnd();
        return currentOffset;
    }

    private int readMethod(ClassVisitor classVisitor, Context context, int methodInfoOffset)
    {
        char charBuffer[] = context.charBuffer;
        int currentOffset = methodInfoOffset;
        context.currentMethodAccessFlags = readUnsignedShort(currentOffset);
        context.currentMethodName = readUTF8(currentOffset + 2, charBuffer);
        context.currentMethodDescriptor = readUTF8(currentOffset + 4, charBuffer);
        currentOffset += 6;
        int codeOffset = 0;
        int exceptionsOffset = 0;
        String exceptions[] = null;
        boolean synthetic = false;
        int signatureIndex = 0;
        int runtimeVisibleAnnotationsOffset = 0;
        int runtimeInvisibleAnnotationsOffset = 0;
        int runtimeVisibleParameterAnnotationsOffset = 0;
        int runtimeInvisibleParameterAnnotationsOffset = 0;
        int runtimeVisibleTypeAnnotationsOffset = 0;
        int runtimeInvisibleTypeAnnotationsOffset = 0;
        int annotationDefaultOffset = 0;
        int methodParametersOffset = 0;
        Attribute attributes = null;
        int attributesCount = readUnsignedShort(currentOffset);
        int attributeLength;
        for(currentOffset += 2; attributesCount-- > 0; currentOffset += attributeLength)
        {
            String attributeName = readUTF8(currentOffset, charBuffer);
            attributeLength = readInt(currentOffset + 2);
            currentOffset += 6;
            if("Code".equals(attributeName))
            {
                if((context.parsingOptions & 1) == 0)
                    codeOffset = currentOffset;
                continue;
            }
            if("Exceptions".equals(attributeName))
            {
                exceptionsOffset = currentOffset;
                exceptions = new String[readUnsignedShort(exceptionsOffset)];
                int currentExceptionOffset = exceptionsOffset + 2;
                for(int i = 0; i < exceptions.length; i++)
                {
                    exceptions[i] = readClass(currentExceptionOffset, charBuffer);
                    currentExceptionOffset += 2;
                }

                continue;
            }
            if("Signature".equals(attributeName))
            {
                signatureIndex = readUnsignedShort(currentOffset);
                continue;
            }
            if("Deprecated".equals(attributeName))
            {
                context.currentMethodAccessFlags |= 0x20000;
                continue;
            }
            if("RuntimeVisibleAnnotations".equals(attributeName))
            {
                runtimeVisibleAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeVisibleTypeAnnotations".equals(attributeName))
            {
                runtimeVisibleTypeAnnotationsOffset = currentOffset;
                continue;
            }
            if("AnnotationDefault".equals(attributeName))
            {
                annotationDefaultOffset = currentOffset;
                continue;
            }
            if("Synthetic".equals(attributeName))
            {
                synthetic = true;
                context.currentMethodAccessFlags |= 0x1000;
                continue;
            }
            if("RuntimeInvisibleAnnotations".equals(attributeName))
            {
                runtimeInvisibleAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeInvisibleTypeAnnotations".equals(attributeName))
            {
                runtimeInvisibleTypeAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeVisibleParameterAnnotations".equals(attributeName))
            {
                runtimeVisibleParameterAnnotationsOffset = currentOffset;
                continue;
            }
            if("RuntimeInvisibleParameterAnnotations".equals(attributeName))
            {
                runtimeInvisibleParameterAnnotationsOffset = currentOffset;
                continue;
            }
            if("MethodParameters".equals(attributeName))
            {
                methodParametersOffset = currentOffset;
            } else
            {
                Attribute attribute = readAttribute(context.attributePrototypes, attributeName, currentOffset, attributeLength, charBuffer, -1, null);
                attribute.nextAttribute = attributes;
                attributes = attribute;
            }
        }

        MethodVisitor methodVisitor = classVisitor.visitMethod(context.currentMethodAccessFlags, context.currentMethodName, context.currentMethodDescriptor, signatureIndex != 0 ? readUtf(signatureIndex, charBuffer) : null, exceptions);
        if(methodVisitor == null)
            return currentOffset;
        if(methodVisitor instanceof MethodWriter)
        {
            MethodWriter methodWriter = (MethodWriter)methodVisitor;
            if(methodWriter.canCopyMethodAttributes(this, synthetic, (context.currentMethodAccessFlags & 0x20000) != 0, readUnsignedShort(methodInfoOffset + 4), signatureIndex, exceptionsOffset))
            {
                methodWriter.setMethodAttributesSource(methodInfoOffset, currentOffset - methodInfoOffset);
                return currentOffset;
            }
        }
        if(methodParametersOffset != 0 && (context.parsingOptions & 2) == 0)
        {
            int parametersCount = readByte(methodParametersOffset);
            for(int currentParameterOffset = methodParametersOffset + 1; parametersCount-- > 0; currentParameterOffset += 4)
                methodVisitor.visitParameter(readUTF8(currentParameterOffset, charBuffer), readUnsignedShort(currentParameterOffset + 2));

        }
        if(annotationDefaultOffset != 0)
        {
            AnnotationVisitor annotationVisitor = methodVisitor.visitAnnotationDefault();
            readElementValue(annotationVisitor, annotationDefaultOffset, null, charBuffer);
            if(annotationVisitor != null)
                annotationVisitor.visitEnd();
        }
        if(runtimeVisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(methodVisitor.visitAnnotation(annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(methodVisitor.visitAnnotation(annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeVisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeVisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeVisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(methodVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, true), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeInvisibleTypeAnnotationsOffset != 0)
        {
            int numAnnotations = readUnsignedShort(runtimeInvisibleTypeAnnotationsOffset);
            String annotationDescriptor;
            for(int currentAnnotationOffset = runtimeInvisibleTypeAnnotationsOffset + 2; numAnnotations-- > 0; currentAnnotationOffset = readElementValues(methodVisitor.visitTypeAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, false), currentAnnotationOffset, true, charBuffer))
            {
                currentAnnotationOffset = readTypeAnnotationTarget(context, currentAnnotationOffset);
                annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                currentAnnotationOffset += 2;
            }

        }
        if(runtimeVisibleParameterAnnotationsOffset != 0)
            readParameterAnnotations(methodVisitor, context, runtimeVisibleParameterAnnotationsOffset, true);
        if(runtimeInvisibleParameterAnnotationsOffset != 0)
            readParameterAnnotations(methodVisitor, context, runtimeInvisibleParameterAnnotationsOffset, false);
        Attribute nextAttribute;
        for(; attributes != null; attributes = nextAttribute)
        {
            nextAttribute = attributes.nextAttribute;
            attributes.nextAttribute = null;
            methodVisitor.visitAttribute(attributes);
        }

        if(codeOffset != 0)
        {
            methodVisitor.visitCode();
            readCode(methodVisitor, context, codeOffset);
        }
        methodVisitor.visitEnd();
        return currentOffset;
    }

    private void readCode(MethodVisitor methodVisitor, Context context, int codeOffset)
    {
        int currentOffset = codeOffset;
        byte classBuffer[] = classFileBuffer;
        char charBuffer[] = context.charBuffer;
        int maxStack = readUnsignedShort(currentOffset);
        int maxLocals = readUnsignedShort(currentOffset + 2);
        int codeLength = readInt(currentOffset + 4);
        currentOffset += 8;
        if(codeLength > classFileBuffer.length - currentOffset)
            throw new IllegalArgumentException();
        int bytecodeStartOffset = currentOffset;
        int bytecodeEndOffset = currentOffset + codeLength;
        Label labels[] = context.currentMethodLabels = new Label[codeLength + 1];
        do
        {
            if(currentOffset >= bytecodeEndOffset)
                break;
            int bytecodeOffset = currentOffset - bytecodeStartOffset;
            int opcode = classBuffer[currentOffset] & 0xff;
            switch(opcode)
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 59: // ';'
            case 60: // '<'
            case 61: // '='
            case 62: // '>'
            case 63: // '?'
            case 64: // '@'
            case 65: // 'A'
            case 66: // 'B'
            case 67: // 'C'
            case 68: // 'D'
            case 69: // 'E'
            case 70: // 'F'
            case 71: // 'G'
            case 72: // 'H'
            case 73: // 'I'
            case 74: // 'J'
            case 75: // 'K'
            case 76: // 'L'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 83: // 'S'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            case 90: // 'Z'
            case 91: // '['
            case 92: // '\\'
            case 93: // ']'
            case 94: // '^'
            case 95: // '_'
            case 96: // '`'
            case 97: // 'a'
            case 98: // 'b'
            case 99: // 'c'
            case 100: // 'd'
            case 101: // 'e'
            case 102: // 'f'
            case 103: // 'g'
            case 104: // 'h'
            case 105: // 'i'
            case 106: // 'j'
            case 107: // 'k'
            case 108: // 'l'
            case 109: // 'm'
            case 110: // 'n'
            case 111: // 'o'
            case 112: // 'p'
            case 113: // 'q'
            case 114: // 'r'
            case 115: // 's'
            case 116: // 't'
            case 117: // 'u'
            case 118: // 'v'
            case 119: // 'w'
            case 120: // 'x'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 124: // '|'
            case 125: // '}'
            case 126: // '~'
            case 127: // '\177'
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 137: 
            case 138: 
            case 139: 
            case 140: 
            case 141: 
            case 142: 
            case 143: 
            case 144: 
            case 145: 
            case 146: 
            case 147: 
            case 148: 
            case 149: 
            case 150: 
            case 151: 
            case 152: 
            case 172: 
            case 173: 
            case 174: 
            case 175: 
            case 176: 
            case 177: 
            case 190: 
            case 191: 
            case 194: 
            case 195: 
                currentOffset++;
                break;

            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 159: 
            case 160: 
            case 161: 
            case 162: 
            case 163: 
            case 164: 
            case 165: 
            case 166: 
            case 167: 
            case 168: 
            case 198: 
            case 199: 
                createLabel(bytecodeOffset + readShort(currentOffset + 1), labels);
                currentOffset += 3;
                break;

            case 202: 
            case 203: 
            case 204: 
            case 205: 
            case 206: 
            case 207: 
            case 208: 
            case 209: 
            case 210: 
            case 211: 
            case 212: 
            case 213: 
            case 214: 
            case 215: 
            case 216: 
            case 217: 
            case 218: 
            case 219: 
                createLabel(bytecodeOffset + readUnsignedShort(currentOffset + 1), labels);
                currentOffset += 3;
                break;

            case 200: 
            case 201: 
            case 220: 
                createLabel(bytecodeOffset + readInt(currentOffset + 1), labels);
                currentOffset += 5;
                break;

            case 196: 
                switch(classBuffer[currentOffset + 1] & 0xff)
                {
                case 21: // '\025'
                case 22: // '\026'
                case 23: // '\027'
                case 24: // '\030'
                case 25: // '\031'
                case 54: // '6'
                case 55: // '7'
                case 56: // '8'
                case 57: // '9'
                case 58: // ':'
                case 169: 
                    currentOffset += 4;
                    break;

                case 132: 
                    currentOffset += 6;
                    break;

                default:
                    throw new IllegalArgumentException();
                }
                break;

            case 170: 
                currentOffset += 4 - (bytecodeOffset & 3);
                createLabel(bytecodeOffset + readInt(currentOffset), labels);
                int numTableEntries = (readInt(currentOffset + 8) - readInt(currentOffset + 4)) + 1;
                currentOffset += 12;
                while(numTableEntries-- > 0) 
                {
                    createLabel(bytecodeOffset + readInt(currentOffset), labels);
                    currentOffset += 4;
                }
                break;

            case 171: 
                currentOffset += 4 - (bytecodeOffset & 3);
                createLabel(bytecodeOffset + readInt(currentOffset), labels);
                int numSwitchCases = readInt(currentOffset + 4);
                currentOffset += 8;
                while(numSwitchCases-- > 0) 
                {
                    createLabel(bytecodeOffset + readInt(currentOffset + 4), labels);
                    currentOffset += 8;
                }
                break;

            case 16: // '\020'
            case 18: // '\022'
            case 21: // '\025'
            case 22: // '\026'
            case 23: // '\027'
            case 24: // '\030'
            case 25: // '\031'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
            case 169: 
            case 188: 
                currentOffset += 2;
                break;

            case 17: // '\021'
            case 19: // '\023'
            case 20: // '\024'
            case 132: 
            case 178: 
            case 179: 
            case 180: 
            case 181: 
            case 182: 
            case 183: 
            case 184: 
            case 187: 
            case 189: 
            case 192: 
            case 193: 
                currentOffset += 3;
                break;

            case 185: 
            case 186: 
                currentOffset += 5;
                break;

            case 197: 
                currentOffset += 4;
                break;

            default:
                throw new IllegalArgumentException();
            }
        } while(true);
        int exceptionTableLength = readUnsignedShort(currentOffset);
        currentOffset += 2;
        while(exceptionTableLength-- > 0) 
        {
            Label start = createLabel(readUnsignedShort(currentOffset), labels);
            Label end = createLabel(readUnsignedShort(currentOffset + 2), labels);
            Label handler = createLabel(readUnsignedShort(currentOffset + 4), labels);
            String catchType = readUTF8(cpInfoOffsets[readUnsignedShort(currentOffset + 6)], charBuffer);
            currentOffset += 8;
            methodVisitor.visitTryCatchBlock(start, end, handler, catchType);
        }
        int stackMapFrameOffset = 0;
        int stackMapTableEndOffset = 0;
        boolean compressedFrames = true;
        int localVariableTableOffset = 0;
        int localVariableTypeTableOffset = 0;
        int visibleTypeAnnotationOffsets[] = null;
        int invisibleTypeAnnotationOffsets[] = null;
        Attribute attributes = null;
        int attributesCount = readUnsignedShort(currentOffset);
        int attributeLength;
        for(currentOffset += 2; attributesCount-- > 0; currentOffset += attributeLength)
        {
            String attributeName = readUTF8(currentOffset, charBuffer);
            attributeLength = readInt(currentOffset + 2);
            currentOffset += 6;
            if("LocalVariableTable".equals(attributeName))
            {
                if((context.parsingOptions & 2) != 0)
                    continue;
                localVariableTableOffset = currentOffset;
                int currentLocalVariableTableOffset = currentOffset;
                int localVariableTableLength = readUnsignedShort(currentLocalVariableTableOffset);
                for(currentLocalVariableTableOffset += 2; localVariableTableLength-- > 0; currentLocalVariableTableOffset += 10)
                {
                    int startPc = readUnsignedShort(currentLocalVariableTableOffset);
                    createDebugLabel(startPc, labels);
                    int length = readUnsignedShort(currentLocalVariableTableOffset + 2);
                    createDebugLabel(startPc + length, labels);
                }

                continue;
            }
            if("LocalVariableTypeTable".equals(attributeName))
            {
                localVariableTypeTableOffset = currentOffset;
                continue;
            }
            if("LineNumberTable".equals(attributeName))
            {
                if((context.parsingOptions & 2) != 0)
                    continue;
                int currentLineNumberTableOffset = currentOffset;
                int lineNumberTableLength = readUnsignedShort(currentLineNumberTableOffset);
                currentLineNumberTableOffset += 2;
                while(lineNumberTableLength-- > 0) 
                {
                    int startPc = readUnsignedShort(currentLineNumberTableOffset);
                    int lineNumber = readUnsignedShort(currentLineNumberTableOffset + 2);
                    currentLineNumberTableOffset += 4;
                    createDebugLabel(startPc, labels);
                    labels[startPc].addLineNumber(lineNumber);
                }
                continue;
            }
            if("RuntimeVisibleTypeAnnotations".equals(attributeName))
            {
                visibleTypeAnnotationOffsets = readTypeAnnotations(methodVisitor, context, currentOffset, true);
                continue;
            }
            if("RuntimeInvisibleTypeAnnotations".equals(attributeName))
            {
                invisibleTypeAnnotationOffsets = readTypeAnnotations(methodVisitor, context, currentOffset, false);
                continue;
            }
            if("StackMapTable".equals(attributeName))
            {
                if((context.parsingOptions & 4) == 0)
                {
                    stackMapFrameOffset = currentOffset + 2;
                    stackMapTableEndOffset = currentOffset + attributeLength;
                }
                continue;
            }
            if("StackMap".equals(attributeName))
            {
                if((context.parsingOptions & 4) == 0)
                {
                    stackMapFrameOffset = currentOffset + 2;
                    stackMapTableEndOffset = currentOffset + attributeLength;
                    compressedFrames = false;
                }
            } else
            {
                Attribute attribute = readAttribute(context.attributePrototypes, attributeName, currentOffset, attributeLength, charBuffer, codeOffset, labels);
                attribute.nextAttribute = attributes;
                attributes = attribute;
            }
        }

        boolean expandFrames = (context.parsingOptions & 8) != 0;
        if(stackMapFrameOffset != 0)
        {
            context.currentFrameOffset = -1;
            context.currentFrameType = 0;
            context.currentFrameLocalCount = 0;
            context.currentFrameLocalCountDelta = 0;
            context.currentFrameLocalTypes = new Object[maxLocals];
            context.currentFrameStackCount = 0;
            context.currentFrameStackTypes = new Object[maxStack];
            if(expandFrames)
                computeImplicitFrame(context);
            for(int offset = stackMapFrameOffset; offset < stackMapTableEndOffset - 2; offset++)
            {
                if(classBuffer[offset] != 8)
                    continue;
                int potentialBytecodeOffset = readUnsignedShort(offset + 1);
                if(potentialBytecodeOffset >= 0 && potentialBytecodeOffset < codeLength && (classBuffer[bytecodeStartOffset + potentialBytecodeOffset] & 0xff) == 187)
                    createLabel(potentialBytecodeOffset, labels);
            }

        }
        if(expandFrames && (context.parsingOptions & 0x100) != 0)
            methodVisitor.visitFrame(-1, maxLocals, null, 0, null);
        int currentVisibleTypeAnnotationIndex = 0;
        int currentVisibleTypeAnnotationBytecodeOffset = getTypeAnnotationBytecodeOffset(visibleTypeAnnotationOffsets, 0);
        int currentInvisibleTypeAnnotationIndex = 0;
        int currentInvisibleTypeAnnotationBytecodeOffset = getTypeAnnotationBytecodeOffset(invisibleTypeAnnotationOffsets, 0);
        boolean insertFrame = false;
        int wideJumpOpcodeDelta = (context.parsingOptions & 0x100) != 0 ? 0 : 33;
        for(currentOffset = bytecodeStartOffset; currentOffset < bytecodeEndOffset;)
        {
            int currentBytecodeOffset = currentOffset - bytecodeStartOffset;
            Label currentLabel = labels[currentBytecodeOffset];
            if(currentLabel != null)
                currentLabel.accept(methodVisitor, (context.parsingOptions & 2) == 0);
            while(stackMapFrameOffset != 0 && (context.currentFrameOffset == currentBytecodeOffset || context.currentFrameOffset == -1)) 
            {
                if(context.currentFrameOffset != -1)
                {
                    if(!compressedFrames || expandFrames)
                        methodVisitor.visitFrame(-1, context.currentFrameLocalCount, context.currentFrameLocalTypes, context.currentFrameStackCount, context.currentFrameStackTypes);
                    else
                        methodVisitor.visitFrame(context.currentFrameType, context.currentFrameLocalCountDelta, context.currentFrameLocalTypes, context.currentFrameStackCount, context.currentFrameStackTypes);
                    insertFrame = false;
                }
                if(stackMapFrameOffset < stackMapTableEndOffset)
                    stackMapFrameOffset = readStackMapFrame(stackMapFrameOffset, compressedFrames, expandFrames, context);
                else
                    stackMapFrameOffset = 0;
            }
            if(insertFrame)
            {
                if((context.parsingOptions & 8) != 0)
                    methodVisitor.visitFrame(256, 0, null, 0, null);
                insertFrame = false;
            }
            int opcode = classBuffer[currentOffset] & 0xff;
            switch(opcode)
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 83: // 'S'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            case 90: // 'Z'
            case 91: // '['
            case 92: // '\\'
            case 93: // ']'
            case 94: // '^'
            case 95: // '_'
            case 96: // '`'
            case 97: // 'a'
            case 98: // 'b'
            case 99: // 'c'
            case 100: // 'd'
            case 101: // 'e'
            case 102: // 'f'
            case 103: // 'g'
            case 104: // 'h'
            case 105: // 'i'
            case 106: // 'j'
            case 107: // 'k'
            case 108: // 'l'
            case 109: // 'm'
            case 110: // 'n'
            case 111: // 'o'
            case 112: // 'p'
            case 113: // 'q'
            case 114: // 'r'
            case 115: // 's'
            case 116: // 't'
            case 117: // 'u'
            case 118: // 'v'
            case 119: // 'w'
            case 120: // 'x'
            case 121: // 'y'
            case 122: // 'z'
            case 123: // '{'
            case 124: // '|'
            case 125: // '}'
            case 126: // '~'
            case 127: // '\177'
            case 128: 
            case 129: 
            case 130: 
            case 131: 
            case 133: 
            case 134: 
            case 135: 
            case 136: 
            case 137: 
            case 138: 
            case 139: 
            case 140: 
            case 141: 
            case 142: 
            case 143: 
            case 144: 
            case 145: 
            case 146: 
            case 147: 
            case 148: 
            case 149: 
            case 150: 
            case 151: 
            case 152: 
            case 172: 
            case 173: 
            case 174: 
            case 175: 
            case 176: 
            case 177: 
            case 190: 
            case 191: 
            case 194: 
            case 195: 
            {
                methodVisitor.visitInsn(opcode);
                currentOffset++;
                break;
            }

            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            {
                opcode -= 26;
                methodVisitor.visitVarInsn(21 + (opcode >> 2), opcode & 3);
                currentOffset++;
                break;
            }

            case 59: // ';'
            case 60: // '<'
            case 61: // '='
            case 62: // '>'
            case 63: // '?'
            case 64: // '@'
            case 65: // 'A'
            case 66: // 'B'
            case 67: // 'C'
            case 68: // 'D'
            case 69: // 'E'
            case 70: // 'F'
            case 71: // 'G'
            case 72: // 'H'
            case 73: // 'I'
            case 74: // 'J'
            case 75: // 'K'
            case 76: // 'L'
            case 77: // 'M'
            case 78: // 'N'
            {
                opcode -= 59;
                methodVisitor.visitVarInsn(54 + (opcode >> 2), opcode & 3);
                currentOffset++;
                break;
            }

            case 153: 
            case 154: 
            case 155: 
            case 156: 
            case 157: 
            case 158: 
            case 159: 
            case 160: 
            case 161: 
            case 162: 
            case 163: 
            case 164: 
            case 165: 
            case 166: 
            case 167: 
            case 168: 
            case 198: 
            case 199: 
            {
                methodVisitor.visitJumpInsn(opcode, labels[currentBytecodeOffset + readShort(currentOffset + 1)]);
                currentOffset += 3;
                break;
            }

            case 200: 
            case 201: 
            {
                methodVisitor.visitJumpInsn(opcode - wideJumpOpcodeDelta, labels[currentBytecodeOffset + readInt(currentOffset + 1)]);
                currentOffset += 5;
                break;
            }

            case 202: 
            case 203: 
            case 204: 
            case 205: 
            case 206: 
            case 207: 
            case 208: 
            case 209: 
            case 210: 
            case 211: 
            case 212: 
            case 213: 
            case 214: 
            case 215: 
            case 216: 
            case 217: 
            case 218: 
            case 219: 
            {
                opcode = opcode >= 218 ? opcode - 20 : opcode - 49;
                Label target = labels[currentBytecodeOffset + readUnsignedShort(currentOffset + 1)];
                if(opcode == 167 || opcode == 168)
                {
                    methodVisitor.visitJumpInsn(opcode + 33, target);
                } else
                {
                    opcode = opcode >= 167 ? opcode ^ 1 : (opcode + 1 ^ 1) - 1;
                    Label endif = createLabel(currentBytecodeOffset + 3, labels);
                    methodVisitor.visitJumpInsn(opcode, endif);
                    methodVisitor.visitJumpInsn(200, target);
                    insertFrame = true;
                }
                currentOffset += 3;
                break;
            }

            case 220: 
            {
                methodVisitor.visitJumpInsn(200, labels[currentBytecodeOffset + readInt(currentOffset + 1)]);
                insertFrame = true;
                currentOffset += 5;
                break;
            }

            case 196: 
            {
                opcode = classBuffer[currentOffset + 1] & 0xff;
                if(opcode == 132)
                {
                    methodVisitor.visitIincInsn(readUnsignedShort(currentOffset + 2), readShort(currentOffset + 4));
                    currentOffset += 6;
                } else
                {
                    methodVisitor.visitVarInsn(opcode, readUnsignedShort(currentOffset + 2));
                    currentOffset += 4;
                }
                break;
            }

            case 170: 
            {
                currentOffset += 4 - (currentBytecodeOffset & 3);
                Label defaultLabel = labels[currentBytecodeOffset + readInt(currentOffset)];
                int low = readInt(currentOffset + 4);
                int high = readInt(currentOffset + 8);
                currentOffset += 12;
                Label table[] = new Label[(high - low) + 1];
                for(int i = 0; i < table.length; i++)
                {
                    table[i] = labels[currentBytecodeOffset + readInt(currentOffset)];
                    currentOffset += 4;
                }

                methodVisitor.visitTableSwitchInsn(low, high, defaultLabel, table);
                break;
            }

            case 171: 
            {
                currentOffset += 4 - (currentBytecodeOffset & 3);
                Label defaultLabel = labels[currentBytecodeOffset + readInt(currentOffset)];
                int numPairs = readInt(currentOffset + 4);
                currentOffset += 8;
                int keys[] = new int[numPairs];
                Label values[] = new Label[numPairs];
                for(int i = 0; i < numPairs; i++)
                {
                    keys[i] = readInt(currentOffset);
                    values[i] = labels[currentBytecodeOffset + readInt(currentOffset + 4)];
                    currentOffset += 8;
                }

                methodVisitor.visitLookupSwitchInsn(defaultLabel, keys, values);
                break;
            }

            case 21: // '\025'
            case 22: // '\026'
            case 23: // '\027'
            case 24: // '\030'
            case 25: // '\031'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
            case 169: 
            {
                methodVisitor.visitVarInsn(opcode, classBuffer[currentOffset + 1] & 0xff);
                currentOffset += 2;
                break;
            }

            case 16: // '\020'
            case 188: 
            {
                methodVisitor.visitIntInsn(opcode, classBuffer[currentOffset + 1]);
                currentOffset += 2;
                break;
            }

            case 17: // '\021'
            {
                methodVisitor.visitIntInsn(opcode, readShort(currentOffset + 1));
                currentOffset += 3;
                break;
            }

            case 18: // '\022'
            {
                methodVisitor.visitLdcInsn(readConst(classBuffer[currentOffset + 1] & 0xff, charBuffer));
                currentOffset += 2;
                break;
            }

            case 19: // '\023'
            case 20: // '\024'
            {
                methodVisitor.visitLdcInsn(readConst(readUnsignedShort(currentOffset + 1), charBuffer));
                currentOffset += 3;
                break;
            }

            case 178: 
            case 179: 
            case 180: 
            case 181: 
            case 182: 
            case 183: 
            case 184: 
            case 185: 
            {
                int cpInfoOffset = cpInfoOffsets[readUnsignedShort(currentOffset + 1)];
                int nameAndTypeCpInfoOffset = cpInfoOffsets[readUnsignedShort(cpInfoOffset + 2)];
                String owner = readClass(cpInfoOffset, charBuffer);
                String name = readUTF8(nameAndTypeCpInfoOffset, charBuffer);
                String descriptor = readUTF8(nameAndTypeCpInfoOffset + 2, charBuffer);
                if(opcode < 182)
                {
                    methodVisitor.visitFieldInsn(opcode, owner, name, descriptor);
                } else
                {
                    boolean isInterface = classBuffer[cpInfoOffset - 1] == 11;
                    methodVisitor.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
                }
                if(opcode == 185)
                    currentOffset += 5;
                else
                    currentOffset += 3;
                break;
            }

            case 186: 
            {
                int cpInfoOffset = cpInfoOffsets[readUnsignedShort(currentOffset + 1)];
                int nameAndTypeCpInfoOffset = cpInfoOffsets[readUnsignedShort(cpInfoOffset + 2)];
                String name = readUTF8(nameAndTypeCpInfoOffset, charBuffer);
                String descriptor = readUTF8(nameAndTypeCpInfoOffset + 2, charBuffer);
                int bootstrapMethodOffset = bootstrapMethodOffsets[readUnsignedShort(cpInfoOffset)];
                Handle handle = (Handle)readConst(readUnsignedShort(bootstrapMethodOffset), charBuffer);
                Object bootstrapMethodArguments[] = new Object[readUnsignedShort(bootstrapMethodOffset + 2)];
                bootstrapMethodOffset += 4;
                for(int i = 0; i < bootstrapMethodArguments.length; i++)
                {
                    bootstrapMethodArguments[i] = readConst(readUnsignedShort(bootstrapMethodOffset), charBuffer);
                    bootstrapMethodOffset += 2;
                }

                methodVisitor.visitInvokeDynamicInsn(name, descriptor, handle, bootstrapMethodArguments);
                currentOffset += 5;
                break;
            }

            case 187: 
            case 189: 
            case 192: 
            case 193: 
            {
                methodVisitor.visitTypeInsn(opcode, readClass(currentOffset + 1, charBuffer));
                currentOffset += 3;
                break;
            }

            case 132: 
            {
                methodVisitor.visitIincInsn(classBuffer[currentOffset + 1] & 0xff, classBuffer[currentOffset + 2]);
                currentOffset += 3;
                break;
            }

            case 197: 
            {
                methodVisitor.visitMultiANewArrayInsn(readClass(currentOffset + 1, charBuffer), classBuffer[currentOffset + 3] & 0xff);
                currentOffset += 4;
                break;
            }

            default:
            {
                throw new AssertionError();
            }
            }
            for(; visibleTypeAnnotationOffsets != null && currentVisibleTypeAnnotationIndex < visibleTypeAnnotationOffsets.length && currentVisibleTypeAnnotationBytecodeOffset <= currentBytecodeOffset; currentVisibleTypeAnnotationBytecodeOffset = getTypeAnnotationBytecodeOffset(visibleTypeAnnotationOffsets, ++currentVisibleTypeAnnotationIndex))
                if(currentVisibleTypeAnnotationBytecodeOffset == currentBytecodeOffset)
                {
                    int currentAnnotationOffset = readTypeAnnotationTarget(context, visibleTypeAnnotationOffsets[currentVisibleTypeAnnotationIndex]);
                    String annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                    currentAnnotationOffset += 2;
                    readElementValues(methodVisitor.visitInsnAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, true), currentAnnotationOffset, true, charBuffer);
                }

            while(invisibleTypeAnnotationOffsets != null && currentInvisibleTypeAnnotationIndex < invisibleTypeAnnotationOffsets.length && currentInvisibleTypeAnnotationBytecodeOffset <= currentBytecodeOffset) 
            {
                if(currentInvisibleTypeAnnotationBytecodeOffset == currentBytecodeOffset)
                {
                    int currentAnnotationOffset = readTypeAnnotationTarget(context, invisibleTypeAnnotationOffsets[currentInvisibleTypeAnnotationIndex]);
                    String annotationDescriptor = readUTF8(currentAnnotationOffset, charBuffer);
                    currentAnnotationOffset += 2;
                    readElementValues(methodVisitor.visitInsnAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, annotationDescriptor, false), currentAnnotationOffset, true, charBuffer);
                }
                currentInvisibleTypeAnnotationBytecodeOffset = getTypeAnnotationBytecodeOffset(invisibleTypeAnnotationOffsets, ++currentInvisibleTypeAnnotationIndex);
            }
        }

        if(labels[codeLength] != null)
            methodVisitor.visitLabel(labels[codeLength]);
        if(localVariableTableOffset != 0 && (context.parsingOptions & 2) == 0)
        {
            int typeTable[] = null;
            if(localVariableTypeTableOffset != 0)
            {
                typeTable = new int[readUnsignedShort(localVariableTypeTableOffset) * 3];
                currentOffset = localVariableTypeTableOffset + 2;
                for(int typeTableIndex = typeTable.length; typeTableIndex > 0;)
                {
                    typeTable[--typeTableIndex] = currentOffset + 6;
                    typeTable[--typeTableIndex] = readUnsignedShort(currentOffset + 8);
                    typeTable[--typeTableIndex] = readUnsignedShort(currentOffset);
                    currentOffset += 10;
                }

            }
            int localVariableTableLength = readUnsignedShort(localVariableTableOffset);
            currentOffset = localVariableTableOffset + 2;
            int startPc;
            int length;
            String name;
            String descriptor;
            int index;
            String signature;
label0:
            for(; localVariableTableLength-- > 0; methodVisitor.visitLocalVariable(name, descriptor, signature, labels[startPc], labels[startPc + length], index))
            {
                startPc = readUnsignedShort(currentOffset);
                length = readUnsignedShort(currentOffset + 2);
                name = readUTF8(currentOffset + 4, charBuffer);
                descriptor = readUTF8(currentOffset + 6, charBuffer);
                index = readUnsignedShort(currentOffset + 8);
                currentOffset += 10;
                signature = null;
                if(typeTable == null)
                    continue;
                int i = 0;
                do
                {
                    if(i >= typeTable.length)
                        continue label0;
                    if(typeTable[i] == startPc && typeTable[i + 1] == index)
                    {
                        signature = readUTF8(typeTable[i + 2], charBuffer);
                        continue label0;
                    }
                    i += 3;
                } while(true);
            }

        }
        if(visibleTypeAnnotationOffsets != null)
        {
            int ai[] = visibleTypeAnnotationOffsets;
            int j = ai.length;
            for(int l = 0; l < j; l++)
            {
                int typeAnnotationOffset = ai[l];
                int targetType = readByte(typeAnnotationOffset);
                if(targetType == 64 || targetType == 65)
                {
                    currentOffset = readTypeAnnotationTarget(context, typeAnnotationOffset);
                    String annotationDescriptor = readUTF8(currentOffset, charBuffer);
                    currentOffset += 2;
                    readElementValues(methodVisitor.visitLocalVariableAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, context.currentLocalVariableAnnotationRangeStarts, context.currentLocalVariableAnnotationRangeEnds, context.currentLocalVariableAnnotationRangeIndices, annotationDescriptor, true), currentOffset, true, charBuffer);
                }
            }

        }
        if(invisibleTypeAnnotationOffsets != null)
        {
            int ai1[] = invisibleTypeAnnotationOffsets;
            int k = ai1.length;
            for(int i1 = 0; i1 < k; i1++)
            {
                int typeAnnotationOffset = ai1[i1];
                int targetType = readByte(typeAnnotationOffset);
                if(targetType == 64 || targetType == 65)
                {
                    currentOffset = readTypeAnnotationTarget(context, typeAnnotationOffset);
                    String annotationDescriptor = readUTF8(currentOffset, charBuffer);
                    currentOffset += 2;
                    readElementValues(methodVisitor.visitLocalVariableAnnotation(context.currentTypeAnnotationTarget, context.currentTypeAnnotationTargetPath, context.currentLocalVariableAnnotationRangeStarts, context.currentLocalVariableAnnotationRangeEnds, context.currentLocalVariableAnnotationRangeIndices, annotationDescriptor, false), currentOffset, true, charBuffer);
                }
            }

        }
        Attribute nextAttribute;
        for(; attributes != null; attributes = nextAttribute)
        {
            nextAttribute = attributes.nextAttribute;
            attributes.nextAttribute = null;
            methodVisitor.visitAttribute(attributes);
        }

        methodVisitor.visitMaxs(maxStack, maxLocals);
    }

    protected Label readLabel(int bytecodeOffset, Label labels[])
    {
        if(labels[bytecodeOffset] == null)
            labels[bytecodeOffset] = new Label();
        return labels[bytecodeOffset];
    }

    private Label createLabel(int bytecodeOffset, Label labels[])
    {
        Label label = readLabel(bytecodeOffset, labels);
        label.flags &= 0xfffe;
        return label;
    }

    private void createDebugLabel(int bytecodeOffset, Label labels[])
    {
        if(labels[bytecodeOffset] == null)
            readLabel(bytecodeOffset, labels).flags |= 1;
    }

    private int[] readTypeAnnotations(MethodVisitor methodVisitor, Context context, int runtimeTypeAnnotationsOffset, boolean visible)
    {
        char charBuffer[] = context.charBuffer;
        int currentOffset = runtimeTypeAnnotationsOffset;
        int typeAnnotationsOffsets[] = new int[readUnsignedShort(currentOffset)];
        currentOffset += 2;
        for(int i = 0; i < typeAnnotationsOffsets.length; i++)
        {
            typeAnnotationsOffsets[i] = currentOffset;
            int targetType = readInt(currentOffset);
            switch(targetType >>> 24)
            {
            case 64: // '@'
            case 65: // 'A'
                int tableLength = readUnsignedShort(currentOffset + 1);
                currentOffset += 3;
                while(tableLength-- > 0) 
                {
                    int startPc = readUnsignedShort(currentOffset);
                    int length = readUnsignedShort(currentOffset + 2);
                    currentOffset += 6;
                    createLabel(startPc, context.currentMethodLabels);
                    createLabel(startPc + length, context.currentMethodLabels);
                }
                break;

            case 71: // 'G'
            case 72: // 'H'
            case 73: // 'I'
            case 74: // 'J'
            case 75: // 'K'
                currentOffset += 4;
                break;

            case 16: // '\020'
            case 17: // '\021'
            case 18: // '\022'
            case 23: // '\027'
            case 66: // 'B'
            case 67: // 'C'
            case 68: // 'D'
            case 69: // 'E'
            case 70: // 'F'
                currentOffset += 3;
                break;

            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
            case 3: // '\003'
            case 4: // '\004'
            case 5: // '\005'
            case 6: // '\006'
            case 7: // '\007'
            case 8: // '\b'
            case 9: // '\t'
            case 10: // '\n'
            case 11: // '\013'
            case 12: // '\f'
            case 13: // '\r'
            case 14: // '\016'
            case 15: // '\017'
            case 19: // '\023'
            case 20: // '\024'
            case 21: // '\025'
            case 22: // '\026'
            case 24: // '\030'
            case 25: // '\031'
            case 26: // '\032'
            case 27: // '\033'
            case 28: // '\034'
            case 29: // '\035'
            case 30: // '\036'
            case 31: // '\037'
            case 32: // ' '
            case 33: // '!'
            case 34: // '"'
            case 35: // '#'
            case 36: // '$'
            case 37: // '%'
            case 38: // '&'
            case 39: // '\''
            case 40: // '('
            case 41: // ')'
            case 42: // '*'
            case 43: // '+'
            case 44: // ','
            case 45: // '-'
            case 46: // '.'
            case 47: // '/'
            case 48: // '0'
            case 49: // '1'
            case 50: // '2'
            case 51: // '3'
            case 52: // '4'
            case 53: // '5'
            case 54: // '6'
            case 55: // '7'
            case 56: // '8'
            case 57: // '9'
            case 58: // ':'
            case 59: // ';'
            case 60: // '<'
            case 61: // '='
            case 62: // '>'
            case 63: // '?'
            default:
                throw new IllegalArgumentException();
            }
            int pathLength = readByte(currentOffset);
            if(targetType >>> 24 == 66)
            {
                TypePath path = pathLength != 0 ? new TypePath(classFileBuffer, currentOffset) : null;
                currentOffset += 1 + 2 * pathLength;
                String annotationDescriptor = readUTF8(currentOffset, charBuffer);
                currentOffset += 2;
                currentOffset = readElementValues(methodVisitor.visitTryCatchAnnotation(targetType & 0xffffff00, path, annotationDescriptor, visible), currentOffset, true, charBuffer);
            } else
            {
                currentOffset += 3 + 2 * pathLength;
                currentOffset = readElementValues(null, currentOffset, true, charBuffer);
            }
        }

        return typeAnnotationsOffsets;
    }

    private int getTypeAnnotationBytecodeOffset(int typeAnnotationOffsets[], int typeAnnotationIndex)
    {
        if(typeAnnotationOffsets == null || typeAnnotationIndex >= typeAnnotationOffsets.length || readByte(typeAnnotationOffsets[typeAnnotationIndex]) < 67)
            return -1;
        else
            return readUnsignedShort(typeAnnotationOffsets[typeAnnotationIndex] + 1);
    }

    private int readTypeAnnotationTarget(Context context, int typeAnnotationOffset)
    {
        int currentOffset = typeAnnotationOffset;
        int targetType = readInt(typeAnnotationOffset);
        switch(targetType >>> 24)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 22: // '\026'
            targetType &= 0xffff0000;
            currentOffset += 2;
            break;

        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
            targetType &= 0xff000000;
            currentOffset++;
            break;

        case 64: // '@'
        case 65: // 'A'
            targetType &= 0xff000000;
            int tableLength = readUnsignedShort(currentOffset + 1);
            currentOffset += 3;
            context.currentLocalVariableAnnotationRangeStarts = new Label[tableLength];
            context.currentLocalVariableAnnotationRangeEnds = new Label[tableLength];
            context.currentLocalVariableAnnotationRangeIndices = new int[tableLength];
            for(int i = 0; i < tableLength; i++)
            {
                int startPc = readUnsignedShort(currentOffset);
                int length = readUnsignedShort(currentOffset + 2);
                int index = readUnsignedShort(currentOffset + 4);
                currentOffset += 6;
                context.currentLocalVariableAnnotationRangeStarts[i] = createLabel(startPc, context.currentMethodLabels);
                context.currentLocalVariableAnnotationRangeEnds[i] = createLabel(startPc + length, context.currentMethodLabels);
                context.currentLocalVariableAnnotationRangeIndices[i] = index;
            }

            break;

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
            targetType &= 0xff0000ff;
            currentOffset += 4;
            break;

        case 16: // '\020'
        case 17: // '\021'
        case 18: // '\022'
        case 23: // '\027'
        case 66: // 'B'
            targetType &= 0xffffff00;
            currentOffset += 3;
            break;

        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
            targetType &= 0xff000000;
            currentOffset += 3;
            break;

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        case 15: // '\017'
        case 24: // '\030'
        case 25: // '\031'
        case 26: // '\032'
        case 27: // '\033'
        case 28: // '\034'
        case 29: // '\035'
        case 30: // '\036'
        case 31: // '\037'
        case 32: // ' '
        case 33: // '!'
        case 34: // '"'
        case 35: // '#'
        case 36: // '$'
        case 37: // '%'
        case 38: // '&'
        case 39: // '\''
        case 40: // '('
        case 41: // ')'
        case 42: // '*'
        case 43: // '+'
        case 44: // ','
        case 45: // '-'
        case 46: // '.'
        case 47: // '/'
        case 48: // '0'
        case 49: // '1'
        case 50: // '2'
        case 51: // '3'
        case 52: // '4'
        case 53: // '5'
        case 54: // '6'
        case 55: // '7'
        case 56: // '8'
        case 57: // '9'
        case 58: // ':'
        case 59: // ';'
        case 60: // '<'
        case 61: // '='
        case 62: // '>'
        case 63: // '?'
        default:
            throw new IllegalArgumentException();
        }
        context.currentTypeAnnotationTarget = targetType;
        int pathLength = readByte(currentOffset);
        context.currentTypeAnnotationTargetPath = pathLength != 0 ? new TypePath(classFileBuffer, currentOffset) : null;
        return currentOffset + 1 + 2 * pathLength;
    }

    private void readParameterAnnotations(MethodVisitor methodVisitor, Context context, int runtimeParameterAnnotationsOffset, boolean visible)
    {
        int currentOffset = runtimeParameterAnnotationsOffset;
        int numParameters = classFileBuffer[currentOffset++] & 0xff;
        methodVisitor.visitAnnotableParameterCount(numParameters, visible);
        char charBuffer[] = context.charBuffer;
        for(int i = 0; i < numParameters; i++)
        {
            int numAnnotations = readUnsignedShort(currentOffset);
            String annotationDescriptor;
            for(currentOffset += 2; numAnnotations-- > 0; currentOffset = readElementValues(methodVisitor.visitParameterAnnotation(i, annotationDescriptor, visible), currentOffset, true, charBuffer))
            {
                annotationDescriptor = readUTF8(currentOffset, charBuffer);
                currentOffset += 2;
            }

        }

    }

    private int readElementValues(AnnotationVisitor annotationVisitor, int annotationOffset, boolean named, char charBuffer[])
    {
        int currentOffset = annotationOffset;
        int numElementValuePairs = readUnsignedShort(currentOffset);
        currentOffset += 2;
        if(named)
            while(numElementValuePairs-- > 0) 
            {
                String elementName = readUTF8(currentOffset, charBuffer);
                currentOffset = readElementValue(annotationVisitor, currentOffset + 2, elementName, charBuffer);
            }
        else
            while(numElementValuePairs-- > 0) 
                currentOffset = readElementValue(annotationVisitor, currentOffset, null, charBuffer);
        if(annotationVisitor != null)
            annotationVisitor.visitEnd();
        return currentOffset;
    }

    private int readElementValue(AnnotationVisitor annotationVisitor, int elementValueOffset, String elementName, char charBuffer[])
    {
        int currentOffset = elementValueOffset;
        if(annotationVisitor == null)
        {
            switch(classFileBuffer[currentOffset] & 0xff)
            {
            case 101: // 'e'
                return currentOffset + 5;

            case 64: // '@'
                return readElementValues(null, currentOffset + 3, true, charBuffer);

            case 91: // '['
                return readElementValues(null, currentOffset + 1, false, charBuffer);
            }
            return currentOffset + 3;
        }
label0:
        switch(classFileBuffer[currentOffset++] & 0xff)
        {
        case 66: // 'B'
            annotationVisitor.visit(elementName, Byte.valueOf((byte)readInt(cpInfoOffsets[readUnsignedShort(currentOffset)])));
            currentOffset += 2;
            break;

        case 67: // 'C'
            annotationVisitor.visit(elementName, Character.valueOf((char)readInt(cpInfoOffsets[readUnsignedShort(currentOffset)])));
            currentOffset += 2;
            break;

        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
            annotationVisitor.visit(elementName, readConst(readUnsignedShort(currentOffset), charBuffer));
            currentOffset += 2;
            break;

        case 83: // 'S'
            annotationVisitor.visit(elementName, Short.valueOf((short)readInt(cpInfoOffsets[readUnsignedShort(currentOffset)])));
            currentOffset += 2;
            break;

        case 90: // 'Z'
            annotationVisitor.visit(elementName, readInt(cpInfoOffsets[readUnsignedShort(currentOffset)]) != 0 ? ((Object) (Boolean.TRUE)) : ((Object) (Boolean.FALSE)));
            currentOffset += 2;
            break;

        case 115: // 's'
            annotationVisitor.visit(elementName, readUTF8(currentOffset, charBuffer));
            currentOffset += 2;
            break;

        case 101: // 'e'
            annotationVisitor.visitEnum(elementName, readUTF8(currentOffset, charBuffer), readUTF8(currentOffset + 2, charBuffer));
            currentOffset += 4;
            break;

        case 99: // 'c'
            annotationVisitor.visit(elementName, Type.getType(readUTF8(currentOffset, charBuffer)));
            currentOffset += 2;
            break;

        case 64: // '@'
            currentOffset = readElementValues(annotationVisitor.visitAnnotation(elementName, readUTF8(currentOffset, charBuffer)), currentOffset + 2, true, charBuffer);
            break;

        case 91: // '['
            int numValues = readUnsignedShort(currentOffset);
            currentOffset += 2;
            if(numValues == 0)
                return readElementValues(annotationVisitor.visitArray(elementName), currentOffset - 2, false, charBuffer);
            switch(classFileBuffer[currentOffset] & 0xff)
            {
            case 66: // 'B'
                byte byteValues[] = new byte[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    byteValues[i] = (byte)readInt(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]);
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, byteValues);
                break label0;

            case 90: // 'Z'
                boolean booleanValues[] = new boolean[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    booleanValues[i] = readInt(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]) != 0;
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, booleanValues);
                break label0;

            case 83: // 'S'
                short shortValues[] = new short[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    shortValues[i] = (short)readInt(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]);
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, shortValues);
                break label0;

            case 67: // 'C'
                char charValues[] = new char[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    charValues[i] = (char)readInt(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]);
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, charValues);
                break label0;

            case 73: // 'I'
                int intValues[] = new int[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    intValues[i] = readInt(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]);
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, intValues);
                break label0;

            case 74: // 'J'
                long longValues[] = new long[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    longValues[i] = readLong(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]);
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, longValues);
                break label0;

            case 70: // 'F'
                float floatValues[] = new float[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    floatValues[i] = Float.intBitsToFloat(readInt(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]));
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, floatValues);
                break label0;

            case 68: // 'D'
                double doubleValues[] = new double[numValues];
                for(int i = 0; i < numValues; i++)
                {
                    doubleValues[i] = Double.longBitsToDouble(readLong(cpInfoOffsets[readUnsignedShort(currentOffset + 1)]));
                    currentOffset += 3;
                }

                annotationVisitor.visit(elementName, doubleValues);
                break;

            case 69: // 'E'
            case 71: // 'G'
            case 72: // 'H'
            case 75: // 'K'
            case 76: // 'L'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                currentOffset = readElementValues(annotationVisitor.visitArray(elementName), currentOffset - 2, false, charBuffer);
                break;
            }
            break;

        case 65: // 'A'
        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        case 92: // '\\'
        case 93: // ']'
        case 94: // '^'
        case 95: // '_'
        case 96: // '`'
        case 97: // 'a'
        case 98: // 'b'
        case 100: // 'd'
        case 102: // 'f'
        case 103: // 'g'
        case 104: // 'h'
        case 105: // 'i'
        case 106: // 'j'
        case 107: // 'k'
        case 108: // 'l'
        case 109: // 'm'
        case 110: // 'n'
        case 111: // 'o'
        case 112: // 'p'
        case 113: // 'q'
        case 114: // 'r'
        default:
            throw new IllegalArgumentException();
        }
        return currentOffset;
    }

    private void computeImplicitFrame(Context context)
    {
        String methodDescriptor = context.currentMethodDescriptor;
        Object locals[] = context.currentFrameLocalTypes;
        int numLocal = 0;
        if((context.currentMethodAccessFlags & 8) == 0)
            if("<init>".equals(context.currentMethodName))
                locals[numLocal++] = Opcodes.UNINITIALIZED_THIS;
            else
                locals[numLocal++] = readClass(header + 2, context.charBuffer);
        int currentMethodDescritorOffset = 1;
        do
        {
            int currentArgumentDescriptorStartOffset = currentMethodDescritorOffset;
            switch(methodDescriptor.charAt(currentMethodDescritorOffset++))
            {
            case 66: // 'B'
            case 67: // 'C'
            case 73: // 'I'
            case 83: // 'S'
            case 90: // 'Z'
                locals[numLocal++] = Opcodes.INTEGER;
                break;

            case 70: // 'F'
                locals[numLocal++] = Opcodes.FLOAT;
                break;

            case 74: // 'J'
                locals[numLocal++] = Opcodes.LONG;
                break;

            case 68: // 'D'
                locals[numLocal++] = Opcodes.DOUBLE;
                break;

            case 91: // '['
                for(; methodDescriptor.charAt(currentMethodDescritorOffset) == '['; currentMethodDescritorOffset++);
                if(methodDescriptor.charAt(currentMethodDescritorOffset) == 'L')
                    for(currentMethodDescritorOffset++; methodDescriptor.charAt(currentMethodDescritorOffset) != ';'; currentMethodDescritorOffset++);
                locals[numLocal++] = methodDescriptor.substring(currentArgumentDescriptorStartOffset, ++currentMethodDescritorOffset);
                break;

            case 76: // 'L'
                for(; methodDescriptor.charAt(currentMethodDescritorOffset) != ';'; currentMethodDescritorOffset++);
                locals[numLocal++] = methodDescriptor.substring(currentArgumentDescriptorStartOffset + 1, currentMethodDescritorOffset++);
                break;

            case 69: // 'E'
            case 71: // 'G'
            case 72: // 'H'
            case 75: // 'K'
            case 77: // 'M'
            case 78: // 'N'
            case 79: // 'O'
            case 80: // 'P'
            case 81: // 'Q'
            case 82: // 'R'
            case 84: // 'T'
            case 85: // 'U'
            case 86: // 'V'
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                context.currentFrameLocalCount = numLocal;
                return;
            }
        } while(true);
    }

    private int readStackMapFrame(int stackMapFrameOffset, boolean compressed, boolean expand, Context context)
    {
        int currentOffset = stackMapFrameOffset;
        char charBuffer[] = context.charBuffer;
        Label labels[] = context.currentMethodLabels;
        int frameType;
        if(compressed)
        {
            frameType = classFileBuffer[currentOffset++] & 0xff;
        } else
        {
            frameType = 255;
            context.currentFrameOffset = -1;
        }
        context.currentFrameLocalCountDelta = 0;
        int offsetDelta;
        if(frameType < 64)
        {
            offsetDelta = frameType;
            context.currentFrameType = 3;
            context.currentFrameStackCount = 0;
        } else
        if(frameType < 128)
        {
            offsetDelta = frameType - 64;
            currentOffset = readVerificationTypeInfo(currentOffset, context.currentFrameStackTypes, 0, charBuffer, labels);
            context.currentFrameType = 4;
            context.currentFrameStackCount = 1;
        } else
        if(frameType >= 247)
        {
            offsetDelta = readUnsignedShort(currentOffset);
            currentOffset += 2;
            if(frameType == 247)
            {
                currentOffset = readVerificationTypeInfo(currentOffset, context.currentFrameStackTypes, 0, charBuffer, labels);
                context.currentFrameType = 4;
                context.currentFrameStackCount = 1;
            } else
            if(frameType >= 248 && frameType < 251)
            {
                context.currentFrameType = 2;
                context.currentFrameLocalCountDelta = 251 - frameType;
                context.currentFrameLocalCount -= context.currentFrameLocalCountDelta;
                context.currentFrameStackCount = 0;
            } else
            if(frameType == 251)
            {
                context.currentFrameType = 3;
                context.currentFrameStackCount = 0;
            } else
            if(frameType < 255)
            {
                int local = expand ? context.currentFrameLocalCount : 0;
                for(int k = frameType - 251; k > 0; k--)
                    currentOffset = readVerificationTypeInfo(currentOffset, context.currentFrameLocalTypes, local++, charBuffer, labels);

                context.currentFrameType = 1;
                context.currentFrameLocalCountDelta = frameType - 251;
                context.currentFrameLocalCount += context.currentFrameLocalCountDelta;
                context.currentFrameStackCount = 0;
            } else
            {
                int numberOfLocals = readUnsignedShort(currentOffset);
                currentOffset += 2;
                context.currentFrameType = 0;
                context.currentFrameLocalCountDelta = numberOfLocals;
                context.currentFrameLocalCount = numberOfLocals;
                for(int local = 0; local < numberOfLocals; local++)
                    currentOffset = readVerificationTypeInfo(currentOffset, context.currentFrameLocalTypes, local, charBuffer, labels);

                int numberOfStackItems = readUnsignedShort(currentOffset);
                currentOffset += 2;
                context.currentFrameStackCount = numberOfStackItems;
                for(int stack = 0; stack < numberOfStackItems; stack++)
                    currentOffset = readVerificationTypeInfo(currentOffset, context.currentFrameStackTypes, stack, charBuffer, labels);

            }
        } else
        {
            throw new IllegalArgumentException();
        }
        context.currentFrameOffset += offsetDelta + 1;
        createLabel(context.currentFrameOffset, labels);
        return currentOffset;
    }

    private int readVerificationTypeInfo(int verificationTypeInfoOffset, Object frame[], int index, char charBuffer[], Label labels[])
    {
        int currentOffset = verificationTypeInfoOffset;
        int tag = classFileBuffer[currentOffset++] & 0xff;
        switch(tag)
        {
        case 0: // '\0'
            frame[index] = Opcodes.TOP;
            break;

        case 1: // '\001'
            frame[index] = Opcodes.INTEGER;
            break;

        case 2: // '\002'
            frame[index] = Opcodes.FLOAT;
            break;

        case 3: // '\003'
            frame[index] = Opcodes.DOUBLE;
            break;

        case 4: // '\004'
            frame[index] = Opcodes.LONG;
            break;

        case 5: // '\005'
            frame[index] = Opcodes.NULL;
            break;

        case 6: // '\006'
            frame[index] = Opcodes.UNINITIALIZED_THIS;
            break;

        case 7: // '\007'
            frame[index] = readClass(currentOffset, charBuffer);
            currentOffset += 2;
            break;

        case 8: // '\b'
            frame[index] = createLabel(readUnsignedShort(currentOffset), labels);
            currentOffset += 2;
            break;

        default:
            throw new IllegalArgumentException();
        }
        return currentOffset;
    }

    final int getFirstAttributeOffset()
    {
        int currentOffset = header + 8 + readUnsignedShort(header + 6) * 2;
        int fieldsCount = readUnsignedShort(currentOffset);
        currentOffset += 2;
        while(fieldsCount-- > 0) 
        {
            int attributesCount = readUnsignedShort(currentOffset + 6);
            currentOffset += 8;
            while(attributesCount-- > 0) 
                currentOffset += 6 + readInt(currentOffset + 2);
        }
        int methodsCount = readUnsignedShort(currentOffset);
        currentOffset += 2;
        while(methodsCount-- > 0) 
        {
            int attributesCount = readUnsignedShort(currentOffset + 6);
            currentOffset += 8;
            while(attributesCount-- > 0) 
                currentOffset += 6 + readInt(currentOffset + 2);
        }
        return currentOffset + 2;
    }

    private int[] readBootstrapMethodsAttribute(int maxStringLength)
    {
        char charBuffer[] = new char[maxStringLength];
        int currentAttributeOffset = getFirstAttributeOffset();
        for(int i = readUnsignedShort(currentAttributeOffset - 2); i > 0; i--)
        {
            String attributeName = readUTF8(currentAttributeOffset, charBuffer);
            int attributeLength = readInt(currentAttributeOffset + 2);
            currentAttributeOffset += 6;
            if("BootstrapMethods".equals(attributeName))
            {
                int result[] = new int[readUnsignedShort(currentAttributeOffset)];
                int currentBootstrapMethodOffset = currentAttributeOffset + 2;
                for(int j = 0; j < result.length; j++)
                {
                    result[j] = currentBootstrapMethodOffset;
                    currentBootstrapMethodOffset += 4 + readUnsignedShort(currentBootstrapMethodOffset + 2) * 2;
                }

                return result;
            }
            currentAttributeOffset += attributeLength;
        }

        throw new IllegalArgumentException();
    }

    private Attribute readAttribute(Attribute attributePrototypes[], String type, int offset, int length, char charBuffer[], int codeAttributeOffset, Label labels[])
    {
        Attribute aattribute[] = attributePrototypes;
        int i = aattribute.length;
        for(int j = 0; j < i; j++)
        {
            Attribute attributePrototype = aattribute[j];
            if(attributePrototype.type.equals(type))
                return attributePrototype.read(this, offset, length, charBuffer, codeAttributeOffset, labels);
        }

        return (new Attribute(type)).read(this, offset, length, null, -1, null);
    }

    public int getItemCount()
    {
        return cpInfoOffsets.length;
    }

    public int getItem(int constantPoolEntryIndex)
    {
        return cpInfoOffsets[constantPoolEntryIndex];
    }

    public int getMaxStringLength()
    {
        return maxStringLength;
    }

    public int readByte(int offset)
    {
        return classFileBuffer[offset] & 0xff;
    }

    public int readUnsignedShort(int offset)
    {
        byte classBuffer[] = classFileBuffer;
        return (classBuffer[offset] & 0xff) << 8 | classBuffer[offset + 1] & 0xff;
    }

    public short readShort(int offset)
    {
        byte classBuffer[] = classFileBuffer;
        return (short)((classBuffer[offset] & 0xff) << 8 | classBuffer[offset + 1] & 0xff);
    }

    public int readInt(int offset)
    {
        byte classBuffer[] = classFileBuffer;
        return (classBuffer[offset] & 0xff) << 24 | (classBuffer[offset + 1] & 0xff) << 16 | (classBuffer[offset + 2] & 0xff) << 8 | classBuffer[offset + 3] & 0xff;
    }

    public long readLong(int offset)
    {
        long l1 = readInt(offset);
        long l0 = (long)readInt(offset + 4) & 0xffffffffL;
        return l1 << 32 | l0;
    }

    public String readUTF8(int offset, char charBuffer[])
    {
        int constantPoolEntryIndex = readUnsignedShort(offset);
        if(offset == 0 || constantPoolEntryIndex == 0)
            return null;
        else
            return readUtf(constantPoolEntryIndex, charBuffer);
    }

    final String readUtf(int constantPoolEntryIndex, char charBuffer[])
    {
        String value = constantUtf8Values[constantPoolEntryIndex];
        if(value != null)
        {
            return value;
        } else
        {
            int cpInfoOffset = cpInfoOffsets[constantPoolEntryIndex];
            return constantUtf8Values[constantPoolEntryIndex] = readUtf(cpInfoOffset + 2, readUnsignedShort(cpInfoOffset), charBuffer);
        }
    }

    private String readUtf(int utfOffset, int utfLength, char charBuffer[])
    {
        int currentOffset = utfOffset;
        int endOffset = currentOffset + utfLength;
        int strLength = 0;
        byte classBuffer[] = classFileBuffer;
        while(currentOffset < endOffset) 
        {
            int currentByte = classBuffer[currentOffset++];
            if((currentByte & 0x80) == 0)
                charBuffer[strLength++] = (char)(currentByte & 0x7f);
            else
            if((currentByte & 0xe0) == 192)
                charBuffer[strLength++] = (char)(((currentByte & 0x1f) << 6) + (classBuffer[currentOffset++] & 0x3f));
            else
                charBuffer[strLength++] = (char)(((currentByte & 0xf) << 12) + ((classBuffer[currentOffset++] & 0x3f) << 6) + (classBuffer[currentOffset++] & 0x3f));
        }
        return new String(charBuffer, 0, strLength);
    }

    private String readStringish(int offset, char charBuffer[])
    {
        return readUTF8(cpInfoOffsets[readUnsignedShort(offset)], charBuffer);
    }

    public String readClass(int offset, char charBuffer[])
    {
        return readStringish(offset, charBuffer);
    }

    public String readModule(int offset, char charBuffer[])
    {
        return readStringish(offset, charBuffer);
    }

    public String readPackage(int offset, char charBuffer[])
    {
        return readStringish(offset, charBuffer);
    }

    private ConstantDynamic readConstantDynamic(int constantPoolEntryIndex, char charBuffer[])
    {
        ConstantDynamic constantDynamic = constantDynamicValues[constantPoolEntryIndex];
        if(constantDynamic != null)
            return constantDynamic;
        int cpInfoOffset = cpInfoOffsets[constantPoolEntryIndex];
        int nameAndTypeCpInfoOffset = cpInfoOffsets[readUnsignedShort(cpInfoOffset + 2)];
        String name = readUTF8(nameAndTypeCpInfoOffset, charBuffer);
        String descriptor = readUTF8(nameAndTypeCpInfoOffset + 2, charBuffer);
        int bootstrapMethodOffset = bootstrapMethodOffsets[readUnsignedShort(cpInfoOffset)];
        Handle handle = (Handle)readConst(readUnsignedShort(bootstrapMethodOffset), charBuffer);
        Object bootstrapMethodArguments[] = new Object[readUnsignedShort(bootstrapMethodOffset + 2)];
        bootstrapMethodOffset += 4;
        for(int i = 0; i < bootstrapMethodArguments.length; i++)
        {
            bootstrapMethodArguments[i] = readConst(readUnsignedShort(bootstrapMethodOffset), charBuffer);
            bootstrapMethodOffset += 2;
        }

        return constantDynamicValues[constantPoolEntryIndex] = new ConstantDynamic(name, descriptor, handle, bootstrapMethodArguments);
    }

    public Object readConst(int constantPoolEntryIndex, char charBuffer[])
    {
        int cpInfoOffset = cpInfoOffsets[constantPoolEntryIndex];
        switch(classFileBuffer[cpInfoOffset - 1])
        {
        case 3: // '\003'
            return Integer.valueOf(readInt(cpInfoOffset));

        case 4: // '\004'
            return Float.valueOf(Float.intBitsToFloat(readInt(cpInfoOffset)));

        case 5: // '\005'
            return Long.valueOf(readLong(cpInfoOffset));

        case 6: // '\006'
            return Double.valueOf(Double.longBitsToDouble(readLong(cpInfoOffset)));

        case 7: // '\007'
            return Type.getObjectType(readUTF8(cpInfoOffset, charBuffer));

        case 8: // '\b'
            return readUTF8(cpInfoOffset, charBuffer);

        case 16: // '\020'
            return Type.getMethodType(readUTF8(cpInfoOffset, charBuffer));

        case 15: // '\017'
            int referenceKind = readByte(cpInfoOffset);
            int referenceCpInfoOffset = cpInfoOffsets[readUnsignedShort(cpInfoOffset + 1)];
            int nameAndTypeCpInfoOffset = cpInfoOffsets[readUnsignedShort(referenceCpInfoOffset + 2)];
            String owner = readClass(referenceCpInfoOffset, charBuffer);
            String name = readUTF8(nameAndTypeCpInfoOffset, charBuffer);
            String descriptor = readUTF8(nameAndTypeCpInfoOffset + 2, charBuffer);
            boolean isInterface = classFileBuffer[referenceCpInfoOffset - 1] == 11;
            return new Handle(referenceKind, owner, name, descriptor, isInterface);

        case 17: // '\021'
            return readConstantDynamic(constantPoolEntryIndex, charBuffer);

        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
        case 13: // '\r'
        case 14: // '\016'
        default:
            throw new IllegalArgumentException();
        }
    }

    public static final int SKIP_CODE = 1;
    public static final int SKIP_DEBUG = 2;
    public static final int SKIP_FRAMES = 4;
    public static final int EXPAND_FRAMES = 8;
    static final int EXPAND_ASM_INSNS = 256;
    private static final int MAX_BUFFER_SIZE = 0x100000;
    private static final int INPUT_STREAM_DATA_CHUNK_SIZE = 4096;
    /**
     * @deprecated Field b is deprecated
     */
    public final byte b[];
    public final int header;
    final byte classFileBuffer[];
    private final int cpInfoOffsets[];
    private final String constantUtf8Values[];
    private final ConstantDynamic constantDynamicValues[];
    private final int bootstrapMethodOffsets[];
    private final int maxStringLength;
}
