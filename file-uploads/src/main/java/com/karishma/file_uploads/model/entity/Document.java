package com.karishma.file_uploads.model.entity;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Document {
    @Id
    @Builder.Default
    private String id= UUID.randomUUID().toString();
    private String title;
    private String fileName;
    private String fileType;
    private long fileSize;
    private String filePath;
    private Timestamp uploadDate;

}
