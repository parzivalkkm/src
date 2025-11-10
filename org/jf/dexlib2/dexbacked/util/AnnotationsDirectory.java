// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationsDirectory.java

package org.jf.dexlib2.dexbacked.util;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Set;
import org.jf.dexlib2.dexbacked.*;

// Referenced classes of package org.jf.dexlib2.dexbacked.util:
//            FixedSizeList, FixedSizeSet

public abstract class AnnotationsDirectory
{
    private static class AnnotationsDirectoryImpl extends AnnotationsDirectory
    {
        private class AnnotationIteratorImpl
            implements AnnotationIterator
        {

            public int seekTo(int itemIndex)
            {
                for(; currentItemIndex < itemIndex && currentIndex + 1 < size; currentItemIndex = dexFile.getDataBuffer().readSmallUint(startOffset + currentIndex * 8))
                    currentIndex++;

                if(currentItemIndex == itemIndex)
                    return dexFile.getDataBuffer().readSmallUint(startOffset + currentIndex * 8 + 4);
                else
                    return 0;
            }

            public void reset()
            {
                currentItemIndex = dexFile.getDataBuffer().readSmallUint(startOffset);
                currentIndex = 0;
            }

            private final int startOffset;
            private final int size;
            private int currentIndex;
            private int currentItemIndex;
            final AnnotationsDirectoryImpl this$0;

            public AnnotationIteratorImpl(int startOffset, int size)
            {
                this$0 = AnnotationsDirectoryImpl.this;
                super();
                this.startOffset = startOffset;
                this.size = size;
                currentItemIndex = dexFile.getDataBuffer().readSmallUint(startOffset);
                currentIndex = 0;
            }
        }


        public int getFieldAnnotationCount()
        {
            return dexFile.getDataBuffer().readSmallUint(directoryOffset + 4);
        }

        public int getMethodAnnotationCount()
        {
            return dexFile.getDataBuffer().readSmallUint(directoryOffset + 8);
        }

        public int getParameterAnnotationCount()
        {
            return dexFile.getDataBuffer().readSmallUint(directoryOffset + 12);
        }

        public Set getClassAnnotations()
        {
            return getAnnotations(dexFile, dexFile.getDataBuffer().readSmallUint(directoryOffset));
        }

        public AnnotationIterator getFieldAnnotationIterator()
        {
            int fieldAnnotationCount = getFieldAnnotationCount();
            if(fieldAnnotationCount == 0)
                return AnnotationIterator.EMPTY;
            else
                return new AnnotationIteratorImpl(directoryOffset + 16, fieldAnnotationCount);
        }

        public AnnotationIterator getMethodAnnotationIterator()
        {
            int methodCount = getMethodAnnotationCount();
            if(methodCount == 0)
            {
                return AnnotationIterator.EMPTY;
            } else
            {
                int fieldCount = getFieldAnnotationCount();
                int methodAnnotationsOffset = directoryOffset + 16 + fieldCount * 8;
                return new AnnotationIteratorImpl(methodAnnotationsOffset, methodCount);
            }
        }

        public AnnotationIterator getParameterAnnotationIterator()
        {
            int parameterAnnotationCount = getParameterAnnotationCount();
            if(parameterAnnotationCount == 0)
            {
                return AnnotationIterator.EMPTY;
            } else
            {
                int fieldCount = getFieldAnnotationCount();
                int methodCount = getMethodAnnotationCount();
                int parameterAnnotationsOffset = directoryOffset + 16 + fieldCount * 8 + methodCount * 8;
                return new AnnotationIteratorImpl(parameterAnnotationsOffset, parameterAnnotationCount);
            }
        }

        public final DexBackedDexFile dexFile;
        private final int directoryOffset;
        private static final int FIELD_COUNT_OFFSET = 4;
        private static final int METHOD_COUNT_OFFSET = 8;
        private static final int PARAMETER_COUNT_OFFSET = 12;
        private static final int ANNOTATIONS_START_OFFSET = 16;
        private static final int FIELD_ANNOTATION_SIZE = 8;
        private static final int METHOD_ANNOTATION_SIZE = 8;

