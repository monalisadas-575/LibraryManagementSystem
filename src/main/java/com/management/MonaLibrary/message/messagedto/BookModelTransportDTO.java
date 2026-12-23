package com.management.MonaLibrary.message.messagedto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookModelTransportDTO {
    public String ISBN;
    public String name;
    public String category;
    public String author;
}
