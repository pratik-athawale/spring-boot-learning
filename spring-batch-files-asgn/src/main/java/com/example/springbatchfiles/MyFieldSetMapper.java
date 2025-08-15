package com.example.springbatchfiles;

import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;

public class MyFieldSetMapper implements FieldSetMapper<String> {

    public String mapFieldSet(FieldSet fieldSet) {
//        System.out.println("mapping to player {}"+ fieldSet.toString());

        return fieldSet.readString(0) + " " + fieldSet.readString(1);
    }
}



