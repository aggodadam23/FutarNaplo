package com.futarnaplo.util;

import com.futarnaplo.model.ElozmenyElem;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CsvExportalo {

    private static final char ELVALASZTO = ';';
    private static final String UTF8_BOM = "\uFEFF";

    public String csvSzovegGeneralasa(List<ElozmenyElem> elemek) {
        StringBuilder sb = new StringBuilder();
        sb.append(UTF8_BOM);
        sb.append("Datum").append(ELVALASZTO)
          .append("Tipus").append(ELVALASZTO)
          .append("Leiras").append(ELVALASZTO)
          .append("Osszeg_Ft\n");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
        if (elemek != null) {
            for (ElozmenyElem elem : elemek) {
                sb.append(sdf.format(new Date(elem.getDatum()))).append(ELVALASZTO)
                  .append(elem.getTipus().name()).append(ELVALASZTO)
                  .append(elem.getLeiras().replace(";", ",")).append(ELVALASZTO)
                  .append(elem.getOsszeg()).append("\n");
            }
        }
        return sb.toString();
    }

    public void csvIrasSAF(OutputStream out, List<ElozmenyElem> elemek) throws IOException {
        String tartalom = csvSzovegGeneralasa(elemek);
        out.write(tartalom.getBytes(StandardCharsets.UTF_8));
        out.flush();
    }
}
