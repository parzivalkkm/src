// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HiddenApiClassDataItem.java

package org.jf.dexlib2.dexbacked.raw;

import java.util.Iterator;
import java.util.Set;
import org.jf.dexlib2.HiddenApiRestriction;
import org.jf.dexlib2.dexbacked.*;
import org.jf.dexlib2.dexbacked.raw.util.DexAnnotator;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.util.AnnotatedBytes;

// Referenced classes of package org.jf.dexlib2.dexbacked.raw:
//            MapItem, SectionAnnotator

public class HiddenApiClassDataItem
{

    public HiddenApiClassDataItem()
    {
    }

    public static SectionAnnotator makeAnnotator(DexAnnotator annotator, MapItem mapItem)
    {
        return new SectionAnnotator(annotator, mapItem) {

            public String getItemName()
            {
                return "hiddenapi_class_data_item";
            }

            protected void annotateItem(AnnotatedBytes out, int itemIndex, String itemIdentity)
            {
                int startOffset = out.getCursor();
                out.annotate(4, "size = 0x%x", new Object[] {
                    Integer.valueOf(dexFile.getDataBuffer().readSmallUint(out.getCursor()))
                });
                int index = 0;
                for(Iterator iterator = dexFile.getClasses().iterator(); iterator.hasNext();)
                {
                    ClassDef classDef = (ClassDef)iterator.next();
                    out.annotate(0, "[%d] %s", new Object[] {
                        Integer.valueOf(index), classDef
                    });
                    out.indent();
                    int offset = dexFile.getDataBuffer().readSmallUint(out.getCursor());
                    if(offset == 0)
                        out.annotate(4, "offset = 0x%x", new Object[] {
                            Integer.valueOf(offset)
                        });
                    else
                        out.annotate(4, "offset = 0x%x (absolute offset: 0x%x)", new Object[] {
                            Integer.valueOf(offset), Integer.valueOf(startOffset + offset)
                        });
                    int nextOffset = out.getCursor();
                    if(offset > 0)
                    {
                        out.deindent();
                        out.moveTo(startOffset + offset);
                        DexReader reader = dexFile.getBuffer().readerAt(out.getCursor());
                        for(Iterator iterator1 = classDef.getStaticFields().iterator(); iterator1.hasNext(); out.deindent())
                        {
                            Field field = (Field)iterator1.next();
                            out.annotate(0, "%s:", new Object[] {
                                field
                            });
                            out.indent();
                            int restrictions = reader.readSmallUleb128();
                            out.annotateTo(reader.getOffset(), "restriction = 0x%x: %s", new Object[] {
                                Integer.valueOf(restrictions), HiddenApiRestriction.formatHiddenRestrictions(restrictions)
                            });
                        }

                        for(Iterator iterator2 = classDef.getInstanceFields().iterator(); iterator2.hasNext(); out.deindent())
                        {
                            Field field = (Field)iterator2.next();
                            out.annotate(0, "%s:", new Object[] {
                                field
                            });
                            out.indent();
                            int restrictions = reader.readSmallUleb128();
                            out.annotateTo(reader.getOffset(), "restriction = 0x%x: %s", new Object[] {
                                Integer.valueOf(restrictions), HiddenApiRestriction.formatHiddenRestrictions(restrictions)
                            });
                        }

                        for(Iterator iterator3 = classDef.getDirectMethods().iterator(); iterator3.hasNext(); out.deindent())
                        {
                            Method method = (Method)iterator3.next();
                            out.annotate(0, "%s:", new Object[] {
                                method
                            });
                            out.indent();
                            int restrictions = reader.readSmallUleb128();
                            out.annotateTo(reader.getOffset(), "restriction = 0x%x: %s", new Object[] {
                                Integer.valueOf(restrictions), HiddenApiRestriction.formatHiddenRestrictions(restrictions)
                            });
                        }

                        for(Iterator iterator4 = classDef.getVirtualMethods().iterator(); iterator4.hasNext(); out.deindent())
                        {
                            Method method = (Method)iterator4.next();
                            out.annotate(0, "%s:", new Object[] {
                                method
                            });
                            out.indent();
                            int restrictions = reader.readSmallUleb128();
                            out.annotateTo(reader.getOffset(), "restriction = 0x%x: %s", new Object[] {
                                Integer.valueOf(restrictions), HiddenApiRestriction.formatHiddenRestrictions(restrictions)
                            });
                        }

                        out.indent();
                    }
                    out.moveTo(nextOffset);
                    out.deindent();
                    index++;
                }

            }

        }
;
    }

    public static final int SIZE_OFFSET = 0;
    public static final int OFFSETS_LIST_OFFSET = 4;
    public static final int OFFSET_ITEM_SIZE = 4;
}
