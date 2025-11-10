// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CompilationUnit.java

package soot.JastAddJ;

import beaver.Symbol;
import java.io.PrintStream;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, SingleTypeImportDecl, TypeDecl, List, 
//            ImportDecl, SingleStaticImportDecl, SimpleSet, ParTypeDecl, 
//            Access, NameType, Problem

public class CompilationUnit extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        packageName_computed = false;
        packageName_value = null;
        lookupType_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public CompilationUnit clone()
        throws CloneNotSupportedException
    {
        CompilationUnit node = (CompilationUnit)super.clone();
        node.packageName_computed = false;
        node.packageName_value = null;
        node.lookupType_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public CompilationUnit copy()
    {
        try
        {
            CompilationUnit node = clone();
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

    public CompilationUnit fullCopy()
    {
        CompilationUnit tree = copy();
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

    public void setRelativeName(String name)
    {
        relativeName = name;
    }

    public void setPathName(String name)
    {
        pathName = name;
    }

    public void setFromSource(boolean value)
    {
        fromSource = value;
    }

    public Collection parseErrors()
    {
        return parseErrors;
    }

    public void addParseError(Problem msg)
    {
        parseErrors.add(msg);
    }

    public void errorCheck(Collection collection)
    {
        collectErrors();
        collection.addAll(errors);
    }

    public void errorCheck(Collection err, Collection warn)
    {
        collectErrors();
        err.addAll(errors);
        warn.addAll(warnings);
    }

    public void refined_NameCheck_CompilationUnit_nameCheck()
    {
label0:
        for(int i = 0; i < getNumImportDecl(); i++)
        {
            ImportDecl decl = getImportDecl(i);
            if(!(decl instanceof SingleTypeImportDecl))
                continue;
            TypeDecl importedType = decl.getAccess().type();
            Iterator iter = localLookupType(importedType.name()).iterator();
            do
            {
                TypeDecl local;
                do
                {
                    if(!iter.hasNext())
                        continue label0;
                    local = (TypeDecl)iter.next();
                } while(local == importedType);
                error((new StringBuilder()).append("imported type ").append(decl).append(" is conflicting with visible type").toString());
            } while(true);
        }

    }

    public void toString(StringBuffer s)
    {
        try
        {
            if(!getPackageDecl().equals(""))
                s.append((new StringBuilder()).append("package ").append(getPackageDecl()).append(";\n").toString());
            for(int i = 0; i < getNumImportDecl(); i++)
                getImportDecl(i).toString(s);

            for(int i = 0; i < getNumTypeDecl(); i++)
            {
                getTypeDecl(i).toString(s);
                s.append("\n");
            }

        }
        catch(NullPointerException e)
        {
            System.out.print((new StringBuilder()).append("Error in compilation unit hosting ").append(getTypeDecl(0).typeName()).toString());
            throw e;
        }
    }

    public void transformation()
    {
        if(fromSource())
        {
            for(int i = 0; i < getNumTypeDecl(); i++)
                getTypeDecl(i).transformation();

        }
    }

    public CompilationUnit()
    {
        errors = new ArrayList();
        warnings = new ArrayList();
        parseErrors = new ArrayList();
        isResolved = false;
        packageName_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 0);
        setChild(new List(), 1);
    }

    public CompilationUnit(String p0, List p1, List p2)
    {
        errors = new ArrayList();
        warnings = new ArrayList();
        parseErrors = new ArrayList();
        isResolved = false;
        packageName_computed = false;
        setPackageDecl(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    public CompilationUnit(Symbol p0, List p1, List p2)
    {
        errors = new ArrayList();
        warnings = new ArrayList();
        parseErrors = new ArrayList();
        isResolved = false;
        packageName_computed = false;
        setPackageDecl(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    protected int numChildren()
    {
        return 2;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setPackageDecl(String value)
    {
        tokenjava_lang_String_PackageDecl = value;
    }

    public void setPackageDecl(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setPackageDecl is only valid for String lexemes");
        } else
        {
            tokenjava_lang_String_PackageDecl = (String)symbol.value;
            PackageDeclstart = symbol.getStart();
            PackageDeclend = symbol.getEnd();
            return;
        }
    }

    public String getPackageDecl()
    {
        return tokenjava_lang_String_PackageDecl == null ? "" : tokenjava_lang_String_PackageDecl;
    }

    public void setImportDeclList(List list)
    {
        setChild(list, 0);
    }

    public int getNumImportDecl()
    {
        return getImportDeclList().getNumChild();
    }

    public int getNumImportDeclNoTransform()
    {
        return getImportDeclListNoTransform().getNumChildNoTransform();
    }

    public ImportDecl getImportDecl(int i)
    {
        return (ImportDecl)getImportDeclList().getChild(i);
    }

    public void addImportDecl(ImportDecl node)
    {
        List list = parent != null && state != null ? getImportDeclList() : getImportDeclListNoTransform();
        list.addChild(node);
    }

    public void addImportDeclNoTransform(ImportDecl node)
    {
        List list = getImportDeclListNoTransform();
        list.addChild(node);
    }

    public void setImportDecl(ImportDecl node, int i)
    {
        List list = getImportDeclList();
        list.setChild(node, i);
    }

    public List getImportDecls()
    {
        return getImportDeclList();
    }

    public List getImportDeclsNoTransform()
    {
        return getImportDeclListNoTransform();
    }

    public List getImportDeclList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getImportDeclListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public void setTypeDeclList(List list)
    {
        setChild(list, 1);
    }

    public int getNumTypeDecl()
    {
        return getTypeDeclList().getNumChild();
    }

    public int getNumTypeDeclNoTransform()
    {
        return getTypeDeclListNoTransform().getNumChildNoTransform();
    }

    public TypeDecl getTypeDecl(int i)
    {
        return (TypeDecl)getTypeDeclList().getChild(i);
    }

    public void addTypeDecl(TypeDecl node)
    {
        List list = parent != null && state != null ? getTypeDeclList() : getTypeDeclListNoTransform();
        list.addChild(node);
    }

    public void addTypeDeclNoTransform(TypeDecl node)
    {
        List list = getTypeDeclListNoTransform();
        list.addChild(node);
    }

    public void setTypeDecl(TypeDecl node, int i)
    {
        List list = getTypeDeclList();
        list.setChild(node, i);
    }

    public List getTypeDecls()
    {
        return getTypeDeclList();
    }

    public List getTypeDeclsNoTransform()
    {
        return getTypeDeclListNoTransform();
    }

    public List getTypeDeclList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getTypeDeclListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void nameCheck()
    {
        refined_NameCheck_CompilationUnit_nameCheck();
        for(int i = 0; i < getNumImportDecl(); i++)
        {
            if(!(getImportDecl(i) instanceof SingleStaticImportDecl))
                continue;
            SingleStaticImportDecl decl = (SingleStaticImportDecl)getImportDecl(i);
            String name = decl.name();
            if(decl.importedTypes(name).isEmpty())
                continue;
            TypeDecl type = (TypeDecl)decl.importedTypes(name).iterator().next();
            if(localLookupType(name).contains(type))
                decl.error((new StringBuilder()).append(packageName()).append(".").append(name).append(" is already defined in this compilation unit").toString());
        }

    }

    private SimpleSet refined_TypeScopePropagation_CompilationUnit_Child_lookupType_String(String name)
    {
        SimpleSet set = localLookupType(name);
        if(!set.isEmpty())
            return set;
        set = importedTypes(name);
        if(!set.isEmpty())
            return set;
        TypeDecl result = lookupType(packageName(), name);
        if(result != null && result.accessibleFromPackage(packageName()))
            return SimpleSet.emptySet.add(result);
        set = importedTypesOnDemand(name);
        if(!set.isEmpty())
            return set;
        result = lookupType("@primitive", name);
        if(result != null)
            return SimpleSet.emptySet.add(result);
        result = lookupType("java.lang", name);
        if(result != null && result.accessibleFromPackage(packageName()))
            return SimpleSet.emptySet.add(result);
        else
            return lookupType(name);
    }

    public String relativeName()
    {
        ASTNode.State state = state();
        return relativeName;
    }

    public String pathName()
    {
        ASTNode.State state = state();
        return pathName;
    }

    public boolean fromSource()
    {
        ASTNode.State state = state();
        return fromSource;
    }

    public SimpleSet localLookupType(String name)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumTypeDecl(); i++)
            if(getTypeDecl(i).name().equals(name))
                return SimpleSet.emptySet.add(getTypeDecl(i));

        return SimpleSet.emptySet;
    }

    public SimpleSet importedTypes(String name)
    {
        ASTNode.State state = state();
        SimpleSet set = SimpleSet.emptySet;
        for(int i = 0; i < getNumImportDecl(); i++)
        {
            if(getImportDecl(i).isOnDemand())
                continue;
            for(Iterator iter = getImportDecl(i).importedTypes(name).iterator(); iter.hasNext();)
                set = set.add(iter.next());

        }

        return set;
    }

    public SimpleSet importedTypesOnDemand(String name)
    {
        ASTNode.State state = state();
        SimpleSet set = SimpleSet.emptySet;
        for(int i = 0; i < getNumImportDecl(); i++)
        {
            if(!getImportDecl(i).isOnDemand())
                continue;
            for(Iterator iter = getImportDecl(i).importedTypes(name).iterator(); iter.hasNext();)
                set = set.add(iter.next());

        }

        return set;
    }

    public String dumpString()
    {
        ASTNode.State state = state();
        return (new StringBuilder()).append(getClass().getName()).append(" [").append(getPackageDecl()).append("]").toString();
    }

    public String packageName()
    {
        if(packageName_computed)
            return packageName_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        packageName_value = packageName_compute();
        if(isFinal && num == state().boundariesCrossed)
            packageName_computed = true;
        return packageName_value;
    }

    private String packageName_compute()
    {
        return getPackageDecl();
    }

    public SimpleSet importedFields(String name)
    {
        ASTNode.State state = state();
        SimpleSet set = SimpleSet.emptySet;
        for(int i = 0; i < getNumImportDecl(); i++)
        {
            if(getImportDecl(i).isOnDemand())
                continue;
            for(Iterator iter = getImportDecl(i).importedFields(name).iterator(); iter.hasNext();)
                set = set.add(iter.next());

        }

        return set;
    }

    public SimpleSet importedFieldsOnDemand(String name)
    {
        ASTNode.State state = state();
        SimpleSet set = SimpleSet.emptySet;
        for(int i = 0; i < getNumImportDecl(); i++)
        {
            if(!getImportDecl(i).isOnDemand())
                continue;
            for(Iterator iter = getImportDecl(i).importedFields(name).iterator(); iter.hasNext();)
                set = set.add(iter.next());

        }

        return set;
    }

    public Collection importedMethods(String name)
    {
        ASTNode.State state = state();
        Collection list = new ArrayList();
        for(int i = 0; i < getNumImportDecl(); i++)
            if(!getImportDecl(i).isOnDemand())
                list.addAll(getImportDecl(i).importedMethods(name));

        return list;
    }

    public Collection importedMethodsOnDemand(String name)
    {
        ASTNode.State state = state();
        Collection list = new ArrayList();
        for(int i = 0; i < getNumImportDecl(); i++)
            if(getImportDecl(i).isOnDemand())
                list.addAll(getImportDecl(i).importedMethods(name));

        return list;
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public SimpleSet lookupType(String name)
    {
        Object _parameters = name;
        if(lookupType_String_values == null)
            lookupType_String_values = new HashMap(4);
        if(lookupType_String_values.containsKey(_parameters))
            return (SimpleSet)lookupType_String_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        SimpleSet lookupType_String_value = getParent().Define_SimpleSet_lookupType(this, null, name);
        if(isFinal && num == state().boundariesCrossed)
            lookupType_String_values.put(_parameters, lookupType_String_value);
        return lookupType_String_value;
    }

    public SimpleSet lookupVariable(String name)
    {
        ASTNode.State state = state();
        SimpleSet lookupVariable_String_value = getParent().Define_SimpleSet_lookupVariable(this, null, name);
        return lookupVariable_String_value;
    }

    public Collection lookupMethod(String name)
    {
        ASTNode.State state = state();
        Collection lookupMethod_String_value = getParent().Define_Collection_lookupMethod(this, null, name);
        return lookupMethod_String_value;
    }

    public CompilationUnit Define_CompilationUnit_compilationUnit(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return this;
    }

    public boolean Define_boolean_isIncOrDec(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isIncOrDec(this, caller);
        }
    }

    public boolean Define_boolean_handlesException(ASTNode caller, ASTNode child, TypeDecl exceptionType)
    {
        if(caller == getImportDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return !exceptionType.isUncheckedException();
        }
        if(caller == getTypeDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return !exceptionType.isUncheckedException();
        } else
        {
            return getParent().Define_boolean_handlesException(this, caller, exceptionType);
        }
    }

    public SimpleSet Define_SimpleSet_lookupType(ASTNode caller, ASTNode child, String name)
    {
        int childIndex;
        if(caller == getImportDeclListNoTransform())
        {
            childIndex = caller.getIndexOfChild(child);
            return lookupType(name);
        }
        childIndex = getIndexOfChild(caller);
        SimpleSet result = SimpleSet.emptySet;
        for(Iterator iter = refined_TypeScopePropagation_CompilationUnit_Child_lookupType_String(name).iterator(); iter.hasNext();)
        {
            TypeDecl typeDecl = (TypeDecl)iter.next();
            if(typeDecl instanceof ParTypeDecl)
                result = result.add(((ParTypeDecl)typeDecl).genericDecl());
            else
                result = result.add(typeDecl);
        }

        return result;
    }

    public SimpleSet Define_SimpleSet_allImportedTypes(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getImportDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return importedTypes(name);
        } else
        {
            return getParent().Define_SimpleSet_allImportedTypes(this, caller, name);
        }
    }

    public String Define_String_packageName(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return packageName();
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getImportDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return NameType.PACKAGE_NAME;
        } else
        {
            return getParent().Define_NameType_nameType(this, caller);
        }
    }

    public TypeDecl Define_TypeDecl_enclosingType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return null;
    }

    public boolean Define_boolean_isNestedType(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public boolean Define_boolean_isMemberType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return false;
        } else
        {
            return getParent().Define_boolean_isMemberType(this, caller);
        }
    }

    public boolean Define_boolean_isLocalClass(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return false;
    }

    public String Define_String_hostPackage(ASTNode caller, ASTNode child)
    {
        int childIndex = getIndexOfChild(caller);
        return packageName();
    }

    public TypeDecl Define_TypeDecl_hostType(ASTNode caller, ASTNode child)
    {
        if(caller == getImportDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return null;
        } else
        {
            return getParent().Define_TypeDecl_hostType(this, caller);
        }
    }

    public SimpleSet Define_SimpleSet_lookupVariable(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getTypeDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            SimpleSet set = importedFields(name);
            if(!set.isEmpty())
                return set;
            set = importedFieldsOnDemand(name);
            if(!set.isEmpty())
                return set;
            else
                return lookupVariable(name);
        } else
        {
            return getParent().Define_SimpleSet_lookupVariable(this, caller, name);
        }
    }

    public Collection Define_Collection_lookupMethod(ASTNode caller, ASTNode child, String name)
    {
        if(caller == getTypeDeclListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            Collection list = importedMethods(name);
            if(!list.isEmpty())
                return list;
            list = importedMethodsOnDemand(name);
            if(!list.isEmpty())
                return list;
            else
                return lookupMethod(name);
        } else
        {
            return getParent().Define_Collection_lookupMethod(this, caller, name);
        }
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

    private String relativeName;
    private String pathName;
    private boolean fromSource;
    protected ArrayList errors;
    protected ArrayList warnings;
    protected Collection parseErrors;
    public boolean isResolved;
    protected String tokenjava_lang_String_PackageDecl;
    public int PackageDeclstart;
    public int PackageDeclend;
    protected boolean packageName_computed;
    protected String packageName_value;
    protected Map lookupType_String_values;
}
