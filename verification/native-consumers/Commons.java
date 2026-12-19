// SPDX-License-Identifier: Apache-2.0
package verification;

import java.io.StringReader;
import org.apache.commons.beanutils.ConvertUtilsBean;
import org.apache.commons.collections4.bag.HashBag;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.math3.stat.descriptive.moment.Mean;

public class Commons {
    public static void main(String[] args) throws Exception {
        if (!Integer.valueOf(42).equals(new ConvertUtilsBean().convert("42", Integer.class))) {
            throw new AssertionError("bean conversion");
        }
        var bag = new HashBag<String>();
        bag.add("x", 3);
        bag.remove("x", 1);
        if (bag.getCount("x") != 2) throw new AssertionError("bag multiplicity");
        try (var parser = CSVFormat.DEFAULT.parse(new StringReader("42,\"two, fields\"\n"))) {
            var rows = parser.getRecords();
            if (rows.size() != 1 || !rows.getFirst().get(1).equals("two, fields")) {
                throw new AssertionError("CSV quoting");
            }
        }
        var item = new DiskFileItemFactory().createItem("payload", "text/plain", true, "sample.txt");
        try {
            try (var output = item.getOutputStream()) {
                output.write(42);
            }
            if (!item.isFormField() || item.get().length != 1 || item.get()[0] != 42) {
                throw new AssertionError("multipart field");
            }
        } finally {
            item.delete();
        }
        if (new Mean().evaluate(new double[]{2, 4, 9}) != 5) throw new AssertionError("mean");
        System.out.println("commons OK");
    }
}
