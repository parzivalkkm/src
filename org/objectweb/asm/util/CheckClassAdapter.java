// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckClassAdapter.java

package org.objectweb.asm.util;

import java.io.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

// Referenced classes of package org.objectweb.asm.util:
//            CheckMethodAdapter, CheckModuleAdapter, CheckRecordComponentAdapter, CheckFieldAdapter, 
//            CheckAnnotationAdapter, Textifier, TraceMethodVisitor

public class CheckClassAdapter extends ClassVisitor
{

    public CheckClassAdapter(ClassVisitor classVisitor)
    {
        this(classVisitor, true);
    }

    public CheckClassAdapter(ClassVisitor classVisitor, boolean checkDataFlow)
    {
        this(0x90000, classVisitor, checkDataFlow);
        if(getClass() != org/objectweb/asm/util/CheckClassAdapter)
            throw new IllegalStateException();
        else
            return;
    }

    protected CheckClassAdapter(int api, ClassVisitor classVisitor, boolean checkDataFlow)
    {
        super(api, classVisitor);
        labelInsnIndices = new HashMap();
        this.checkDataFlow = checkDataFlow;
    }

    public void visit(int version, int access, String name, String signature, String superName, String interfaces[])
    {
        if(visitCalled)
            throw new IllegalStateException("visit must be called only once");
        visitCalled = true;
        checkState();
        checkAccess(access, 0x3f631);
        if(name == null)
            throw new IllegalArgumentException("Illegal class name (null)");
        if(!name.endsWith("package-info") && !name.endsWith("module-info"))
            CheckMethodAdapter.checkInternalName(version, name, "class name");
        if("java/lang/Object".equals(name))
        {
            if(superName != null)
                throw new IllegalArgumentException("The super class name of the Object class must be 'null'");
        } else
        if(name.endsWith("module-info"))
        {
            if(superName != null)
                throw new IllegalArgumentException("The super class name of a module-info class must be 'null'");
        } else
        {
            CheckMethodAdapter.checkInternalName(version, superName, "super class name");
        }
        if(signature != null)
            checkClassSignature(signature);
        if((access & 0x200) != 0 && !"java/lang/Object".equals(superName))
            throw new IllegalArgumentException("The super class name of interfaces must be 'java/lang/Object'");
        if(interfaces != null)
        {
            for(int i = 0; i < interfaces.length; i++)
                CheckMethodAdapter.checkInternalName(version, interfaces[i], (new StringBuilder()).append("interface name at index ").append(i).toString());

        }
        this.version = version;
        super.visit(version, access, name, signature, superName, interfaces);
    }

    public void visitSource(String file, String debug)
    {
        checkState();
        if(visitSourceCalled)
        {
            throw new IllegalStateException("visitSource can be called only once.");
        } else
        {
            visitSourceCalled = true;
            super.visitSource(file, debug);
            return;
        }
    }

    public ModuleVisitor visitModule(String name, int access, String version)
    {
        checkState();
        if(visitModuleCalled)
        {
            throw new IllegalStateException("visitModule can be called only once.");
        } else
        {
            visitModuleCalled = true;
            checkFullyQualifiedName(this.version, name, "module name");
            checkAccess(access, 36896);
            CheckModuleAdapter checkModuleAdapter = new CheckModuleAdapter(api, super.visitModule(name, access, version), (access & 0x20) != 0);
            checkModuleAdapter.classVersion = this.version;
            return checkModuleAdapter;
        }
    }

    public void visitNestHost(String nestHost)
    {
        checkState();
        CheckMethodAdapter.checkInternalName(version, nestHost, "nestHost");
        if(visitNestHostCalled)
            throw new IllegalStateException("visitNestHost can be called only once.");
        if(nestMemberPackageName != null)
        {
            throw new IllegalStateException("visitNestHost and visitNestMember are mutually exclusive.");
        } else
        {
            visitNestHostCalled = true;
            super.visitNestHost(nestHost);
            return;
        }
    }

