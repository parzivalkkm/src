// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BytecodeParser.java

package soot.JastAddJ;

import java.io.*;

// Referenced classes of package soot.JastAddJ:
//            CompilationUnit, Flags, EnumDecl, List, 
//            ClassDecl, Opt, InterfaceDecl, AnnotationDecl, 
//            CONSTANT_Class_Info, BytecodeTypeAccess, TypeAccess, Modifiers, 
//            Modifier, FieldInfo, MethodInfo, CONSTANT_Utf8_Info, 
//            CONSTANT_Info, CONSTANT_Long_Info, CONSTANT_Double_Info, CONSTANT_Fieldref_Info, 
//            CONSTANT_Methodref_Info, CONSTANT_InterfaceMethodref_Info, CONSTANT_String_Info, CONSTANT_Integer_Info, 
//            CONSTANT_Float_Info, CONSTANT_NameAndType_Info, CONSTANT_MethodHandle_Info, CONSTANT_MethodType_Info, 
//            CONSTANT_InvokeDynamic_Info, BytecodeReader, TypeDecl, Access, 
//            Attributes, Program

public class BytecodeParser
    implements Flags, BytecodeReader
{
    private static class DummyInputStream extends InputStream
    {

        public int available()
        {
            return size - pos;
        }

        public void close()
        {
        }

        public void mark(int i)
        {
        }

        public boolean markSupported()
        {
            return false;
        }

        public int read(byte b[])
        {
            int actualLength = Math.min(b.length, size - pos);
            System.arraycopy(bytes, pos, b, 0, actualLength);
            pos += actualLength;
            return actualLength;
        }

        public int read(byte b[], int offset, int length)
        {
            int actualLength = Math.min(length, size - pos);
            System.arraycopy(bytes, pos, b, offset, actualLength);
            pos += actualLength;
            return actualLength;
        }

        public void reset()
        {
        }

        public long skip(long n)
        {
            if(size == pos)
            {
                return -1L;
            } else
            {
                long skipSize = Math.min(n, size - pos);
                pos += skipSize;
                return skipSize;
            }
        }

        public int read()
            throws IOException
        {
            if(pos < size)
            {
                int i = bytes[pos++];
                if(i < 0)
                    i = 256 + i;
                return i;
            } else
            {
                return -1;
            }
        }

        byte bytes[];
        int pos;
        int size;

        public DummyInputStream(byte buffer[], int size)
        {
            bytes = buffer;
            this.size = size;
        }

        public DummyInputStream(InputStream is)
        {
            bytes = new byte[1024];
            int index = 0;
            size = 1024;
            int status;
            try
            {
                do
                {
                    status = is.read(bytes, index, size - index);
                    if(status != -1)
                    {
                        index += status;
                        if(index == size)
                        {
                            byte newBytes[] = new byte[size * 2];
                            System.arraycopy(bytes, 0, newBytes, 0, size);
                            bytes = newBytes;
                            size *= 2;
                        }
                    }
                } while(status != -1);
            }
            catch(IOException e)
            {
                System.err.println((new StringBuilder()).append("Something went wrong trying to read ").append(is).toString());
            }
            size = index;
            pos = 0;
        }
    }


    public CompilationUnit read(InputStream is, String fullName, Program p)
        throws FileNotFoundException, IOException
    {
        return (new BytecodeParser(is, fullName)).parse(null, null, p);
    }

    public BytecodeParser(byte buffer[], int size, String name)
    {
        isInnerClass = false;
        constantPool = null;
        is = new DataInputStream(new ByteArrayInputStream(buffer, 0, size));
        this.name = name;
    }

    public BytecodeParser(InputStream in, String name)
    {
        isInnerClass = false;
        constantPool = null;
        is = new DataInputStream(new DummyInputStream(in));
        this.name = name;
    }

    public BytecodeParser()
    {
        this("");
    }

    public BytecodeParser(String name)
    {
        isInnerClass = false;
        constantPool = null;
        if(!name.endsWith(".class"))
            name = (new StringBuilder()).append(name.replace('.', '/')).append(".class").toString();
        this.name = name;
    }

    public int next()
    {
        try
        {
            return is.read();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1;
    }

    public int u1()
    {
        try
        {
            return is.readUnsignedByte();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1;
    }

    public int u2()
    {
        try
        {
            return is.readUnsignedShort();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1;
    }

    public int u4()
    {
        try
        {
            return is.readInt();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1;
    }

    public int readInt()
    {
        try
        {
            return is.readInt();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1;
    }

    public float readFloat()
    {
        try
        {
            return is.readFloat();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1F;
    }

    public long readLong()
    {
        try
        {
            return is.readLong();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1L;
    }

    public double readDouble()
    {
        try
        {
            return is.readDouble();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return -1D;
    }

    public String readUTF()
    {
        try
        {
            return is.readUTF();
        }
        catch(IOException e)
        {
            System.exit(1);
        }
        return "";
    }

    public void skip(int length)
    {
        try
        {
            is.skip(length);
        }
        catch(IOException e)
        {
            System.exit(1);
        }
    }

    public void error(String s)
    {
        throw new RuntimeException(s);
    }

    public void print(String s1)
    {
    }

    public void println(String s)
    {
        print((new StringBuilder()).append(s).append("\n").toString());
    }

    public void println()
    {
        print("\n");
    }

    public CompilationUnit parse(TypeDecl outerTypeDecl, String outerClassName, Program classPath, boolean isInner)
        throws FileNotFoundException, IOException
    {
        isInnerClass = isInner;
        return parse(outerTypeDecl, outerClassName, classPath);
    }

    public CompilationUnit parse(TypeDecl outerTypeDecl, String outerClassName, Program program)
        throws FileNotFoundException, IOException
    {
        if(is == null)
        {
            FileInputStream file = new FileInputStream(name);
            if(file == null)
                throw new FileNotFoundException(name);
            is = new DataInputStream(new BufferedInputStream(file));
        }
        this.outerClassName = outerClassName;
        parseMagic();
        parseMinor();
        parseMajor();
        parseConstantPool();
        CompilationUnit cu = new CompilationUnit();
        TypeDecl typeDecl = parseTypeDecl();
        cu.setPackageDecl(classInfo.packageDecl());
        cu.addTypeDecl(typeDecl);
        parseFields(typeDecl);
        parseMethods(typeDecl);
        if((new Attributes.TypeAttributes(this, typeDecl, outerTypeDecl, program)).isInnerClass())
        {
            program.addCompilationUnit(cu);
            for(int i = 0; i < cu.getTypeDecls().getNumChild(); i++)
                cu.getTypeDecls().removeChild(i);

            program.getCompilationUnits().removeChild(program.getCompilationUnits().getIndexOfChild(cu));
        }
        is.close();
        is = null;
        return cu;
    }

    public void parseMagic()
    {
        if(next() != 202 || next() != 254 || next() != 186 || next() != 190)
            error("magic error");
    }

    public void parseMinor()
    {
        int low = u1();
        int high = u1();
    }

    public void parseMajor()
    {
        int low = u1();
        int high = u1();
    }

    public TypeDecl parseTypeDecl()
    {
        int flags = u2();
        Modifiers modifiers = modifiers(flags & 0xfddf);
        if((flags & 0x4200) == 16384)
        {
            EnumDecl decl = new EnumDecl();
            decl.setModifiers(modifiers);
            decl.setID(parseThisClass());
            Access superClass = parseSuperClass();
            decl.setImplementsList(parseInterfaces(new List()));
            return decl;
        }
        if((flags & 0x200) == 0)
        {
            ClassDecl decl = new ClassDecl();
            decl.setModifiers(modifiers);
            decl.setID(parseThisClass());
            Access superClass = parseSuperClass();
            decl.setSuperClassAccessOpt(superClass != null ? new Opt(superClass) : new Opt());
            decl.setImplementsList(parseInterfaces(new List()));
            return decl;
        }
        if((flags & 0x2000) == 0)
        {
            InterfaceDecl decl = new InterfaceDecl();
            decl.setModifiers(modifiers);
            decl.setID(parseThisClass());
            Access superClass = parseSuperClass();
            decl.setSuperInterfaceIdList(parseInterfaces(superClass != null ? (new List()).add(superClass) : new List()));
            return decl;
        } else
        {
            AnnotationDecl decl = new AnnotationDecl();
            decl.setModifiers(modifiers);
            decl.setID(parseThisClass());
            Access superClass = parseSuperClass();
            parseInterfaces(superClass != null ? (new List()).add(superClass) : new List());
            return decl;
        }
    }

    public String parseThisClass()
    {
        int index = u2();
        CONSTANT_Class_Info info = (CONSTANT_Class_Info)constantPool[index];
        classInfo = info;
        return info.simpleName();
    }

    public Access parseSuperClass()
    {
        int index = u2();
        if(index == 0)
        {
            return null;
        } else
        {
            CONSTANT_Class_Info info = (CONSTANT_Class_Info)constantPool[index];
            return info.access();
        }
    }

    public List parseInterfaces(List list)
    {
        int count = u2();
        for(int i = 0; i < count; i++)
        {
            CONSTANT_Class_Info info = (CONSTANT_Class_Info)constantPool[u2()];
            list.add(info.access());
        }

        return list;
    }

    public Access fromClassName(String s)
    {
        String packageName = "";
        int index = s.lastIndexOf('/');
        if(index != -1)
            packageName = s.substring(0, index).replace('/', '.');
        String typeName = s.substring(index + 1, s.length());
        if(typeName.indexOf('$') != -1)
            return new BytecodeTypeAccess(packageName, typeName);
        else
            return new TypeAccess(packageName, typeName);
    }

    public static Modifiers modifiers(int flags)
    {
        Modifiers m = new Modifiers();
        if((flags & 1) != 0)
            m.addModifier(new Modifier("public"));
        if((flags & 2) != 0)
            m.addModifier(new Modifier("private"));
        if((flags & 4) != 0)
            m.addModifier(new Modifier("protected"));
        if((flags & 8) != 0)
            m.addModifier(new Modifier("static"));
        if((flags & 0x10) != 0)
            m.addModifier(new Modifier("final"));
        if((flags & 0x20) != 0)
            m.addModifier(new Modifier("synchronized"));
        if((flags & 0x40) != 0)
            m.addModifier(new Modifier("volatile"));
        if((flags & 0x80) != 0)
            m.addModifier(new Modifier("transient"));
        if((flags & 0x100) != 0)
            m.addModifier(new Modifier("native"));
        if((flags & 0x400) != 0)
            m.addModifier(new Modifier("abstract"));
        if((flags & 0x800) != 0)
            m.addModifier(new Modifier("strictfp"));
        return m;
    }

    public void parseFields(TypeDecl typeDecl)
    {
        int count = u2();
        for(int i = 0; i < count; i++)
        {
            FieldInfo fieldInfo = new FieldInfo(this);
            if(!fieldInfo.isSynthetic())
                typeDecl.addBodyDecl(fieldInfo.bodyDecl());
        }

    }

    public void parseMethods(TypeDecl typeDecl)
    {
        int count = u2();
        for(int i = 0; i < count; i++)
        {
            MethodInfo info = new MethodInfo(this);
            if(!info.isSynthetic() && !info.name.equals("<clinit>"))
                typeDecl.addBodyDecl(info.bodyDecl());
        }

    }

    private void checkLengthAndNull(int index)
    {
        if(index >= constantPool.length)
            throw new Error((new StringBuilder()).append("Trying to access element ").append(index).append(" in constant pool of length ").append(constantPool.length).toString());
        if(constantPool[index] == null)
            throw new Error((new StringBuilder()).append("Unexpected null element in constant pool at index ").append(index).toString());
        else
            return;
    }

    public boolean validConstantPoolIndex(int index)
    {
        return index < constantPool.length && constantPool[index] != null;
    }

    public CONSTANT_Info getCONSTANT_Info(int index)
    {
        checkLengthAndNull(index);
        return constantPool[index];
    }

    public CONSTANT_Utf8_Info getCONSTANT_Utf8_Info(int index)
    {
        checkLengthAndNull(index);
        CONSTANT_Info info = constantPool[index];
        if(!(info instanceof CONSTANT_Utf8_Info))
            throw new Error((new StringBuilder()).append("Expected CONSTANT_Utf8_info at ").append(index).append(" in constant pool but found ").append(info.getClass().getName()).toString());
        else
            return (CONSTANT_Utf8_Info)info;
    }

    public CONSTANT_Class_Info getCONSTANT_Class_Info(int index)
    {
        checkLengthAndNull(index);
        CONSTANT_Info info = constantPool[index];
        if(!(info instanceof CONSTANT_Class_Info))
            throw new Error((new StringBuilder()).append("Expected CONSTANT_Class_info at ").append(index).append(" in constant pool but found ").append(info.getClass().getName()).toString());
        else
            return (CONSTANT_Class_Info)info;
    }

    public void parseConstantPool()
    {
        int count = u2();
        constantPool = new CONSTANT_Info[count + 1];
        for(int i = 1; i < count; i++)
        {
            parseEntry(i);
            if((constantPool[i] instanceof CONSTANT_Long_Info) || (constantPool[i] instanceof CONSTANT_Double_Info))
                i++;
        }

    }

    public void parseEntry(int i)
    {
        int tag = u1();
        switch(tag)
        {
        case 7: // '\007'
            constantPool[i] = new CONSTANT_Class_Info(this);
            break;

        case 9: // '\t'
            constantPool[i] = new CONSTANT_Fieldref_Info(this);
            break;

        case 10: // '\n'
            constantPool[i] = new CONSTANT_Methodref_Info(this);
            break;

        case 11: // '\013'
            constantPool[i] = new CONSTANT_InterfaceMethodref_Info(this);
            break;

        case 8: // '\b'
            constantPool[i] = new CONSTANT_String_Info(this);
            break;

        case 3: // '\003'
            constantPool[i] = new CONSTANT_Integer_Info(this);
            break;

        case 4: // '\004'
            constantPool[i] = new CONSTANT_Float_Info(this);
            break;

        case 5: // '\005'
            constantPool[i] = new CONSTANT_Long_Info(this);
            break;

        case 6: // '\006'
            constantPool[i] = new CONSTANT_Double_Info(this);
            break;

        case 12: // '\f'
            constantPool[i] = new CONSTANT_NameAndType_Info(this);
            break;

        case 1: // '\001'
            constantPool[i] = new CONSTANT_Utf8_Info(this);
            break;

        case 15: // '\017'
            constantPool[i] = new CONSTANT_MethodHandle_Info(this);
            break;

        case 16: // '\020'
            constantPool[i] = new CONSTANT_MethodType_Info(this);
            break;

        case 18: // '\022'
            constantPool[i] = new CONSTANT_InvokeDynamic_Info(this);
            break;

        case 2: // '\002'
        case 13: // '\r'
        case 14: // '\016'
        case 17: // '\021'
        default:
            println((new StringBuilder()).append("Unknown entry: ").append(tag).toString());
            break;
        }
    }

    public static final boolean VERBOSE = false;
    private DataInputStream is;
    public CONSTANT_Class_Info classInfo;
    public String outerClassName;
    public String name;
    public boolean isInnerClass;
    public CONSTANT_Info constantPool[];
    private static final int CONSTANT_Class = 7;
    private static final int CONSTANT_FieldRef = 9;
    private static final int CONSTANT_MethodRef = 10;
    private static final int CONSTANT_InterfaceMethodRef = 11;
    private static final int CONSTANT_String = 8;
    private static final int CONSTANT_Integer = 3;
    private static final int CONSTANT_Float = 4;
    private static final int CONSTANT_Long = 5;
    private static final int CONSTANT_Double = 6;
    private static final int CONSTANT_NameAndType = 12;
    private static final int CONSTANT_Utf8 = 1;
    private static final int CONSTANT_MethodHandle = 15;
    private static final int CONSTANT_MethodType = 16;
    private static final int CONSTANT_InvokeDynamic = 18;
}
