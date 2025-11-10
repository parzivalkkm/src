// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WildcardsCompilationUnit.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;

// Referenced classes of package soot.JastAddJ:
//            CompilationUnit, List, TypeDecl, LUBType, 
//            Modifiers, Modifier, ASTNode, ImportDecl, 
//            WildcardType, WildcardExtendsType, WildcardSuperType, GLBType

public class WildcardsCompilationUnit extends CompilationUnit
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        typeWildcard_computed = false;
        typeWildcard_value = null;
        lookupWildcardExtends_TypeDecl_values = null;
        lookupWildcardExtends_TypeDecl_list = null;
        lookupWildcardSuper_TypeDecl_values = null;
        lookupWildcardSuper_TypeDecl_list = null;
        lookupLUBType_Collection_values = null;
        lookupLUBType_Collection_list = null;
        lookupGLBType_ArrayList_values = null;
        lookupGLBType_ArrayList_list = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public WildcardsCompilationUnit clone()
        throws CloneNotSupportedException
    {
        WildcardsCompilationUnit node = (WildcardsCompilationUnit)super.clone();
        node.typeWildcard_computed = false;
        node.typeWildcard_value = null;
        node.lookupWildcardExtends_TypeDecl_values = null;
        node.lookupWildcardExtends_TypeDecl_list = null;
        node.lookupWildcardSuper_TypeDecl_values = null;
        node.lookupWildcardSuper_TypeDecl_list = null;
        node.lookupLUBType_Collection_values = null;
        node.lookupLUBType_Collection_list = null;
        node.lookupGLBType_ArrayList_values = null;
        node.lookupGLBType_ArrayList_list = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public WildcardsCompilationUnit copy()
    {
        try
        {
            WildcardsCompilationUnit node = clone();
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

    public WildcardsCompilationUnit fullCopy()
    {
        WildcardsCompilationUnit tree = copy();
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

    public static LUBType createLUBType(Collection bounds)
    {
        List boundList = new List();
        StringBuffer name = new StringBuffer();
        TypeDecl typeDecl;
        for(Iterator iter = bounds.iterator(); iter.hasNext(); name.append((new StringBuilder()).append("& ").append(typeDecl.typeName()).toString()))
        {
            typeDecl = (TypeDecl)iter.next();
            boundList.add(typeDecl.createBoundAccess());
        }

        LUBType decl = new LUBType(new Modifiers((new List()).add(new Modifier("public"))), name.toString(), new List(), boundList);
        return decl;
    }

    public WildcardsCompilationUnit()
    {
        typeWildcard_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 0);
        setChild(new List(), 1);
    }

    public WildcardsCompilationUnit(String p0, List p1, List p2)
    {
        typeWildcard_computed = false;
        setPackageDecl(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    public WildcardsCompilationUnit(Symbol p0, List p1, List p2)
    {
        typeWildcard_computed = false;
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

    public TypeDecl typeWildcard()
    {
        if(typeWildcard_computed)
        {
            return typeWildcard_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeWildcard_value = typeWildcard_compute();
            typeWildcard_value.setParent(this);
            typeWildcard_value.is$Final = true;
            typeWildcard_computed = true;
            return typeWildcard_value;
        }
    }

    private TypeDecl typeWildcard_compute()
    {
        TypeDecl decl = new WildcardType(new Modifiers((new List()).add(new Modifier("public"))), "?", new List());
        return decl;
    }

    public TypeDecl lookupWildcardExtends(TypeDecl bound)
    {
        Object _parameters = bound;
        if(lookupWildcardExtends_TypeDecl_values == null)
            lookupWildcardExtends_TypeDecl_values = new HashMap(4);
        if(lookupWildcardExtends_TypeDecl_values.containsKey(_parameters))
            return (TypeDecl)lookupWildcardExtends_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl lookupWildcardExtends_TypeDecl_value = lookupWildcardExtends_compute(bound);
        if(lookupWildcardExtends_TypeDecl_list == null)
        {
            lookupWildcardExtends_TypeDecl_list = new List();
            lookupWildcardExtends_TypeDecl_list.is$Final = true;
            lookupWildcardExtends_TypeDecl_list.setParent(this);
        }
        lookupWildcardExtends_TypeDecl_list.add(lookupWildcardExtends_TypeDecl_value);
        if(lookupWildcardExtends_TypeDecl_value != null)
            lookupWildcardExtends_TypeDecl_value.is$Final = true;
        lookupWildcardExtends_TypeDecl_values.put(_parameters, lookupWildcardExtends_TypeDecl_value);
        return lookupWildcardExtends_TypeDecl_value;
    }

    private TypeDecl lookupWildcardExtends_compute(TypeDecl bound)
    {
        TypeDecl decl = new WildcardExtendsType(new Modifiers((new List()).add(new Modifier("public"))), (new StringBuilder()).append("? extends ").append(bound.fullName()).toString(), new List(), bound.createBoundAccess());
        return decl;
    }

    public TypeDecl lookupWildcardSuper(TypeDecl bound)
    {
        Object _parameters = bound;
        if(lookupWildcardSuper_TypeDecl_values == null)
            lookupWildcardSuper_TypeDecl_values = new HashMap(4);
        if(lookupWildcardSuper_TypeDecl_values.containsKey(_parameters))
            return (TypeDecl)lookupWildcardSuper_TypeDecl_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        TypeDecl lookupWildcardSuper_TypeDecl_value = lookupWildcardSuper_compute(bound);
        if(lookupWildcardSuper_TypeDecl_list == null)
        {
            lookupWildcardSuper_TypeDecl_list = new List();
            lookupWildcardSuper_TypeDecl_list.is$Final = true;
            lookupWildcardSuper_TypeDecl_list.setParent(this);
        }
        lookupWildcardSuper_TypeDecl_list.add(lookupWildcardSuper_TypeDecl_value);
        if(lookupWildcardSuper_TypeDecl_value != null)
            lookupWildcardSuper_TypeDecl_value.is$Final = true;
        lookupWildcardSuper_TypeDecl_values.put(_parameters, lookupWildcardSuper_TypeDecl_value);
        return lookupWildcardSuper_TypeDecl_value;
    }

    private TypeDecl lookupWildcardSuper_compute(TypeDecl bound)
    {
        TypeDecl decl = new WildcardSuperType(new Modifiers((new List()).add(new Modifier("public"))), (new StringBuilder()).append("? super ").append(bound.fullName()).toString(), new List(), bound.createBoundAccess());
        return decl;
    }

    public LUBType lookupLUBType(Collection bounds)
    {
        Object _parameters = bounds;
        if(lookupLUBType_Collection_values == null)
            lookupLUBType_Collection_values = new HashMap(4);
        if(lookupLUBType_Collection_values.containsKey(_parameters))
            return (LUBType)lookupLUBType_Collection_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        LUBType lookupLUBType_Collection_value = lookupLUBType_compute(bounds);
        if(lookupLUBType_Collection_list == null)
        {
            lookupLUBType_Collection_list = new List();
            lookupLUBType_Collection_list.is$Final = true;
            lookupLUBType_Collection_list.setParent(this);
        }
        lookupLUBType_Collection_list.add(lookupLUBType_Collection_value);
        if(lookupLUBType_Collection_value != null)
            lookupLUBType_Collection_value.is$Final = true;
        lookupLUBType_Collection_values.put(_parameters, lookupLUBType_Collection_value);
        return lookupLUBType_Collection_value;
    }

    private LUBType lookupLUBType_compute(Collection bounds)
    {
        return createLUBType(bounds);
    }

    public GLBType lookupGLBType(ArrayList bounds)
    {
        Object _parameters = bounds;
        if(lookupGLBType_ArrayList_values == null)
            lookupGLBType_ArrayList_values = new HashMap(4);
        if(lookupGLBType_ArrayList_values.containsKey(_parameters))
            return (GLBType)lookupGLBType_ArrayList_values.get(_parameters);
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        GLBType lookupGLBType_ArrayList_value = lookupGLBType_compute(bounds);
        if(lookupGLBType_ArrayList_list == null)
        {
            lookupGLBType_ArrayList_list = new List();
            lookupGLBType_ArrayList_list.is$Final = true;
            lookupGLBType_ArrayList_list.setParent(this);
        }
        lookupGLBType_ArrayList_list.add(lookupGLBType_ArrayList_value);
        if(lookupGLBType_ArrayList_value != null)
            lookupGLBType_ArrayList_value.is$Final = true;
        lookupGLBType_ArrayList_values.put(_parameters, lookupGLBType_ArrayList_value);
        return lookupGLBType_ArrayList_value;
    }

    private GLBType lookupGLBType_compute(ArrayList bounds)
    {
        List boundList = new List();
        StringBuffer name = new StringBuffer();
        TypeDecl typeDecl;
        for(Iterator iter = bounds.iterator(); iter.hasNext(); name.append((new StringBuilder()).append("& ").append(typeDecl.typeName()).toString()))
        {
            typeDecl = (TypeDecl)iter.next();
            boundList.add(typeDecl.createBoundAccess());
        }

        GLBType decl = new GLBType(new Modifiers((new List()).add(new Modifier("public"))), name.toString(), new List(), boundList);
        return decl;
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile CompilationUnit fullCopy()
    {
        return fullCopy();
    }

    public volatile CompilationUnit copy()
    {
        return copy();
    }

    public volatile CompilationUnit clone()
        throws CloneNotSupportedException
    {
        return clone();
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

    protected boolean typeWildcard_computed;
    protected TypeDecl typeWildcard_value;
    protected Map lookupWildcardExtends_TypeDecl_values;
    protected List lookupWildcardExtends_TypeDecl_list;
    protected Map lookupWildcardSuper_TypeDecl_values;
    protected List lookupWildcardSuper_TypeDecl_list;
    protected Map lookupLUBType_Collection_values;
    protected List lookupLUBType_Collection_list;
    protected Map lookupGLBType_ArrayList_values;
    protected List lookupGLBType_ArrayList_list;
}
