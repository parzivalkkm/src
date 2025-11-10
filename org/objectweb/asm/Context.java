// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Context.java

package org.objectweb.asm;


// Referenced classes of package org.objectweb.asm:
//            Attribute, Label, TypePath

final class Context
{

    Context()
    {
    }

    Attribute attributePrototypes[];
    int parsingOptions;
    char charBuffer[];
    int currentMethodAccessFlags;
    String currentMethodName;
    String currentMethodDescriptor;
    Label currentMethodLabels[];
    int currentTypeAnnotationTarget;
    TypePath currentTypeAnnotationTargetPath;
    Label currentLocalVariableAnnotationRangeStarts[];
    Label currentLocalVariableAnnotationRangeEnds[];
    int currentLocalVariableAnnotationRangeIndices[];
    int currentFrameOffset;
    int currentFrameType;
    int currentFrameLocalCount;
    int currentFrameLocalCountDelta;
    Object currentFrameLocalTypes[];
    int currentFrameStackCount;
    Object currentFrameStackTypes[];
}
