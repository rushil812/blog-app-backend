package com.JavaBackend.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;

@NoArgsConstructor
@Getter
@Setter
@Document(collection = "blogs")
public class Blog {

    @Id
    private String id;   // Mongo ID as String

    private String title;
    private String content;
    private String userId; // Reference to the SQL user
}