    public void visitNestMember(String nestMember)
    {
        checkState();
        CheckMethodAdapter.checkInternalName(version, nestMember, "nestMember");
        if(visitNestHostCalled)
            throw new IllegalStateException("visitMemberOfNest and visitNestHost are mutually exclusive.");
        String packageName = packageName(nestMember);
        if(nestMemberPackageName == null)
            nestMemberPackageName = packageName;
        else
        if(!nestMemberPackageName.equals(packageName))
            throw new IllegalStateException((new StringBuilder()).append("nest member ").append(nestMember).append(" should be in the package ").append(nestMemberPackageName).toString());
        super.visitNestMember(nestMember);
    }

    public void visitPermittedSubclass(String permittedSubclass)
    {
        checkState();
        CheckMethodAdapter.checkInternalName(version, permittedSubclass, "permittedSubclass");
        super.visitPermittedSubclass(permittedSubclass);
    }

    public void visitOuterClass(String owner, String name, String descriptor)
    {
        checkState();
        if(visitOuterClassCalled)
            throw new IllegalStateException("visitOuterClass can be called only once.");
        visitOuterClassCalled = true;
        if(owner == null)
            throw new IllegalArgumentException("Illegal outer class owner");
        if(descriptor != null)
            CheckMethodAdapter.checkMethodDescriptor(version, descriptor);
        super.visitOuterClass(owner, name, descriptor);
    }

    public void visitInnerClass(String name, String outerName, String innerName, int access)
    {
        checkState();
        CheckMethodAdapter.checkInternalName(version, name, "class name");
        if(outerName != null)
            CheckMethodAdapter.checkInternalName(version, outerName, "outer class name");
        if(innerName != null)
        {
            int startIndex;
            for(startIndex = 0; startIndex < innerName.length() && Character.isDigit(innerName.charAt(startIndex)); startIndex++);
            if(startIndex == 0 || startIndex < innerName.length())
                CheckMethodAdapter.checkIdentifier(version, innerName, startIndex, -1, "inner class name");
        }
        checkAccess(access, 30239);
        super.visitInnerClass(name, outerName, innerName, access);
    }

    public RecordComponentVisitor visitRecordComponent(String name, String descriptor, String signature)
    {
        checkState();
        CheckMethodAdapter.checkUnqualifiedName(version, name, "record component name");
        CheckMethodAdapter.checkDescriptor(version, descriptor, false);
        if(signature != null)
            checkFieldSignature(signature);
        return new CheckRecordComponentAdapter(api, super.visitRecordComponent(name, descriptor, signature));
    }

    public FieldVisitor visitField(int access, String name, String descriptor, String signature, Object value)
    {
        checkState();
        checkAccess(access, 0x2d0df);
        CheckMethodAdapter.checkUnqualifiedName(version, name, "field name");
        CheckMethodAdapter.checkDescriptor(version, descriptor, false);
        if(signature != null)
            checkFieldSignature(signature);
        if(value != null)
            CheckMethodAdapter.checkConstant(value);
        return new CheckFieldAdapter(api, super.visitField(access, name, descriptor, signature, value));
    }

    public MethodVisitor visitMethod(int access, String name, String descriptor, String signature, String exceptions[])
    {
        checkState();
        checkMethodAccess(version, access, 0x29dff);
        if(!"<init>".equals(name) && !"<clinit>".equals(name))
            CheckMethodAdapter.checkMethodIdentifier(version, name, "method name");
        CheckMethodAdapter.checkMethodDescriptor(version, descriptor);
        if(signature != null)
            checkMethodSignature(signature);
        if(exceptions != null)
        {
            for(int i = 0; i < exceptions.length; i++)
                CheckMethodAdapter.checkInternalName(version, exceptions[i], (new StringBuilder()).append("exception name at index ").append(i).toString());

        }
        MethodVisitor methodVisitor = super.visitMethod(access, name, descriptor, signature, exceptions);
        CheckMethodAdapter checkMethodAdapter;
        if(checkDataFlow)
        {
            if(cv instanceof ClassWriter)
                methodVisitor = new CheckMethodAdapter.MethodWriterWrapper(api, version, (ClassWriter)cv, methodVisitor);
            checkMethodAdapter = new CheckMethodAdapter(api, access, name, descriptor, methodVisitor, labelInsnIndices);
        } else
        {
            checkMethodAdapter = new CheckMethodAdapter(api, methodVisitor, labelInsnIndices);
        }
        checkMethodAdapter.version = version;
        return checkMethodAdapter;
    }

