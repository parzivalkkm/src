// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Program.java

package soot.JastAddJ;

import beaver.Symbol;
import java.io.*;
import java.util.*;
import soot.jimple.Stmt;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, PathPart, List, CompilationUnit, 
//            FileNamesPart, TypeDecl, PrimitiveCompilationUnit, ConstructorDecl, 
//            WildcardsCompilationUnit, MethodDecl, Options, SimpleSet, 
//            NameType, BytecodeReader, JavaParser, LabeledStmt, 
//            Variable, Expr, VariableScope, Case, 
//            BodyDecl, ElementValue, Annotation, LUBType, 
//            GLBType, CatchClause, ClassInstanceExpr

public class Program extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        typeObject_computed = false;
        typeObject_value = null;
        typeCloneable_computed = false;
        typeCloneable_value = null;
        typeSerializable_computed = false;
        typeSerializable_value = null;
        typeBoolean_computed = false;
        typeBoolean_value = null;
        typeByte_computed = false;
        typeByte_value = null;
        typeShort_computed = false;
        typeShort_value = null;
        typeChar_computed = false;
        typeChar_value = null;
        typeInt_computed = false;
        typeInt_value = null;
        typeLong_computed = false;
        typeLong_value = null;
        typeFloat_computed = false;
        typeFloat_value = null;
        typeDouble_computed = false;
        typeDouble_value = null;
        typeString_computed = false;
        typeString_value = null;
        typeVoid_computed = false;
        typeVoid_value = null;
        typeNull_computed = false;
        typeNull_value = null;
        unknownType_computed = false;
        unknownType_value = null;
        hasPackage_String_values = null;
        lookupType_String_String_values = null;
        lookupLibType_String_String_values = null;
        getLibCompilationUnit_String_values = null;
        getLibCompilationUnit_String_list = null;
        getPrimitiveCompilationUnit_computed = false;
        getPrimitiveCompilationUnit_value = null;
        unknownConstructor_computed = false;
        unknownConstructor_value = null;
        wildcards_computed = false;
        wildcards_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Program clone()
        throws CloneNotSupportedException
    {
        Program node = (Program)super.clone();
        node.typeObject_computed = false;
        node.typeObject_value = null;
        node.typeCloneable_computed = false;
        node.typeCloneable_value = null;
        node.typeSerializable_computed = false;
        node.typeSerializable_value = null;
        node.typeBoolean_computed = false;
        node.typeBoolean_value = null;
        node.typeByte_computed = false;
        node.typeByte_value = null;
        node.typeShort_computed = false;
        node.typeShort_value = null;
        node.typeChar_computed = false;
        node.typeChar_value = null;
        node.typeInt_computed = false;
        node.typeInt_value = null;
        node.typeLong_computed = false;
        node.typeLong_value = null;
        node.typeFloat_computed = false;
        node.typeFloat_value = null;
        node.typeDouble_computed = false;
        node.typeDouble_value = null;
        node.typeString_computed = false;
        node.typeString_value = null;
        node.typeVoid_computed = false;
        node.typeVoid_value = null;
        node.typeNull_computed = false;
        node.typeNull_value = null;
        node.unknownType_computed = false;
        node.unknownType_value = null;
        node.hasPackage_String_values = null;
        node.lookupType_String_String_values = null;
        node.lookupLibType_String_String_values = null;
        node.getLibCompilationUnit_String_values = null;
        node.getLibCompilationUnit_String_list = null;
        node.getPrimitiveCompilationUnit_computed = false;
        node.getPrimitiveCompilationUnit_value = null;
        node.unknownConstructor_computed = false;
        node.unknownConstructor_value = null;
        node.wildcards_computed = false;
        node.wildcards_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Program copy()
    {
        try
        {
            Program node = clone();
            node.parent = null;
            if(children != null)
                node.children = (ASTNode[])(ASTNode[])children.clone();
            return node;
        }
        catch(CloneNotSupportedException e)
        {
            throw new Error((new StringBuilder()).append("Error: clone not supported for ").append(getClass().getName()).toString());
        }
    }

    public Program fullCopy()
    {
        Program tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
            {
                ASTNode child = children[i];
                if(child != null)
                {
                    child = child.fullCopy();
                    tree.setChild(child, i);
                }
            }

        }
        return tree;
    }

    public void initBytecodeReader(BytecodeReader r)
    {
        bytecodeReader = r;
    }

    public void initJavaParser(JavaParser p)
    {
        javaParser = p;
    }

    public CompilationUnit addSourceFile(String name)
    {
        return sourceFiles.addSourceFile(name);
    }

    public Iterator compilationUnitIterator()
    {
        initPaths();
        return new Iterator() {

            public boolean hasNext()
            {
                return index < getNumCompilationUnit() || !sourceFiles.isEmpty();
            }

            public Object next()
            {
                if(getNumCompilationUnit() == index)
                {
                    String typename = (String)sourceFiles.keySet().iterator().next();
                    CompilationUnit u = getCompilationUnit(typename);
                    if(u != null)
                    {
                        addCompilationUnit(u);
                        getCompilationUnit(getNumCompilationUnit() - 1);
                    } else
                    {
                        throw new Error((new StringBuilder()).append("File ").append(typename).append(" not found").toString());
                    }
                }
                return getCompilationUnit(index++);
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            int index;
            final Program this$0;

            
            {
                this.this$0 = Program.this;
                super();
                index = 0;
            }
        }
;
    }

    public InputStream getInputStream(String name)
    {
        initPaths();
        try
        {
            for(Iterator iter = classPath.iterator(); iter.hasNext();)
            {
                PathPart part = (PathPart)iter.next();
                if(part.selectCompilationUnit(name))
                    return part.getInputStream();
            }

        }
        catch(IOException ioexception) { }
        throw new Error((new StringBuilder()).append("Could not find nested type ").append(name).toString());
    }

    public boolean isPackage(String name)
    {
        if(sourceFiles.hasPackage(name))
            return true;
        for(Iterator iter = classPath.iterator(); iter.hasNext();)
        {
            PathPart part = (PathPart)iter.next();
            if(part.hasPackage(name))
                return true;
        }

        for(Iterator iter = sourcePath.iterator(); iter.hasNext();)
        {
            PathPart part = (PathPart)iter.next();
            if(part.hasPackage(name))
                return true;
        }

        return false;
    }

    public void pushClassPath(String name)
    {
        PathPart part = PathPart.createSourcePath(name, this);
        if(part != null)
        {
            sourcePath.add(part);
            System.out.println((new StringBuilder()).append("Pushing source path ").append(name).toString());
        } else
        {
            throw new Error((new StringBuilder()).append("Could not push source path ").append(name).toString());
        }
        part = PathPart.createClassPath(name, this);
        if(part != null)
        {
            classPath.add(part);
            System.out.println((new StringBuilder()).append("Pushing class path ").append(name).toString());
        }
    }

    public void popClassPath()
    {
        if(sourcePath.size() > 0)
            sourcePath.remove(sourcePath.size() - 1);
        if(classPath.size() > 0)
            classPath.remove(classPath.size() - 1);
    }

    public void initPaths()
    {
        if(!pathsInitialized)
        {
            pathsInitialized = true;
            ArrayList classPaths = new ArrayList();
            ArrayList sourcePaths = new ArrayList();
            String bootclasspaths[];
            if(options().hasValueForOption("-bootclasspath"))
                bootclasspaths = options().getValueForOption("-bootclasspath").split(File.pathSeparator);
            else
                bootclasspaths = System.getProperty("sun.boot.class.path").split(File.pathSeparator);
            for(int i = 0; i < bootclasspaths.length; i++)
                classPaths.add(bootclasspaths[i]);

            String extdirs[];
            if(options().hasValueForOption("-extdirs"))
                extdirs = options().getValueForOption("-extdirs").split(File.pathSeparator);
            else
                extdirs = System.getProperty("java.ext.dirs").split(File.pathSeparator);
            for(int i = 0; i < extdirs.length; i++)
                classPaths.add(extdirs[i]);

            String userClasses[] = null;
            if(options().hasValueForOption("-classpath"))
                userClasses = options().getValueForOption("-classpath").split(File.pathSeparator);
            else
            if(options().hasValueForOption("-cp"))
                userClasses = options().getValueForOption("-cp").split(File.pathSeparator);
            else
                userClasses = ".".split(File.pathSeparator);
            if(!options().hasValueForOption("-sourcepath"))
            {
                for(int i = 0; i < userClasses.length; i++)
                {
                    classPaths.add(userClasses[i]);
                    sourcePaths.add(userClasses[i]);
                }

            } else
            {
                for(int i = 0; i < userClasses.length; i++)
                    classPaths.add(userClasses[i]);

                userClasses = options().getValueForOption("-sourcepath").split(File.pathSeparator);
                for(int i = 0; i < userClasses.length; i++)
                    sourcePaths.add(userClasses[i]);

            }
            classPath = new ArrayList();
            sourcePath = new ArrayList();
            Iterator iter = classPaths.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                String s = (String)iter.next();
                PathPart part = PathPart.createClassPath(s, this);
                if(part != null)
                    classPath.add(part);
                else
                if(options().verbose())
                    System.out.println((new StringBuilder()).append("Warning: Could not use ").append(s).append(" as class path").toString());
            } while(true);
            iter = sourcePaths.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                String s = (String)iter.next();
                PathPart part = PathPart.createSourcePath(s, this);
                if(part != null)
                    sourcePath.add(part);
                else
                if(options().verbose())
                    System.out.println((new StringBuilder()).append("Warning: Could not use ").append(s).append(" as source path").toString());
            } while(true);
        }
    }

    public void addClassPath(PathPart pathPart)
    {
        classPath.add(pathPart);
        pathPart.setProgram(this);
    }

    public void addSourcePath(PathPart pathPart)
    {
        sourcePath.add(pathPart);
        pathPart.setProgram(this);
    }

    public void simpleReset()
    {
        lookupType_String_String_values = new HashMap();
        hasPackage_String_values = new HashMap();
        soot.JastAddJ.List list = new soot.JastAddJ.List();
        for(int i = 0; i < getNumCompilationUnit(); i++)
        {
            CompilationUnit unit = getCompilationUnit(i);
            if(!unit.fromSource())
                list.add(unit);
        }

        setCompilationUnitList(list);
    }

    public void errorCheck(Collection collection)
    {
        Iterator iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit cu = (CompilationUnit)iter.next();
            if(cu.fromSource())
            {
                cu.collectErrors();
                collection.addAll(cu.errors);
            }
        } while(true);
    }

    public void errorCheck(Collection collection, Collection warn)
    {
        Iterator iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit cu = (CompilationUnit)iter.next();
            if(cu.fromSource())
            {
                cu.collectErrors();
                collection.addAll(cu.errors);
                warn.addAll(cu.warnings);
            }
        } while(true);
    }

    public boolean errorCheck()
    {
        Collection collection = new LinkedList();
        errorCheck(collection);
        if(collection.isEmpty())
            return false;
        System.out.println("Errors:");
        String s;
        for(Iterator iter = collection.iterator(); iter.hasNext(); System.out.println(s))
            s = (String)iter.next();

        return true;
    }

    public void toString(StringBuffer s)
    {
        Iterator iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit cu = (CompilationUnit)iter.next();
            if(cu.fromSource())
                cu.toString(s);
        } while(true);
    }

    public String dumpTree()
    {
        StringBuffer s = new StringBuffer();
        Iterator iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit cu = (CompilationUnit)iter.next();
            if(cu.fromSource())
                s.append(cu.dumpTree());
        } while(true);
        return s.toString();
    }

    public void jimplify1()
    {
        Iterator iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit u = (CompilationUnit)iter.next();
            if(u.fromSource())
                u.jimplify1phase1();
        } while(true);
        iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit u = (CompilationUnit)iter.next();
            if(u.fromSource())
                u.jimplify1phase2();
        } while(true);
    }

    public void jimplify2()
    {
        Iterator iter = compilationUnitIterator();
        do
        {
            if(!iter.hasNext())
                break;
            CompilationUnit u = (CompilationUnit)iter.next();
            if(u.fromSource())
                u.jimplify2();
        } while(true);
    }

    public void setSrcPrec(int i)
    {
        srcPrec = i;
    }

    public boolean hasLoadedCompilationUnit(String fileName)
    {
        return loadedCompilationUnit.containsKey(fileName);
    }

    public CompilationUnit getCachedOrLoadCompilationUnit(String fileName)
    {
        if(loadedCompilationUnit.containsKey(fileName))
        {
            return (CompilationUnit)loadedCompilationUnit.get(fileName);
        } else
        {
            addSourceFile(fileName);
            return (CompilationUnit)loadedCompilationUnit.get(fileName);
        }
    }

    public void releaseCompilationUnitForFile(String fileName)
    {
        lookupType_String_String_values = new HashMap();
        hasPackage_String_values = new HashMap();
        loadedCompilationUnit.remove(fileName);
        soot.JastAddJ.List newList = new soot.JastAddJ.List();
        Iterator iterator = getCompilationUnits().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            CompilationUnit cu = (CompilationUnit)iterator.next();
            boolean dontAdd = false;
            if(cu.fromSource())
            {
                String pathName = cu.pathName();
                if(pathName.equals(fileName))
                    dontAdd = true;
            }
            if(!dontAdd)
                newList.add(cu);
        } while(true);
        setCompilationUnitList(newList);
    }

    public Program()
    {
        pathsInitialized = false;
        sourceFiles = new FileNamesPart(this);
        srcPrec = 0;
        loadedCompilationUnit = new HashMap();
        typeObject_computed = false;
        typeCloneable_computed = false;
        typeSerializable_computed = false;
        typeBoolean_computed = false;
        typeByte_computed = false;
        typeShort_computed = false;
        typeChar_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
        typeFloat_computed = false;
        typeDouble_computed = false;
        typeString_computed = false;
        typeVoid_computed = false;
        typeNull_computed = false;
        unknownType_computed = false;
        getPrimitiveCompilationUnit_computed = false;
        unknownConstructor_computed = false;
        wildcards_computed = false;
        is$Final(true);
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new soot.JastAddJ.List(), 0);
    }

    public Program(soot.JastAddJ.List p0)
    {
        pathsInitialized = false;
        sourceFiles = new FileNamesPart(this);
        srcPrec = 0;
        loadedCompilationUnit = new HashMap();
        typeObject_computed = false;
        typeCloneable_computed = false;
        typeSerializable_computed = false;
        typeBoolean_computed = false;
        typeByte_computed = false;
        typeShort_computed = false;
        typeChar_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
        typeFloat_computed = false;
        typeDouble_computed = false;
        typeString_computed = false;
        typeVoid_computed = false;
        typeNull_computed = false;
        unknownType_computed = false;
        getPrimitiveCompilationUnit_computed = false;
        unknownConstructor_computed = false;
        wildcards_computed = false;
        setChild(p0, 0);
        is$Final(true);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setCompilationUnitList(soot.JastAddJ.List list)
    {
        setChild(list, 0);
    }

    public int getNumCompilationUnit()
    {
        return getCompilationUnitList().getNumChild();
    }

    public int getNumCompilationUnitNoTransform()
    {
        return getCompilationUnitListNoTransform().getNumChildNoTransform();
    }

    public CompilationUnit getCompilationUnit(int i)
    {
        return (CompilationUnit)getCompilationUnitList().getChild(i);
    }

    public void refined__Program_addCompilationUnit(CompilationUnit node)
    {
        soot.JastAddJ.List list = parent != null && state != null ? getCompilationUnitList() : getCompilationUnitListNoTransform();
        list.addChild(node);
    }

    public void addCompilationUnitNoTransform(CompilationUnit node)
    {
        soot.JastAddJ.List list = getCompilationUnitListNoTransform();
        list.addChild(node);
    }

    public void setCompilationUnit(CompilationUnit node, int i)
    {
        soot.JastAddJ.List list = getCompilationUnitList();
        list.setChild(node, i);
    }

    public soot.JastAddJ.List getCompilationUnits()
    {
        return getCompilationUnitList();
    }

    public soot.JastAddJ.List getCompilationUnitsNoTransform()
    {
        return getCompilationUnitListNoTransform();
    }

    public soot.JastAddJ.List refined__Program_getCompilationUnitList()
    {
        soot.JastAddJ.List list = (soot.JastAddJ.List)getChild(0);
        list.getNumChild();
        return list;
    }

    public soot.JastAddJ.List getCompilationUnitListNoTransform()
    {
        return (soot.JastAddJ.List)getChildNoTransform(0);
    }

    public CompilationUnit getCompilationUnit(String name)
    {
        initPaths();
        PathPart sourcePart;
        PathPart classPart;
        Iterator iter;
        CompilationUnit unit;
        PathPart part;
        int index;
        String pkgName;
        try
        {
            if(sourceFiles.selectCompilationUnit(name))
                return sourceFiles.getCompilationUnit();
        }
        catch(IOException ioexception)
        {
            return null;
        }
        sourcePart = null;
        classPart = null;
        iter = sourcePath.iterator();
        do
        {
            if(!iter.hasNext() || sourcePart != null)
                break;
            part = (PathPart)iter.next();
            if(part.selectCompilationUnit(name))
                sourcePart = part;
        } while(true);
        iter = classPath.iterator();
        do
        {
            if(!iter.hasNext() || classPart != null)
                break;
            part = (PathPart)iter.next();
            if(part.selectCompilationUnit(name))
                classPart = part;
        } while(true);
        if(sourcePart == null || srcPrec != 1)
            break MISSING_BLOCK_LABEL_201;
        unit = getCachedOrLoadCompilationUnit((new File(sourcePart.pathName)).getCanonicalPath());
        index = name.lastIndexOf('.');
        if(index == -1)
            return unit;
        pkgName = name.substring(0, index);
        if(pkgName.equals(unit.getPackageDecl()))
            return unit;
        if(classPart == null || srcPrec != 2)
            break MISSING_BLOCK_LABEL_261;
        unit = classPart.getCompilationUnit();
        index = name.lastIndexOf('.');
        if(index == -1)
            return unit;
        pkgName = name.substring(0, index);
        if(pkgName.equals(unit.getPackageDecl()))
            return unit;
        if(srcPrec != 3)
            break MISSING_BLOCK_LABEL_324;
        if(classPart == null)
            break MISSING_BLOCK_LABEL_461;
        unit = classPart.getCompilationUnit();
        index = name.lastIndexOf('.');
        if(index == -1)
            return unit;
        pkgName = name.substring(0, index);
        if(pkgName.equals(unit.getPackageDecl()))
            return unit;
        break MISSING_BLOCK_LABEL_461;
        if(sourcePart == null || classPart != null && classPart.getAge() > sourcePart.getAge())
            break MISSING_BLOCK_LABEL_409;
        unit = getCachedOrLoadCompilationUnit((new File(sourcePart.pathName)).getCanonicalPath());
        index = name.lastIndexOf('.');
        if(index == -1)
            return unit;
        pkgName = name.substring(0, index);
        if(pkgName.equals(unit.getPackageDecl()))
            return unit;
        break MISSING_BLOCK_LABEL_461;
        if(classPart == null)
            break MISSING_BLOCK_LABEL_461;
        unit = classPart.getCompilationUnit();
        index = name.lastIndexOf('.');
        if(index == -1)
            return unit;
        pkgName = name.substring(0, index);
        if(pkgName.equals(unit.getPackageDecl()))
            return unit;
        return null;
    }

    void addCompilationUnit(CompilationUnit unit)
    {
        try
        {
            if(unit.pathName() != null)
            {
                String fileName = (new File(unit.pathName())).getCanonicalPath();
                loadedCompilationUnit.put(fileName, unit);
            }
        }
        catch(IOException ioexception) { }
        refined__Program_addCompilationUnit(unit);
    }

    public soot.JastAddJ.List getCompilationUnitList()
    {
        initPaths();
        return refined__Program_getCompilationUnitList();
    }

    public TypeDecl typeObject()
    {
        if(typeObject_computed)
            return typeObject_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeObject_value = typeObject_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeObject_computed = true;
        return typeObject_value;
    }

    private TypeDecl typeObject_compute()
    {
        return lookupType("java.lang", "Object");
    }

    public TypeDecl typeCloneable()
    {
        if(typeCloneable_computed)
            return typeCloneable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeCloneable_value = typeCloneable_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeCloneable_computed = true;
        return typeCloneable_value;
    }

    private TypeDecl typeCloneable_compute()
    {
        return lookupType("java.lang", "Cloneable");
    }

    public TypeDecl typeSerializable()
    {
        if(typeSerializable_computed)
            return typeSerializable_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeSerializable_value = typeSerializable_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeSerializable_computed = true;
        return typeSerializable_value;
    }

    private TypeDecl typeSerializable_compute()
    {
        return lookupType("java.io", "Serializable");
    }

    public TypeDecl typeBoolean()
    {
        if(typeBoolean_computed)
            return typeBoolean_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeBoolean_value = typeBoolean_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeBoolean_computed = true;
        return typeBoolean_value;
    }

    private TypeDecl typeBoolean_compute()
    {
        return lookupType("@primitive", "boolean");
    }

    public TypeDecl typeByte()
    {
        if(typeByte_computed)
            return typeByte_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeByte_value = typeByte_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeByte_computed = true;
        return typeByte_value;
    }

    private TypeDecl typeByte_compute()
    {
        return lookupType("@primitive", "byte");
    }

    public TypeDecl typeShort()
    {
        if(typeShort_computed)
            return typeShort_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeShort_value = typeShort_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeShort_computed = true;
        return typeShort_value;
    }

    private TypeDecl typeShort_compute()
    {
        return lookupType("@primitive", "short");
    }

    public TypeDecl typeChar()
    {
        if(typeChar_computed)
            return typeChar_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeChar_value = typeChar_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeChar_computed = true;
        return typeChar_value;
    }

    private TypeDecl typeChar_compute()
    {
        return lookupType("@primitive", "char");
    }

    public TypeDecl typeInt()
    {
        if(typeInt_computed)
            return typeInt_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeInt_value = typeInt_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeInt_computed = true;
        return typeInt_value;
    }

    private TypeDecl typeInt_compute()
    {
        return lookupType("@primitive", "int");
    }

    public TypeDecl typeLong()
    {
        if(typeLong_computed)
            return typeLong_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeLong_value = typeLong_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeLong_computed = true;
        return typeLong_value;
    }

    private TypeDecl typeLong_compute()
    {
        return lookupType("@primitive", "long");
    }

    public TypeDecl typeFloat()
    {
        if(typeFloat_computed)
            return typeFloat_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeFloat_value = typeFloat_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeFloat_computed = true;
        return typeFloat_value;
    }

    private TypeDecl typeFloat_compute()
    {
        return lookupType("@primitive", "float");
    }

    public TypeDecl typeDouble()
    {
        if(typeDouble_computed)
            return typeDouble_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeDouble_value = typeDouble_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeDouble_computed = true;
        return typeDouble_value;
    }

    private TypeDecl typeDouble_compute()
    {
        return lookupType("@primitive", "double");
    }

    public TypeDecl typeString()
    {
        if(typeString_computed)
            return typeString_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeString_value = typeString_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeString_computed = true;
        return typeString_value;
    }

    private TypeDecl typeString_compute()
    {
        return lookupType("java.lang", "String");
    }

    public TypeDecl typeVoid()
    {
        if(typeVoid_computed)
            return typeVoid_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeVoid_value = typeVoid_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeVoid_computed = true;
        return typeVoid_value;
    }

    private TypeDecl typeVoid_compute()
    {
        return lookupType("@primitive", "void");
    }

    public TypeDecl typeNull()
    {
        if(typeNull_computed)
            return typeNull_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        typeNull_value = typeNull_compute();
        if(isFinal && num == state().boundariesCrossed)
            typeNull_computed = true;
        return typeNull_value;
    }

    private TypeDecl typeNull_compute()
    {
        return lookupType("@primitive", "null");
    }

    public TypeDecl unknownType()
    {
        if(unknownType_computed)
            return unknownType_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unknownType_value = unknownType_compute();
        if(isFinal && num == state().boundariesCrossed)
            unknownType_computed = true;
        return unknownType_value;
    }

    private TypeDecl unknownType_compute()
    {
        return lookupType("@primitive", "Unknown");
    }

    public boolean hasPackage(String packageName)
    {
        Object _parameters = packageName;
        if(hasPackage_String_values == null)
            hasPackage_String_values = new HashMap(4);
        if(hasPackage_String_values.containsKey(_parameters))
            return ((Boolean)hasPackage_String_values.get(_parameters)).booleanValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        boolean hasPackage_String_value = hasPackage_compute(packageName);
        if(isFinal && num == state().boundariesCrossed)
            hasPackage_String_values.put(_parameters, Boolean.valueOf(hasPackage_String_value));
        return hasPackage_String_value;
    }

    private boolean hasPackage_compute(String packageName)
    {
        return isPackage(packageName);
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(packageName);
        _parameters.add(typeName);
        if(lookupType_String_String_values == null)
            lookupType_String_String_values = new HashMap(4);
        if(lookupType_String_String_values.containsKey(_parameters))
            return (TypeDecl)lookupType_String_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl lookupType_String_String_value = lookupType_compute(packageName, typeName);
        if(isFinal && num == state().boundariesCrossed)
            lookupType_String_String_values.put(_parameters, lookupType_String_String_value);
        return lookupType_String_String_value;
    }

    private TypeDecl lookupType_compute(String packageName, String typeName)
    {
        String fullName = packageName.equals("") ? typeName : (new StringBuilder()).append(packageName).append(".").append(typeName).toString();
        for(int i = 0; i < getNumCompilationUnit(); i++)
        {
            for(int j = 0; j < getCompilationUnit(i).getNumTypeDecl(); j++)
            {
                TypeDecl type = getCompilationUnit(i).getTypeDecl(j);
                if(type.fullName().equals(fullName))
                    return type;
            }

        }

        return lookupLibType(packageName, typeName);
    }

    public TypeDecl lookupLibType(String packageName, String typeName)
    {
        List _parameters = new ArrayList(2);
        _parameters.add(packageName);
        _parameters.add(typeName);
        if(lookupLibType_String_String_values == null)
            lookupLibType_String_String_values = new HashMap(4);
        if(lookupLibType_String_String_values.containsKey(_parameters))
            return (TypeDecl)lookupLibType_String_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl lookupLibType_String_String_value = lookupLibType_compute(packageName, typeName);
        if(isFinal && num == state().boundariesCrossed)
            lookupLibType_String_String_values.put(_parameters, lookupLibType_String_String_value);
        return lookupLibType_String_String_value;
    }

    private TypeDecl lookupLibType_compute(String packageName, String typeName)
    {
        String fullName = packageName.equals("") ? typeName : (new StringBuilder()).append(packageName).append(".").append(typeName).toString();
        if(packageName.equals("@primitive"))
        {
            PrimitiveCompilationUnit unit = getPrimitiveCompilationUnit();
            if(typeName.equals("boolean"))
                return unit.typeBoolean();
            if(typeName.equals("byte"))
                return unit.typeByte();
            if(typeName.equals("short"))
                return unit.typeShort();
            if(typeName.equals("char"))
                return unit.typeChar();
            if(typeName.equals("int"))
                return unit.typeInt();
            if(typeName.equals("long"))
                return unit.typeLong();
            if(typeName.equals("float"))
                return unit.typeFloat();
            if(typeName.equals("double"))
                return unit.typeDouble();
            if(typeName.equals("null"))
                return unit.typeNull();
            if(typeName.equals("void"))
                return unit.typeVoid();
            if(typeName.equals("Unknown"))
                return unit.unknownType();
        }
        CompilationUnit libUnit = getLibCompilationUnit(fullName);
        if(libUnit != null)
        {
            for(int j = 0; j < libUnit.getNumTypeDecl(); j++)
            {
                TypeDecl type = libUnit.getTypeDecl(j);
                if(type.fullName().equals(fullName))
                    return type;
            }

        }
        return null;
    }

    public CompilationUnit getLibCompilationUnit(String fullName)
    {
        Object _parameters = fullName;
        if(getLibCompilationUnit_String_values == null)
            getLibCompilationUnit_String_values = new HashMap(4);
        if(getLibCompilationUnit_String_values.containsKey(_parameters))
            return (CompilationUnit)getLibCompilationUnit_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        CompilationUnit getLibCompilationUnit_String_value = getLibCompilationUnit_compute(fullName);
        if(getLibCompilationUnit_String_list == null)
        {
            getLibCompilationUnit_String_list = new soot.JastAddJ.List();
            getLibCompilationUnit_String_list.is$Final = true;
            getLibCompilationUnit_String_list.setParent(this);
        }
        getLibCompilationUnit_String_list.add(getLibCompilationUnit_String_value);
        if(getLibCompilationUnit_String_value != null)
            getLibCompilationUnit_String_value.is$Final = true;
        getLibCompilationUnit_String_values.put(_parameters, getLibCompilationUnit_String_value);
        return getLibCompilationUnit_String_value;
    }

    private CompilationUnit getLibCompilationUnit_compute(String fullName)
    {
        return getCompilationUnit(fullName);
    }

    public PrimitiveCompilationUnit getPrimitiveCompilationUnit()
    {
        if(getPrimitiveCompilationUnit_computed)
        {
            return getPrimitiveCompilationUnit_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            getPrimitiveCompilationUnit_value = getPrimitiveCompilationUnit_compute();
            getPrimitiveCompilationUnit_value.setParent(this);
            getPrimitiveCompilationUnit_value.is$Final = true;
            getPrimitiveCompilationUnit_computed = true;
            return getPrimitiveCompilationUnit_value;
        }
    }

    private PrimitiveCompilationUnit getPrimitiveCompilationUnit_compute()
    {
        PrimitiveCompilationUnit u = new PrimitiveCompilationUnit();
        u.setPackageDecl("@primitive");
        return u;
    }

    public ConstructorDecl unknownConstructor()
    {
        if(unknownConstructor_computed)
            return unknownConstructor_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        unknownConstructor_value = unknownConstructor_compute();
        if(isFinal && num == state().boundariesCrossed)
            unknownConstructor_computed = true;
        return unknownConstructor_value;
    }

    private ConstructorDecl unknownConstructor_compute()
    {
        return (ConstructorDecl)unknownType().constructors().iterator().next();
    }

    public WildcardsCompilationUnit wildcards()
    {
        if(wildcards_computed)
        {
            return wildcards_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            wildcards_value = wildcards_compute();
            wildcards_value.setParent(this);
            wildcards_value.is$Final = true;
            wildcards_computed = true;
            return wildcards_value;
        }
    }

    private WildcardsCompilationUnit wildcards_compute()
    {
        return new WildcardsCompilationUnit("wildcards", new soot.JastAddJ.List(), new soot.JastAddJ.List());
    }

    public TypeDecl Define_TypeDecl_superType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public ConstructorDecl Define_ConstructorDecl_constructorDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public TypeDecl Define_TypeDecl_componentType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unknownType();
    }

    public LabeledStmt Define_LabeledStmt_lookupLabel(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_isDest(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_isSource(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return true;
    }

    public boolean Define_boolean_isIncOrDec(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_isDAbefore(ASTNode caller, ASTNode child, Variable v)
    {
        int childIndex = getIndexOfChild(caller);
        return true;
    }

    public boolean Define_boolean_isDUbefore(ASTNode caller, ASTNode child, Variable v)
    {
        int childIndex = getIndexOfChild(caller);
        return true;
    }

    public TypeDecl Define_TypeDecl_typeException(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return lookupType("java.lang", "Exception");
    }

    public TypeDecl Define_TypeDecl_typeRuntimeException(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return lookupType("java.lang", "RuntimeException");
    }

    public TypeDecl Define_TypeDecl_typeError(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return lookupType("java.lang", "Error");
    }

    public TypeDecl Define_TypeDecl_typeNullPointerException(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return lookupType("java.lang", "NullPointerException");
    }

    public TypeDecl Define_TypeDecl_typeThrowable(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return lookupType("java.lang", "Throwable");
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        int childIndex = getIndexOfChild(caller);
        throw new Error("Operation handlesException not supported");
    }

    public Collection Define_Collection_lookupConstructor(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return Collections.EMPTY_LIST;
    }

    public Collection Define_Collection_lookupSuperConstructor(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return Collections.EMPTY_LIST;
    }

    public Expr Define_Expr_nestedScope(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        throw new UnsupportedOperationException();
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return Collections.EMPTY_LIST;
    }

    public TypeDecl Define_TypeDecl_typeObject(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeObject();
    }

    public TypeDecl Define_TypeDecl_typeCloneable(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeCloneable();
    }

    public TypeDecl Define_TypeDecl_typeSerializable(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeSerializable();
    }

    public TypeDecl Define_TypeDecl_typeBoolean(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeBoolean();
    }

    public TypeDecl Define_TypeDecl_typeByte(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeByte();
    }

    public TypeDecl Define_TypeDecl_typeShort(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeShort();
    }

    public TypeDecl Define_TypeDecl_typeChar(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeChar();
    }

    public TypeDecl Define_TypeDecl_typeInt(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeInt();
    }

    public TypeDecl Define_TypeDecl_typeLong(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeLong();
    }

    public TypeDecl Define_TypeDecl_typeFloat(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeFloat();
    }

    public TypeDecl Define_TypeDecl_typeDouble(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeDouble();
    }

    public TypeDecl Define_TypeDecl_typeString(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeString();
    }

    public TypeDecl Define_TypeDecl_typeVoid(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeVoid();
    }

    public TypeDecl Define_TypeDecl_typeNull(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeNull();
    }

    public TypeDecl Define_TypeDecl_unknownType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unknownType();
    }

    public boolean Define_boolean_hasPackage(ASTNode caller, ASTNode child, String packageName)
    {
        int childIndex = getIndexOfChild(caller);
        return hasPackage(packageName);
    }

    public TypeDecl Define_TypeDecl_lookupType(ASTNode caller, ASTNode child, String packageName, String typeName)
    {
        int childIndex = getIndexOfChild(caller);
        return lookupType(packageName, typeName);
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return SimpleSet.emptySet;
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return SimpleSet.emptySet;
    }

    public boolean Define_boolean_mayBePublic(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeProtected(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBePrivate(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeStatic(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeFinal(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeAbstract(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeVolatile(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeTransient(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeStrictfp(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeSynchronized(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayBeNative(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public ASTNode Define_ASTNode_enclosingBlock(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public VariableScope Define_VariableScope_outerScope(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        throw new UnsupportedOperationException("outerScope() not defined");
    }

    public boolean Define_boolean_insideLoop(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_insideSwitch(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public Case Define_Case_bind(ASTNode caller, ASTNode child, Case c)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public String Define_String_typeDeclIndent(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return "";
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return NameType.NO_NAME;
    }

    public boolean Define_boolean_isAnonymous(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public Variable Define_Variable_unknownField(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unknownType().findSingleVariable("unknown");
    }

    public MethodDecl Define_MethodDecl_unknownMethod(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        Iterator iter = unknownType().memberMethods("unknown").iterator();
        if(iter.hasNext())
        {
            MethodDecl m = (MethodDecl)iter.next();
            return m;
        } else
        {
            throw new Error("Could not find method unknown in type Unknown");
        }
    }

    public ConstructorDecl Define_ConstructorDecl_unknownConstructor(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unknownConstructor();
    }

    public TypeDecl Define_TypeDecl_declType(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        return null;
    }

    public BodyDecl Define_BodyDecl_enclosingBodyDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_isMemberType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public TypeDecl Define_TypeDecl_switchType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unknownType();
    }

    public TypeDecl Define_TypeDecl_returnType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeVoid();
    }

    public TypeDecl Define_TypeDecl_enclosingInstance(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public String Define_String_methodHost(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        throw new Error("Needs extra equation for methodHost()");
    }

    public boolean Define_boolean_inExplicitConstructorInvocation(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_inStaticContext(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_reportUnreachable(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return true;
    }

    public boolean Define_boolean_isMethodParameter(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_isConstructorParameter(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_isExceptionHandlerParameter(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_mayUseAnnotationTarget(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public ElementValue Define_ElementValue_lookupElementTypeValue(ASTNode caller, ASTNode child, String name)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_withinSuppressWarnings(ASTNode caller, ASTNode child, String s)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_withinDeprecatedAnnotation(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public Annotation Define_Annotation_lookupAnnotation(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        int i = getIndexOfChild(caller);
        return null;
    }

    public TypeDecl Define_TypeDecl_enclosingAnnotationDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return unknownType();
    }

    public TypeDecl Define_TypeDecl_assignConvertedType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return typeNull();
    }

    public boolean Define_boolean_inExtendsOrImplements(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public TypeDecl Define_TypeDecl_typeWildcard(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return wildcards().typeWildcard();
    }

    public TypeDecl Define_TypeDecl_lookupWildcardExtends(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        int childIndex = getIndexOfChild(caller);
        return wildcards().lookupWildcardExtends(typeDecl);
    }

    public TypeDecl Define_TypeDecl_lookupWildcardSuper(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        int childIndex = getIndexOfChild(caller);
        return wildcards().lookupWildcardSuper(typeDecl);
    }

    public LUBType Define_LUBType_lookupLUBType(ASTNode caller, ASTNode child, Collection bounds)
    {
        int childIndex = getIndexOfChild(caller);
        return wildcards().lookupLUBType(bounds);
    }

    public GLBType Define_GLBType_lookupGLBType(ASTNode caller, ASTNode child, ArrayList bounds)
    {
        int childIndex = getIndexOfChild(caller);
        return wildcards().lookupGLBType(bounds);
    }

    public TypeDecl Define_TypeDecl_genericDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_variableArityValid(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public TypeDecl Define_TypeDecl_expectedType(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        return null;
    }

    public Stmt Define_soot_jimple_Stmt_condition_false_label(ASTNode caller, ASTNode child)
    {
        if(caller == getCompilationUnitListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            throw new Error("condition_false_label not implemented");
        } else
        {
            return getParent().Define_soot_jimple_Stmt_condition_false_label(this, caller);
        }
    }

    public Stmt Define_soot_jimple_Stmt_condition_true_label(ASTNode caller, ASTNode child)
    {
        if(caller == getCompilationUnitListNoTransform())
        {
            int i = caller.getIndexOfChild(child);
            throw new Error("condition_true_label not implemented");
        } else
        {
            return getParent().Define_soot_jimple_Stmt_condition_true_label(this, caller);
        }
    }

    public int Define_int_localNum(ASTNode caller, ASTNode child)
    {
        if(caller == getCompilationUnitListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            return 0;
        } else
        {
            return getParent().Define_int_localNum(this, caller);
        }
    }

    public boolean Define_boolean_enclosedByExceptionHandler(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public ArrayList Define_ArrayList_exceptionRanges(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_isCatchParam(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        return false;
    }

    public CatchClause Define_CatchClause_catchClause(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        throw new IllegalStateException("Could not find parent catch clause");
    }

    public boolean Define_boolean_resourcePreviouslyDeclared(ASTNode caller, ASTNode child, String name)
    {
        int i = getIndexOfChild(caller);
        return false;
    }

    public ClassInstanceExpr Define_ClassInstanceExpr_getClassInstanceExpr(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_isAnonymousDecl(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_isExplicitGenericConstructorAccess(ASTNode caller, ASTNode child)
    {
        int i = getIndexOfChild(caller);
        return false;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile ASTNode fullCopy()
    {
        return fullCopy();
    }

    public volatile ASTNode copy()
    {
        return copy();
    }

    public volatile ASTNode clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Symbol clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected BytecodeReader bytecodeReader;
    protected JavaParser javaParser;
    private boolean pathsInitialized;
    private ArrayList classPath;
    private ArrayList sourcePath;
    private FileNamesPart sourceFiles;
    public int classFileReadTime;
    public static final int SRC_PREC_JAVA = 1;
    public static final int SRC_PREC_CLASS = 2;
    public static final int SRC_PREC_ONLY_CLASS = 3;
    private int srcPrec;
    private HashMap loadedCompilationUnit;
    protected boolean typeObject_computed;
    protected TypeDecl typeObject_value;
    protected boolean typeCloneable_computed;
    protected TypeDecl typeCloneable_value;
    protected boolean typeSerializable_computed;
    protected TypeDecl typeSerializable_value;
    protected boolean typeBoolean_computed;
    protected TypeDecl typeBoolean_value;
    protected boolean typeByte_computed;
    protected TypeDecl typeByte_value;
    protected boolean typeShort_computed;
    protected TypeDecl typeShort_value;
    protected boolean typeChar_computed;
    protected TypeDecl typeChar_value;
    protected boolean typeInt_computed;
    protected TypeDecl typeInt_value;
    protected boolean typeLong_computed;
    protected TypeDecl typeLong_value;
    protected boolean typeFloat_computed;
    protected TypeDecl typeFloat_value;
    protected boolean typeDouble_computed;
    protected TypeDecl typeDouble_value;
    protected boolean typeString_computed;
    protected TypeDecl typeString_value;
    protected boolean typeVoid_computed;
    protected TypeDecl typeVoid_value;
    protected boolean typeNull_computed;
    protected TypeDecl typeNull_value;
    protected boolean unknownType_computed;
    protected TypeDecl unknownType_value;
    protected Map hasPackage_String_values;
    protected Map lookupType_String_String_values;
    protected Map lookupLibType_String_String_values;
    protected Map getLibCompilationUnit_String_values;
    protected soot.JastAddJ.List getLibCompilationUnit_String_list;
    protected boolean getPrimitiveCompilationUnit_computed;
    protected PrimitiveCompilationUnit getPrimitiveCompilationUnit_value;
    protected boolean unknownConstructor_computed;
    protected ConstructorDecl unknownConstructor_value;
    protected boolean wildcards_computed;
    protected WildcardsCompilationUnit wildcards_value;

}