        public AnnotationsDirectoryImpl(DexBackedDexFile dexFile, int directoryOffset)
        {
            this.dexFile = dexFile;
            this.directoryOffset = directoryOffset;
        }
    }

    public static interface AnnotationIterator
    {

        public abstract int seekTo(int i);

        public abstract void reset();

        public static final AnnotationIterator EMPTY = new AnnotationIterator() {

            public int seekTo(int key)
            {
                return 0;
            }

            public void reset()
            {
            }

        }
;

    }


    public AnnotationsDirectory()
    {
    }

    public abstract int getFieldAnnotationCount();

    public abstract Set getClassAnnotations();

    public abstract AnnotationIterator getFieldAnnotationIterator();

    public abstract AnnotationIterator getMethodAnnotationIterator();

    public abstract AnnotationIterator getParameterAnnotationIterator();

    public static AnnotationsDirectory newOrEmpty(DexBackedDexFile dexFile, int directoryAnnotationsOffset)
    {
        if(directoryAnnotationsOffset == 0)
            return EMPTY;
        else
            return new AnnotationsDirectoryImpl(dexFile, directoryAnnotationsOffset);
    }

    public static Set getAnnotations(final DexBackedDexFile dexFile, final int annotationSetOffset)
    {
        if(annotationSetOffset != 0)
        {
            final int size = dexFile.getDataBuffer().readSmallUint(annotationSetOffset);
            return new FixedSizeSet() {

                public DexBackedAnnotation readItem(int index)
                {
                    int annotationOffset = dexFile.getDataBuffer().readSmallUint(annotationSetOffset + 4 + 4 * index);
                    return new DexBackedAnnotation(dexFile, annotationOffset);
                }

                public int size()
                {
                    return size;
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final DexBackedDexFile val$dexFile;
                final int val$annotationSetOffset;
                final int val$size;

            
            {
                dexFile = dexbackeddexfile;
                annotationSetOffset = i;
                size = j;
                super();
            }
            }
;
        } else
        {
            return ImmutableSet.of();
        }
    }

    public static List getParameterAnnotations(final DexBackedDexFile dexFile, final int annotationSetListOffset)
    {
        if(annotationSetListOffset > 0)
        {
            final int size = dexFile.getDataBuffer().readSmallUint(annotationSetListOffset);
            return new FixedSizeList() {

                public Set readItem(int index)
                {
                    int annotationSetOffset = dexFile.getDataBuffer().readSmallUint(annotationSetListOffset + 4 + index * 4);
                    return AnnotationsDirectory.getAnnotations(dexFile, annotationSetOffset);
                }

                public int size()
                {
                    return size;
                }

                public volatile Object readItem(int i)
                {
                    return readItem(i);
                }

                final DexBackedDexFile val$dexFile;
                final int val$annotationSetListOffset;
                final int val$size;

            
            {
                dexFile = dexbackeddexfile;
                annotationSetListOffset = i;
                size = j;
                super();
            }
            }
;
        } else
        {
            return ImmutableList.of();
        }
    }

    public static final AnnotationsDirectory EMPTY = new AnnotationsDirectory() {

        public int getFieldAnnotationCount()
        {
            return 0;
        }

        public Set getClassAnnotations()
        {
            return ImmutableSet.of();
        }

        public AnnotationIterator getFieldAnnotationIterator()
        {
            return AnnotationIterator.EMPTY;
        }

        public AnnotationIterator getMethodAnnotationIterator()
        {
            return AnnotationIterator.EMPTY;
        }

        public AnnotationIterator getParameterAnnotationIterator()
        {
            return AnnotationIterator.EMPTY;
        }

    }
;

}
