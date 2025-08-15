package com.example.springbatchfiles;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfiguration {

    @Bean
    public ItemReader<String> itemReader() throws Exception {
        System.out.println("inside reader");
        FlatFileItemReader<String> itemReader = new FlatFileItemReader<>();
        itemReader.setResource(new FileSystemResource("names.csv"));

        DefaultLineMapper<String> lineMapper = new DefaultLineMapper<>();
        lineMapper.setLineTokenizer(new DelimitedLineTokenizer());  // "," default
        lineMapper.setFieldSetMapper(new MyFieldSetMapper());

        itemReader.setLineMapper(lineMapper);
        itemReader.open(new ExecutionContext());
//        System.out.println("printing name : " + itemReader.read());
        return itemReader;
    }

    @Bean
    public ItemProcessor<String, String> itemProcessor() {
//        System.out.println("inside processor");
        return new MyItemProcessor();
    }


    private int totalLineCount = 0;
    @Bean
    public ItemWriter<String> itemWriter() {
        System.out.println("inside writer");
        return new FlatFileItemWriterBuilder<String>()
                .name("fileWriter")
                .resource(new FileSystemResource("output.txt")) // Specify your output file
                .lineAggregator((s) -> {totalLineCount++; return s;})
                .build();
    }


    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager) throws Exception {
        return new StepBuilder("step1", jobRepository)
                .<String, String>chunk(10, transactionManager)
                .reader(itemReader())
                .processor(itemProcessor())
                .writer(itemWriter())
                .build();
    }

    @Bean
    public Step step2(JobRepository jobRepository, PlatformTransactionManager platformTransactionManager) {
        return new StepBuilder("step2", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    System.out.println("Total line count: " + totalLineCount);
                    return RepeatStatus.FINISHED;
                }, platformTransactionManager).build();
    }

    @Bean
    public Job mySimpleJob(JobRepository jobRepository, Step step1, Step step2) {
        return new JobBuilder("mySimpleJob", jobRepository)
                .start(step1)
                .next(step2)
                .build();
    }

}



