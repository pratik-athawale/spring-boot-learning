package com.example.springbatchfiles;

import org.springframework.batch.item.*;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.core.io.FileSystemResource;

public class MyCustomReader implements ItemReader<String> {

    FlatFileItemReader<String> itemReader = new FlatFileItemReader<>();

    MyCustomReader() {
        itemReader.setResource(new FileSystemResource("names.csv"));

        DefaultLineMapper<String> lineMapper = new DefaultLineMapper<>();
        lineMapper.setLineTokenizer(new DelimitedLineTokenizer());  // "," default
        lineMapper.setFieldSetMapper(new MyFieldSetMapper());

        itemReader.setLineMapper(lineMapper);
        itemReader.open(new ExecutionContext());
    }

    @Override
    public String read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
        return itemReader.read();
    }

}
