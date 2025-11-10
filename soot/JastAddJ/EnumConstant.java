// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumConstant.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.HashMap;
import java.util.Iterator;

// Referenced classes of package soot.JastAddJ:
//            FieldDeclaration, Opt, EnumInstanceExpr, AnonymousDecl, 
//            Modifiers, ClassInstanceExpr, BodyDecl, ConstructorDecl, 
//            ASTNode, List, Expr, Access, 
//            SimpleSet, MethodDecl, TypeDecl, NameType, 
//            MemberDecl

public class EnumConstant extends FieldDeclaration
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        getTypeAccess_computed = false;
        getTypeAccess_value = null;
        localMethodsSignatureMap_computed = false;
        localMethodsSignatureMap_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public EnumConstant clone()
        throws CloneNotSupportedException
    {
        EnumConstant node = (EnumConstant)super.clone();
        node.getTypeAccess_computed = false;
        node.getTypeAccess_value = null;
        node.localMethodsSignatureMap_computed = false;
        node.localMethodsSignatureMap_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public EnumConstant copy()
    {
        try
        {
            EnumConstant node = clone();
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

    public EnumConstant fullCopy()
    {
        EnumConstant tree = copy();
        if(children != null)
        {
            for(int i = 0; i < children.length; i++)
                switch(i)
                {
                case 4: // '\004'
                    tree.children[i] = null;
                    break;

                default:
                    ASTNode child = children[i];
                    if(child != null)
                    {
                        child = child.fullCopy();
                        tree.setChild(child, i);
                    }
                    break;
                }

        }
        return tree;
    }

    public EnumConstant(Modifiers mods, String name, List args, List bds)
    {
        this(mods, name, args, new Opt(new EnumInstanceExpr(createOptAnonymousDecl(bds))));
    }

    private static Opt createOptAnonymousDecl(List bds)
    {
        if(bds.getNumChildNoTransform() == 0)
            return new Opt();
        else
            return new Opt(new AnonymousDecl(new Modifiers(), "Anonymous", bds));
    }

    public int getNumBodyDecl()
    {
        int cnt = 0;
        ClassInstanceExpr init = (ClassInstanceExpr)getInit();
        if(!init.hasTypeDecl())
            return 0;
        Iterator iterator = init.getTypeDecl().getBodyDecls().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            BodyDecl bd = (BodyDecl)iterator.next();
            if(!(bd instanceof ConstructorDecl))
                cnt++;
        } while(true);
        return cnt;
    }

    public BodyDecl getBodyDecl(int i)
    {
label0:
        {
            ClassInstanceExpr init = (ClassInstanceExpr)getInit();
            if(!init.hasTypeDecl())
                break label0;
            Iterator iterator = init.getTypeDecl().getBodyDecls().iterator();
            BodyDecl bd;
            do
            {
                if(!iterator.hasNext())
                    break label0;
                bd = (BodyDecl)iterator.next();
            } while((bd instanceof ConstructorDecl) || i-- != 0);
            return bd;
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public void toString(StringBuffer s)
    {
        s.append(indent());
        getModifiers().toString(s);
        s.append(getID());
        s.append("(");
        if(getNumArg() > 0)
        {
            getArg(0).toString(s);
            for(int i = 1; i < getNumArg(); i++)
            {
                s.append(", ");
                getArg(i).toString(s);
            }

        }
        s.append(")");
        if(getNumBodyDecl() > 0)
        {
            s.append(" {");
            for(int i = 0; i < getNumBodyDecl(); i++)
            {
                BodyDecl d = getBodyDecl(i);
                d.toString(s);
            }

            s.append((new StringBuilder()).append(indent()).append("}").toString());
        }
        s.append(",\n");
    }

    public EnumConstant()
    {
        getTypeAccess_computed = false;
        localMethodsSignatureMap_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[4];
        setChild(new List(), 1);
        setChild(new Opt(), 2);
    }

    public EnumConstant(Modifiers p0, String p1, List p2, Opt p3)
    {
        getTypeAccess_computed = false;
        localMethodsSignatureMap_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    public EnumConstant(Modifiers p0, Symbol p1, List p2, Opt p3)
    {
        getTypeAccess_computed = false;
        localMethodsSignatureMap_computed = false;
        setChild(p0, 0);
        setID(p1);
        setChild(p2, 1);
        setChild(p3, 2);
    }

    protected int numChildren()
    {
        return 3;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifiers(Modifiers node)
    {
        setChild(node, 0);
    }

    public Modifiers getModifiers()
    {
        return (Modifiers)getChild(0);
    }

    public Modifiers getModifiersNoTransform()
    {
        return (Modifiers)getChildNoTransform(0);
    }

    public void setID(String value)
    {
        tokenString_ID = value;
    }

    public void setID(Symbol symbol)
    {
        if(symbol.value != null && !(symbol.value instanceof String))
        {
            throw new UnsupportedOperationException("setID is only valid for String lexemes");
        } else
        {
            tokenString_ID = (String)symbol.value;
            IDstart = symbol.getStart();
            IDend = symbol.getEnd();
            return;
        }
    }

    public String getID()
    {
        return tokenString_ID == null ? "" : tokenString_ID;
    }

    public void setArgList(List list)
    {
        setChild(list, 1);
    }

    public int getNumArg()
    {
        return getArgList().getNumChild();
    }

    public int getNumArgNoTransform()
    {
        return getArgListNoTransform().getNumChildNoTransform();
    }

    public Expr getArg(int i)
    {
        return (Expr)getArgList().getChild(i);
    }

    public void addArg(Expr node)
    {
        List list = parent != null && state != null ? getArgList() : getArgListNoTransform();
        list.addChild(node);
    }

    public void addArgNoTransform(Expr node)
    {
        List list = getArgListNoTransform();
        list.addChild(node);
    }

    public void setArg(Expr node, int i)
    {
        List list = getArgList();
        list.setChild(node, i);
    }

    public List getArgs()
    {
        return getArgList();
    }

    public List getArgsNoTransform()
    {
        return getArgListNoTransform();
    }

    public List getArgList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getArgListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void setInitOpt(Opt opt)
    {
        setChild(opt, 2);
    }

    public boolean hasInit()
    {
        return getInitOpt().getNumChild() != 0;
    }

    public Expr getInit()
    {
        return (Expr)getInitOpt().getChild(0);
    }

    public void setInit(Expr node)
    {
        getInitOpt().setChild(node, 0);
    }

    public Opt getInitOpt()
    {
        return (Opt)getChild(2);
    }

    public Opt getInitOptNoTransform()
    {
        return (Opt)getChildNoTransform(2);
    }

    public void setTypeAccess(Access node)
    {
        setChild(node, 3);
    }

    public Access getTypeAccessNoTransform()
    {
        return (Access)getChildNoTransform(3);
    }

    protected int getTypeAccessChildPosition()
    {
        return 3;
    }

    public boolean isEnumConstant()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isPublic()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isStatic()
    {
        ASTNode.State state = state();
        return true;
    }

    public boolean isFinal()
    {
        ASTNode.State state = state();
        return true;
    }

    public Access getTypeAccess()
    {
        if(getTypeAccess_computed)
            return (Access)getChild(getTypeAccessChildPosition());
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        getTypeAccess_value = getTypeAccess_compute();
        setTypeAccess(getTypeAccess_value);
        if(isFinal && num == state().boundariesCrossed)
            getTypeAccess_computed = true;
        return (Access)getChild(getTypeAccessChildPosition());
    }

    private Access getTypeAccess_compute()
    {
        return hostType().createQualifiedAccess();
    }

    public SimpleSet localMethodsSignature(String signature)
    {
        ASTNode.State state = state();
        SimpleSet set = (SimpleSet)localMethodsSignatureMap().get(signature);
        if(set != null)
            return set;
        else
            return SimpleSet.emptySet;
    }

    public HashMap localMethodsSignatureMap()
    {
        if(localMethodsSignatureMap_computed)
            return localMethodsSignatureMap_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        localMethodsSignatureMap_value = localMethodsSignatureMap_compute();
        if(isFinal && num == state().boundariesCrossed)
            localMethodsSignatureMap_computed = true;
        return localMethodsSignatureMap_value;
    }

    private HashMap localMethodsSignatureMap_compute()
    {
        HashMap map = new HashMap(getNumBodyDecl());
        for(int i = 0; i < getNumBodyDecl(); i++)
            if(getBodyDecl(i) instanceof MethodDecl)
            {
                MethodDecl decl = (MethodDecl)getBodyDecl(i);
                map.put(decl.signature(), decl);
            }

        return map;
    }

    public boolean implementsMethod(MethodDecl method)
    {
        ASTNode.State state = state();
        SimpleSet set = localMethodsSignature(method.signature());
        if(set.size() == 1)
        {
            MethodDecl n = (MethodDecl)set.iterator().next();
            if(!n.isAbstract())
                return true;
        }
        return false;
    }

    public int sootTypeModifiers()
    {
        ASTNode.State state = state();
        return super.sootTypeModifiers() | 0x4000;
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getTypeAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return super.Define_NameType_nameType(caller, child);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile FieldDeclaration fullCopy()
    {
        return fullCopy();
    }

    public volatile FieldDeclaration copy()
    {
        return copy();
    }

    public volatile FieldDeclaration clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile MemberDecl clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    public volatile BodyDecl clone()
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

    protected boolean getTypeAccess_computed;
    protected Access getTypeAccess_value;
    protected boolean localMethodsSignatureMap_computed;
    protected HashMap localMethodsSignatureMap_value;
}