    public AnnotationVisitor visitAnnotation(String descriptor, boolean visible)
    {
        checkState();
        CheckMethodAdapter.checkDescriptor(version, descriptor, false);
        return new CheckAnnotationAdapter(super.visitAnnotation(descriptor, visible));
    }

    public AnnotationVisitor visitTypeAnnotation(int typeRef, TypePath typePath, String descriptor, boolean visible)
    {
        checkState();
        int sort = (new TypeReference(typeRef)).getSort();
        if(sort != 0 && sort != 17 && sort != 16)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference sort 0x").append(Integer.toHexString(sort)).toString());
        } else
        {
            checkTypeRef(typeRef);
            CheckMethodAdapter.checkDescriptor(version, descriptor, false);
            return new CheckAnnotationAdapter(super.visitTypeAnnotation(typeRef, typePath, descriptor, visible));
        }
    }

    public void visitAttribute(Attribute attribute)
    {
        checkState();
        if(attribute == null)
        {
            throw new IllegalArgumentException("Invalid attribute (must not be null)");
        } else
        {
            super.visitAttribute(attribute);
            return;
        }
    }

    public void visitEnd()
    {
        checkState();
        visitEndCalled = true;
        super.visitEnd();
    }

    private void checkState()
    {
        if(!visitCalled)
            throw new IllegalStateException("Cannot visit member before visit has been called.");
        if(visitEndCalled)
            throw new IllegalStateException("Cannot visit member after visitEnd has been called.");
        else
            return;
    }

    static void checkAccess(int access, int possibleAccess)
    {
        if((access & ~possibleAccess) != 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid access flags: ").append(access).toString());
        int publicProtectedPrivate = 7;
        if(Integer.bitCount(access & publicProtectedPrivate) > 1)
            throw new IllegalArgumentException((new StringBuilder()).append("public, protected and private are mutually exclusive: ").append(access).toString());
        if(Integer.bitCount(access & 0x410) > 1)
            throw new IllegalArgumentException((new StringBuilder()).append("final and abstract are mutually exclusive: ").append(access).toString());
        else
            return;
    }

    private static void checkMethodAccess(int version, int access, int possibleAccess)
    {
        checkAccess(access, possibleAccess);
        if((version & 0xffff) < 61 && Integer.bitCount(access & 0xc00) > 1)
            throw new IllegalArgumentException((new StringBuilder()).append("strictfp and abstract are mutually exclusive: ").append(access).toString());
        else
            return;
    }

    static void checkFullyQualifiedName(int version, String name, String source)
    {
        try
        {
            int startIndex;
            int dotIndex;
            for(startIndex = 0; (dotIndex = name.indexOf('.', startIndex + 1)) != -1; startIndex = dotIndex + 1)
                CheckMethodAdapter.checkIdentifier(version, name, startIndex, dotIndex, null);

            CheckMethodAdapter.checkIdentifier(version, name, startIndex, name.length(), null);
        }
        catch(IllegalArgumentException e)
        {
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid ").append(source).append(" (must be a fully qualified name): ").append(name).toString(), e);
        }
    }

    public static void checkClassSignature(String signature)
    {
        int pos = 0;
        if(getChar(signature, 0) == '<')
            pos = checkTypeParameters(signature, pos);
        for(pos = checkClassTypeSignature(signature, pos); getChar(signature, pos) == 'L'; pos = checkClassTypeSignature(signature, pos));
        if(pos != signature.length())
            throw new IllegalArgumentException((new StringBuilder()).append(signature).append(": error at index ").append(pos).toString());
        else
            return;
    }

    public static void checkMethodSignature(String signature)
    {
        int pos = 0;
        if(getChar(signature, 0) == '<')
            pos = checkTypeParameters(signature, pos);
        for(pos = checkChar('(', signature, pos); "ZCBSIFJDL[T".indexOf(getChar(signature, pos)) != -1; pos = checkJavaTypeSignature(signature, pos));
        pos = checkChar(')', signature, pos);
        if(getChar(signature, pos) == 'V')
            pos++;
        else
            pos = checkJavaTypeSignature(signature, pos);
        while(getChar(signature, pos) == '^') 
        {
            pos++;
            if(getChar(signature, pos) == 'L')
                pos = checkClassTypeSignature(signature, pos);
            else
                pos = checkTypeVariableSignature(signature, pos);
        }
        if(pos != signature.length())
            throw new IllegalArgumentException((new StringBuilder()).append(signature).append(": error at index ").append(pos).toString());
        else
            return;
    }

    public static void checkFieldSignature(String signature)
    {
        int pos = checkReferenceTypeSignature(signature, 0);
        if(pos != signature.length())
            throw new IllegalArgumentException((new StringBuilder()).append(signature).append(": error at index ").append(pos).toString());
        else
            return;
    }

    private static int checkTypeParameters(String signature, int startPos)
    {
        int pos = startPos;
        pos = checkChar('<', signature, pos);
        for(pos = checkTypeParameter(signature, pos); getChar(signature, pos) != '>'; pos = checkTypeParameter(signature, pos));
        return pos + 1;
    }

    private static int checkTypeParameter(String signature, int startPos)
    {
        int pos = startPos;
        pos = checkSignatureIdentifier(signature, pos);
        pos = checkChar(':', signature, pos);
        if("L[T".indexOf(getChar(signature, pos)) != -1)
            pos = checkReferenceTypeSignature(signature, pos);
        for(; getChar(signature, pos) == ':'; pos = checkReferenceTypeSignature(signature, pos + 1));
        return pos;
    }

    private static int checkReferenceTypeSignature(String signature, int pos)
    {
        switch(getChar(signature, pos))
        {
        case 76: // 'L'
            return checkClassTypeSignature(signature, pos);

        case 91: // '['
            return checkJavaTypeSignature(signature, pos + 1);
        }
        return checkTypeVariableSignature(signature, pos);
    }

    private static int checkClassTypeSignature(String signature, int startPos)
    {
        int pos = startPos;
        pos = checkChar('L', signature, pos);
        for(pos = checkSignatureIdentifier(signature, pos); getChar(signature, pos) == '/'; pos = checkSignatureIdentifier(signature, pos + 1));
        if(getChar(signature, pos) == '<')
            pos = checkTypeArguments(signature, pos);
        do
        {
            if(getChar(signature, pos) != '.')
                break;
            pos = checkSignatureIdentifier(signature, pos + 1);
            if(getChar(signature, pos) == '<')
                pos = checkTypeArguments(signature, pos);
        } while(true);
        return checkChar(';', signature, pos);
    }

    private static int checkTypeArguments(String signature, int startPos)
    {
        int pos = startPos;
        pos = checkChar('<', signature, pos);
        for(pos = checkTypeArgument(signature, pos); getChar(signature, pos) != '>'; pos = checkTypeArgument(signature, pos));
        return pos + 1;
    }

    private static int checkTypeArgument(String signature, int startPos)
    {
        int pos = startPos;
        char c = getChar(signature, pos);
        if(c == '*')
            return pos + 1;
        if(c == '+' || c == '-')
            pos++;
        return checkReferenceTypeSignature(signature, pos);
    }

    private static int checkTypeVariableSignature(String signature, int startPos)
    {
        int pos = startPos;
        pos = checkChar('T', signature, pos);
        pos = checkSignatureIdentifier(signature, pos);
        return checkChar(';', signature, pos);
    }

    private static int checkJavaTypeSignature(String signature, int startPos)
    {
        int pos = startPos;
        switch(getChar(signature, pos))
        {
        case 66: // 'B'
        case 67: // 'C'
        case 68: // 'D'
        case 70: // 'F'
        case 73: // 'I'
        case 74: // 'J'
        case 83: // 'S'
        case 90: // 'Z'
            return pos + 1;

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
            return checkReferenceTypeSignature(signature, pos);
        }
    }

    private static int checkSignatureIdentifier(String signature, int startPos)
    {
        int pos;
        for(pos = startPos; pos < signature.length() && ".;[/<>:".indexOf(signature.codePointAt(pos)) == -1; pos = signature.offsetByCodePoints(pos, 1));
        if(pos == startPos)
            throw new IllegalArgumentException((new StringBuilder()).append(signature).append(": identifier expected at index ").append(startPos).toString());
        else
            return pos;
    }

    private static int checkChar(char c, String signature, int pos)
    {
        if(getChar(signature, pos) == c)
            return pos + 1;
        else
            throw new IllegalArgumentException((new StringBuilder()).append(signature).append(": '").append(c).append("' expected at index ").append(pos).toString());
    }

    private static char getChar(String string, int pos)
    {
        return pos >= string.length() ? '\0' : string.charAt(pos);
    }

    static void checkTypeRef(int typeRef)
    {
        int mask = 0;
        switch(typeRef >>> 24)
        {
        case 0: // '\0'
        case 1: // '\001'
        case 22: // '\026'
            mask = 0xffff0000;
            break;

        case 19: // '\023'
        case 20: // '\024'
        case 21: // '\025'
        case 64: // '@'
        case 65: // 'A'
        case 67: // 'C'
        case 68: // 'D'
        case 69: // 'E'
        case 70: // 'F'
            mask = 0xff000000;
            break;

        case 16: // '\020'
        case 17: // '\021'
        case 18: // '\022'
        case 23: // '\027'
        case 66: // 'B'
            mask = -256;
            break;

        case 71: // 'G'
        case 72: // 'H'
        case 73: // 'I'
        case 74: // 'J'
        case 75: // 'K'
            mask = 0xff0000ff;
            break;
        }
        if(mask == 0 || (typeRef & ~mask) != 0)
            throw new IllegalArgumentException((new StringBuilder()).append("Invalid type reference 0x").append(Integer.toHexString(typeRef)).toString());
        else
            return;
    }

    private static String packageName(String name)
    {
        int index = name.lastIndexOf('/');
        if(index == -1)
            return "";
        else
            return name.substring(0, index);
    }

    public static void main(String args[])
        throws IOException
    {
        main(args, new PrintWriter(System.err, true));
    }

    static void main(String args[], PrintWriter logger)
        throws IOException
    {
        InputStream inputStream;
        if(args.length != 1)
        {
            logger.println("Verifies the given class.\nUsage: CheckClassAdapter <fully qualified class name or class file name>");
            return;
        }
        if(!args[0].endsWith(".class"))
            break MISSING_BLOCK_LABEL_74;
        inputStream = new FileInputStream(args[0]);
        ClassReader classReader = new ClassReader(inputStream);
        inputStream.close();
        break MISSING_BLOCK_LABEL_85;
        Throwable throwable;
        throwable;
        inputStream.close();
          goto _L1
        Throwable throwable1;
        throwable1;
        throwable;
        throwable1;
        JVM INSTR pop2 ;
_L1:
        throw throwable;
        classReader = new ClassReader(args[0]);
        verify(classReader, false, logger);
        return;
    }

    public static void verify(ClassReader classReader, boolean printResults, PrintWriter printWriter)
    {
        verify(classReader, null, printResults, printWriter);
    }

    public static void verify(ClassReader classReader, ClassLoader loader, boolean printResults, PrintWriter printWriter)
    {
        ClassNode classNode = new ClassNode();
        classReader.accept(new CheckClassAdapter(0x10a0000, classNode, false) {

        }
, 2);
        Type syperType = classNode.superName != null ? Type.getObjectType(classNode.superName) : null;
        List methods = classNode.methods;
        List interfaces = new ArrayList();
        String interfaceName;
        for(Iterator iterator = classNode.interfaces.iterator(); iterator.hasNext(); interfaces.add(Type.getObjectType(interfaceName)))
            interfaceName = (String)iterator.next();

        Iterator iterator1 = methods.iterator();
        do
        {
            if(!iterator1.hasNext())
                break;
            MethodNode method = (MethodNode)iterator1.next();
            SimpleVerifier verifier = new SimpleVerifier(Type.getObjectType(classNode.name), syperType, interfaces, (classNode.access & 0x200) != 0);
            Analyzer analyzer = new Analyzer(verifier);
            if(loader != null)
                verifier.setClassLoader(loader);
            try
            {
                analyzer.analyze(classNode.name, method);
            }
            catch(AnalyzerException e)
            {
                e.printStackTrace(printWriter);
            }
            if(printResults)
                printAnalyzerResult(method, analyzer, printWriter);
        } while(true);
        printWriter.flush();
    }

    static void printAnalyzerResult(MethodNode method, Analyzer analyzer, PrintWriter printWriter)
    {
        Textifier textifier = new Textifier();
        TraceMethodVisitor traceMethodVisitor = new TraceMethodVisitor(textifier);
        printWriter.println((new StringBuilder()).append(method.name).append(method.desc).toString());
        for(int i = 0; i < method.instructions.size(); i++)
        {
            method.instructions.get(i).accept(traceMethodVisitor);
            StringBuilder stringBuilder = new StringBuilder();
            Frame frame = analyzer.getFrames()[i];
            if(frame == null)
            {
                stringBuilder.append('?');
            } else
            {
                for(int j = 0; j < frame.getLocals(); j++)
                    stringBuilder.append(getUnqualifiedName(((BasicValue)frame.getLocal(j)).toString())).append(' ');

                stringBuilder.append(" : ");
                for(int j = 0; j < frame.getStackSize(); j++)
                    stringBuilder.append(getUnqualifiedName(((BasicValue)frame.getStack(j)).toString())).append(' ');

            }
            for(; stringBuilder.length() < method.maxStack + method.maxLocals + 1; stringBuilder.append(' '));
            printWriter.print(Integer.toString(i + 0x186a0).substring(1));
            printWriter.print((new StringBuilder()).append(" ").append(stringBuilder).append(" : ").append(textifier.text.get(textifier.text.size() - 1)).toString());
        }

        for(Iterator iterator = method.tryCatchBlocks.iterator(); iterator.hasNext(); printWriter.print((new StringBuilder()).append(" ").append(textifier.text.get(textifier.text.size() - 1)).toString()))
        {
            TryCatchBlockNode tryCatchBlock = (TryCatchBlockNode)iterator.next();
            tryCatchBlock.accept(traceMethodVisitor);
        }

        printWriter.println();
    }

    private static String getUnqualifiedName(String name)
    {
        int lastSlashIndex = name.lastIndexOf('/');
        if(lastSlashIndex == -1)
            return name;
        int endIndex = name.length();
        if(name.charAt(endIndex - 1) == ';')
            endIndex--;
        int lastBracketIndex = name.lastIndexOf('[');
        if(lastBracketIndex == -1)
            return name.substring(lastSlashIndex + 1, endIndex);
        else
            return (new StringBuilder()).append(name.substring(0, lastBracketIndex + 1)).append(name.substring(lastSlashIndex + 1, endIndex)).toString();
    }

    private static final String USAGE = "Verifies the given class.\nUsage: CheckClassAdapter <fully qualified class name or class file name>";
    private static final String ERROR_AT = ": error at index ";
    private boolean checkDataFlow;
    private int version;
    private boolean visitCalled;
    private boolean visitModuleCalled;
    private boolean visitSourceCalled;
    private boolean visitOuterClassCalled;
    private boolean visitNestHostCalled;
    private String nestMemberPackageName;
    private boolean visitEndCalled;
    private Map labelInsnIndices;
}
