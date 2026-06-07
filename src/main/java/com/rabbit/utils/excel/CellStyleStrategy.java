package com.rabbit.utils.excel;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.excel.constant.OrderConstant;
import com.alibaba.excel.write.handler.context.CellWriteHandlerContext;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.ss.usermodel.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author zyy
 * @date 2023/7/28
 */
public class CellStyleStrategy extends HorizontalCellStyleStrategy {

    public int order() {
        return OrderConstant.DEFINE_STYLE;
    }

    public List<Integer> columnIndexList;

    public List<Integer> columnPercentIndexList;

    private CellStyle cellStyle;

    private CellStyle percentCellStyle;

    public CellStyleStrategy() {
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        headWriteCellStyle.setWrapped(true);
        headWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        headWriteCellStyle.setLocked(true);
        headWriteCellStyle.setFillPatternType(FillPatternType.SOLID_FOREGROUND);
        headWriteCellStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headWriteCellStyle.setBorderTop(BorderStyle.THIN);
        headWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        headWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        headWriteCellStyle.setBorderRight(BorderStyle.THIN);
        WriteFont headWriteFont = new WriteFont();
        headWriteFont.setFontName("宋体");
        headWriteFont.setFontHeightInPoints((short) 12);
        headWriteFont.setBold(true);
        headWriteCellStyle.setWriteFont(headWriteFont);
        this.setHeadWriteCellStyle(headWriteCellStyle);
    }

    public CellStyleStrategy(IndexedColors indexedColor) {
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        headWriteCellStyle.setWrapped(true);
        headWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        headWriteCellStyle.setLocked(true);
        headWriteCellStyle.setFillPatternType(FillPatternType.SOLID_FOREGROUND);
        headWriteCellStyle.setFillForegroundColor(indexedColor.getIndex());
        headWriteCellStyle.setBorderTop(BorderStyle.THIN);
        headWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        headWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        headWriteCellStyle.setBorderRight(BorderStyle.THIN);
        WriteFont headWriteFont = new WriteFont();
        headWriteFont.setFontName("宋体");
        headWriteFont.setFontHeightInPoints((short) 12);
        headWriteFont.setBold(true);
        headWriteCellStyle.setWriteFont(headWriteFont);
        this.setHeadWriteCellStyle(headWriteCellStyle);
    }

    public CellStyleStrategy(List<Integer> columnIndexList, List<Integer> columnPercentIndexList) {
        this();
        this.columnIndexList = columnIndexList;

        this.columnPercentIndexList = columnPercentIndexList;
    }


    @Override
    protected void setContentCellStyle(CellWriteHandlerContext cellWriteHandlerContext) {
        super.setContentCellStyle(cellWriteHandlerContext);
        if (CollUtil.isEmpty(columnIndexList) && CollUtil.isEmpty(columnPercentIndexList)) {
            return;
        }

        Cell cell = cellWriteHandlerContext.getCell();
        if (cellStyle == null) {
            Workbook workbook = cellWriteHandlerContext.getWriteWorkbookHolder().getWorkbook();
            cellStyle = workbook.createCellStyle();
        }
        if (percentCellStyle == null) {
            Workbook workbook = cellWriteHandlerContext.getWriteWorkbookHolder().getWorkbook();
            percentCellStyle = workbook.createCellStyle();
        }
        //设置columnIndex列为数字格式
        if (CollUtil.isNotEmpty(columnIndexList)) {
            if (columnIndexList.contains(cell.getColumnIndex())) {
                cellStyle.setDataFormat((short) 4);
                cell.setCellStyle(cellStyle);
            }
        }
        if (CollUtil.isNotEmpty(columnPercentIndexList)) {
            if (columnPercentIndexList.contains(cell.getColumnIndex())) {

                percentCellStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("0.00%"));
                String stringCellValue = cell.getStringCellValue();
                cell.setCellValue(new BigDecimal(stringCellValue.replaceAll("%", "")).divide(new BigDecimal(100), 8, BigDecimal.ROUND_HALF_UP).setScale(4, BigDecimal.ROUND_HALF_UP).doubleValue());
                cell.setCellStyle(percentCellStyle);
            }
        }
    }

}
