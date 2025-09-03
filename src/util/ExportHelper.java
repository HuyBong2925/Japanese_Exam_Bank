package util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import model.CauHoi;

import java.io.FileOutputStream;
import java.util.List;

public class ExportHelper {

    private static Font createJapaneseFont(float size, int style) {
        try {
            BaseFont baseFont = BaseFont.createFont("resources/fonts/NotoSansJP-VariableFont_wght.ttf",
                    BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            return new Font(baseFont, size, style);
        } catch (Exception e) {
            e.printStackTrace();
            return new Font(Font.FontFamily.HELVETICA, size, style); // fallback
        }
    }

    public static void exportToPDF(String filePath, List<CauHoi> dsCauHoi) {
        Document doc = new Document(PageSize.A4, 50, 50, 50, 50);
        try {
            PdfWriter.getInstance(doc, new FileOutputStream(filePath));
            doc.open();

            Font titleFont = createJapaneseFont(18, Font.BOLD);
            Font normalFont = createJapaneseFont(12, Font.NORMAL);

            Paragraph title = new Paragraph("ĐỀ THI TIẾNG NHẬT", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);
            doc.add(new Paragraph(" "));

            int index = 1;
            for (CauHoi ch : dsCauHoi) {
                doc.add(new Paragraph(index + ". " + ch.getNoidungQ(), normalFont));
                doc.add(new Paragraph("   A. " + ch.getDapAnA(), normalFont));
                doc.add(new Paragraph("   B. " + ch.getDapAnB(), normalFont));
                doc.add(new Paragraph("   C. " + ch.getDapAnC(), normalFont));
                doc.add(new Paragraph("   D. " + ch.getDapAnD(), normalFont));
                doc.add(new Paragraph(" "));
                index++;
            }

            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void exportAnswerSheet(String filePath, List<CauHoi> dsCauHoi) {
        Document doc = new Document(PageSize.A4, 50, 50, 50, 50);
        try {
            PdfWriter.getInstance(doc, new FileOutputStream(filePath));
            doc.open();

            Font titleFont = createJapaneseFont(16, Font.BOLD);
            Font normalFont = createJapaneseFont(12, Font.NORMAL);

            Paragraph title = new Paragraph("ĐÁP ÁN", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);
            doc.add(new Paragraph(" "));

            int index = 1;
            for (CauHoi ch : dsCauHoi) {
                doc.add(new Paragraph(index + ". " + ch.getDapAnDung(), normalFont));
                index++;
            }

            doc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
