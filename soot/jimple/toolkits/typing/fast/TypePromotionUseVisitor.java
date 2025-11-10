// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TypePromotionUseVisitor.java

package soot.jimple.toolkits.typing.fast;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.JimpleBody;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.toolkits.typing.fast:
//            Integer1Type, Integer127Type, Integer32767Type, WeakObjectType, 
//            IUseVisitor, AugEvalFunction, AugHierarchy, TypeResolver, 
//            Typing

public class TypePromotionUseVisitor
    implements IUseVisitor
{

    public TypePromotionUseVisitor(JimpleBody jb, Typing tg)
    {
        this.jb = jb;
        this.tg = tg;
        fail = false;
        typingChanged = false;
    }

    private Type promote(Type tlow, Type thigh)
    {
        if(tlow instanceof Integer1Type)
        {
            if(thigh instanceof IntType)
                return Integer127Type.v();
            if(thigh instanceof ShortType)
                return byteType;
            if((thigh instanceof BooleanType) || (thigh instanceof ByteType) || (thigh instanceof CharType) || (thigh instanceof Integer127Type) || (thigh instanceof Integer32767Type))
                return thigh;
            else
                throw new RuntimeException();
        }
        if(tlow instanceof Integer127Type)
        {
            if(thigh instanceof ShortType)
                return byteType;
            if(thigh instanceof IntType)
                return integer127Type;
            if((thigh instanceof ByteType) || (thigh instanceof CharType) || (thigh instanceof Integer32767Type))
                return thigh;
            else
                throw new RuntimeException();
        }
        if(tlow instanceof Integer32767Type)
        {
            if(thigh instanceof IntType)
                return integer32767Type;
            if((thigh instanceof ShortType) || (thigh instanceof CharType))
                return thigh;
            else
                throw new RuntimeException();
        } else
        {
            throw new RuntimeException();
        }
    }

    public Value visit(Value op, Type useType, Stmt stmt, boolean checkOnly)
    {
        if(finish())
            return op;
        Type t = AugEvalFunction.eval_(tg, op, stmt, jb);
        if(!AugHierarchy.ancestor_(useType, t))
        {
            logger.error(String.format("Failed Typing in %s at statement %s: Is not cast compatible: %s <-- %s", new Object[] {
                jb.getMethod().getSignature(), stmt, useType, t
            }));
            fail = true;
        } else
        if(!checkOnly && (op instanceof Local) && ((t instanceof Integer1Type) || (t instanceof Integer127Type) || (t instanceof Integer32767Type) || (t instanceof WeakObjectType)))
        {
            Local v = (Local)op;
            if(!TypeResolver.typesEqual(t, useType))
            {
                Type t_ = promote(t, useType);
                if(!TypeResolver.typesEqual(t, t_))
                {
                    tg.set(v, t_);
                    typingChanged = true;
                }
            }
        }
        return op;
    }

    public boolean finish()
    {
        return typingChanged || fail;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/typing/fast/TypePromotionUseVisitor);
    private final ByteType byteType = ByteType.v();
    private final Integer32767Type integer32767Type = Integer32767Type.v();
    private final Integer127Type integer127Type = Integer127Type.v();
    private final JimpleBody jb;
    private final Typing tg;
    public boolean fail;
    public boolean typingChanged;

}
