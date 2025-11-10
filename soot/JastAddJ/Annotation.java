// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Annotation.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.tagkit.AnnotationTag;

// Referenced classes of package soot.JastAddJ:
//            Modifier, AnnotationDecl, MethodDecl, AnnotationMethodDecl, 
//            ASTNode, List, Access, ElementValuePair, 
//            ElementConstantValue, TypeDecl, SimpleSet, Variable, 
//            ElementValue, Expr, NameType, BodyDecl

public class Annotation extends Modifier
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        decl_computed = false;
        decl_value = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Annotation clone()
        throws CloneNotSupportedException
    {
        Annotation node = (Annotation)super.clone();
        node.decl_computed = false;
        node.decl_value = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Annotation copy()
    {
        try
        {
            Annotation node = clone();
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

    public Annotation fullCopy()
    {
        Annotation tree = copy();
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

    public void checkModifiers()
    {
        super.checkModifiers();
        if(decl() instanceof AnnotationDecl)
        {
            AnnotationDecl T = (AnnotationDecl)decl();
            Annotation m = T.annotation(lookupType("java.lang.annotation", "Target"));
            if(m != null && m.getNumElementValuePair() == 1 && m.getElementValuePair(0).getName().equals("value"))
            {
                ElementValue v = m.getElementValuePair(0).getElementValue();
                if(!v.validTarget(this))
                    error((new StringBuilder()).append("annotation type ").append(T.typeName()).append(" is not applicable to this kind of declaration").toString());
            }
        }
    }

    public void typeCheck()
    {
        if(!decl().isAnnotationDecl())
        {
            if(!decl().isUnknown())
                error((new StringBuilder()).append(decl().typeName()).append(" is not an annotation type").toString());
        } else
        {
            TypeDecl typeDecl = decl();
            if(lookupAnnotation(typeDecl) != this)
                error((new StringBuilder()).append("duplicate annotation ").append(typeDecl.typeName()).toString());
            for(int i = 0; i < typeDecl.getNumBodyDecl(); i++)
            {
                if(!(typeDecl.getBodyDecl(i) instanceof MethodDecl))
                    continue;
                MethodDecl decl = (MethodDecl)typeDecl.getBodyDecl(i);
                if(elementValueFor(decl.name()) == null && (!(decl instanceof AnnotationMethodDecl) || !((AnnotationMethodDecl)decl).hasDefaultValue()))
                    error((new StringBuilder()).append("missing value for ").append(decl.name()).toString());
            }

            for(int i = 0; i < getNumElementValuePair(); i++)
            {
                ElementValuePair pair = getElementValuePair(i);
                if(typeDecl.memberMethods(pair.getName()).isEmpty())
                    error((new StringBuilder()).append("can not find element named ").append(pair.getName()).append(" in ").append(typeDecl.typeName()).toString());
            }

        }
        checkOverride();
    }

    public void toString(StringBuffer s)
    {
        s.append("@");
        getAccess().toString(s);
        s.append("(");
        for(int i = 0; i < getNumElementValuePair(); i++)
        {
            if(i != 0)
                s.append(", ");
            getElementValuePair(i).toString(s);
        }

        s.append(")");
    }

    public void appendAsAttributeTo(Collection list)
    {
        AnnotationTag tag = new AnnotationTag(decl().typeDescriptor(), getNumElementValuePair());
        ArrayList elements = new ArrayList(getNumElementValuePair());
        for(int i = 0; i < getNumElementValuePair(); i++)
        {
            String name = getElementValuePair(i).getName();
            ElementValue value = getElementValuePair(i).getElementValue();
            value.appendAsAttributeTo(elements, name);
        }

        tag.setElems(elements);
        list.add(tag);
    }

    public Annotation()
    {
        decl_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[2];
        setChild(new List(), 1);
    }

    public Annotation(String p0, Access p1, List p2)
    {
        decl_computed = false;
        setID(p0);
        setChild(p1, 0);
        setChild(p2, 1);
    }

    public Annotation(Symbol p0, Access p1, List p2)
    {
        decl_computed = false;
        setID(p0);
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

    public void setAccess(Access node)
    {
        setChild(node, 0);
    }

    public Access getAccess()
    {
        return (Access)getChild(0);
    }

    public Access getAccessNoTransform()
    {
        return (Access)getChildNoTransform(0);
    }

    public void setElementValuePairList(List list)
    {
        setChild(list, 1);
    }

    public int getNumElementValuePair()
    {
        return getElementValuePairList().getNumChild();
    }

    public int getNumElementValuePairNoTransform()
    {
        return getElementValuePairListNoTransform().getNumChildNoTransform();
    }

    public ElementValuePair getElementValuePair(int i)
    {
        return (ElementValuePair)getElementValuePairList().getChild(i);
    }

    public void addElementValuePair(ElementValuePair node)
    {
        List list = parent != null && state != null ? getElementValuePairList() : getElementValuePairListNoTransform();
        list.addChild(node);
    }

    public void addElementValuePairNoTransform(ElementValuePair node)
    {
        List list = getElementValuePairListNoTransform();
        list.addChild(node);
    }

    public void setElementValuePair(ElementValuePair node, int i)
    {
        List list = getElementValuePairList();
        list.setChild(node, i);
    }

    public List getElementValuePairs()
    {
        return getElementValuePairList();
    }

    public List getElementValuePairsNoTransform()
    {
        return getElementValuePairListNoTransform();
    }

    public List getElementValuePairList()
    {
        List list = (List)getChild(1);
        list.getNumChild();
        return list;
    }

    public List getElementValuePairListNoTransform()
    {
        return (List)getChildNoTransform(1);
    }

    public void checkOverride()
    {
        if(decl().fullName().equals("java.lang.Override") && (enclosingBodyDecl() instanceof MethodDecl))
        {
            MethodDecl method = (MethodDecl)enclosingBodyDecl();
            TypeDecl host = method.hostType();
            SimpleSet ancestors = host.ancestorMethods(method.signature());
            boolean found = false;
            Iterator iter = ancestors.iterator();
            do
            {
                if(!iter.hasNext())
                    break;
                MethodDecl decl = (MethodDecl)iter.next();
                if(!method.overrides(decl))
                    continue;
                found = true;
                break;
            } while(true);
            if(!found)
            {
                TypeDecl typeObject = lookupType("java.lang", "Object");
                SimpleSet overrides = typeObject.localMethodsSignature(method.signature());
                if(overrides.isEmpty() || !((MethodDecl)overrides.iterator().next()).isPublic())
                    error("method does not override a method from a supertype");
            }
        }
    }

    public TypeDecl decl()
    {
        if(decl_computed)
            return decl_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        decl_value = decl_compute();
        if(isFinal && num == state().boundariesCrossed)
            decl_computed = true;
        return decl_value;
    }

    private TypeDecl decl_compute()
    {
        return getAccess().type();
    }

    public ElementValue elementValueFor(String name)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumElementValuePair(); i++)
        {
            ElementValuePair pair = getElementValuePair(i);
            if(pair.getName().equals(name))
                return pair.getElementValue();
        }

        return null;
    }

    public TypeDecl type()
    {
        ASTNode.State state = state();
        return getAccess().type();
    }

    public boolean isMetaAnnotation()
    {
        ASTNode.State state = state();
        return hostType().isAnnotationDecl();
    }

    public boolean isRuntimeVisible()
    {
        ASTNode.State state = state();
        Annotation a = decl().annotation(lookupType("java.lang.annotation", "Retention"));
        if(a == null)
        {
            return false;
        } else
        {
            ElementConstantValue value = (ElementConstantValue)a.getElementValuePair(0).getElementValue();
            Variable v = value.getExpr().varDecl();
            return v != null && v.name().equals("RUNTIME");
        }
    }

    public boolean isRuntimeInvisible()
    {
        ASTNode.State state = state();
        Annotation a = decl().annotation(lookupType("java.lang.annotation", "Retention"));
        if(a == null)
        {
            return true;
        } else
        {
            ElementConstantValue value = (ElementConstantValue)a.getElementValuePair(0).getElementValue();
            Variable v = value.getExpr().varDecl();
            return v != null && v.name().equals("CLASS");
        }
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public boolean mayUseAnnotationTarget(String name)
    {
        ASTNode.State state = state();
        boolean mayUseAnnotationTarget_String_value = getParent().Define_boolean_mayUseAnnotationTarget(this, null, name);
        return mayUseAnnotationTarget_String_value;
    }

    public BodyDecl enclosingBodyDecl()
    {
        ASTNode.State state = state();
        BodyDecl enclosingBodyDecl_value = getParent().Define_BodyDecl_enclosingBodyDecl(this, null);
        return enclosingBodyDecl_value;
    }

    public Annotation lookupAnnotation(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        Annotation lookupAnnotation_TypeDecl_value = getParent().Define_Annotation_lookupAnnotation(this, null, typeDecl);
        return lookupAnnotation_TypeDecl_value;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public TypeDecl Define_TypeDecl_enclosingAnnotationDecl(ASTNode caller, ASTNode child)
    {
        if(caller == getElementValuePairListNoTransform())
        {
            int childIndex = caller.getIndexOfChild(child);
            return decl();
        } else
        {
            return getParent().Define_TypeDecl_enclosingAnnotationDecl(this, caller);
        }
    }

    public NameType Define_NameType_nameType(ASTNode caller, ASTNode child)
    {
        if(caller == getAccessNoTransform())
            return NameType.TYPE_NAME;
        else
            return getParent().Define_NameType_nameType(this, caller);
    }

    public ASTNode rewriteTo()
    {
        return super.rewriteTo();
    }

    public volatile Modifier fullCopy()
    {
        return fullCopy();
    }

    public volatile Modifier copy()
    {
        return copy();
    }

    public volatile Modifier clone()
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

    protected boolean decl_computed;
    protected TypeDecl decl_value;
}
