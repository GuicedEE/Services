// SPDX-License-Identifier: Apache-2.0
package verification;

import com.github.luben.zstd.Zstd;
import org.bson.*;
import org.bson.codecs.*;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.record.RecordCodecProvider;
import org.openpdf.text.Document;
import org.openpdf.text.pdf.PdfReader;
import org.openpdf.text.pdf.PdfWriter;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;

public class Formats {
    public record Shipment(int quantity, String city) {}

    public static void main(String[] args) throws Exception {
        var codec = CodecRegistries.fromProviders(new ValueCodecProvider(), new RecordCodecProvider()).get(Shipment.class);
        var expected = new Shipment(4, "Durban");
        var bson = new BsonDocument();
        try (var writer = new BsonDocumentWriter(bson)) {
            codec.encode(writer, expected, EncoderContext.builder().build());
        }
        try (var reader = new BsonDocumentReader(bson)) {
            if (bson.getInt32("quantity").getValue() != 4 ||
                    !expected.equals(codec.decode(reader, DecoderContext.builder().build()))) {
                throw new AssertionError("record codec round trip");
            }
        }
        var output = new ByteArrayOutputStream();
        var document = new Document();
        var writer = PdfWriter.getInstance(document, output);
        document.addTitle("Shipment receipt");
        document.open();
        try {
            var canvas = writer.getDirectContent();
            canvas.rectangle(20, 20, 100, 50);
            canvas.stroke();
        } finally {
            document.close();
        }
        byte[] pdf = output.toByteArray();
        byte[] compressed = Zstd.compress(pdf);
        byte[] unpacked = Zstd.decompress(compressed, pdf.length);
        if (!Arrays.equals(pdf, unpacked)) throw new AssertionError("Zstandard round trip");
        var reader = new PdfReader(unpacked);
        try {
            if (reader.getNumberOfPages() != 1 || !"Shipment receipt".equals(reader.getInfo().get("Title"))) {
                throw new AssertionError("PDF page and metadata");
            }
        } finally {
            reader.close();
        }
        System.out.println("formats OK");
    }
}
