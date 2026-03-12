package com.example.productserviceproject.bootstrap;

import com.opencsv.bean.CsvToBeanBuilder;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.List;

@Service
public class ProductCsvServiceImpl implements ProductCsvService {
    @Override
    public List<ProductCsvRecord> convertToCsv(File csvFile) {
        try {
            return new CsvToBeanBuilder<ProductCsvRecord>(new FileReader(csvFile))
                    .withType(ProductCsvRecord.class).build().parse();
        }catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
