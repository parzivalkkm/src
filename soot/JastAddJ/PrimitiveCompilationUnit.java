// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrimitiveCompilationUnit.java

package soot.JastAddJ;

import beaver.Symbol;

// Referenced classes of package soot.JastAddJ:
//            CompilationUnit, ASTNode, List, ImportDecl, 
//            TypeDecl, BooleanType, Modifiers, Modifier, 
//            ByteType, ShortType, CharType, IntType, 
//            LongType, FloatType, DoubleType, VoidType, 
//            NullType, UnknownType, MethodDecl, PrimitiveTypeAccess, 
//            Opt, FieldDeclaration, ConstructorDecl, Block, 
//            ClassDecl

public class PrimitiveCompilationUnit extends CompilationUnit
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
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
        typeVoid_computed = false;
        typeVoid_value = null;
        typeNull_computed = false;
        typeNull_value = null;
        unknownType_computed = false;
        unknownType_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public PrimitiveCompilationUnit clone()
        throws CloneNotSupportedException
    {
        PrimitiveCompilationUnit node = (PrimitiveCompilationUnit)super.clone();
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
        node.typeVoid_computed = false;
        node.typeVoid_value = null;
        node.typeNull_computed = false;
        node.typeNull_value = null;
        node.unknownType_computed = false;
        node.unknownType_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public PrimitiveCompilationUnit copy()
    {
        try
        {
            PrimitiveCompilationUnit node = clone();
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

    public PrimitiveCompilationUnit fullCopy()
    {
        PrimitiveCompilationUnit tree = copy();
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

    public PrimitiveCompilationUnit()
    {
        typeBoolean_computed = false;
        typeByte_computed = false;
        typeShort_computed = false;
        typeChar_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
        typeFloat_computed = false;
        typeDouble_computed = false;
        typeVoid_computed = false;
        typeNull_computed = false;
        unknownType_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 0);
        setChild(new List(), 1);
    }

    public PrimitiveCompilationUnit(String p0, List p1, List p2)
    {
        typeBoolean_computed = false;
        typeByte_computed = false;
        typeShort_computed = false;
        typeChar_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
        typeFloat_computed = false;
        typeDouble_computed = false;
        typeVoid_computed = false;
        typeNull_computed = false;
        unknownType_computed = false;
        setPackageDecl(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    public PrimitiveCompilationUnit(Symbol p0, List p1, List p2)
    {
        typeBoolean_computed = false;
        typeByte_computed = false;
        typeShort_computed = false;
        typeChar_computed = false;
        typeInt_computed = false;
        typeLong_computed = false;
        typeFloat_computed = false;
        typeDouble_computed = false;
        typeVoid_computed = false;
        typeNull_computed = false;
        unknownType_computed = false;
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

    public TypeDecl typeBoolean()
    {
        if(typeBoolean_computed)
        {
            return typeBoolean_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeBoolean_value = typeBoolean_compute();
            typeBoolean_value.setParent(this);
            typeBoolean_value.is$Final = true;
            typeBoolean_computed = true;
            return typeBoolean_value;
        }
    }

    private TypeDecl typeBoolean_compute()
    {
        BooleanType type = new BooleanType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("boolean");
        type.setSuperClassAccess(unknownType().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeByte()
    {
        if(typeByte_computed)
        {
            return typeByte_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeByte_value = typeByte_compute();
            typeByte_value.setParent(this);
            typeByte_value.is$Final = true;
            typeByte_computed = true;
            return typeByte_value;
        }
    }

    private TypeDecl typeByte_compute()
    {
        ByteType type = new ByteType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("byte");
        type.setSuperClassAccess(typeShort().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeShort()
    {
        if(typeShort_computed)
        {
            return typeShort_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeShort_value = typeShort_compute();
            typeShort_value.setParent(this);
            typeShort_value.is$Final = true;
            typeShort_computed = true;
            return typeShort_value;
        }
    }

    private TypeDecl typeShort_compute()
    {
        ShortType type = new ShortType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("short");
        type.setSuperClassAccess(typeInt().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeChar()
    {
        if(typeChar_computed)
        {
            return typeChar_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeChar_value = typeChar_compute();
            typeChar_value.setParent(this);
            typeChar_value.is$Final = true;
            typeChar_computed = true;
            return typeChar_value;
        }
    }

    private TypeDecl typeChar_compute()
    {
        CharType type = new CharType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("char");
        type.setSuperClassAccess(typeInt().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeInt()
    {
        if(typeInt_computed)
        {
            return typeInt_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeInt_value = typeInt_compute();
            typeInt_value.setParent(this);
            typeInt_value.is$Final = true;
            typeInt_computed = true;
            return typeInt_value;
        }
    }

    private TypeDecl typeInt_compute()
    {
        IntType type = new IntType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("int");
        type.setSuperClassAccess(typeLong().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeLong()
    {
        if(typeLong_computed)
        {
            return typeLong_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeLong_value = typeLong_compute();
            typeLong_value.setParent(this);
            typeLong_value.is$Final = true;
            typeLong_computed = true;
            return typeLong_value;
        }
    }

    private TypeDecl typeLong_compute()
    {
        LongType type = new LongType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("long");
        type.setSuperClassAccess(typeFloat().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeFloat()
    {
        if(typeFloat_computed)
        {
            return typeFloat_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeFloat_value = typeFloat_compute();
            typeFloat_value.setParent(this);
            typeFloat_value.is$Final = true;
            typeFloat_computed = true;
            return typeFloat_value;
        }
    }

    private TypeDecl typeFloat_compute()
    {
        FloatType type = new FloatType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("float");
        type.setSuperClassAccess(typeDouble().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeDouble()
    {
        if(typeDouble_computed)
        {
            return typeDouble_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeDouble_value = typeDouble_compute();
            typeDouble_value.setParent(this);
            typeDouble_value.is$Final = true;
            typeDouble_computed = true;
            return typeDouble_value;
        }
    }

    private TypeDecl typeDouble_compute()
    {
        DoubleType type = new DoubleType();
        type.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        type.setID("double");
        type.setSuperClassAccess(unknownType().createQualifiedAccess());
        return type;
    }

    public TypeDecl typeVoid()
    {
        if(typeVoid_computed)
        {
            return typeVoid_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeVoid_value = typeVoid_compute();
            typeVoid_value.setParent(this);
            typeVoid_value.is$Final = true;
            typeVoid_computed = true;
            return typeVoid_value;
        }
    }

    private TypeDecl typeVoid_compute()
    {
        VoidType classDecl = new VoidType();
        classDecl.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        classDecl.setID("void");
        return classDecl;
    }

    public TypeDecl typeNull()
    {
        if(typeNull_computed)
        {
            return typeNull_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            typeNull_value = typeNull_compute();
            typeNull_value.setParent(this);
            typeNull_value.is$Final = true;
            typeNull_computed = true;
            return typeNull_value;
        }
    }

    private TypeDecl typeNull_compute()
    {
        NullType classDecl = new NullType();
        classDecl.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        classDecl.setID("null");
        return classDecl;
    }

    public TypeDecl unknownType()
    {
        if(unknownType_computed)
        {
            return unknownType_value;
        } else
        {
            ASTNode.State state = state();
            int num = state.boundariesCrossed;
            boolean isFinal = is$Final();
            unknownType_value = unknownType_compute();
            unknownType_value.setParent(this);
            unknownType_value.is$Final = true;
            unknownType_computed = true;
            return unknownType_value;
        }
    }

    private TypeDecl unknownType_compute()
    {
        ClassDecl classDecl = new UnknownType();
        classDecl.setModifiers(new Modifiers((new List()).add(new Modifier("public"))));
        classDecl.setID("Unknown");
        MethodDecl methodDecl = new MethodDecl(new Modifiers((new List()).add(new Modifier("public"))), new PrimitiveTypeAccess("Unknown"), "unknown", new List(), new List(), new Opt());
        classDecl.addBodyDecl(methodDecl);
        FieldDeclaration fieldDecl = new FieldDeclaration(new Modifiers((new List()).add(new Modifier("public"))), new PrimitiveTypeAccess("Unknown"), "unknown", new Opt());
        classDecl.addBodyDecl(fieldDecl);
        ConstructorDecl constrDecl = new ConstructorDecl(new Modifiers((new List()).add(new Modifier("public"))), "Unknown", new List(), new List(), new Opt(), new Block());
        classDecl.addBodyDecl(constrDecl);
        return classDecl;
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
    protected boolean typeVoid_computed;
    protected TypeDecl typeVoid_value;
    protected boolean typeNull_computed;
    protected TypeDecl typeNull_value;
    protected boolean unknownType_computed;
    protected TypeDecl unknownType_value;
}
