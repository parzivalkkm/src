// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Modifiers.java

package soot.JastAddJ;

import beaver.Symbol;
import java.util.*;
import soot.PhaseOptions;
import soot.options.JBOptions;
import soot.tagkit.*;

// Referenced classes of package soot.JastAddJ:
//            ASTNode, Annotation, List, Modifier, 
//            ElementValuePair, ElementValue, TypeDecl

public class Modifiers extends ASTNode
    implements Cloneable
{

    public void flushCache()
    {
        super.flushCache();
        isPublic_computed = false;
        isPrivate_computed = false;
        isProtected_computed = false;
        isStatic_computed = false;
        isFinal_computed = false;
        isAbstract_computed = false;
        isVolatile_computed = false;
        isTransient_computed = false;
        isStrictfp_computed = false;
        isSynchronized_computed = false;
        isNative_computed = false;
        isSynthetic_computed = false;
        numModifier_String_values = null;
    }

    public void flushCollectionCache()
    {
        super.flushCollectionCache();
    }

    public Modifiers clone()
        throws CloneNotSupportedException
    {
        Modifiers node = (Modifiers)super.clone();
        node.isPublic_computed = false;
        node.isPrivate_computed = false;
        node.isProtected_computed = false;
        node.isStatic_computed = false;
        node.isFinal_computed = false;
        node.isAbstract_computed = false;
        node.isVolatile_computed = false;
        node.isTransient_computed = false;
        node.isStrictfp_computed = false;
        node.isSynchronized_computed = false;
        node.isNative_computed = false;
        node.isSynthetic_computed = false;
        node.numModifier_String_values = null;
        node.in$Circle(false);
        node.is$Final(false);
        return node;
    }

    public Modifiers copy()
    {
        try
        {
            Modifiers node = clone();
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

    public Modifiers fullCopy()
    {
        Modifiers tree = copy();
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
        if(numProtectionModifiers() > 1)
            error("only one public, protected, private allowed");
        if(numModifier("static") > 1)
            error("only one static allowed");
        if(numCompletenessModifiers() > 1)
            error("only one of final, abstract, volatile allowed");
        if(numModifier("synchronized") > 1)
            error("only one synchronized allowed");
        if(numModifier("transient") > 1)
            error("only one transient allowed");
        if(numModifier("native") > 1)
            error("only one native allowed");
        if(numModifier("strictfp") > 1)
            error("only one strictfp allowed");
        if(isPublic() && !mayBePublic())
            error("modifier public not allowed in this context");
        if(isPrivate() && !mayBePrivate())
            error("modifier private not allowed in this context");
        if(isProtected() && !mayBeProtected())
            error("modifier protected not allowed in this context");
        if(isStatic() && !mayBeStatic())
            error("modifier static not allowed in this context");
        if(isFinal() && !mayBeFinal())
            error("modifier final not allowed in this context");
        if(isAbstract() && !mayBeAbstract())
            error("modifier abstract not allowed in this context");
        if(isVolatile() && !mayBeVolatile())
            error("modifier volatile not allowed in this context");
        if(isTransient() && !mayBeTransient())
            error("modifier transient not allowed in this context");
        if(isStrictfp() && !mayBeStrictfp())
            error("modifier strictfp not allowed in this context");
        if(isSynchronized() && !mayBeSynchronized())
            error("modifier synchronized not allowed in this context");
        if(isNative() && !mayBeNative())
            error("modifier native not allowed in this context");
    }

    public void toString(StringBuffer s)
    {
        for(int i = 0; i < getNumModifier(); i++)
        {
            getModifier(i).toString(s);
            s.append(" ");
        }

    }

    public void addSourceOnlyAnnotations(Collection c)
    {
        if((new JBOptions(PhaseOptions.v().getPhaseOptions("jb"))).preserve_source_annotations())
        {
            for(int i = 0; i < getNumModifier(); i++)
            {
                if(!(getModifier(i) instanceof Annotation))
                    continue;
                Annotation a = (Annotation)getModifier(i);
                if(!a.isRuntimeVisible() && !a.isRuntimeInvisible())
                {
                    VisibilityAnnotationTag tag = new VisibilityAnnotationTag(2);
                    ArrayList elements = new ArrayList(1);
                    a.appendAsAttributeTo(elements);
                    tag.addAnnotation((AnnotationTag)elements.get(0));
                    c.add(tag);
                }
            }

        }
    }

    public void addAllAnnotations(Collection c)
    {
        for(int i = 0; i < getNumModifier(); i++)
            if(getModifier(i) instanceof Annotation)
            {
                Annotation a = (Annotation)getModifier(i);
                a.appendAsAttributeTo(c);
            }

    }

    public void addRuntimeVisibleAnnotationsAttribute(Collection c)
    {
        Collection annotations = runtimeVisibleAnnotations();
        if(!annotations.isEmpty())
        {
            VisibilityAnnotationTag tag = new VisibilityAnnotationTag(0);
            ArrayList elements;
            for(Iterator iter = annotations.iterator(); iter.hasNext(); tag.addAnnotation((AnnotationTag)elements.get(0)))
            {
                Annotation annotation = (Annotation)iter.next();
                elements = new ArrayList(1);
                annotation.appendAsAttributeTo(elements);
            }

            c.add(tag);
        }
    }

    public void addRuntimeInvisibleAnnotationsAttribute(Collection c)
    {
        Collection annotations = runtimeInvisibleAnnotations();
        if(!annotations.isEmpty())
        {
            VisibilityAnnotationTag tag = new VisibilityAnnotationTag(1);
            ArrayList elements;
            for(Iterator iter = annotations.iterator(); iter.hasNext(); tag.addAnnotation((AnnotationTag)elements.get(0)))
            {
                Annotation annotation = (Annotation)iter.next();
                elements = new ArrayList(1);
                annotation.appendAsAttributeTo(elements);
            }

            c.add(tag);
        }
    }

    public Collection runtimeVisibleAnnotations()
    {
        Collection annotations = new ArrayList();
        for(int i = 0; i < getNumModifier(); i++)
            if(getModifier(i).isRuntimeVisible())
                annotations.add(getModifier(i));

        return annotations;
    }

    public Collection runtimeInvisibleAnnotations()
    {
        Collection annotations = new ArrayList();
        for(int i = 0; i < getNumModifier(); i++)
            if(getModifier(i).isRuntimeInvisible())
                annotations.add(getModifier(i));

        return annotations;
    }

    public Modifiers()
    {
        isPublic_computed = false;
        isPrivate_computed = false;
        isProtected_computed = false;
        isStatic_computed = false;
        isFinal_computed = false;
        isAbstract_computed = false;
        isVolatile_computed = false;
        isTransient_computed = false;
        isStrictfp_computed = false;
        isSynchronized_computed = false;
        isNative_computed = false;
        isSynthetic_computed = false;
    }

    public void init$Children()
    {
        children = new ASTNode[1];
        setChild(new List(), 0);
    }

    public Modifiers(List p0)
    {
        isPublic_computed = false;
        isPrivate_computed = false;
        isProtected_computed = false;
        isStatic_computed = false;
        isFinal_computed = false;
        isAbstract_computed = false;
        isVolatile_computed = false;
        isTransient_computed = false;
        isStrictfp_computed = false;
        isSynchronized_computed = false;
        isNative_computed = false;
        isSynthetic_computed = false;
        setChild(p0, 0);
    }

    protected int numChildren()
    {
        return 1;
    }

    public boolean mayHaveRewrite()
    {
        return false;
    }

    public void setModifierList(List list)
    {
        setChild(list, 0);
    }

    public int getNumModifier()
    {
        return getModifierList().getNumChild();
    }

    public int getNumModifierNoTransform()
    {
        return getModifierListNoTransform().getNumChildNoTransform();
    }

    public Modifier getModifier(int i)
    {
        return (Modifier)getModifierList().getChild(i);
    }

    public void addModifier(Modifier node)
    {
        List list = parent != null && state != null ? getModifierList() : getModifierListNoTransform();
        list.addChild(node);
    }

    public void addModifierNoTransform(Modifier node)
    {
        List list = getModifierListNoTransform();
        list.addChild(node);
    }

    public void setModifier(Modifier node, int i)
    {
        List list = getModifierList();
        list.setChild(node, i);
    }

    public List getModifiers()
    {
        return getModifierList();
    }

    public List getModifiersNoTransform()
    {
        return getModifierListNoTransform();
    }

    public List getModifierList()
    {
        List list = (List)getChild(0);
        list.getNumChild();
        return list;
    }

    public List getModifierListNoTransform()
    {
        return (List)getChildNoTransform(0);
    }

    public boolean isPublic()
    {
        if(isPublic_computed)
            return isPublic_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isPublic_value = isPublic_compute();
        if(isFinal && num == state().boundariesCrossed)
            isPublic_computed = true;
        return isPublic_value;
    }

    private boolean isPublic_compute()
    {
        return numModifier("public") != 0;
    }

    public boolean isPrivate()
    {
        if(isPrivate_computed)
            return isPrivate_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isPrivate_value = isPrivate_compute();
        if(isFinal && num == state().boundariesCrossed)
            isPrivate_computed = true;
        return isPrivate_value;
    }

    private boolean isPrivate_compute()
    {
        return numModifier("private") != 0;
    }

    public boolean isProtected()
    {
        if(isProtected_computed)
            return isProtected_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isProtected_value = isProtected_compute();
        if(isFinal && num == state().boundariesCrossed)
            isProtected_computed = true;
        return isProtected_value;
    }

    private boolean isProtected_compute()
    {
        return numModifier("protected") != 0;
    }

    public boolean isStatic()
    {
        if(isStatic_computed)
            return isStatic_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isStatic_value = isStatic_compute();
        if(isFinal && num == state().boundariesCrossed)
            isStatic_computed = true;
        return isStatic_value;
    }

    private boolean isStatic_compute()
    {
        return numModifier("static") != 0;
    }

    public boolean isFinal()
    {
        if(isFinal_computed)
            return isFinal_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isFinal_value = isFinal_compute();
        if(isFinal && num == state().boundariesCrossed)
            isFinal_computed = true;
        return isFinal_value;
    }

    private boolean isFinal_compute()
    {
        return numModifier("final") != 0;
    }

    public boolean isAbstract()
    {
        if(isAbstract_computed)
            return isAbstract_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isAbstract_value = isAbstract_compute();
        if(isFinal && num == state().boundariesCrossed)
            isAbstract_computed = true;
        return isAbstract_value;
    }

    private boolean isAbstract_compute()
    {
        return numModifier("abstract") != 0;
    }

    public boolean isVolatile()
    {
        if(isVolatile_computed)
            return isVolatile_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isVolatile_value = isVolatile_compute();
        if(isFinal && num == state().boundariesCrossed)
            isVolatile_computed = true;
        return isVolatile_value;
    }

    private boolean isVolatile_compute()
    {
        return numModifier("volatile") != 0;
    }

    public boolean isTransient()
    {
        if(isTransient_computed)
            return isTransient_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isTransient_value = isTransient_compute();
        if(isFinal && num == state().boundariesCrossed)
            isTransient_computed = true;
        return isTransient_value;
    }

    private boolean isTransient_compute()
    {
        return numModifier("transient") != 0;
    }

    public boolean isStrictfp()
    {
        if(isStrictfp_computed)
            return isStrictfp_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isStrictfp_value = isStrictfp_compute();
        if(isFinal && num == state().boundariesCrossed)
            isStrictfp_computed = true;
        return isStrictfp_value;
    }

    private boolean isStrictfp_compute()
    {
        return numModifier("strictfp") != 0;
    }

    public boolean isSynchronized()
    {
        if(isSynchronized_computed)
            return isSynchronized_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isSynchronized_value = isSynchronized_compute();
        if(isFinal && num == state().boundariesCrossed)
            isSynchronized_computed = true;
        return isSynchronized_value;
    }

    private boolean isSynchronized_compute()
    {
        return numModifier("synchronized") != 0;
    }

    public boolean isNative()
    {
        if(isNative_computed)
            return isNative_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isNative_value = isNative_compute();
        if(isFinal && num == state().boundariesCrossed)
            isNative_computed = true;
        return isNative_value;
    }

    private boolean isNative_compute()
    {
        return numModifier("native") != 0;
    }

    public boolean isSynthetic()
    {
        if(isSynthetic_computed)
            return isSynthetic_value;
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        isSynthetic_value = isSynthetic_compute();
        if(isFinal && num == state().boundariesCrossed)
            isSynthetic_computed = true;
        return isSynthetic_value;
    }

    private boolean isSynthetic_compute()
    {
        return numModifier("synthetic") != 0;
    }

    public int numProtectionModifiers()
    {
        ASTNode.State state = state();
        return numModifier("public") + numModifier("protected") + numModifier("private");
    }

    public int numCompletenessModifiers()
    {
        ASTNode.State state = state();
        return numModifier("abstract") + numModifier("final") + numModifier("volatile");
    }

    public int numModifier(String name)
    {
        Object _parameters = name;
        if(numModifier_String_values == null)
            numModifier_String_values = new HashMap(4);
        if(numModifier_String_values.containsKey(_parameters))
            return ((Integer)numModifier_String_values.get(_parameters)).intValue();
        ASTNode.State state = state();
        int num = state.boundariesCrossed;
        boolean isFinal = is$Final();
        int numModifier_String_value = numModifier_compute(name);
        if(isFinal && num == state().boundariesCrossed)
            numModifier_String_values.put(_parameters, Integer.valueOf(numModifier_String_value));
        return numModifier_String_value;
    }

    private int numModifier_compute(String name)
    {
        int n = 0;
        for(int i = 0; i < getNumModifier(); i++)
        {
            String s = getModifier(i).getID();
            if(s.equals(name))
                n++;
        }

        return n;
    }

    public Annotation annotation(TypeDecl typeDecl)
    {
        ASTNode.State state = state();
        for(int i = 0; i < getNumModifier(); i++)
        {
            if(!(getModifier(i) instanceof Annotation))
                continue;
            Annotation a = (Annotation)getModifier(i);
            if(a.type() == typeDecl)
                return a;
        }

        return null;
    }

    public boolean hasAnnotationSuppressWarnings(String s)
    {
        ASTNode.State state = state();
        Annotation a = annotation(lookupType("java.lang", "SuppressWarnings"));
        if(a != null && a.getNumElementValuePair() == 1 && a.getElementValuePair(0).getName().equals("value"))
            return a.getElementValuePair(0).getElementValue().hasValue(s);
        else
            return false;
    }

    public boolean hasDeprecatedAnnotation()
    {
        ASTNode.State state = state();
        return annotation(lookupType("java.lang", "Deprecated")) != null;
    }

    public boolean hasAnnotationSafeVarargs()
    {
        ASTNode.State state = state();
        return annotation(lookupType("java.lang", "SafeVarargs")) != null;
    }

    public TypeDecl hostType()
    {
        ASTNode.State state = state();
        TypeDecl hostType_value = getParent().Define_TypeDecl_hostType(this, null);
        return hostType_value;
    }

    public boolean mayBePublic()
    {
        ASTNode.State state = state();
        boolean mayBePublic_value = getParent().Define_boolean_mayBePublic(this, null);
        return mayBePublic_value;
    }

    public boolean mayBePrivate()
    {
        ASTNode.State state = state();
        boolean mayBePrivate_value = getParent().Define_boolean_mayBePrivate(this, null);
        return mayBePrivate_value;
    }

    public boolean mayBeProtected()
    {
        ASTNode.State state = state();
        boolean mayBeProtected_value = getParent().Define_boolean_mayBeProtected(this, null);
        return mayBeProtected_value;
    }

    public boolean mayBeStatic()
    {
        ASTNode.State state = state();
        boolean mayBeStatic_value = getParent().Define_boolean_mayBeStatic(this, null);
        return mayBeStatic_value;
    }

    public boolean mayBeFinal()
    {
        ASTNode.State state = state();
        boolean mayBeFinal_value = getParent().Define_boolean_mayBeFinal(this, null);
        return mayBeFinal_value;
    }

    public boolean mayBeAbstract()
    {
        ASTNode.State state = state();
        boolean mayBeAbstract_value = getParent().Define_boolean_mayBeAbstract(this, null);
        return mayBeAbstract_value;
    }

    public boolean mayBeVolatile()
    {
        ASTNode.State state = state();
        boolean mayBeVolatile_value = getParent().Define_boolean_mayBeVolatile(this, null);
        return mayBeVolatile_value;
    }

    public boolean mayBeTransient()
    {
        ASTNode.State state = state();
        boolean mayBeTransient_value = getParent().Define_boolean_mayBeTransient(this, null);
        return mayBeTransient_value;
    }

    public boolean mayBeStrictfp()
    {
        ASTNode.State state = state();
        boolean mayBeStrictfp_value = getParent().Define_boolean_mayBeStrictfp(this, null);
        return mayBeStrictfp_value;
    }

    public boolean mayBeSynchronized()
    {
        ASTNode.State state = state();
        boolean mayBeSynchronized_value = getParent().Define_boolean_mayBeSynchronized(this, null);
        return mayBeSynchronized_value;
    }

    public boolean mayBeNative()
    {
        ASTNode.State state = state();
        boolean mayBeNative_value = getParent().Define_boolean_mayBeNative(this, null);
        return mayBeNative_value;
    }

    public TypeDecl lookupType(String packageName, String typeName)
    {
        ASTNode.State state = state();
        TypeDecl lookupType_String_String_value = getParent().Define_TypeDecl_lookupType(this, null, packageName, typeName);
        return lookupType_String_String_value;
    }

    public Annotation Define_Annotation_lookupAnnotation(ASTNode caller, ASTNode child, TypeDecl typeDecl)
    {
        if(caller == getModifierListNoTransform())
        {
            int index = caller.getIndexOfChild(child);
            return annotation(typeDecl);
        } else
        {
            return getParent().Define_Annotation_lookupAnnotation(this, caller, typeDecl);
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

    public static final int ACC_ANNOTATION = 8192;
    public static final int ACC_ENUM = 16384;
    public static final int ACC_BRIDGE = 64;
    public static final int ACC_VARARGS = 128;
    protected boolean isPublic_computed;
    protected boolean isPublic_value;
    protected boolean isPrivate_computed;
    protected boolean isPrivate_value;
    protected boolean isProtected_computed;
    protected boolean isProtected_value;
    protected boolean isStatic_computed;
    protected boolean isStatic_value;
    protected boolean isFinal_computed;
    protected boolean isFinal_value;
    protected boolean isAbstract_computed;
    protected boolean isAbstract_value;
    protected boolean isVolatile_computed;
    protected boolean isVolatile_value;
    protected boolean isTransient_computed;
    protected boolean isTransient_value;
    protected boolean isStrictfp_computed;
    protected boolean isStrictfp_value;
    protected boolean isSynchronized_computed;
    protected boolean isSynchronized_value;
    protected boolean isNative_computed;
    protected boolean isNative_value;
    protected boolean isSynthetic_computed;
    protected boolean isSynthetic_value;
    protected Map numModifier_String_values;
}
