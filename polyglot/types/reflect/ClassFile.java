// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassFile.java

package polyglot.types.reflect;

import java.io.*;
import java.util.*;
import polyglot.frontend.ExtensionInfo;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.types.reflect:
//            Method, Field, InnerClasses, JLCInfo, 
//            Constant, Attribute, ClassFileLoader

public class ClassFile
    implements LazyClassInitializer
{

    public ClassFile(File classFileSource, byte code[], ExtensionInfo ext)
    {
        jlcInfo = new HashMap();
        this.classFileSource = classFileSource;
        extensionInfo = ext;
        try
        {
            ByteArrayInputStream bin = new ByteArrayInputStream(code);
            DataInputStream in = new DataInputStream(bin);
            read(in);
            in.close();
            bin.close();
        }
        catch(IOException e)
        {
            throw new InternalCompilerError("I/O exception on ByteArrayInputStream");
        }
    }

    public Method createMethod(DataInputStream in)
        throws IOException
    {
        Method m = new Method(in, this);
        m.initialize();
        return m;
    }

    public Field createField(DataInputStream in)
        throws IOException
    {
        Field f = new Field(in, this);
        f.initialize();
        return f;
    }

    public Attribute createAttribute(DataInputStream in, String name, int nameIndex, int length)
        throws IOException
    {
        if(name.equals("InnerClasses"))
        {
            innerClasses = new InnerClasses(in, nameIndex, length);
            return innerClasses;
        } else
        {
            return null;
        }
    }

    public Constant[] constants()
    {
        return constants;
    }

    public boolean fromClassFile()
    {
        return true;
    }

    JLCInfo getJLCInfo(String ts)
    {
        JLCInfo jlc = (JLCInfo)jlcInfo.get(ts);
        if(jlc != null)
            return jlc;
        jlc = new JLCInfo();
        jlcInfo.put(ts, jlc);
        try
        {
            int mask = 0;
            for(int i = 0; i < fields.length; i++)
            {
                if(fields[i].name().equals("jlc$SourceLastModified$" + ts))
                {
                    jlc.sourceLastModified = fields[i].getLong();
                    mask |= 1;
                    continue;
                }
                if(fields[i].name().equals("jlc$CompilerVersion$" + ts))
                {
                    jlc.compilerVersion = fields[i].getString();
                    mask |= 2;
                    continue;
                }
                if(fields[i].name().equals("jlc$ClassType$" + ts))
                {
                    jlc.encodedClassType = fields[i].getString();
                    mask |= 4;
                }
            }

            if(mask != 7)
            {
                jlc.sourceLastModified = 0L;
                jlc.compilerVersion = null;
                jlc.encodedClassType = null;
            }
        }
        catch(SemanticException e)
        {
            jlc.sourceLastModified = 0L;
            jlc.compilerVersion = null;
            jlc.encodedClassType = null;
        }
        return jlc;
    }

    public long sourceLastModified(String ts)
    {
        JLCInfo jlc = getJLCInfo(ts);
        return jlc.sourceLastModified;
    }

    public long rawSourceLastModified()
    {
        return classFileSource.lastModified();
    }

    public String compilerVersion(String ts)
    {
        JLCInfo jlc = getJLCInfo(ts);
        return jlc.compilerVersion;
    }

    public String encodedClassType(String ts)
    {
        JLCInfo jlc = getJLCInfo(ts);
        return jlc.encodedClassType;
    }

    void read(DataInputStream in)
        throws IOException
    {
        readHeader(in);
        readConstantPool(in);
        readAccessFlags(in);
        readClassInfo(in);
        readFields(in);
        readMethods(in);
        readAttributes(in);
    }

    public ParsedClassType type(TypeSystem ts)
        throws SemanticException
    {
        ParsedClassType ct = createType(ts);
        if(ts.equals(ct, ts.Object()))
        {
            ct.superType(null);
        } else
        {
            String superName = classNameCP(superClass);
            if(superName != null)
                ct.superType(typeForName(ts, superName));
            else
                ct.superType(ts.Object());
        }
        return ct;
    }

    public void initMemberClasses(ParsedClassType ct)
    {
        if(innerClasses == null)
            return;
        TypeSystem ts = ct.typeSystem();
        for(int i = 0; i < innerClasses.classes.length; i++)
        {
            InnerClasses.Info c = innerClasses.classes[i];
            if(c.outerClassIndex != thisClass || c.classIndex == 0)
                continue;
            String name = classNameCP(c.classIndex);
            int index = name.lastIndexOf('$');
            if(index >= 0 && Character.isDigit(name.charAt(index + 1)))
                continue;
            ClassType t = quietTypeForName(ts, name);
            if(t.isMember())
            {
                if(Report.should_report(verbose, 3))
                    Report.report(3, "adding member " + t + " to " + ct);
                ct.addMemberClass(t);
                if(t instanceof ParsedClassType)
                {
                    ParsedClassType pt = (ParsedClassType)t;
                    pt.flags(ts.flagsForBits(c.modifiers));
                }
            } else
            {
                throw new InternalCompilerError(name + " should be a member class.");
            }
        }

    }

    public void initInterfaces(ParsedClassType ct)
    {
        TypeSystem ts = ct.typeSystem();
        for(int i = 0; i < interfaces.length; i++)
        {
            String name = classNameCP(interfaces[i]);
            ct.addInterface(quietTypeForName(ts, name));
        }

    }

    public void initFields(ParsedClassType ct)
    {
        TypeSystem ts = ct.typeSystem();
        LazyClassInitializer init = ts.defaultClassInitializer();
        init.initFields(ct);
        for(int i = 0; i < fields.length; i++)
        {
            if(fields[i].name().startsWith("jlc$") || fields[i].isSynthetic())
                continue;
            polyglot.types.FieldInstance fi = fields[i].fieldInstance(ts, ct);
            if(Report.should_report(verbose, 3))
                Report.report(3, "adding " + fi + " to " + ct);
            ct.addField(fi);
        }

    }

    public void initMethods(ParsedClassType ct)
    {
        TypeSystem ts = ct.typeSystem();
        for(int i = 0; i < methods.length; i++)
        {
            if(methods[i].name().equals("<init>") || methods[i].name().equals("<clinit>") || methods[i].isSynthetic())
                continue;
            polyglot.types.MethodInstance mi = methods[i].methodInstance(ts, ct);
            if(Report.should_report(verbose, 3))
                Report.report(3, "adding " + mi + " to " + ct);
            ct.addMethod(mi);
        }

    }

    public void initConstructors(ParsedClassType ct)
    {
        TypeSystem ts = ct.typeSystem();
        for(int i = 0; i < methods.length; i++)
        {
            if(!methods[i].name().equals("<init>") || methods[i].isSynthetic())
                continue;
            polyglot.types.ConstructorInstance ci = methods[i].constructorInstance(ts, ct, fields);
            if(Report.should_report(verbose, 3))
                Report.report(3, "adding " + ci + " to " + ct);
            ct.addConstructor(ci);
        }

    }

    Type arrayOf(Type t, int dims)
    {
        if(dims == 0)
            return t;
        else
            return t.typeSystem().arrayOf(t, dims);
    }

    List typeListForString(TypeSystem ts, String str)
    {
        List types = new ArrayList();
        for(int i = 0; i < str.length(); i++)
        {
            int dims = 0;
            for(; str.charAt(i) == '['; i++)
                dims++;

label0:
            switch(str.charAt(i))
            {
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
            case 87: // 'W'
            case 88: // 'X'
            case 89: // 'Y'
            default:
                break;

            case 90: // 'Z'
                types.add(arrayOf(ts.Boolean(), dims));
                break;

            case 66: // 'B'
                types.add(arrayOf(ts.Byte(), dims));
                break;

            case 83: // 'S'
                types.add(arrayOf(ts.Short(), dims));
                break;

            case 67: // 'C'
                types.add(arrayOf(ts.Char(), dims));
                break;

            case 73: // 'I'
                types.add(arrayOf(ts.Int(), dims));
                break;

            case 74: // 'J'
                types.add(arrayOf(ts.Long(), dims));
                break;

            case 70: // 'F'
                types.add(arrayOf(ts.Float(), dims));
                break;

            case 68: // 'D'
                types.add(arrayOf(ts.Double(), dims));
                break;

            case 86: // 'V'
                types.add(arrayOf(ts.Void(), dims));
                break;

            case 76: // 'L'
                int start = ++i;
                do
                {
                    if(i >= str.length())
                        break label0;
                    if(str.charAt(i) == ';')
                    {
                        String s = str.substring(start, i);
                        s = s.replace('/', '.');
                        types.add(arrayOf(quietTypeForName(ts, s), dims));
                        break label0;
                    }
                    i++;
                } while(true);
            }
        }

        if(Report.should_report(verbose, 4))
            Report.report(4, "parsed \"" + str + "\" -> " + types);
        return types;
    }

    Type typeForString(TypeSystem ts, String str)
    {
        List l = typeListForString(ts, str);
        if(l.size() == 1)
            return (Type)l.get(0);
        else
            throw new InternalCompilerError("Bad type string: \"" + str + "\"");
    }

    ClassType quietTypeForName(TypeSystem ts, String name)
    {
        if(Report.should_report(verbose, 2))
            Report.report(2, "resolving " + name);
        return (ClassType)ts.systemResolver().find(name);
        SemanticException e;
        e;
        throw new InternalCompilerError("could not load " + name);
    }

    public ClassType typeForName(TypeSystem ts, String name)
        throws SemanticException
    {
        if(Report.should_report(verbose, 2))
            Report.report(2, "resolving " + name);
        return (ClassType)ts.systemResolver().find(name);
    }

    ParsedClassType createType(TypeSystem ts)
        throws SemanticException
    {
        String name = classNameCP(thisClass);
        if(Report.should_report(verbose, 2))
            Report.report(2, "creating ClassType for " + name);
        ParsedClassType ct = ts.createClassType(this);
        ct.flags(ts.flagsForBits(modifiers));
        ct.position(position());
        ((CachingResolver)ts.systemResolver()).install(name, ct);
        String packageName = StringUtil.getPackageComponent(name);
        if(!packageName.equals(""))
            ct.package_(ts.packageForName(packageName));
        String className = StringUtil.getShortNameComponent(name);
        String outerName = name;
        String innerName = null;
        do
        {
            int dollar = outerName.lastIndexOf('$');
            if(dollar >= 0)
            {
                outerName = name.substring(0, dollar);
                innerName = name.substring(dollar + 1);
            } else
            {
                outerName = name;
                innerName = null;
                break;
            }
            try
            {
                if(Report.should_report(verbose, 2))
                    Report.report(2, "resolving " + outerName + " for " + name);
                ct.outer(typeForName(ts, outerName));
                break;
            }
            catch(SemanticException e)
            {
                if(Report.should_report(verbose, 3))
                    Report.report(2, "error resolving " + outerName);
            }
        } while(true);
        polyglot.types.ClassType.Kind kind = ClassType.TOP_LEVEL;
        if(innerName != null)
        {
            for(StringTokenizer st = new StringTokenizer(className, "$"); st.hasMoreTokens();)
            {
                String s = st.nextToken();
                if(Character.isDigit(s.charAt(0)))
                    kind = ClassType.ANONYMOUS;
                else
                if(kind == ClassType.ANONYMOUS)
                    kind = ClassType.LOCAL;
                else
                    kind = ClassType.MEMBER;
            }

        }
        if(Report.should_report(verbose, 3))
            Report.report(3, name + " is " + kind);
        ct.kind(kind);
        if(ct.isTopLevel())
            ct.name(className);
        else
        if(ct.isMember() || ct.isLocal())
            ct.name(innerName);
        return ct;
    }

    public Position position()
    {
        return new Position(name() + ".class");
    }

    String classNameCP(int index)
    {
        Constant c = constants[index];
        if(c != null && c.tag() == 7)
        {
            Integer nameIndex = (Integer)c.value();
            if(nameIndex != null)
            {
                c = constants[nameIndex.intValue()];
                if(c.tag() == 1)
                {
                    String s = (String)c.value();
                    return s.replace('/', '.');
                }
            }
        }
        return null;
    }

    public String name()
    {
        Constant c = constants[thisClass];
        if(c.tag() == 7)
        {
            Integer nameIndex = (Integer)c.value();
            if(nameIndex != null)
            {
                c = constants[nameIndex.intValue()];
                if(c.tag() == 1)
                    return (String)c.value();
            }
        }
        throw new ClassFormatError("Couldn't find class name in file");
    }

    Constant readConstant(DataInputStream in)
        throws IOException
    {
        int tag = in.readUnsignedByte();
        Object value;
        switch(tag)
        {
        case 7: // '\007'
        case 8: // '\b'
            value = new Integer(in.readUnsignedShort());
            break;

        case 9: // '\t'
        case 10: // '\n'
        case 11: // '\013'
        case 12: // '\f'
            value = new int[2];
            ((int[])value)[0] = in.readUnsignedShort();
            ((int[])value)[1] = in.readUnsignedShort();
            break;

        case 3: // '\003'
            value = new Integer(in.readInt());
            break;

        case 4: // '\004'
            value = new Float(in.readFloat());
            break;

        case 5: // '\005'
            value = new Long(in.readLong());
            break;

        case 6: // '\006'
            value = new Double(in.readDouble());
            break;

        case 1: // '\001'
            value = in.readUTF();
            break;

        case 2: // '\002'
        default:
            throw new ClassFormatError("Invalid constant tag: " + tag);
        }
        return new Constant(tag, value);
    }

    void readHeader(DataInputStream in)
        throws IOException
    {
        int magic = in.readInt();
        if(magic != 0xcafebabe)
        {
            throw new ClassFormatError("Bad magic number.");
        } else
        {
            int major = in.readUnsignedShort();
            int minor = in.readUnsignedShort();
            return;
        }
    }

    void readConstantPool(DataInputStream in)
        throws IOException
    {
        int count = in.readUnsignedShort();
        constants = new Constant[count];
        constants[0] = null;
        int i = 1;
        do
        {
            if(i >= count)
                break;
            constants[i] = readConstant(in);
            switch(constants[i].tag())
            {
            case 5: // '\005'
            case 6: // '\006'
                constants[++i] = null;
                break;
            }
            i++;
        } while(true);
    }

    void readAccessFlags(DataInputStream in)
        throws IOException
    {
        modifiers = in.readUnsignedShort();
    }

    void readClassInfo(DataInputStream in)
        throws IOException
    {
        thisClass = in.readUnsignedShort();
        superClass = in.readUnsignedShort();
        int numInterfaces = in.readUnsignedShort();
        interfaces = new int[numInterfaces];
        for(int i = 0; i < numInterfaces; i++)
            interfaces[i] = in.readUnsignedShort();

    }

    void readFields(DataInputStream in)
        throws IOException
    {
        int numFields = in.readUnsignedShort();
        fields = new Field[numFields];
        for(int i = 0; i < numFields; i++)
            fields[i] = createField(in);

    }

    void readMethods(DataInputStream in)
        throws IOException
    {
        int numMethods = in.readUnsignedShort();
        methods = new Method[numMethods];
        for(int i = 0; i < numMethods; i++)
            methods[i] = createMethod(in);

    }

    public void readAttributes(DataInputStream in)
        throws IOException
    {
        int numAttributes = in.readUnsignedShort();
        attrs = new Attribute[numAttributes];
        for(int i = 0; i < numAttributes; i++)
        {
            int nameIndex = in.readUnsignedShort();
            int length = in.readInt();
            String name = (String)constants[nameIndex].value();
            Attribute a = createAttribute(in, name, nameIndex, length);
            if(a != null)
            {
                attrs[i] = a;
                continue;
            }
            long n = in.skip(length);
            if(n != (long)length)
                throw new EOFException();
        }

    }

    protected Constant constants[];
    int modifiers;
    int thisClass;
    int superClass;
    int interfaces[];
    protected Field fields[];
    protected Method methods[];
    protected Attribute attrs[];
    protected InnerClasses innerClasses;
    File classFileSource;
    private ExtensionInfo extensionInfo;
    static Collection verbose;
    Map jlcInfo;

    static 
    {
        verbose = ClassFileLoader.verbose;
    }
}
