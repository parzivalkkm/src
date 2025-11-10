// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassType.java

package polyglot.types;

import java.util.List;
import polyglot.util.Enum;

// Referenced classes of package polyglot.types:
//            Importable, ReferenceType, MemberInstance, FieldInstance

public interface ClassType
    extends Importable, ReferenceType, MemberInstance
{
    public static class Kind extends Enum
    {

        public Kind(String name)
        {
            super(name);
        }
    }


    public abstract Kind kind();

    public abstract boolean isTopLevel();

    /**
     * @deprecated Method isInner is deprecated
     */

    public abstract boolean isInner();

    public abstract boolean isNested();

    public abstract boolean isInnerClass();

    public abstract boolean isMember();

    public abstract boolean isLocal();

    public abstract boolean isAnonymous();

    public abstract boolean inStaticContext();

    public abstract List constructors();

    public abstract List memberClasses();

    public abstract ClassType memberClassNamed(String s);

    public abstract FieldInstance fieldNamed(String s);

    public abstract boolean isEnclosed(ClassType classtype);

    public abstract boolean isEnclosedImpl(ClassType classtype);

    public abstract boolean hasEnclosingInstance(ClassType classtype);

    public abstract boolean hasEnclosingInstanceImpl(ClassType classtype);

    public abstract ClassType outer();

    public static final Kind TOP_LEVEL = new Kind("top-level");
    public static final Kind MEMBER = new Kind("member");
    public static final Kind LOCAL = new Kind("local");
    public static final Kind ANONYMOUS = new Kind("anonymous");

}
