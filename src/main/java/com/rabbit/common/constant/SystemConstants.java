package com.rabbit.common.constant;

public class SystemConstants {

    /**
     * 是否定义
     */
    public static enum IS_YES {
        NO(0, "否"), YES(1, "是");
        private Integer code = null;
        private String name = null;

        IS_YES(Integer code, String name) {
            this.code = code;
            this.name = name;
        }

        public static String getName(Integer code) {
            for (IS_YES isYes : IS_YES.values()) {
                if (isYes.getCode().equals(code)) {
                    return isYes.getName();
                }
            }
            return "";
        }

        public static Integer getCode(String name) {
            for (IS_YES isYes : IS_YES.values()) {
                if (isYes.getName().equals(name)) {
                    return isYes.getCode();
                }
            }
            return null;
        }

        public Integer getCode() {
            return code;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * 是否删除
     */
    public static enum IS_DELETE {
        NORMAL(0, "未删除"), DELETED(1, "已删除");
        private Integer code = null;
        private String name = null;

        IS_DELETE(Integer code, String name) {
            this.code = code;
            this.name = name;
        }

        public Integer getCode() {
            return code;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * 是否启用
     */
    public static enum ENABLE_STATUS {
        ENABLE(0, "禁用"), DISABLE(1, "启用");

        private Integer code = null;
        private String name = null;

        ENABLE_STATUS(Integer code, String name) {
            this.code = code;
            this.name = name;
        }

        public Integer getCode() {
            return code;
        }

        public String getName() {
            return name;
        }
    }

    public static final String LINE_SEPARATOR = System.getProperty("line.separator");

    public static final String SPLIT_SEPARATOR = ";";

    public static final String SPLIT_SEPARATOR_END = "；";

    public static final String SPLIT_COMMA = "，";

    public static final String SPLIT_ENCOMMA = ",";

    public static final String SPLIT_BAR = "-";

    public static final String SPLIT_COLON = "：";

    public static final String SPLIT_DENG = "、";

    public static final String IMPORT_EXCEL_ERROR_FIELD = "失败原因";

    public static final String IMPORT_EXCEL_ERROR_REPEAT = "excel中存在相同数据";

}
