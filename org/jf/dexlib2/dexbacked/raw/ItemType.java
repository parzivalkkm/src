// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ItemType.java

package org.jf.dexlib2.dexbacked.raw;


public class ItemType
{

    public ItemType()
    {
    }

    public static String getItemTypeName(int itemType)
    {
        switch(itemType)
        {
        case 0: // '\0'
            return "header_item";

        case 1: // '\001'
            return "string_id_item";

        case 2: // '\002'
            return "type_id_item";

        case 3: // '\003'
            return "proto_id_item";

        case 4: // '\004'
            return "field_id_item";

        case 5: // '\005'
            return "method_id_item";

        case 6: // '\006'
            return "class_def_item";

        case 7: // '\007'
            return "call_site_id_item";

        case 8: // '\b'
            return "method_handle_item";

        case 4096: 
            return "map_list";

        case 4097: 
            return "type_list";

        case 4098: 
            return "annotation_set_ref_list";

        case 4099: 
            return "annotation_set_item";

        case 8192: 
            return "class_data_item";

        case 8193: 
            return "code_item";

        case 8194: 
            return "string_data_item";

        case 8195: 
            return "debug_info_item";

        case 8196: 
            return "annotation_item";

        case 8197: 
            return "encoded_array_item";

        case 8198: 
            return "annotation_directory_item";

        case 61440: 
            return "hiddenapi_class_data_item";
        }
        return "unknown dex item type";
    }

    public static final int HEADER_ITEM = 0;
    public static final int STRING_ID_ITEM = 1;
    public static final int TYPE_ID_ITEM = 2;
    public static final int PROTO_ID_ITEM = 3;
    public static final int FIELD_ID_ITEM = 4;
    public static final int METHOD_ID_ITEM = 5;
    public static final int CLASS_DEF_ITEM = 6;
    public static final int CALL_SITE_ID_ITEM = 7;
    public static final int METHOD_HANDLE_ITEM = 8;
    public static final int MAP_LIST = 4096;
    public static final int TYPE_LIST = 4097;
    public static final int ANNOTATION_SET_REF_LIST = 4098;
    public static final int ANNOTATION_SET_ITEM = 4099;
    public static final int CLASS_DATA_ITEM = 8192;
    public static final int CODE_ITEM = 8193;
    public static final int STRING_DATA_ITEM = 8194;
    public static final int DEBUG_INFO_ITEM = 8195;
    public static final int ANNOTATION_ITEM = 8196;
    public static final int ENCODED_ARRAY_ITEM = 8197;
    public static final int ANNOTATION_DIRECTORY_ITEM = 8198;
    public static final int HIDDENAPI_CLASS_DATA_ITEM = 61440;
}
